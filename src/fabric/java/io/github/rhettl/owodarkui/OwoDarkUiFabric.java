package io.github.rhettl.owodarkui;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public final class OwoDarkUiFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        Registry.register(BuiltInRegistries.MENU, OwoDarkUi.id("playground"), OwoDarkUi.PLAYGROUND_MENU);
    }
}
