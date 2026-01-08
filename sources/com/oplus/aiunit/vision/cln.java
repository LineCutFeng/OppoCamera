package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoWatermarkEffect.kt */
/* loaded from: classes10.dex */
public interface cln {

    /* compiled from: VideoWatermarkEffect.kt */
    /* loaded from: classes10.dex */
    public static final class a implements cln {

        /* renamed from: a  reason: collision with root package name */
        public final String f2888a;
        public final Size b;
        public final RectF c;
        public final Size d;

        public a(String str, Size size, RectF rectF, Size size2) {
            Intrinsics.checkNotNullParameter(str, "hollowWatermarkFilePath");
            Intrinsics.checkNotNullParameter(size, "hollowWatermarkSize");
            Intrinsics.checkNotNullParameter(rectF, "videoDisplayRectF");
            this.f2888a = str;
            this.b = size;
            this.c = rectF;
            this.d = size2;
        }

        public static a a(a aVar, Size size, RectF rectF) {
            String str = aVar.f2888a;
            Intrinsics.checkNotNullParameter(str, "hollowWatermarkFilePath");
            Intrinsics.checkNotNullParameter(size, "hollowWatermarkSize");
            Intrinsics.checkNotNullParameter(rectF, "videoDisplayRectF");
            return new a(str, size, rectF, aVar.d);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f2888a, aVar.f2888a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.b.hashCode();
            int hashCode2 = (this.c.hashCode() + ((hashCode + (this.f2888a.hashCode() * 31)) * 31)) * 31;
            Size size = this.d;
            if (size == null) {
                i = 0;
            } else {
                i = size.hashCode();
            }
            return hashCode2 + i;
        }

        public final String toString() {
            return "AddEffect[hollowWatermarkSize=" + this.b + ", videoDisplayRectF=" + this.c + ", withoutWatermarkSize=" + this.d + ']';
        }
    }

    /* compiled from: VideoWatermarkEffect.kt */
    /* loaded from: classes10.dex */
    public static final class b implements cln {

        /* renamed from: a  reason: collision with root package name */
        public final Size f2889a;
        public final RectF b;
        public final Size c;
        public final boolean d;

        public b(RectF rectF, Size size, Size size2, boolean z) {
            Intrinsics.checkNotNullParameter(size, "originVideoSize");
            Intrinsics.checkNotNullParameter(rectF, "originDisplayRect");
            this.f2889a = size;
            this.b = rectF;
            this.c = size2;
            this.d = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f2889a, bVar.f2889a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && this.d == bVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = (this.b.hashCode() + (this.f2889a.hashCode() * 31)) * 31;
            Size size = this.c;
            if (size == null) {
                i = 0;
            } else {
                i = size.hashCode();
            }
            return Boolean.hashCode(this.d) + ((hashCode + i) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RemoveEffect[originVideoSize=");
            sb.append(this.f2889a);
            sb.append(", originDisplayRect=");
            sb.append(this.b);
            sb.append(", currentDisplayRect=");
            sb.append(this.c);
            sb.append(", shouldFixWatermarkDeviation=");
            return lg2.c(sb, this.d, ']');
        }
    }
}
