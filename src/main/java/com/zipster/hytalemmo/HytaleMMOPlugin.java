package com.zipster.hytalemmo;

import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.util.Config;
import com.zipster.hytalemmo.commands.ClassCommand;
import com.zipster.hytalemmo.commands.ExampleCommand;
import com.zipster.hytalemmo.config.ExampleConfig;
import com.zipster.hytalemmo.events.ExampleEvent;
import com.zipster.hytalemmo.playerclasses.ClassManager;

import javax.annotation.Nonnull;

public class HytaleMMOPlugin extends JavaPlugin {

    private static Config<ExampleConfig> config = null;
    private ClassManager classManager;

    public HytaleMMOPlugin(@Nonnull JavaPluginInit init) {
        super(init);
        config = this.withConfig("example_config", ExampleConfig.CODEC);
    }

    @Override
    protected void setup() {
        getLogger().atInfo().log("HytaleMMO plugin loaded successfully!");
        this.classManager = new ClassManager();
        config.save();
        this.getCommandRegistry().registerCommand(new ClassCommand(this.classManager));
        this.getCommandRegistry().registerCommand(new ExampleCommand("example", "An example command"));
        if (getConfig().get().isEnabledWelcomeMessage()) {
            this.getEventRegistry().registerGlobal(PlayerReadyEvent.class, ExampleEvent::onPlayerReady);
        }
    }

    public static Config<ExampleConfig> getConfig() {
        return config;
    }

    public ClassManager getClassManager() {
        return classManager;
    }
}