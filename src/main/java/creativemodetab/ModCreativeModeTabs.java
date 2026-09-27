package creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.goldfeesh.potentialmod.Item.ModItems;
import net.goldfeesh.potentialmod.Potentialmod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTabs {
    public static final CreativeModeTab RINGS_ITEM_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Potentialmod.MOD_ID, "rings"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.RINGBASE))
                    .title(Component.translatable("creativemodetab.potentialmod.rings"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.RINGBASE);
                        output.accept(ModItems.USELESSRING);
                        output.accept(ModItems.POTIONRINGBASE);
                        output.accept(ModItems.POTIONRINGSPEED);
                        output.accept(ModItems.POTIONRINGINVISIBILITY);
                        output.accept(ModItems.POTIONRINGSTRENGTH);
                        output.accept(ModItems.POTIONRINGTURTLEMASTER);
                        output.accept(ModItems.ULTIMATERING);




                    })
                    .build());


    public static final CreativeModeTab MEGUMI = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Potentialmod.MOD_ID, "megumi"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.MEGUMI))
                    .title(Component.translatable("creativemodetab.potentialmod.megumi"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.MEGUMI);



                    })
                    .build());



    public static void registerModCreativeModeTabs(){
        Potentialmod.LOGGER.info("Registering Creative Mode Tabs for" + Potentialmod.MOD_ID
        );
    }
}
