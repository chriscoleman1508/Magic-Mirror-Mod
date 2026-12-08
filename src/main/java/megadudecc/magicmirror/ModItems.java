package megadudecc.magicmirror;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

import java.util.function.Function;

public class ModItems {
    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        // Create the item instance.
        Item item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static final Item MAGIC_MIRROR = register(ModItemIds.MAGIC_MIRROR, MagicMirrorItem::new, new Item.Properties().rarity(Rarity.RARE));
    public static final Item RECALL_POTION = register(ModItemIds.RECALL_POTION, RecallPotionItem::new, new Item.Properties().rarity(Rarity.RARE));

    public static void initialize() {
    }

}