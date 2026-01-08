package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WorkerPoolTaskExecutor$Companion$newThreadPool$1 implements ThreadFactory {
    public final /* synthetic */ String $threadNamePrefix;
    private final ThreadFactory factoryImpl = Executors.defaultThreadFactory();

    public WorkerPoolTaskExecutor$Companion$newThreadPool$1(String str) {
        this.$threadNamePrefix = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "r");
        Thread newThread = this.factoryImpl.newThread(runnable);
        String str = this.$threadNamePrefix;
        String name = newThread.getName();
        newThread.setName(str + "-" + name);
        Intrinsics.checkNotNullExpressionValue(newThread, "also(...)");
        return newThread;
    }
}
