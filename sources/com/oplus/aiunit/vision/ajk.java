package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedSyncStatusManager.kt */
/* loaded from: classes11.dex */
public final class ajk {
    public static final Lazy<ajk> c = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, ofk> f1958a = new HashMap<>();
    public final ReentrantLock b = new ReentrantLock();

    /* compiled from: SharedSyncStatusManager.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<ajk> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ajk invoke() {
            return new ajk();
        }
    }
}
