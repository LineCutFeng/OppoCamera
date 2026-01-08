package com.oplus.andes.photos.kit.utils;

/* loaded from: classes7.dex */
public enum LogLevel {
    LOG_LEVEL_VERBOSE(1),
    LOG_LEVEL_DEBUG(2),
    LOG_LEVEL_INFO(3),
    LOG_LEVEL_WARN(4),
    LOG_LEVEL_ERROR(5),
    LOG_LEVEL_ASSERT(6);
    
    private final int mLogLevel;

    LogLevel(int i) {
        this.mLogLevel = i;
    }

    public int getLogLevel() {
        return this.mLogLevel;
    }
}
