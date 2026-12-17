
package com.fishingrods;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UniqueFishingRods implements ModInitializer {
    public static final String MOD_ID = "unique_fishing_rods";
    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Unique Fishing Rods loaded!");
    }
}
