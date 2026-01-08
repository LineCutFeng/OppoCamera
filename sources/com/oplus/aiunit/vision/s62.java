package com.oplus.aiunit.vision;

import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlockData.kt */
/* loaded from: classes8.dex */
public final class s62 extends Lambda implements Function0<ReentrantReadWriteLock> {
    public static final s62 INSTANCE = new s62();

    public s62() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final ReentrantReadWriteLock invoke() {
        return new ReentrantReadWriteLock();
    }
}
