package dev.hakpalach.velikiyucheniy.client;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class QuestProgressClient {
    private static final Set<String> COMPLETED = ConcurrentHashMap.newKeySet();

    private QuestProgressClient() {}

    public static void setCompleted(Set<String> completed) {
        COMPLETED.clear();
        COMPLETED.addAll(completed);
    }

    public static boolean isCompleted(String id) {
        return COMPLETED.contains(id);
    }

    public static int getCompletedCount() {
        return COMPLETED.size();
    }
}
