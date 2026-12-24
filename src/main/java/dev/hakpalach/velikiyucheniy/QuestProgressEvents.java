package dev.hakpalach.velikiyucheniy;

import dev.hakpalach.velikiyucheniy.network.QuestNetwork;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.entity.player.AdvancementEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashSet;
import java.util.Set;

@Mod.EventBusSubscriber(modid = VelikiyUcheniy.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class QuestProgressEvents {
    private static final String DATA_KEY = "velikiyucheniy_photographed_spiders";
    private static final Set<String> SPIDER_IDS = Set.of(
            "black_widow", "cellar_spider", "giant_spider",
            "wolf_spider", "jumping_spider", "goliath_birdeater"
    );

    private QuestProgressEvents() {}

    @SubscribeEvent
    public static void onAdvancementEarned(AdvancementEvent.AdvancementEarnEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        ResourceLocation id = event.getAdvancement().getId();
        String path = id.getPath();
        if (!id.getNamespace().equals(VelikiyUcheniy.MOD_ID) || !path.startsWith("spiders/")) return;

        String spiderId = path.substring("spiders/".length());
        if (!SPIDER_IDS.contains(spiderId)) return;

        CompoundTag persistent = player.getPersistentData();
        ListTag list = persistent.getList(DATA_KEY, Tag.TAG_STRING);
        StringTag value = StringTag.valueOf(spiderId);
        if (!list.contains(value)) {
            list.add(value);
            persistent.put(DATA_KEY, list);
        }
        sync(player);
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            sync(player);
        }
    }

    private static void sync(ServerPlayer player) {
        ListTag list = player.getPersistentData().getList(DATA_KEY, Tag.TAG_STRING);
        Set<String> completed = new HashSet<>();
        for (int i = 0; i < list.size(); i++) {
            String id = list.getString(i);
            if (SPIDER_IDS.contains(id)) completed.add(id);
        }
        QuestNetwork.sendProgress(player, completed);
    }
}
