package dev.alesixdev.hymsg.utils;

import java.util.HashMap;
import java.util.Map;

public class ReplyManager {

    private final Map<String, String> replyTargets = new HashMap<>();

    public void setReplyTarget(String playerUsername, String targetUsername) {
        replyTargets.put(playerUsername.toLowerCase(), targetUsername);
    }

    public String getReplyTarget(String playerUsername) {
        return replyTargets.get(playerUsername.toLowerCase());
    }

    public void removeReplyTarget(String playerUsername) {
        replyTargets.remove(playerUsername.toLowerCase());
    }
}
