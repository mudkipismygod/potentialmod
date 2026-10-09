package net.goldfeesh.potentialmod.Item;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModTags {public static final TagKey<Item> EMPTYTAG = TagKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath("potentialmod", "empty_tag"));
}
