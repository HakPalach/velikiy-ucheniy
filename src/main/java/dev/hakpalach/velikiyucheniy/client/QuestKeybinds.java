package dev.hakpalach.velikiyucheniy.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.hakpalach.velikiyucheniy.VelikiyUcheniy;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = VelikiyUcheniy.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class QuestKeybinds {
    public static final KeyMapping OPEN_QUESTS = new KeyMapping(
            "key.velikiyucheniy.open_quests",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_J,
            "key.categories.velikiyucheniy"
    );

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(OPEN_QUESTS);
    }

    @Mod.EventBusSubscriber(modid = VelikiyUcheniy.MOD_ID, value = Dist.CLIENT)
    public static class ClientEvents {
        @SubscribeEvent
        public static void onClientTick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.END) return;
            Minecraft minecraft = Minecraft.getInstance();
            while (OPEN_QUESTS.consumeClick()) {
                if (minecraft.screen == null) minecraft.setScreen(new QuestScreen());
            }
        }
    }
}
