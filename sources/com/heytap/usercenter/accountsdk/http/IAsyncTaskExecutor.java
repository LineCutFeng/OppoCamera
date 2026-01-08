package com.heytap.usercenter.accountsdk.http;

import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public interface IAsyncTaskExecutor {
    Executor asyncExecutor();

    Executor diskExecutor();

    boolean isMainThread();

    Executor mainThread();

    void runOnAsyncExecutor(Runnable runnable);

    void runOnDiskExecutor(Runnable runnable);

    void runOnMainThread(Runnable runnable);

    void shutDown();
}
