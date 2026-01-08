package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: LocationInfoUpdateManager.kt */
/* loaded from: classes8.dex */
public final class lyb {
    public static volatile boolean c;

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicInteger f6966a = new AtomicInteger(1);
    public static final LinkedHashMap b = new LinkedHashMap();
    public static final a d = new a();

    /* compiled from: LocationInfoUpdateManager.kt */
    /* loaded from: classes8.dex */
    public static final class a implements uka {
        @Override // com.oplus.aiunit.vision.uka
        public final int a() {
            return 8;
        }

        @Override // com.oplus.aiunit.vision.uka
        public final void b(int i) {
            AtomicInteger atomicInteger = lyb.f6966a;
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new nyb(myb.INSTANCE, null), 2, null);
        }
    }
}
