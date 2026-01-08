package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageLoadingLockManager.kt */
/* loaded from: classes9.dex */
public final class iua {

    /* renamed from: a  reason: collision with root package name */
    public static final iua f5637a = new iua();
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: ImageLoadingLockManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<HashMap<Long, CountDownLatch>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<Long, CountDownLatch> invoke() {
            return new HashMap<>();
        }
    }
}
