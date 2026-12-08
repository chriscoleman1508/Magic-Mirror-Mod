package megadudecc.magicmirror;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds {
    public static ResourceKey<Item> create(String name) {
        return ResourceKey.create(Registries.ITEM, MagicMirror.id(name));
    }

    public static final ResourceKey<Item> MAGIC_MIRROR = create("magic_mirror");
    public static final ResourceKey<Item> RECALL_POTION = create("recall_potion");
}
