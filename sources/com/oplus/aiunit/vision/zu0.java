package com.oplus.aiunit.vision;

import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AndesSearchConfig.kt */
/* loaded from: classes7.dex */
public final class zu0 {
    @JvmField
    public final int A;
    @JvmField
    public final int B;
    @JvmField
    public final int C;
    @JvmField
    public final boolean D;
    @JvmField
    public final long E;
    @JvmField
    public final boolean F;
    @JvmField
    public final String G;
    @JvmField
    public final String H;
    @JvmField
    public final String I;
    @JvmField
    public final String J;
    @JvmField
    public final String K;
    @JvmField
    public final String L;
    @JvmField
    public final String M;
    @JvmField
    public final String N;
    @JvmField
    public final float O;
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public final boolean f13136a;
    @JvmField
    public final boolean b;
    @JvmField
    public final boolean c;
    @JvmField
    public final boolean d;
    @JvmField
    public final boolean e;
    @JvmField
    public final boolean f;
    @JvmField
    public final boolean g;
    @JvmField
    public final String h;
    @JvmField
    public final String i;
    @JvmField
    public final boolean j;
    @JvmField
    public final boolean k;
    @JvmField
    public final int l;
    @JvmField
    public final boolean m;
    @JvmField
    public final boolean n;
    @JvmField
    public final int o;
    @JvmField
    public final boolean p;
    @JvmField
    public final boolean q;
    @JvmField
    public final boolean r;
    @JvmField
    public final boolean s;
    @JvmField
    public final float t;
    @JvmField
    public final float u;
    @JvmField
    public final float v;
    @JvmField
    public final float w;
    @JvmField
    public final boolean x;
    @JvmField
    public final boolean y;
    @JvmField
    public final boolean z;

    public zu0(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str, String str2, boolean z8, int i, boolean z9, boolean z10, int i2, float f, float f2, float f3, int i3, int i4, boolean z11, long j, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i5, int i6) {
        boolean z12 = (i5 & 2) != 0 ? true : z2;
        boolean z13 = (i5 & 4) != 0 ? true : z3;
        boolean z14 = (i5 & 8) != 0 ? true : z4;
        boolean z15 = (i5 & 16) != 0 ? true : z5;
        boolean z16 = (i5 & 32) != 0 ? true : z6;
        boolean z17 = (i5 & 64) != 0 ? true : z7;
        String str11 = "";
        String str12 = (i5 & 128) != 0 ? str11 : str;
        str11 = (i5 & 256) == 0 ? str2 : str11;
        boolean z18 = (i5 & 512) != 0 ? false : z8;
        int i7 = (i5 & 2048) != 0 ? 0 : i;
        boolean z19 = (i5 & 4096) != 0 ? true : z9;
        boolean z20 = (i5 & 8192) != 0 ? true : z10;
        int i8 = (i5 & 16384) != 0 ? 150 : i2;
        boolean z21 = (i5 & 32768) != 0;
        boolean z22 = (i5 & 65536) != 0;
        boolean z23 = (i5 & 131072) != 0;
        float f4 = (i5 & 524288) != 0 ? 0.5f : f;
        float f5 = (i5 & 1048576) != 0 ? 0.5f : 0.0f;
        float f6 = (i5 & 2097152) != 0 ? 0.5f : f2;
        float f7 = (i5 & 4194304) != 0 ? 0.8f : f3;
        boolean z24 = (i5 & 16777216) != 0;
        int i9 = (i5 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? 30 : 0;
        int i10 = (i5 & 134217728) != 0 ? 3 : i3;
        int i11 = (i5 & 268435456) != 0 ? 0 : i4;
        boolean z25 = (i5 & 536870912) != 0 ? true : z11;
        long j2 = (i5 & 1073741824) != 0 ? 2000 : j;
        boolean z26 = (i5 & Integer.MIN_VALUE) != 0;
        String str13 = (i6 & 1) != 0 ? null : str3;
        String str14 = (i6 & 2) != 0 ? null : str4;
        String str15 = (i6 & 4) != 0 ? null : str5;
        String str16 = (i6 & 8) != 0 ? null : str6;
        String str17 = (i6 & 16) != 0 ? null : str7;
        String str18 = (i6 & 32) != 0 ? null : str8;
        String str19 = (i6 & 64) != 0 ? null : str9;
        String str20 = (i6 & 128) != 0 ? null : str10;
        float f8 = (i6 & 256) != 0 ? 0.8f : 0.0f;
        this.f13136a = z;
        this.b = z12;
        this.c = z13;
        this.d = z14;
        this.e = z15;
        this.f = z16;
        this.g = z17;
        this.h = str12;
        this.i = str11;
        this.j = z18;
        this.k = false;
        this.l = i7;
        this.m = z19;
        this.n = z20;
        this.o = i8;
        this.p = z21;
        this.q = z22;
        this.r = z23;
        this.s = false;
        this.t = f4;
        this.u = f5;
        this.v = f6;
        this.w = f7;
        this.x = false;
        this.y = z24;
        this.z = false;
        this.A = i9;
        this.B = i10;
        this.C = i11;
        this.D = z25;
        this.E = j2;
        this.F = z26;
        this.G = str13;
        this.H = str14;
        this.I = str15;
        this.J = str16;
        this.K = str17;
        this.L = str18;
        this.M = str19;
        this.N = str20;
        this.O = f8;
    }

    public final boolean equals(Object obj) {
        zu0 zu0;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof zu0) && this.f13136a == (zu0 = (zu0) obj).f13136a && this.b == zu0.b && this.c == zu0.c && this.d == zu0.d && this.e == zu0.e && this.f == zu0.f && this.g == zu0.g && Intrinsics.areEqual(this.h, zu0.h) && Intrinsics.areEqual(this.i, zu0.i) && this.j == zu0.j && this.k == zu0.k && this.l == zu0.l && this.m == zu0.m && this.n == zu0.n && this.o == zu0.o && this.p == zu0.p && this.q == zu0.q && this.r == zu0.r && this.s == zu0.s && Float.compare(this.t, zu0.t) == 0 && Float.compare(this.u, zu0.u) == 0 && Float.compare(this.v, zu0.v) == 0 && Float.compare(this.w, zu0.w) == 0 && this.x == zu0.x && this.y == zu0.y && this.z == zu0.z && this.A == zu0.A && this.B == zu0.B && this.C == zu0.C && this.D == zu0.D && this.E == zu0.E && this.F == zu0.F && Intrinsics.areEqual(this.G, zu0.G) && Intrinsics.areEqual(this.H, zu0.H) && Intrinsics.areEqual(this.I, zu0.I) && Intrinsics.areEqual(this.J, zu0.J) && Intrinsics.areEqual(this.K, zu0.K) && Intrinsics.areEqual(this.L, zu0.L) && Intrinsics.areEqual(this.M, zu0.M) && Intrinsics.areEqual(this.N, zu0.N) && Float.compare(this.O, zu0.O) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int a2 = rd5.a(this.g, rd5.a(this.f, rd5.a(this.e, rd5.a(this.d, rd5.a(this.c, rd5.a(this.b, Boolean.hashCode(this.f13136a) * 31, 31), 31), 31), 31), 31), 31);
        int i10 = 0;
        String str = this.h;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i11 = (a2 + i) * 31;
        String str2 = this.i;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int a3 = rd5.a(this.F, u8b.a(this.E, rd5.a(this.D, l65.a(this.C, l65.a(this.B, l65.a(this.A, rd5.a(this.z, rd5.a(this.y, rd5.a(this.x, ym4.a(this.w, ym4.a(this.v, ym4.a(this.u, ym4.a(this.t, rd5.a(this.s, rd5.a(this.r, rd5.a(this.q, rd5.a(this.p, l65.a(this.o, rd5.a(this.n, rd5.a(this.m, l65.a(this.l, rd5.a(this.k, rd5.a(this.j, (i11 + i2) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        String str3 = this.G;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int i12 = (a3 + i3) * 31;
        String str4 = this.H;
        if (str4 == null) {
            i4 = 0;
        } else {
            i4 = str4.hashCode();
        }
        int i13 = (i12 + i4) * 31;
        String str5 = this.I;
        if (str5 == null) {
            i5 = 0;
        } else {
            i5 = str5.hashCode();
        }
        int i14 = (i13 + i5) * 31;
        String str6 = this.J;
        if (str6 == null) {
            i6 = 0;
        } else {
            i6 = str6.hashCode();
        }
        int i15 = (i14 + i6) * 31;
        String str7 = this.K;
        if (str7 == null) {
            i7 = 0;
        } else {
            i7 = str7.hashCode();
        }
        int i16 = (i15 + i7) * 31;
        String str8 = this.L;
        if (str8 == null) {
            i8 = 0;
        } else {
            i8 = str8.hashCode();
        }
        int i17 = (i16 + i8) * 31;
        String str9 = this.M;
        if (str9 == null) {
            i9 = 0;
        } else {
            i9 = str9.hashCode();
        }
        int i18 = (i17 + i9) * 31;
        String str10 = this.N;
        if (str10 != null) {
            i10 = str10.hashCode();
        }
        return Float.hashCode(this.O) + ((i18 + i10) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndesSearchConfig(isAndesSearchEnabled=");
        sb.append(this.f13136a);
        sb.append(", isIndexEngineEnabled=");
        sb.append(this.b);
        sb.append(", isSqliteSearchEnabled=");
        sb.append(this.c);
        sb.append(", isMultiModalSearchEnabled=");
        sb.append(this.d);
        sb.append(", isOcrSemanticSearchEnabled=");
        sb.append(this.e);
        sb.append(", isCaptionSearchEnabled=");
        sb.append(this.f);
        sb.append(", isCaptionKeywordSearchEnabled=");
        sb.append(this.g);
        sb.append(", mmModelVersion=");
        sb.append(this.h);
        sb.append(", mmLibraryVersion=");
        sb.append(this.i);
        sb.append(", mmUseDynamicThreshold=");
        sb.append(this.j);
        sb.append(", mmSubstituteDynamicThreshold=");
        sb.append(this.k);
        sb.append(", mmSubstituteSize=");
        sb.append(this.l);
        sb.append(", mmSingleKeywordAccess=");
        sb.append(this.m);
        sb.append(", mmEnglishDigitOrPuncAccess=");
        sb.append(this.n);
        sb.append(", mmMaxOcrTextLenLimit=");
        sb.append(this.o);
        sb.append(", mmFestivalAccess=");
        sb.append(this.p);
        sb.append(", mmAlbumAccess=");
        sb.append(this.q);
        sb.append(", mmVirtualAlbumAccess=");
        sb.append(this.r);
        sb.append(", mmRelationShipAccess=");
        sb.append(this.s);
        sb.append(", mkSemanticAmbiguityThreshold=");
        sb.append(this.t);
        sb.append(", mkSemanticClarityThreshold=");
        sb.append(this.u);
        sb.append(", mkLabelHitRatio=");
        sb.append(this.v);
        sb.append(", captionHitRatio=");
        sb.append(this.w);
        sb.append(", mkFilterFuzzyLabel=");
        sb.append(this.x);
        sb.append(", rawQuerySearch=");
        sb.append(this.y);
        sb.append(", sensitiveAccess=");
        sb.append(this.z);
        sb.append(", maxTermsCount=");
        sb.append(this.A);
        sb.append(", compositeStrategy=");
        sb.append(this.B);
        sb.append(", ocrMatchMode=");
        sb.append(this.C);
        sb.append(", isUseRRFComposite=");
        sb.append(this.D);
        sb.append(", searchTimeout=");
        sb.append(this.E);
        sb.append(", isFilterResult=");
        sb.append(this.F);
        sb.append(", correctionDictDir=");
        sb.append(this.G);
        sb.append(", stopWordDictDir=");
        sb.append(this.H);
        sb.append(", sensitiveDictDir=");
        sb.append(this.I);
        sb.append(", customLabelDictDir=");
        sb.append(this.J);
        sb.append(", customEntityDict=");
        sb.append(this.K);
        sb.append(", incompatibleLabelDictFile=");
        sb.append(this.L);
        sb.append(", querySceneDictFile=");
        sb.append(this.M);
        sb.append(", negativeDicDir=");
        sb.append(this.N);
        sb.append(", fuzzyMatchLengthRatio=");
        return j61.a(sb, this.O, ")");
    }
}
