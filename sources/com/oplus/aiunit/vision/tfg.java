package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import com.oplus.aiunit.vision.ygc;

/* compiled from: PhotoMotionCallback.kt */
/* loaded from: classes10.dex */
public interface tfg {

    /* compiled from: PhotoMotionCallback.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final float f10331a;
        public final float b;
        public final float c;
        public final float d;
        public final float e;
        public final float f;

        public a(float f, float f2, float f3, float f4, float f5, float f6) {
            this.f10331a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f = f6;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Float.compare(this.f10331a, aVar.f10331a) == 0 && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0 && Float.compare(this.e, aVar.e) == 0 && Float.compare(this.f, aVar.f) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.f) + ym4.a(this.e, ym4.a(this.d, ym4.a(this.c, ym4.a(this.b, Float.hashCode(this.f10331a) * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AxisDistance(distanceX=");
            sb.append(this.f10331a);
            sb.append(", allowDistanceX=");
            sb.append(this.b);
            sb.append(", unconsumedDistanceX=");
            sb.append(this.c);
            sb.append(", distanceY=");
            sb.append(this.d);
            sb.append(", allowDistanceY=");
            sb.append(this.e);
            sb.append(", unconsumedDistanceY=");
            return tue.b(sb, this.f, ')');
        }
    }

    boolean a();

    boolean b(int i, ky8 ky8);

    void c();

    void d(float f, int i);

    boolean e(int i);

    void f(int i, tx0 tx0);

    boolean g(int i);

    boolean h(int i, tx0 tx0);

    boolean i(int i, boolean z);

    boolean j(int i, tx0 tx0);

    boolean k();

    void l(int i, tx0 tx0);

    boolean m(int i, ky8 ky8, float f, float f2);

    boolean n(int i, ky8 ky8, float f, float f2, float f3, float f4, float f5, float f6);

    ygc.a o(int i, tx0 tx0, MotionEvent motionEvent, MotionEvent motionEvent2, a aVar);

    void p(int i);

    ygc.a q(int i, tx0 tx0, MotionEvent motionEvent, MotionEvent motionEvent2, a aVar);
}
