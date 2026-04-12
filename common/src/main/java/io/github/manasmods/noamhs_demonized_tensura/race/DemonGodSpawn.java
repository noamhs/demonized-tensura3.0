package io.github.manasmods.noamhs_demonized_tensura.race;

import io.github.manasmods.manascore.race.api.ManasRace;
import net.minecraft.world.entity.player.Player;

public class DemonGodSpawn extends ManasRace {

    public DemonGodSpawn() {
        // You must specify: ID, and a Difficulty enum constant
        // Try ManasRace.Difficulty.HARD or NORMAL based on your race's power
        super(ManasRace.Difficulty.HARD);
    }

}
