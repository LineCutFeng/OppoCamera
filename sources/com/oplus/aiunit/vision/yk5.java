package com.oplus.aiunit.vision;

import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DiskCacheImpl.kt */
/* loaded from: classes9.dex */
public final class yk5 extends Lambda implements Function0<ReentrantReadWriteLock> {
    public static final yk5 INSTANCE = new yk5();

    public yk5() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final ReentrantReadWriteLock invoke() {
        return new ReentrantReadWriteLock();
    }
}
