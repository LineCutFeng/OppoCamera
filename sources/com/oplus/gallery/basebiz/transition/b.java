package com.oplus.gallery.basebiz.transition;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.ou8;
import com.oplus.aiunit.vision.xx0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PageTransitionMaker.kt */
@SourceDebugExtension({"SMAP\nPageTransitionMaker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageTransitionMaker.kt\ncom/oplus/gallery/basebiz/transition/PageTransitionMaker\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,100:1\n26#2:101\n26#2:102\n*S KotlinDebug\n*F\n+ 1 PageTransitionMaker.kt\ncom/oplus/gallery/basebiz/transition/PageTransitionMaker\n*L\n35#1:101\n44#1:102\n*E\n"})
/* loaded from: classes8.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public final xx0<Color> f13481a;
    public final xx0<Rect> b;

    /* compiled from: PageTransitionMaker.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f13482a;
        public final int b;
        public final RectF c;

        /* compiled from: PageTransitionMaker.kt */
        /* renamed from: com.oplus.gallery.basebiz.transition.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0641a {
            public static RectF a() {
                return EmptySourceBounds.INSTANCE;
            }
        }

        public a(int i, int i2, RectF rectF) {
            Intrinsics.checkNotNullParameter(rectF, "sourceBounds");
            this.f13482a = i;
            this.b = i2;
            this.c = rectF;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f13482a == (aVar = (a) obj).f13482a && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.c.hashCode() + l65.a(this.b, Integer.hashCode(this.f13482a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PageActivityTransition(surfaceRotation=");
            sb.append(this.f13482a);
            sb.append(", transition=");
            sb.append(this.b);
            sb.append(", sourceBounds=");
            return ou8.a(sb, this.c, ')');
        }
    }

    public b() {
        this(null);
    }

    public xx0<Color> a() {
        return this.f13481a;
    }

    public xx0<Rect> b() {
        return this.b;
    }

    public a c(Context context, int i, Rect rect) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public b(Object obj) {
        xx0<Color> xx0 = new xx0<>(0, 0, new Color[0], null, null, null, null, 0.0f, 0.0f, 0, 1019);
        xx0<Rect> xx02 = new xx0<>(0, 0, new Rect[0], null, null, null, null, 0.0f, 0.0f, 0, 1019);
        Intrinsics.checkNotNullParameter(xx0, "backgroundColors");
        Intrinsics.checkNotNullParameter(xx02, "thumbnailPositions");
        this.f13481a = xx0;
        this.b = xx02;
    }

    public void d(int i, String str, boolean z) {
    }
}
