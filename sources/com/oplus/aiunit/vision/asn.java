package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.LruCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkGradientBitmapCache.kt */
@SourceDebugExtension({"SMAP\nWatermarkGradientBitmapCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkGradientBitmapCache.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/WatermarkGradientBitmapCache\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1855#2:113\n1856#2:115\n1549#2:116\n1620#2,3:117\n1549#2:120\n1620#2,3:121\n1#3:114\n*S KotlinDebug\n*F\n+ 1 WatermarkGradientBitmapCache.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/WatermarkGradientBitmapCache\n*L\n71#1:113\n71#1:115\n88#1:116\n88#1:117,3\n89#1:120\n89#1:121,3\n*E\n"})
/* loaded from: classes9.dex */
public final class asn {

    /* renamed from: a  reason: collision with root package name */
    public static final asn f2064a = new asn();
    public static final LruCache<a, Bitmap> b = new LruCache<>(20);

    /* compiled from: WatermarkGradientBitmapCache.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final List<String> f2065a;
        public final List<Float> b;
        public final int c;
        public final int d;

        public a(List<String> list, List<Float> list2, int i, int i2) {
            Intrinsics.checkNotNullParameter(list, "colors");
            Intrinsics.checkNotNullParameter(list2, "positions");
            this.f2065a = list;
            this.b = list2;
            this.c = i;
            this.d = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f2065a, aVar.f2065a) && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.d) + l65.a(this.c, ra3.a(this.b, this.f2065a.hashCode() * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CacheKey(colors=");
            sb.append(this.f2065a);
            sb.append(", positions=");
            sb.append(this.b);
            sb.append(", width=");
            sb.append(this.c);
            sb.append(", gradientOrientation=");
            return kj1.a(sb, this.d, ')');
        }
    }
}
