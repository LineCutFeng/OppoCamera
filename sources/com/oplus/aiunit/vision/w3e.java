package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.oplus.gallery.photoeditor.editingvvm.olive.OLiveSlowMotionState;
import com.oplus.gallery.photoeditor.editingvvm.olive.OliveBeanId;
import com.oplus.gallery.standard_lib.codec.drawable.HdrImageType;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveUiBean.kt */
@SourceDebugExtension({"SMAP\nOliveUiBean.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveUiBean.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveUiBean\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,334:1\n1855#2,2:335\n1855#2,2:337\n*S KotlinDebug\n*F\n+ 1 OliveUiBean.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveUiBean\n*L\n154#1:335,2\n158#1:337,2\n*E\n"})
/* loaded from: classes10.dex */
public final class w3e {
    public long A;
    public int B;
    public String C;
    public Object D;
    public HdrImageType E;
    public boolean F;

    /* renamed from: a  reason: collision with root package name */
    public OliveBeanId f11542a;
    public long b;
    public Bitmap c;
    public Bitmap d;
    public long e;
    public long f;
    public long g;
    public List<pqd> h;
    public List<Long> i;
    public long j;
    public long k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public final boolean r;
    public boolean s;
    public boolean t;
    public OLiveSlowMotionState u;
    public int v;
    public String w;
    public float x;
    public long y;
    public long z;

    public w3e() {
        this(null, 0, false, false, null, 0, 0, -1);
    }

    public final long a() {
        return this.e;
    }

    public final void b(OliveBeanId oliveBeanId) {
        Intrinsics.checkNotNullParameter(oliveBeanId, "<set-?>");
        this.f11542a = oliveBeanId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w3e)) {
            return false;
        }
        w3e w3e = (w3e) obj;
        if (this.f11542a == w3e.f11542a && this.b == w3e.b && Intrinsics.areEqual(this.c, w3e.c) && Intrinsics.areEqual(this.d, w3e.d) && this.e == w3e.e && this.f == w3e.f && this.g == w3e.g && Intrinsics.areEqual(this.h, w3e.h) && Intrinsics.areEqual(this.i, w3e.i) && this.j == w3e.j && this.k == w3e.k && this.l == w3e.l && this.m == w3e.m && this.n == w3e.n && this.o == w3e.o && this.p == w3e.p && this.q == w3e.q && this.r == w3e.r && this.s == w3e.s && this.t == w3e.t && this.u == w3e.u && this.v == w3e.v && Intrinsics.areEqual(this.w, w3e.w) && Float.compare(this.x, w3e.x) == 0 && this.y == w3e.y && this.z == w3e.z && this.A == w3e.A && this.B == w3e.B && Intrinsics.areEqual(this.C, w3e.C) && Intrinsics.areEqual(this.D, w3e.D) && this.E == w3e.E && this.F == w3e.F) {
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
        int a2 = u8b.a(this.b, this.f11542a.hashCode() * 31, 31);
        Bitmap bitmap = this.c;
        int i6 = 0;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int i7 = (a2 + i) * 31;
        Bitmap bitmap2 = this.d;
        if (bitmap2 == null) {
            i2 = 0;
        } else {
            i2 = bitmap2.hashCode();
        }
        int a3 = l65.a(this.v, (this.u.hashCode() + rd5.a(this.t, rd5.a(this.s, rd5.a(this.r, rd5.a(this.q, rd5.a(this.p, rd5.a(this.o, rd5.a(this.n, rd5.a(this.m, rd5.a(this.l, u8b.a(this.k, u8b.a(this.j, ra3.a(this.i, ra3.a(this.h, u8b.a(this.g, u8b.a(this.f, u8b.a(this.e, (i7 + i2) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31, 31);
        String str = this.w;
        if (str == null) {
            i3 = 0;
        } else {
            i3 = str.hashCode();
        }
        int a4 = l65.a(this.B, u8b.a(this.A, u8b.a(this.z, u8b.a(this.y, ym4.a(this.x, (a3 + i3) * 31, 31), 31), 31), 31), 31);
        String str2 = this.C;
        if (str2 == null) {
            i4 = 0;
        } else {
            i4 = str2.hashCode();
        }
        int i8 = (a4 + i4) * 31;
        Object obj = this.D;
        if (obj == null) {
            i5 = 0;
        } else {
            i5 = obj.hashCode();
        }
        int i9 = (i8 + i5) * 31;
        HdrImageType hdrImageType = this.E;
        if (hdrImageType != null) {
            i6 = hdrImageType.hashCode();
        }
        return Boolean.hashCode(this.F) + ((i9 + i6) * 31);
    }

    public final String toString() {
        String str = "";
        String str2 = str;
        for (pqd pqd : this.h) {
            str2 = tmc.a(wdo.a(str2), pqd.b, ", ");
        }
        for (Number number : this.i) {
            str = str + number.longValue() + ", ";
        }
        StringBuilder sb = new StringBuilder("OliveUiBean(id=");
        sb.append(this.f11542a);
        sb.append(", oliveEnable=");
        sb.append(this.s);
        sb.append(", oliveSoundEnable=");
        sb.append(this.t);
        sb.append(", coverTimeMs=");
        sb.append(this.b);
        sb.append(", originalTimeMs=");
        sb.append(this.e);
        sb.append(", slidingTimeMs=");
        sb.append(this.f);
        sb.append(",totalDuration=");
        sb.append(this.g);
        sb.append(", startTime=");
        sb.append(this.j);
        sb.append(", endTime=");
        sb.append(this.k);
        sb.append(", slowMotionState=");
        sb.append(this.u);
        sb.append(", slowDurationUs=");
        sb.append(this.y);
        sb.append(", slowMotionStartUs=");
        sb.append(this.z);
        sb.append(", slowMotionEndUs=");
        sb.append(this.A);
        sb.append(", thumbnailList=");
        sb.append(str2);
        mu4.c(sb, ", adsorbentList=", str, ", hasShowUnSupportTips=");
        sb.append(this.l);
        sb.append(", hasImageCoverChanged=");
        sb.append(this.m);
        sb.append(", hasSupportRestoreOriginalExt=");
        sb.append(this.n);
        sb.append(", coverBitmap= ");
        sb.append(this.c);
        sb.append(", coverGainmap=");
        sb.append(this.d);
        sb.append(", isLongRunningCoverProcessor=");
        sb.append(this.o);
        sb.append(", isCoverProcessing=");
        sb.append(this.p);
        sb.append(", shouldShowSlowButton=");
        sb.append(this.F);
        sb.append(", isSetCoverSwitchDisplayImageMode=");
        return c21.b(sb, this.r, ") ");
    }

    public w3e(OliveBeanId oliveBeanId, long j, Bitmap bitmap, Bitmap bitmap2, long j2, long j3, long j4, List<pqd> list, List<Long> list2, long j5, long j6, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, OLiveSlowMotionState oLiveSlowMotionState, int i, String str, float f, long j7, long j8, long j9, int i2, String str2, Object obj, HdrImageType hdrImageType, boolean z10) {
        Intrinsics.checkNotNullParameter(oliveBeanId, "id");
        Intrinsics.checkNotNullParameter(list, "thumbnailList");
        Intrinsics.checkNotNullParameter(list2, "adsorbentList");
        Intrinsics.checkNotNullParameter(oLiveSlowMotionState, "slowMotionState");
        this.f11542a = oliveBeanId;
        this.b = j;
        this.c = bitmap;
        this.d = bitmap2;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = list;
        this.i = list2;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = z4;
        this.p = z5;
        this.q = z6;
        this.r = z7;
        this.s = z8;
        this.t = z9;
        this.u = oLiveSlowMotionState;
        this.v = i;
        this.w = str;
        this.x = f;
        this.y = j7;
        this.z = j8;
        this.A = j9;
        this.B = i2;
        this.C = str2;
        this.D = obj;
        this.E = hdrImageType;
        this.F = z10;
    }

    public /* synthetic */ w3e(OliveBeanId oliveBeanId, long j, boolean z, boolean z2, OLiveSlowMotionState oLiveSlowMotionState, long j2, long j3, int i) {
        this((i & 1) != 0 ? OliveBeanId.NONE : oliveBeanId, (i & 2) != 0 ? -1 : 0, null, null, (i & 16) != 0 ? -1 : 0, (i & 32) != 0 ? -1 : 0, (i & 64) != 0 ? -1 : j, (i & 128) != 0 ? CollectionsKt.emptyList() : null, (i & 256) != 0 ? CollectionsKt.emptyList() : null, 0, (i & 1024) != 0 ? -1 : 0, false, false, false, false, false, false, (131072 & i) != 0, (262144 & i) != 0 ? true : z, (524288 & i) != 0 ? true : z2, (1048576 & i) != 0 ? OLiveSlowMotionState.CLOSED : oLiveSlowMotionState, 0, null, (8388608 & i) != 0 ? 1.0f : 0.0f, 0, (33554432 & i) != 0 ? 0 : j2, (i & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? 0 : j3, 0, null, null, null, false);
    }
}
