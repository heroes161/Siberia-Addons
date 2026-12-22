package net.siberia.addons.item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.siberia.addons.SiberiaSAddons;

import java.util.function.Function;

public class ModItems {
    public static final Item GLASS_SWORD = registerItem(name:"glasssword", Item::new);


    private static Item registerItem(String name, Function<Item.Properties, Item> function){
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(SiberiaSAddons.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(SiberiaSAddons.MOD_ID, name)))));
    }

    public static void registerModItems(){
        SiberiaSAddons.LOGGER.info("Registering Mod Items for " + SiberiaSAddons.MOD_ID);
    }
}
