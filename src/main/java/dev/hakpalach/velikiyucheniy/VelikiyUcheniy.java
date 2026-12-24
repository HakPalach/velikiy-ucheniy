package dev.hakpalach.velikiyucheniy;

import dev.hakpalach.velikiyucheniy.network.QuestNetwork;
import net.minecraftforge.fml.common.Mod;

@Mod(VelikiyUcheniy.MOD_ID)
public class VelikiyUcheniy {
    public static final String MOD_ID = "velikiyucheniy";

    public VelikiyUcheniy() {
        QuestNetwork.register();
    }
}
