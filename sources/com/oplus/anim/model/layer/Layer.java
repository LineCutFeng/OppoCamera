package com.oplus.anim.model.layer;

import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.by5;
import com.oplus.aiunit.vision.efb;
import com.oplus.aiunit.vision.kw0;
import com.oplus.aiunit.vision.ky6;
import com.oplus.aiunit.vision.mw0;
import com.oplus.aiunit.vision.n72;
import com.oplus.aiunit.vision.qw0;
import com.oplus.aiunit.vision.tv0;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.xs4;
import com.oplus.anim.model.content.Mask;
import java.util.List;
import java.util.Locale;

/* loaded from: classes7.dex */
public final class Layer {

    /* renamed from: a  reason: collision with root package name */
    public final List<xs4> f13221a;
    public final ky6 b;
    public final String c;
    public final long d;
    public final LayerType e;
    public final long f;
    @Nullable
    public final String g;
    public final List<Mask> h;
    public final qw0 i;
    public final int j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    @Nullable
    public final kw0 q;
    @Nullable
    public final mw0 r;
    @Nullable
    public final tv0 s;
    public final List<efb<Float>> t;
    public final MatteType u;
    public final boolean v;
    @Nullable
    public final n72 w;
    @Nullable
    public final by5 x;

    /* loaded from: classes7.dex */
    public enum LayerType {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    /* loaded from: classes7.dex */
    public enum MatteType {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public Layer(List<xs4> list, ky6 ky6, String str, long j, LayerType layerType, long j2, @Nullable String str2, List<Mask> list2, qw0 qw0, int i, int i2, int i3, float f, float f2, float f3, float f4, @Nullable kw0 kw0, @Nullable mw0 mw0, List<efb<Float>> list3, MatteType matteType, @Nullable tv0 tv0, boolean z, @Nullable n72 n72, @Nullable by5 by5) {
        this.f13221a = list;
        this.b = ky6;
        this.c = str;
        this.d = j;
        this.e = layerType;
        this.f = j2;
        this.g = str2;
        this.h = list2;
        this.i = qw0;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = f;
        this.n = f2;
        this.o = f3;
        this.p = f4;
        this.q = kw0;
        this.r = mw0;
        this.t = list3;
        this.u = matteType;
        this.s = tv0;
        this.v = z;
        this.w = n72;
        this.x = by5;
    }

    public final String a(String str) {
        int i;
        StringBuilder a2 = wdo.a(str);
        a2.append(this.c);
        a2.append("\n");
        ky6 ky6 = this.b;
        Layer layer = ky6.h.get(this.f);
        if (layer != null) {
            a2.append("\t\tParents: ");
            a2.append(layer.c);
            for (Layer layer2 = ky6.h.get(layer.f); layer2 != null; layer2 = ky6.h.get(layer2.f)) {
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
        List<xs4> list2 = this.f13221a;
        if (!list2.isEmpty()) {
            a2.append(str);
            a2.append("\tShapes:\n");
            for (xs4 xs4 : list2) {
                a2.append(str);
                a2.append("\t\t");
                a2.append(xs4);
                a2.append("\n");
            }
        }
        return a2.toString();
    }

    public final String toString() {
        return a("");
    }
}
