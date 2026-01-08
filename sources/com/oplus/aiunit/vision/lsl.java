package com.oplus.aiunit.vision;

import java.util.concurrent.ThreadFactory;
import org.apache.commons.io.input.Tailer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class lsl implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return Tailer.Builder.newDaemonThread(runnable);
    }
}
