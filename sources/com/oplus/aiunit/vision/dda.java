package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.abilities.map.LatLng;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IMapAdapter.kt */
/* loaded from: classes9.dex */
public interface dda {

    /* compiled from: IMapAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f3206a;
        public final long b;

        public a() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f3206a == aVar.f3206a && this.b == aVar.b && Intrinsics.areEqual((Object) null, (Object) null)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return ((Long.hashCode(this.b) + (Boolean.hashCode(this.f3206a) * 31)) * 31) + 0;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CameraAnimateConfig(animate=");
            sb.append(this.f3206a);
            sb.append(", duration=");
            return tmc.a(sb, this.b, ", animateCallback=null)");
        }

        public a(int i) {
            this.f3206a = false;
            this.b = -1;
        }
    }

    /* compiled from: IMapAdapter.kt */
    /* loaded from: classes9.dex */
    public interface b {
        void a(LatLng latLng);

        void b(Bitmap bitmap);

        void c();

        Bitmap getIcon();

        boolean isVisible();

        void setVisible(boolean z);
    }

    /* compiled from: IMapAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final Float f3207a;
        public final LatLng b;
        public final Float c;
        public final Float d;
        public boolean e;
        public boolean f;
        public boolean g;
        public int h;
        public boolean i;

        public c() {
            this(null, null, null, null, false, false, false, 0, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual((Object) this.f3207a, (Object) cVar.f3207a) && Intrinsics.areEqual(this.b, cVar.b) && Intrinsics.areEqual((Object) this.c, (Object) cVar.c) && Intrinsics.areEqual((Object) this.d, (Object) cVar.d) && Intrinsics.areEqual((Object) null, (Object) null) && this.e == cVar.e && this.f == cVar.f && this.g == cVar.g && this.h == cVar.h && this.i == cVar.i) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            Float f = this.f3207a;
            if (f == null) {
                i = 0;
            } else {
                i = f.hashCode();
            }
            int i5 = i * 31;
            LatLng latLng = this.b;
            if (latLng == null) {
                i2 = 0;
            } else {
                i2 = latLng.hashCode();
            }
            int i6 = (i5 + i2) * 31;
            Float f2 = this.c;
            if (f2 == null) {
                i3 = 0;
            } else {
                i3 = f2.hashCode();
            }
            int i7 = (i6 + i3) * 31;
            Float f3 = this.d;
            if (f3 == null) {
                i4 = 0;
            } else {
                i4 = f3.hashCode();
            }
            return Boolean.hashCode(this.i) + l65.a(this.h, rd5.a(this.g, rd5.a(this.f, rd5.a(this.e, (((i7 + i4) * 31) + 0) * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            new StringBuilder("rotate: ").append(this.f3207a);
            new StringBuilder("zoom: ").append(this.c);
            new StringBuilder("overlook: ").append(this.d);
            new StringBuilder("supportGesture: ").append(this.f);
            return super.toString();
        }

        public c(Float f, LatLng latLng, Float f2, Float f3, boolean z, boolean z2, boolean z3, int i, int i2) {
            f = (i2 & 1) != 0 ? null : f;
            latLng = (i2 & 2) != 0 ? null : latLng;
            f2 = (i2 & 4) != 0 ? null : f2;
            f3 = (i2 & 8) != 0 ? null : f3;
            boolean z4 = true;
            z = (i2 & 32) != 0 ? true : z;
            z2 = (i2 & 64) != 0 ? true : z2;
            z3 = (i2 & 128) != 0 ? false : z3;
            i = (i2 & 256) != 0 ? 0 : i;
            z4 = (i2 & 512) == 0 ? false : z4;
            this.f3207a = f;
            this.b = latLng;
            this.c = f2;
            this.d = f3;
            this.e = z;
            this.f = z2;
            this.g = z3;
            this.h = i;
            this.i = z4;
        }
    }

    /* compiled from: IMapAdapter.kt */
    /* loaded from: classes9.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final LatLng f3208a;
        public final Bitmap b;
        public final int c = -1;
        public final boolean d = true;

        public d(LatLng latLng, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(latLng, "position");
            this.f3208a = latLng;
            this.b = bitmap;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (Intrinsics.areEqual(this.f3208a, dVar.f3208a) && Intrinsics.areEqual(this.b, dVar.b) && this.c == dVar.c && this.d == dVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.f3208a.hashCode() * 31;
            Bitmap bitmap = this.b;
            if (bitmap == null) {
                i = 0;
            } else {
                i = bitmap.hashCode();
            }
            return Boolean.hashCode(this.d) + l65.a(this.c, (hashCode + i) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MarkerOption(icon=");
            sb.append(this.b);
            sb.append(", zIndex=");
            sb.append(this.c);
            sb.append(", visible=");
            return c21.b(sb, this.d, ", rotate=0.0, anchorX=0.0, anchorY=0.0)");
        }
    }

    /* compiled from: IMapAdapter.kt */
    /* loaded from: classes9.dex */
    public interface e {
    }

    /* compiled from: IMapAdapter.kt */
    /* loaded from: classes9.dex */
    public interface f {
        void a(Rect rect);
    }

    boolean a();

    void b(IMapAbility.h hVar);

    LatLng c(double[] dArr);

    Point d(LatLng latLng);
}
