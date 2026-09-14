package net.goldfeesh.potentialmod.Item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.goldfeesh.potentialmod.Potentialmod;
import net.minecraft.client.tutorial.Tutorial;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems {
    public static final Item RINGBASE = registerItem("ring_base", Item::new);
    public static final Item USELESSRING = registerItem("useless_ring", Item::new);


    private static Item registerItem(String name, Function<Item.Properties, Item> function){
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Potentialmod.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Potentialmod.MOD_ID, name)))));
    }

    public static void registerModItems(){
        Potentialmod.LOGGER.info("Registering mod items for" + Potentialmod.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(RINGBASE);
        });
    }
}
