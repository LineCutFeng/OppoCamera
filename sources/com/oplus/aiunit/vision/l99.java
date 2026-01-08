package com.oplus.aiunit.vision;

import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* compiled from: GridLayoutDetail.kt */
/* loaded from: classes10.dex */
public class l99 extends jlb {
    public float[] i;

    /* compiled from: GridLayoutDetail.kt */
    /* loaded from: classes10.dex */
    public static class a {
        public static final /* synthetic */ KProperty<Object>[] e = {it1.a(a.class, "spanCount", "getSpanCount()I", 0), it1.a(a.class, "parentWidth", "getParentWidth()I", 0), it1.a(a.class, "gapWidth", "getGapWidth()I", 0)};

        /* renamed from: a  reason: collision with root package name */
        public final ReadWriteProperty f6668a;
        public final ReadWriteProperty b;
        public final ReadWriteProperty c;
        public int d;

        public a() {
            Delegates delegates = Delegates.INSTANCE;
            this.f6668a = delegates.notNull();
            this.b = delegates.notNull();
            this.c = delegates.notNull();
        }

        public final l99 a() {
            float[] fArr;
            l99 l99 = new l99();
            l99.c = d();
            int i = 0;
            if (d() < 1) {
                fArr = null;
                kg8.o("HorizontalGapsBuilder", "initItemHorizontalGaps spanCount=" + d() + " MIN_SPAN_COUNT=1", null);
            } else {
                int d = d() * 2;
                fArr = new float[d];
                fArr[0] = (float) this.d;
                if (d() > 1) {
                    float d2 = (float) ((((d() - 1) * b()) + (this.d * 2)) / d());
                    fArr[1] = d2 - ((float) this.d);
                    int d3 = d();
                    for (int i2 = 1; i2 < d3; i2++) {
                        int i3 = i2 * 2;
                        float b = ((float) b()) - fArr[i3 - 1];
                        fArr[i3] = b;
                        fArr[i3 + 1] = d2 - b;
                    }
                }
                fArr[d - 1] = (float) this.d;
            }
            l99.i = fArr;
            if (l99.c > 0) {
                int c = c() - (this.d * 2);
                int b2 = b();
                int i4 = l99.c;
                i = (c - ((i4 - 1) * b2)) / i4;
            }
            l99.h = i;
            return l99;
        }

        public final int b() {
            return ((Number) this.c.getValue(this, e[2])).intValue();
        }

        public final int c() {
            return ((Number) this.b.getValue(this, e[1])).intValue();
        }

        public final int d() {
            return ((Number) this.f6668a.getValue(this, e[0])).intValue();
        }

        public final void e(int i) {
            this.c.setValue(this, e[2], Integer.valueOf(i));
        }

        public final void f(int i) {
            this.b.setValue(this, e[1], Integer.valueOf(i));
        }

        public final void g(int i) {
            this.f6668a.setValue(this, e[0], Integer.valueOf(i));
        }
    }
}
