package io.github.rhettl.owodarkui;

import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod("rhettl_owo_dark_ui")
public final class OwoDarkUiNeoForge {
    public OwoDarkUiNeoForge(IEventBus bus) {
        bus.addListener((RegisterEvent event) ->
                event.register(Registries.MENU, OwoDarkUi.id("playground"), () -> OwoDarkUi.PLAYGROUND_MENU));
    }
}
