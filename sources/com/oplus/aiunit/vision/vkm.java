package com.oplus.aiunit.vision;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: TraceSettingCache.kt */
/* loaded from: classes6.dex */
public final class vkm {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f11311a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: TraceSettingCache.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<ConcurrentHashMap<String, WeakReference<wkm>>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, WeakReference<wkm>> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    public static wkm a(String str, j0c j0c) {
        wkm wkm;
        Intrinsics.checkNotNullParameter(str, "productId");
        if (!StringsKt.isBlank(str)) {
            Lazy lazy = f11311a;
            WeakReference weakReference = (WeakReference) ((ConcurrentHashMap) lazy.getValue()).get(str);
            if (weakReference != null && (wkm = (wkm) weakReference.get()) != null) {
                return wkm;
            }
            wkm wkm2 = new wkm(j0c);
            ((ConcurrentHashMap) lazy.getValue()).put(str, new WeakReference(wkm2));
            return wkm2;
        }
        throw new IllegalArgumentException("productId can not be blank!".toString());
    }
}
