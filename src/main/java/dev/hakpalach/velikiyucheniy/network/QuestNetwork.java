package dev.hakpalach.velikiyucheniy.network;

import dev.hakpalach.velikiyucheniy.VelikiyUcheniy;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.Set;

public final class QuestNetwork {
    private static final String PROTOCOL_VERSION = "1";
    private static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(VelikiyUcheniy.MOD_ID, "main"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );

    private QuestNetwork() {}

    public static void register() {
        CHANNEL.registerMessage(0, QuestProgressPacket.class,
                QuestProgressPacket::encode, QuestProgressPacket::decode, QuestProgressPacket::handle);
    }

    public static void sendProgress(ServerPlayer player, Set<String> completed) {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new QuestProgressPacket(completed));
    }
}
