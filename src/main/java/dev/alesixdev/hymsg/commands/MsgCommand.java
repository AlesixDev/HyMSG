package dev.alesixdev.hymsg.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.GameMode;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractAsyncPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import dev.alesixdev.hymsg.HyMSGPlugin;
import dev.alesixdev.hymsg.config.ConfigData;
import dev.alesixdev.hymsg.utils.MessageFormatter;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

import javax.annotation.Nonnull;
import java.util.concurrent.CompletableFuture;

public class MsgCommand extends AbstractAsyncPlayerCommand {

    private final HyMSGPlugin plugin;

    @Nonnull
    private final RequiredArg<PlayerRef> playerArg;

    @Nonnull
    private final RequiredArg<String> messageArg;

    public MsgCommand(HyMSGPlugin plugin) {
        super("msg", "Send a private message to another player");
        this.plugin = plugin;

        this.playerArg = this.withRequiredArg(
                "player",
                "Target player",
                ArgTypes.PLAYER_REF
        );

        this.messageArg = this.withRequiredArg(
                "message",
                "Message to send",
                ArgTypes.STRING
        );
        this.setPermissionGroup(GameMode.Adventure);
        this.setAllowsExtraArguments(true);
        this.addAliases("m", "w", "whisper", "tell");
    }
    @Override
    protected CompletableFuture<Void> executeAsync(
            @NonNullDecl CommandContext ctx,
            @NonNullDecl Store<EntityStore> store,
            @NonNullDecl Ref<EntityStore> ref,
            @NonNullDecl PlayerRef sender,
            @NonNullDecl World world
    ) {
        PlayerRef target = ctx.get(this.playerArg);

        String messageAbsolute = ctx.getInputString();
        String[] parts = messageAbsolute.split("\\s+");

        String messageText = String.join(" ", java.util.Arrays.copyOfRange(parts, 2, parts.length));

        String senderName = sender.getUsername();
        String targetName = target.getUsername();

        if (sender.getUuid().equals(target.getUuid())) {
            ConfigData.MessagesConfig messages =
                    plugin.getConfigManager().getData().getMessages();

            sender.sendMessage(Message.join(
                    Message.raw(messages.getPrefix())
                            .color(MessageFormatter.parseColor(messages.getInfoColor())),
                    Message.raw(messages.getCannotMessageSelf())
                            .color(MessageFormatter.parseColor(messages.getErrorColor()))
            ));

            return CompletableFuture.completedFuture(null);
        }

        ConfigData config = plugin.getConfigManager().getData();

        Message senderMessage = formatMessage(
                config.getSenderFormat(),
                senderName,
                targetName,
                messageText,
                config.getColors()
        );
        sender.sendMessage(senderMessage);

        Message receiverMessage = formatMessage(
                config.getReceiverFormat(),
                senderName,
                targetName,
                messageText,
                config.getColors()
        );
        target.sendMessage(receiverMessage);

        plugin.getReplyManager().setReplyTarget(targetName, senderName);
        plugin.getReplyManager().setReplyTarget(senderName, targetName);

        return CompletableFuture.completedFuture(null);
    }

    private Message formatMessage(
            String format,
            String senderName,
            String receiverName,
            String messageText,
            ConfigData.ColorConfig colors
    ) {
        String formatted = format
                .replace("{sender}", senderName)
                .replace("{receiver}", receiverName)
                .replace("{message}", messageText);

        return Message.raw(formatted)
                .color(MessageFormatter.parseColor(colors.getMessageText()));
    }
}
