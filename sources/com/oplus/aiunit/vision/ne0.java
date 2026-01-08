package com.oplus.aiunit.vision;

import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumDataCache.kt */
/* loaded from: classes8.dex */
public final class ne0 extends Lambda implements Function0<ReentrantReadWriteLock> {
    public static final ne0 INSTANCE = new ne0();

    public ne0() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final ReentrantReadWriteLock invoke() {
        return new ReentrantReadWriteLock();
    }
}
