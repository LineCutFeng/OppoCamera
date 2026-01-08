package com.oplus.aiunit.vision;

import com.oplus.tblplayer.utils.executor.DefaultThreadFactory;
import java.lang.Thread;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class vb5 implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        DefaultThreadFactory.lambda$newThread$0(thread, th);
    }
}
