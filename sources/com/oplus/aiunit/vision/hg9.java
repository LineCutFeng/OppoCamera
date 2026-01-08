package com.oplus.aiunit.vision;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: GslbLogicCache.kt */
/* loaded from: classes6.dex */
public final class hg9 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f5053a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: GslbLogicCache.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<ConcurrentHashMap<String, WeakReference<gg9>>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, WeakReference<gg9>> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    public static gg9 a(String str) {
        gg9 gg9;
        Intrinsics.checkNotNullParameter(str, "productId");
        if (!StringsKt.isBlank(str)) {
            Lazy lazy = f5053a;
            WeakReference weakReference = (WeakReference) ((ConcurrentHashMap) lazy.getValue()).get(str);
            if (weakReference != null && (gg9 = (gg9) weakReference.get()) != null) {
                return gg9;
            }
            gg9 gg92 = new gg9();
            ((ConcurrentHashMap) lazy.getValue()).put(str, new WeakReference(gg92));
            return gg92;
        }
        throw new IllegalArgumentException("productId can not be blank!".toString());
    }
}
