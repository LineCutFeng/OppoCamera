package com.oplus.aiunit.vision;

import android.graphics.Rect;
import androidx.collection.ArrayMap;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: AdjustRecord.kt */
@SourceDebugExtension({"SMAP\nAdjustRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdjustRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/adjustment/AdjustRecord\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,372:1\n22#2:373\n22#2:375\n1#3:374\n215#4,2:376\n*S KotlinDebug\n*F\n+ 1 AdjustRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/adjustment/AdjustRecord\n*L\n79#1:373\n191#1:375\n192#1:376,2\n*E\n"})
/* loaded from: classes10.dex */
public final class gv extends xse {
    public final boolean A;
    public final float B;
    public final boolean C;
    public final float D;
    public final boolean E;
    public final float F;
    public final boolean G;
    public final float H;
    public final boolean I;
    public final float J;
    public final boolean K;
    public final float L;
    public final boolean M;
    public final float N;
    public final boolean O;
    public final boolean P;
    public final List<Rect> Q;
    public final boolean R;
    public boolean S;
    public final boolean T;
    public final ArrayList U;
    public final float j;
    public final boolean k;
    public final float l;
    public final boolean m;
    public final float n;
    public final boolean o;
    public final float p;
    public final boolean q;
    public final float r;
    public final boolean s;
    public final float t;
    public final boolean u;
    public final float v;
    public final boolean w;
    public final float x;
    public final boolean y;
    public final float z;

    public gv() {
        this(0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, false, false, null, -1, 15);
    }

    public static gv o(gv gvVar, float f, boolean z, float f2, boolean z2, float f3, boolean z3, float f4, boolean z4, float f5, boolean z5, float f6, boolean z6, float f7, boolean z7, float f8, boolean z8, float f9, boolean z9, float f10, boolean z10, float f11, boolean z11, float f12, boolean z12, float f13, boolean z13, float f14, boolean z14, float f15, boolean z15, float f16, boolean z16, boolean z17, List list, boolean z18, int i, int i2) {
        float f17 = (i & 1) != 0 ? gvVar.j : f;
        boolean z19 = (i & 2) != 0 ? gvVar.k : z;
        float f18 = (i & 4) != 0 ? gvVar.l : f2;
        boolean z20 = (i & 8) != 0 ? gvVar.m : z2;
        float f19 = (i & 16) != 0 ? gvVar.n : f3;
        boolean z21 = (i & 32) != 0 ? gvVar.o : z3;
        float f20 = (i & 64) != 0 ? gvVar.p : f4;
        boolean z22 = (i & 128) != 0 ? gvVar.q : z4;
        float f21 = (i & 256) != 0 ? gvVar.r : f5;
        boolean z23 = (i & 512) != 0 ? gvVar.s : z5;
        float f22 = (i & 1024) != 0 ? gvVar.t : f6;
        boolean z24 = (i & 2048) != 0 ? gvVar.u : z6;
        float f23 = (i & 4096) != 0 ? gvVar.v : f7;
        boolean z25 = (i & 8192) != 0 ? gvVar.w : z7;
        float f24 = (i & 16384) != 0 ? gvVar.x : f8;
        boolean z26 = (i & 32768) != 0 ? gvVar.y : z8;
        float f25 = (i & 65536) != 0 ? gvVar.z : f9;
        boolean z27 = (i & 131072) != 0 ? gvVar.A : z9;
        float f26 = (i & 262144) != 0 ? gvVar.B : f10;
        boolean z28 = (i & 524288) != 0 ? gvVar.C : z10;
        float f27 = (i & 1048576) != 0 ? gvVar.D : f11;
        boolean z29 = (i & 2097152) != 0 ? gvVar.E : z11;
        float f28 = (i & 4194304) != 0 ? gvVar.F : f12;
        boolean z30 = (i & 8388608) != 0 ? gvVar.G : z12;
        float f29 = (i & 16777216) != 0 ? gvVar.H : f13;
        boolean z31 = (i & CastModeFlagInfo.MODE_SINGLE_APP_CAST) != 0 ? gvVar.I : z13;
        float f30 = (i & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? gvVar.J : f14;
        boolean z32 = (i & 134217728) != 0 ? gvVar.K : z14;
        float f31 = (i & 268435456) != 0 ? gvVar.L : f15;
        boolean z33 = (i & 536870912) != 0 ? gvVar.M : z15;
        float f32 = (i & 1073741824) != 0 ? gvVar.N : f16;
        boolean z34 = (i & Integer.MIN_VALUE) != 0 ? gvVar.O : z16;
        boolean z35 = (i2 & 1) != 0 ? gvVar.P : z17;
        List list2 = (i2 & 2) != 0 ? gvVar.Q : list;
        boolean z36 = (i2 & 4) != 0 ? gvVar.R : z18;
        boolean z37 = (i2 & 8) != 0 ? gvVar.S : false;
        gvVar.getClass();
        return new gv(f17, z19, f18, z20, f19, z21, f20, z22, f21, z23, f22, z24, f23, z25, f24, z26, f25, z27, f26, z28, f27, z29, f28, z30, f29, z31, f30, z32, f31, z33, f32, z34, z35, list2, z36, z37);
    }

    @Override // com.oplus.aiunit.vision.yde
    public final Map<String, Object> a(List<AvEffect.n> list) {
        Unit unit;
        ArrayMap arrayMap = new ArrayMap();
        for (Map.Entry<String, Object> entry : d().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            ArrayMap<String, Object> d = d();
            Object obj = d.get(key + "_switch");
            if (obj != null) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                if (((Boolean) obj).booleanValue()) {
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Float");
                    arrayMap.put(key, (Float) value);
                } else {
                    arrayMap.put(key, Float.valueOf(0.0f));
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                Intrinsics.checkNotNull(key);
                if (!(StringsKt__StringsKt.contains$default(key, "_switch", false, 2, (Object) null))) {
                    arrayMap.put(key, value);
                }
            }
        }
        return arrayMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gv)) {
            return false;
        }
        gv gvVar = (gv) obj;
        if (Float.compare(this.j, gvVar.j) == 0 && this.k == gvVar.k && Float.compare(this.l, gvVar.l) == 0 && this.m == gvVar.m && Float.compare(this.n, gvVar.n) == 0 && this.o == gvVar.o && Float.compare(this.p, gvVar.p) == 0 && this.q == gvVar.q && Float.compare(this.r, gvVar.r) == 0 && this.s == gvVar.s && Float.compare(this.t, gvVar.t) == 0 && this.u == gvVar.u && Float.compare(this.v, gvVar.v) == 0 && this.w == gvVar.w && Float.compare(this.x, gvVar.x) == 0 && this.y == gvVar.y && Float.compare(this.z, gvVar.z) == 0 && this.A == gvVar.A && Float.compare(this.B, gvVar.B) == 0 && this.C == gvVar.C && Float.compare(this.D, gvVar.D) == 0 && this.E == gvVar.E && Float.compare(this.F, gvVar.F) == 0 && this.G == gvVar.G && Float.compare(this.H, gvVar.H) == 0 && this.I == gvVar.I && Float.compare(this.J, gvVar.J) == 0 && this.K == gvVar.K && Float.compare(this.L, gvVar.L) == 0 && this.M == gvVar.M && Float.compare(this.N, gvVar.N) == 0 && this.O == gvVar.O && this.P == gvVar.P && Intrinsics.areEqual(this.Q, gvVar.Q) && this.R == gvVar.R && this.S == gvVar.S) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = rd5.a(this.P, rd5.a(this.O, ym4.a(this.N, rd5.a(this.M, ym4.a(this.L, rd5.a(this.K, ym4.a(this.J, rd5.a(this.I, ym4.a(this.H, rd5.a(this.G, ym4.a(this.F, rd5.a(this.E, ym4.a(this.D, rd5.a(this.C, ym4.a(this.B, rd5.a(this.A, ym4.a(this.z, rd5.a(this.y, ym4.a(this.x, rd5.a(this.w, ym4.a(this.v, rd5.a(this.u, ym4.a(this.t, rd5.a(this.s, ym4.a(this.r, rd5.a(this.q, ym4.a(this.p, rd5.a(this.o, ym4.a(this.n, rd5.a(this.m, ym4.a(this.l, rd5.a(this.k, Float.hashCode(this.j) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        List<Rect> list = this.Q;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        return Boolean.hashCode(this.S) + rd5.a(this.R, (a2 + i) * 31, 31);
    }

    @Override // com.oplus.aiunit.vision.xse, com.oplus.aiunit.vision.yde
    public final boolean j() {
        return this.T;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void l(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "operatingRecord");
        if (yde instanceof gv) {
            super.l(yde);
        } else {
            this.U.addAll(0, yde.m());
        }
    }

    @Override // com.oplus.aiunit.vision.yde
    public final List<yde> m() {
        return this.U;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void n() {
        super.n();
        if (Intrinsics.areEqual(d().get(Constants.GLOBAL_KEY_EXECUTE_COMMAND), Const.CMD_ADJUSTMENT_AUTO)) {
            d().put(Constants.GLOBAL_KEY_EXECUTE_COMMAND, Const.CMD_ADJUSTMENT_NORMAL);
        }
    }

    public final boolean p() {
        if (!Intrinsics.areEqual(d().get("key_vignette_switch"), Boolean.TRUE) || Intrinsics.areEqual(d().get(Const.KEY_ADJUSTMENT_VIGNETTE), Float.valueOf(0.0f))) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdjustRecord(autoEnchance = ");
        sb.append(this.j);
        sb.append(", autoEnhanceEnable = ");
        sb.append(this.k);
        sb.append(", \nexposure = ");
        sb.append(this.l);
        sb.append(", exposureEnable = ");
        sb.append(this.m);
        sb.append(", \ncontrast = ");
        sb.append(this.n);
        sb.append(", contrastEnable = ");
        sb.append(this.o);
        sb.append(", \ntemperature = ");
        sb.append(this.p);
        sb.append(", temperatureEnable = ");
        sb.append(this.q);
        sb.append(", \nhighlights = ");
        sb.append(this.r);
        sb.append(", highlightsEnable = ");
        sb.append(this.s);
        sb.append(", \nvibrance = ");
        sb.append(this.t);
        sb.append(", vibranceEnable = ");
        sb.append(this.u);
        sb.append(", \ngamma = ");
        sb.append(this.v);
        sb.append(", gammaEnable = ");
        sb.append(this.w);
        sb.append(", \nshadows = ");
        sb.append(this.x);
        sb.append(", shadowsEnable = ");
        sb.append(this.y);
        sb.append(", \ntint = ");
        sb.append(this.z);
        sb.append(", tintEnable = ");
        sb.append(this.A);
        sb.append(", \nsharpen = ");
        sb.append(this.B);
        sb.append(", sharpenEnable = ");
        sb.append(this.C);
        sb.append(", \nclarity = ");
        sb.append(this.D);
        sb.append(", clarityEnable = ");
        sb.append(this.E);
        sb.append(", \nvignette = ");
        sb.append(this.F);
        sb.append(", vignetteEnable = ");
        sb.append(this.G);
        sb.append(", \nsaturation = ");
        sb.append(this.H);
        sb.append(", saturationEnable = ");
        sb.append(this.I);
        sb.append(", \nblackPoint = ");
        sb.append(this.J);
        sb.append(", blackPointEnable = ");
        sb.append(this.K);
        sb.append(", \ndenoise = ");
        sb.append(this.L);
        sb.append(", denoiseEnable = ");
        sb.append(this.M);
        sb.append(", \nbrilliance = ");
        sb.append(this.N);
        sb.append(", brillianceEnable = ");
        sb.append(this.O);
        sb.append(", \nisAutoEnhanceUpdate = ");
        sb.append(this.P);
        sb.append(", shouldCachedForUser = ");
        sb.append(this.R);
        sb.append(", \nshouldKeepCache = ");
        return lg2.c(sb, this.S, ')');
    }

    public /* synthetic */ gv(float f, boolean z, float f2, boolean z2, float f3, boolean z3, float f4, boolean z4, float f5, boolean z5, boolean z6, List list, int i, int i2) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? false : z, 0.0f, (i & 8) != 0, 0.0f, (i & 32) != 0, 0.0f, (i & 128) != 0, 0.0f, (i & 512) != 0, 0.0f, (i & 2048) != 0, 0.0f, (i & 8192) != 0, 0.0f, (i & 32768) != 0, 0.0f, (i & 131072) != 0, (i & 262144) != 0 ? 0.0f : f2, (i & 524288) != 0 ? true : z2, (i & 1048576) != 0 ? 0.0f : f3, (i & 2097152) != 0 ? true : z3, (i & 4194304) != 0 ? 0.0f : f4, (i & 8388608) != 0 ? true : z4, 0.0f, (i & CastModeFlagInfo.MODE_SINGLE_APP_CAST) != 0, 0.0f, (i & 134217728) != 0, (i & 268435456) != 0 ? 0.0f : f5, (i & 536870912) != 0 ? true : z5, 0.0f, (i & Integer.MIN_VALUE) != 0, (i2 & 1) != 0 ? true : z6, (i2 & 2) != 0 ? null : list, false, (i2 & 8) != 0);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public gv(float r8, boolean r9, float r10, boolean r11, float r12, boolean r13, float r14, boolean r15, float r16, boolean r17, float r18, boolean r19, float r20, boolean r21, float r22, boolean r23, float r24, boolean r25, float r26, boolean r27, float r28, boolean r29, float r30, boolean r31, float r32, boolean r33, float r34, boolean r35, float r36, boolean r37, float r38, boolean r39, boolean r40, java.util.List<android.graphics.Rect> r41, boolean r42, boolean r43) {
        /*
        // Method dump skipped, instructions count: 513
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gv.<init>(float, boolean, float, boolean, float, boolean, float, boolean, float, boolean, float, boolean, float, boolean, float, boolean, float, boolean, float, boolean, float, boolean, float, boolean, float, boolean, float, boolean, float, boolean, float, boolean, boolean, java.util.List, boolean, boolean):void");
    }
}
