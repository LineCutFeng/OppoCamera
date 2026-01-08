package com.oplus.aiunit.download.core;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/download/core/ListenerInfo;", "", "name", "", "command", "Lcom/oplus/aiunit/download/core/Command;", "listener", "Lcom/oplus/aiunit/download/core/DownloadListener;", "(Ljava/lang/String;Lcom/oplus/aiunit/download/core/Command;Lcom/oplus/aiunit/download/core/DownloadListener;)V", "getCommand", "()Lcom/oplus/aiunit/download/core/Command;", "getListener", "()Lcom/oplus/aiunit/download/core/DownloadListener;", "getName", "()Ljava/lang/String;", "aiunit.sdk.download_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ListenerInfo {
    private final Command command;
    private final DownloadListener listener;
    private final String name;

    public ListenerInfo(String str, Command command, DownloadListener downloadListener) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(downloadListener, "listener");
        this.name = str;
        this.command = command;
        this.listener = downloadListener;
    }

    public final Command getCommand() {
        return this.command;
    }

    public final DownloadListener getListener() {
        return this.listener;
    }

    public final String getName() {
        return this.name;
    }
}
