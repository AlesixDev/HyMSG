package dev.alesixdev.hymsg.config;

public class ConfigData {

    private String senderFormat = "[Me -> {receiver}] {message}";
    private String receiverFormat = "[{sender} -> Me] {message}";


    private ColorConfig colors = new ColorConfig();

    private MessagesConfig messages = new MessagesConfig();

    public String getSenderFormat() {
        return senderFormat;
    }

    public void setSenderFormat(String senderFormat) {
        this.senderFormat = senderFormat;
    }

    public String getReceiverFormat() {
        return receiverFormat;
    }

    public void setReceiverFormat(String receiverFormat) {
        this.receiverFormat = receiverFormat;
    }

    public ColorConfig getColors() {
        return colors;
    }

    public void setColors(ColorConfig colors) {
        this.colors = colors;
    }

    public MessagesConfig getMessages() {
        return messages;
    }

    public void setMessages(MessagesConfig messages) {
        this.messages = messages;
    }

    public static class ColorConfig {
        private String brackets = "gray";
        private String sender = "aqua";
        private String receiver = "aqua";
        private String me = "yellow";
        private String console = "dark_red";
        private String arrow = "gray";
        private String messageText = "white";

        public String getBrackets() {
            return brackets;
        }

        public void setBrackets(String brackets) {
            this.brackets = brackets;
        }

        public String getSender() {
            return sender;
        }

        public void setSender(String sender) {
            this.sender = sender;
        }

        public String getReceiver() {
            return receiver;
        }

        public void setReceiver(String receiver) {
            this.receiver = receiver;
        }

        public String getMe() {
            return me;
        }

        public void setMe(String me) {
            this.me = me;
        }

        public String getConsole() {
            return console;
        }

        public void setConsole(String console) {
            this.console = console;
        }

        public String getArrow() {
            return arrow;
        }

        public void setArrow(String arrow) {
            this.arrow = arrow;
        }

        public String getMessageText() {
            return messageText;
        }

        public void setMessageText(String messageText) {
            this.messageText = messageText;
        }
    }

    public static class MessagesConfig {
        private String prefix = "[HyMSG] ";
        private String playerNotFound = "Player {player} not found or is offline.";
        private String cannotMessageSelf = "You cannot send a message to yourself.";
        private String noReplyTarget = "You don't have anyone to reply to.";
        private String messageUsage = "Usage: /msg <player> <message>";
        private String replyUsage = "Usage: /r <message>";
        private String configReloaded = "Configuration reloaded successfully!";
        private String noPermission = "You don't have permission to use this command.";
        private String defaultConfigCreated = "Default config.yml created";
        private String errorCreatingConfig = "Error creating config file, generating default";
        private String configLoaded = "Configuration loaded successfully";
        private String errorLoadingConfig = "Error loading configuration: {error}";
        private String configSaved = "Configuration saved successfully";
        private String errorSavingConfig = "Error saving configuration: {error}";

        private String errorColor = "red";
        private String successColor = "green";
        private String infoColor = "yellow";

        public String getPrefix() {
            return prefix;
        }

        public void setPrefix(String prefix) {
            this.prefix = prefix;
        }

        public String getPlayerNotFound() {
            return playerNotFound;
        }

        public void setPlayerNotFound(String playerNotFound) {
            this.playerNotFound = playerNotFound;
        }

        public String getCannotMessageSelf() {
            return cannotMessageSelf;
        }

        public void setCannotMessageSelf(String cannotMessageSelf) {
            this.cannotMessageSelf = cannotMessageSelf;
        }

        public String getNoReplyTarget() {
            return noReplyTarget;
        }

        public void setNoReplyTarget(String noReplyTarget) {
            this.noReplyTarget = noReplyTarget;
        }

        public String getMessageUsage() {
            return messageUsage;
        }

        public void setMessageUsage(String messageUsage) {
            this.messageUsage = messageUsage;
        }

        public String getReplyUsage() {
            return replyUsage;
        }

        public void setReplyUsage(String replyUsage) {
            this.replyUsage = replyUsage;
        }

        public String getConfigReloaded() {
            return configReloaded;
        }

        public void setConfigReloaded(String configReloaded) {
            this.configReloaded = configReloaded;
        }

        public String getNoPermission() {
            return noPermission;
        }

        public void setNoPermission(String noPermission) {
            this.noPermission = noPermission;
        }

        public String getErrorLoadingConfig() {
            return errorLoadingConfig;
        }

        public void setErrorCreatingConfig(String errorCreatingConfig) {
            this.errorCreatingConfig = errorCreatingConfig;
        }

        public String getConfigLoaded() {
            return configLoaded;
        }

        public void setConfigLoaded(String configLoaded) {
            this.configLoaded = configLoaded;
        }

        public String getErrorCreatingConfig() {
            return errorCreatingConfig;
        }

        public void setErrorLoadingConfig(String errorLoadingConfig) {
            this.errorLoadingConfig = errorLoadingConfig;
        }

        public String getDefaultConfigCreated() {
            return defaultConfigCreated;
        }

        public void setDefaultConfigCreated(String defaultConfigCreated) {
            this.defaultConfigCreated = defaultConfigCreated;
        }


        public String getConfigSaved() {
            return configSaved;
        }

        public void setConfigSaved(String configSaved) {
            this.configSaved = configSaved;
        }

        public String getErrorSavingConfig() {
            return errorSavingConfig;
        }

        public void setErrorSavingConfig(String errorSavingConfig) {
            this.errorSavingConfig = errorSavingConfig;
        }

        public String getErrorColor() {
            return errorColor;
        }

        public void setErrorColor(String errorColor) {
            this.errorColor = errorColor;
        }

        public String getSuccessColor() {
            return successColor;
        }

        public void setSuccessColor(String successColor) {
            this.successColor = successColor;
        }

        public String getInfoColor() {
            return infoColor;
        }

        public void setInfoColor(String infoColor) {
            this.infoColor = infoColor;
        }
    }
}