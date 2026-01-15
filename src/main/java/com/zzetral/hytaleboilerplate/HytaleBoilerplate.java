package com.zzetral.hytaleboilerplate;

import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

import java.util.logging.Logger;

public class HytaleBoilerplate extends JavaPlugin {

    private static HytaleBoilerplate instance;
    private final Logger logger = Logger.getLogger("HytaleBoilerplate");

    public HytaleBoilerplate(@NonNullDecl JavaPluginInit init) {
        super(init);
        instance = this;
        logger.info("HytaleBoilerplate has been initialized.");
    }

    @Override
    protected void setup() {
        logger.info("HytaleBoilerplate Plugin setup complete !");
    }


    @Override
    protected void start() {
        logger.info("HytaleBoilerplate Plugin enabled !");
    }

    @Override
    protected void shutdown() {
        logger.info("HytaleBoilerplate Plugin disabled !");
    }


    public static HytaleBoilerplate getInstance() {
        return instance;
    }

}
