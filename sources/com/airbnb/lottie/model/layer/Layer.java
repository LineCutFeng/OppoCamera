package com.airbnb.lottie.model.layer;

import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.Mask;
import com.oplus.aiunit.vision.ffb;
import com.oplus.aiunit.vision.lw0;
import com.oplus.aiunit.vision.nw0;
import com.oplus.aiunit.vision.rw0;
import com.oplus.aiunit.vision.uv0;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.y0c;
import com.oplus.aiunit.vision.ys4;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class Layer {

    /* renamed from: a  reason: collision with root package name */
    public final List<ys4> f467a;
    public final y0c b;
    public final String c;
    public final long d;
    public final LayerType e;
    public final long f;
    @Nullable
    public final String g;
    public final List<Mask> h;
    public final rw0 i;
    public final int j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final int o;
    public final int p;
    @Nullable
    public final lw0 q;
    @Nullable
    public final nw0 r;
    @Nullable
    public final uv0 s;
    public final List<ffb<Float>> t;
    public final MatteType u;
    public final boolean v;

    /* loaded from: classes.dex */
    public enum LayerType {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    /* loaded from: classes.dex */
    public enum MatteType {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public Layer(List<ys4> list, y0c y0c, String str, long j, LayerType layerType, long j2, @Nullable String str2, List<Mask> list2, rw0 rw0, int i, int i2, int i3, float f, float f2, int i4, int i5, @Nullable lw0 lw0, @Nullable nw0 nw0, List<ffb<Float>> list3, MatteType matteType, @Nullable uv0 uv0, boolean z) {
        this.f467a = list;
        this.b = y0c;
        this.c = str;
        this.d = j;
        this.e = layerType;
        this.f = j2;
        this.g = str2;
        this.h = list2;
        this.i = rw0;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = f;
        this.n = f2;
        this.o = i4;
        this.p = i5;
        this.q = lw0;
        this.r = nw0;
        this.t = list3;
        this.u = matteType;
        this.s = uv0;
        this.v = z;
    }

    public final String a(String str) {
        int i;
        StringBuilder a2 = wdo.a(str);
        a2.append(this.c);
        a2.append("\n");
        y0c y0c = this.b;
        Layer layer = y0c.h.get(this.f);
        if (layer != null) {
            a2.append("\t\tParents: ");
            a2.append(layer.c);
            for (Layer layer2 = y0c.h.get(layer.f); layer2 != null; layer2 = y0c.h.get(layer2.f)) {
                a2.append("->");
                a2.append(layer2.c);
            }
            a2.append(str);
            a2.append("\n");
        }
        List<Mask> list = this.h;
        if (!list.isEmpty()) {
            a2.append(str);
            a2.append("\tMasks: ");
            a2.append(list.size());
            a2.append("\n");
        }
        int i2 = this.j;
        if (!(i2 == 0 || (i = this.k) == 0)) {
            a2.append(str);
            a2.append("\tBackground: ");
            a2.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(this.l)));
        }
        List<ys4> list2 = this.f467a;
        if (!list2.isEmpty()) {
            a2.append(str);
            a2.append("\tShapes:\n");
            for (ys4 ys4 : list2) {
                a2.append(str);
                a2.append("\t\t");
                a2.append(ys4);
                a2.append("\n");
            }
        }
        return a2.toString();
    }

    public final String toString() {
        return a("");
    }
}
