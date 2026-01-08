package com.oplus.aiunit.vision;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: RetryLogicCache.kt */
/* loaded from: classes6.dex */
public final class x4j {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f11968a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: RetryLogicCache.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<ConcurrentHashMap<String, WeakReference<w4j>>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, WeakReference<w4j>> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    public static w4j a(String str) {
        w4j w4j;
        Intrinsics.checkNotNullParameter(str, "productId");
        if (!StringsKt.isBlank(str)) {
            Lazy lazy = f11968a;
            WeakReference weakReference = (WeakReference) ((ConcurrentHashMap) lazy.getValue()).get(str);
            if (weakReference != null && (w4j = (w4j) weakReference.get()) != null) {
                return w4j;
            }
            w4j w4j2 = new w4j();
            ((ConcurrentHashMap) lazy.getValue()).put(str, new WeakReference(w4j2));
            return w4j2;
        }
        throw new IllegalArgumentException("productId can not be blank!".toString());
    }
}
