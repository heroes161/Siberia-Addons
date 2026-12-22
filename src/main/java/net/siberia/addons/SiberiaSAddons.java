package net.siberia.addons;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;
import net.siberia.addons.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SiberiaSAddons implements ModInitializer {
	public static final String MOD_ID = "siberias-addons";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
