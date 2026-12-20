package net.minheur.easykits.config;

import com.daqem.yamlconfig.api.config.ConfigExtension;
import com.daqem.yamlconfig.api.config.ConfigType;
import com.daqem.yamlconfig.api.config.IConfig;
import com.daqem.yamlconfig.api.config.entry.IConfigEntry;
import com.daqem.yamlconfig.impl.config.ConfigBuilder;
import net.minheur.easykits.EasyKits;

public final class EasyKitsConfig {
    public static IConfig config;

    // actual entries
    public static IConfigEntry<Boolean> displayWelcomeMessage;

    public static void init() {
        ConfigBuilder builder = new ConfigBuilder(EasyKits.MODID, "osc-config", ConfigExtension.YAML, ConfigType.COMMON);

        // def values
        displayWelcomeMessage = builder.defineBoolean("welcome-message", true)
                .withComments("Weather to display the welcome message to op");

        // ---
        config = builder.build();
    }

}
