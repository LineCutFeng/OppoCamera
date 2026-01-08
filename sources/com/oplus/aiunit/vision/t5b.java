package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IntelliFuncProductTracker.kt */
@SourceDebugExtension({"SMAP\nIntelliFuncProductTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntelliFuncProductTracker.kt\ncom/oplus/gallery/photo_page/viewmodel/track/producttracker/tracker/IntelliFuncTrackData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,367:1\n1747#2,3:368\n*S KotlinDebug\n*F\n+ 1 IntelliFuncProductTracker.kt\ncom/oplus/gallery/photo_page/viewmodel/track/producttracker/tracker/IntelliFuncTrackData\n*L\n365#1:368,3\n*E\n"})
/* loaded from: classes8.dex */
public final class t5b {
    @SerializedName("ocrSCnt")

    /* renamed from: a  reason: collision with root package name */
    private int f10216a;
    @SerializedName("blurSCnt")
    private int b;
    @SerializedName("refSCnt")
    private int c;
    @SerializedName("passSCnt")
    private int d;
    @SerializedName("enhSCnt")
    private int e;
    @SerializedName("enhSCnt")
    private int f;
    @SerializedName("ocrCCnt")
    private int g;
    @SerializedName("blurCCnt")
    private int h;
    @SerializedName("refCCnt")
    private int i;
    @SerializedName("passCCnt")
    private int j;
    @SerializedName("enhCCnt")
    private int k;
    @SerializedName("lightCCnt")
    private int l;
    @SerializedName("flawCnt")
    private int m;
    @SerializedName("flawTime")
    private long n;
    @SerializedName("ocrCnt")
    private int o;
    @SerializedName("ocrTime")
    private long p;

    public t5b() {
        this(0);
    }

    public final void A(int i) {
        this.e = i;
    }

    public final void B(int i) {
        this.j = i;
    }

    public final void C(int i) {
        this.d = i;
    }

    public final void D(int i) {
        this.g = i;
    }

    public final void E(int i) {
        this.o = i;
    }

    public final void F(int i) {
        this.f10216a = i;
    }

    public final void G(long j) {
        this.p = j;
    }

    public final int a() {
        return this.l;
    }

    public final int b() {
        return this.f;
    }

    public final int c() {
        return this.h;
    }

    public final int d() {
        return this.b;
    }

    public final int e() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t5b)) {
            return false;
        }
        t5b t5b = (t5b) obj;
        if (this.f10216a == t5b.f10216a && this.b == t5b.b && this.c == t5b.c && this.d == t5b.d && this.e == t5b.e && this.f == t5b.f && this.g == t5b.g && this.h == t5b.h && this.i == t5b.i && this.j == t5b.j && this.k == t5b.k && this.l == t5b.l && this.m == t5b.m && this.n == t5b.n && this.o == t5b.o && this.p == t5b.p) {
            return true;
        }
        return false;
    }

    public final int f() {
        return this.c;
    }

    public final int g() {
        return this.m;
    }

    public final long h() {
        return this.n;
    }

    public final int hashCode() {
        return Long.hashCode(this.p) + l65.a(this.o, u8b.a(this.n, l65.a(this.m, l65.a(this.l, l65.a(this.k, l65.a(this.j, l65.a(this.i, l65.a(this.h, l65.a(this.g, l65.a(this.f, l65.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f10216a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final int i() {
        return this.k;
    }

    public final int j() {
        return this.e;
    }

    public final int k() {
        return this.j;
    }

    public final int l() {
        return this.d;
    }

    public final int m() {
        return this.g;
    }

    public final int n() {
        return this.o;
    }

    public final int o() {
        return this.f10216a;
    }

    public final long p() {
        return this.p;
    }

    public final boolean q() {
        boolean z;
        List<Number> listOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(this.f10216a), Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f)});
        if ((listOf instanceof Collection) && listOf.isEmpty()) {
            return false;
        }
        for (Number number : listOf) {
            if (number.intValue() != 0) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final void r(int i) {
        this.l = i;
    }

    public final void s(int i) {
        this.f = i;
    }

    public final void t(int i) {
        this.h = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntelliFuncTrackData(textOcrShowCount=");
        sb.append(this.f10216a);
        sb.append(", deBlurShowCount=");
        sb.append(this.b);
        sb.append(", deReflectionShowCount=");
        sb.append(this.c);
        sb.append(", passerbyShowCount=");
        sb.append(this.d);
        sb.append(", imageQualityEnhanceShowCount=");
        sb.append(this.e);
        sb.append(", aiLightingShowCount=");
        sb.append(this.f);
        sb.append(", textOcrClickCount=");
        sb.append(this.g);
        sb.append(", deBlurClickCount=");
        sb.append(this.h);
        sb.append(", deReflectionClickCount=");
        sb.append(this.i);
        sb.append(", passerbyClickCount=");
        sb.append(this.j);
        sb.append(", imageQualityEnhanceClickCount=");
        sb.append(this.k);
        sb.append(", aiLightingClickCount=");
        sb.append(this.l);
        sb.append(", flawCount=");
        sb.append(this.m);
        sb.append(", flawTime=");
        sb.append(this.n);
        sb.append(", textOcrCount=");
        sb.append(this.o);
        sb.append(", textOcrTime=");
        return mu7.a(sb, this.p, ')');
    }

    public final void u(int i) {
        this.b = i;
    }

    public final void v(int i) {
        this.i = i;
    }

    public final void w(int i) {
        this.c = i;
    }

    public final void x(int i) {
        this.m = i;
    }

    public final void y(long j) {
        this.n = j;
    }

    public final void z(int i) {
        this.k = i;
    }

    public t5b(int i) {
        this.f10216a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.p = 0;
    }
}
