package net.goldfeesh.potentialmod;

import net.fabricmc.api.ClientModInitializer;
import net.goldfeesh.potentialmod.menu.ModMenuTypes;
import net.goldfeesh.potentialmod.menu.custom.InfuserScreen;
import net.minecraft.client.gui.screens.MenuScreens;

public class PotentialmodClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        MenuScreens.register(ModMenuTypes.INFUSER_MENU, InfuserScreen::new);
    }
}
