package net.goldfeesh.potentialmod.menu;

import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.goldfeesh.potentialmod.Potentialmod;
import net.goldfeesh.potentialmod.menu.custom.InfuserMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.MenuType;

public class ModMenuTypes {

    public static final MenuType<InfuserMenu> INFUSER_MENU =
            Registry.register(BuiltInRegistries.MENU, Identifier.fromNamespaceAndPath(Potentialmod.MOD_ID, "infuser_menu"),
                    new ExtendedMenuType<>(InfuserMenu::new, BlockPos.STREAM_CODEC));

    public static void registerModMenuTypes(){
        Potentialmod.LOGGER.info("Registering ModMenuTypes for" + Potentialmod.MOD_ID);
    }

}
