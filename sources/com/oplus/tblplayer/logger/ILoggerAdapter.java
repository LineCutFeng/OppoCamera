package com.oplus.tblplayer.logger;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes10.dex */
public interface ILoggerAdapter {
    boolean isLoggable(int i);

    int println(int i, @Nullable String str, @NonNull String str2);
}
