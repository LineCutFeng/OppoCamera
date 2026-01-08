package com.oplus.aiunit.vision;

import java.util.concurrent.ThreadFactory;
import org.apache.commons.io.input.ReadAheadInputStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class lfi implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return ReadAheadInputStream.newDaemonThread(runnable);
    }
}
