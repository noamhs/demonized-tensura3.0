package io.github.manasmods.noamhs_demonized_tensura.fabric;

import io.github.manasmods.noamhs_demonized_tensura.noamhs_demonized_tensura;
import net.fabricmc.api.ModInitializer;

public final class TemplateFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        noamhs_demonized_tensura.init();
    }
}
