package dev.hakpalach.velikiyucheniy.network;

import dev.hakpalach.velikiyucheniy.client.QuestProgressClient;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Supplier;

public class QuestProgressPacket {
    private final Set<String> completed;

    public QuestProgressPacket(Set<String> completed) {
        this.completed = Set.copyOf(completed);
    }

    public static void encode(QuestProgressPacket packet, FriendlyByteBuf buffer) {
        buffer.writeVarInt(packet.completed.size());
        for (String id : packet.completed) {
            buffer.writeUtf(id);
        }
    }

    public static QuestProgressPacket decode(FriendlyByteBuf buffer) {
        int size = Math.min(buffer.readVarInt(), 64);
        Set<String> completed = new HashSet<>();
        for (int i = 0; i < size; i++) {
            completed.add(buffer.readUtf(64));
        }
        return new QuestProgressPacket(completed);
    }

    public static void handle(QuestProgressPacket packet, Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
                () -> () -> QuestProgressClient.setCompleted(packet.completed)));
        context.setPacketHandled(true);
    }
}
