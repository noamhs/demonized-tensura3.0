package io.github.manasmods.noamhs_demonized_tensura.race;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import io.github.manasmods.manascore.race.api.ManasRace;
import io.github.manasmods.manascore.race.impl.RaceRegistry;

public class ModRaces {
    /**
     * The DeferredRegister for your races.
     * Uses the "noamhs_demonized_tensura" namespace.
     */
    public static final DeferredRegister<ManasRace> RACES =
            DeferredRegister.create("noamhs_demonized_tensura", RaceRegistry.KEY);

    /**
     * Registers the Demon God Spawn race.
     * The ID "demon_god_spawn" must match your JSON file name.
     */


    /**
     * This method must be called from your main mod class's init() method.
     */
    public static void init() {
        RACES.register();
    }
    public static final RegistrySupplier<ManasRace> DEMON_GOD_SPAWN =
            RACES.register("demon_god_spawn", () -> (ManasRace) new DemonGodSpawn());

    public static final RegistrySupplier<ManasRace> DEMON_GOD =
            RACES.register("demon_god", () -> (ManasRace) new DemonGod());
}
