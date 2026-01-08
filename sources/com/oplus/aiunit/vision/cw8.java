package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GeoCache.kt */
@SourceDebugExtension({"SMAP\nGeoCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeoCache.kt\ncom/oplus/gallery/framework/abilities/caching/GeoCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,233:1\n1#2:234\n*E\n"})
/* loaded from: classes9.dex */
public final class cw8 {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f3017a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: GeoCache.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<g62> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final g62 invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return bl5.d(context, "rev_geocoding", 1000, 512000, 2);
        }
    }
}
