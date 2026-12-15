package pl.sadgissimo.logger;

import net.neoforged.fml.common.Mod;

@Mod(SadgissimoLogger.MOD_ID)
public final class SadgissimoLogger {
    public static final String MOD_ID = "sadgissimo_logger";

    public SadgissimoLogger() {
        LoggerConfig.load();
    }
}
