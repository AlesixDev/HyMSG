package dev.alesixdev.hymsg;

import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import dev.alesixdev.hymsg.commands.MsgCommand;
import dev.alesixdev.hymsg.commands.ReplyCommand;
import dev.alesixdev.hymsg.config.ConfigManager;
import dev.alesixdev.hymsg.utils.ReplyManager;

import javax.annotation.Nonnull;
import java.io.File;

public class HyMSGPlugin extends JavaPlugin {
    private ConfigManager configManager;
    private ReplyManager replyManager;

    public HyMSGPlugin(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        initializeConfig();

        replyManager = new ReplyManager();

        getCommandRegistry().registerCommand(new MsgCommand(this));
        getCommandRegistry().registerCommand(new ReplyCommand(this));
    }

    private void initializeConfig() {
        File pluginFolder = new File("mods/HyMSG");
        configManager = new ConfigManager();
        configManager.setup(pluginFolder);
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public ReplyManager getReplyManager() {
        return replyManager;
    }
}