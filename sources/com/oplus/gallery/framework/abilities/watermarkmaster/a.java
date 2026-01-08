package com.oplus.gallery.framework.abilities.watermarkmaster;

import android.util.LruCache;
import com.oplus.aiunit.vision.iqa;
import com.oplus.aiunit.vision.szn;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkStyleCache.kt */
/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final LruCache<C0825a, Pair<WatermarkMasterStyle, iqa>> f14245a = new LruCache<>(100);

    /* compiled from: WatermarkStyleCache.kt */
    /* renamed from: com.oplus.gallery.framework.abilities.watermarkmaster.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0825a {

        /* renamed from: a  reason: collision with root package name */
        public final szn f14246a;
        public final boolean b;

        public C0825a(szn szn, boolean z) {
            Intrinsics.checkNotNullParameter(szn, "styleSource");
            this.f14246a = szn;
            this.b = z;
        }

        public final boolean equals(Object obj) {
            Class<?> cls;
            if (this == obj) {
                return true;
            }
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (!Intrinsics.areEqual(C0825a.class, cls)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.watermarkmaster.WatermarkStyleCache.CacheKey");
            C0825a aVar = (C0825a) obj;
            if (Intrinsics.areEqual(this.f14246a, aVar.f14246a) && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.b) + (this.f14246a.hashCode() * 31);
        }
    }

    public static Pair a(C0825a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "cacheKey");
        return f14245a.get(aVar);
    }

    public static void b(C0825a aVar, Pair pair) {
        Intrinsics.checkNotNullParameter(aVar, "cacheKey");
        Intrinsics.checkNotNullParameter(pair, "styleOperator");
        f14245a.put(aVar, pair);
    }
}
