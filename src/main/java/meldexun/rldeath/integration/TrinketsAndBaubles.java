package meldexun.rldeath.integration;

import net.minecraft.entity.player.EntityPlayer;
import xzeroair.trinkets.capabilities.Capabilities;
import xzeroair.trinkets.init.EntityRaces;

public class TrinketsAndBaubles {

	public static void resetTransformation(EntityPlayer player) {
		Capabilities.getEntityProperties(player, prop -> {
			// Clear the permanent (imbued) transformation and any active race so the
			// player returns to the default (none / human) form on respawn. This runs
			// on the old player before T&B's PlayerEvent.Clone copies imbued/original.
			prop.setImbuedRace(EntityRaces.none);
			prop.setOriginalRace(EntityRaces.none);
			prop.setPreviousRace(EntityRaces.none);
			prop.setCurrent(EntityRaces.none);
			// Restore default body size (model + hitbox).
			prop.setHeightValue(EntityRaces.none.getRaceHeight());
			prop.setWidthValue(EntityRaces.none.getRaceWidth());
			prop.scheduleResync();
		});
	}

}
