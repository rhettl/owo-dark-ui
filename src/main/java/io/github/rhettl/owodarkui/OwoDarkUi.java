package io.github.rhettl.owodarkui;

import io.github.rhettl.owodarkui.menu.InventoryOnlyMenu;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;

/**
 * Shared menu type. Each loader registers it during its own registry phase.
 * The library adds no commands; consumers open the playground with
 * {@link io.github.rhettl.owodarkui.playground.Playground#open}.
 */
public final class OwoDarkUi {
    public static final String MOD_ID = "rhettl-owo-dark-ui";

    public static final MenuType<InventoryOnlyMenu> PLAYGROUND_MENU = new MenuType<>(
            (syncId, inventory) -> new InventoryOnlyMenu(OwoDarkUi.PLAYGROUND_MENU, syncId, inventory),
            FeatureFlags.VANILLA_SET);

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
