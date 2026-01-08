package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SuperTextData.kt */
@SourceDebugExtension({"SMAP\nSuperTextData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextData.kt\ncom/oplus/supertext/core/data/SuperTextData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,420:1\n1#2:421\n1855#3:422\n1855#3,2:423\n1856#3:425\n1864#3,3:426\n1855#3:429\n1855#3,2:430\n1856#3:432\n1864#3,3:433\n1855#3,2:436\n1855#3,2:438\n1855#3,2:440\n1855#3,2:442\n*S KotlinDebug\n*F\n+ 1 SuperTextData.kt\ncom/oplus/supertext/core/data/SuperTextData\n*L\n44#1:422\n46#1:423,2\n44#1:425\n56#1:426,3\n118#1:429\n120#1:430,2\n118#1:432\n129#1:433,3\n241#1:436,2\n258#1:438,2\n309#1:440,2\n408#1:442,2\n*E\n"})
/* loaded from: classes5.dex */
public final class zhl {

    /* renamed from: a  reason: collision with root package name */
    public final String f13009a;
    public final String b;
    public final Set<Integer> c;
    public final ArrayList<mnb> d;
    public final List<snb> e;
    public final int f;
    public final boolean g;
    public final HashMap<Integer, nxl> h;
    public final ArrayList<Integer> i;
    public final HashSet<Integer> j;
    public final Path k;
    public final PathMeasure l;
    public final Path m;
    public final Path n;
    public final Path o;
    public final ArrayList<nxl> p;
    public final Lazy q;
    public float r;

    public zhl(String str, String str2, HashSet hashSet, ArrayList arrayList, ArrayList arrayList2, int i, boolean z) {
        int i2;
        int i3;
        zhl zhl = this;
        Intrinsics.checkNotNullParameter(str, "allTextString");
        Intrinsics.checkNotNullParameter(str2, "allFormatTextString");
        Intrinsics.checkNotNullParameter(hashSet, "wrapIndexSet");
        Intrinsics.checkNotNullParameter(arrayList, "ocrLineTextDataList");
        Intrinsics.checkNotNullParameter(arrayList2, "linkTextList");
        zhl.f13009a = str;
        zhl.b = str2;
        zhl.c = hashSet;
        zhl.d = arrayList;
        zhl.e = arrayList2;
        zhl.f = i;
        zhl.g = z;
        HashMap<Integer, nxl> hashMap = new HashMap<>();
        zhl.h = hashMap;
        zhl.i = new ArrayList<>();
        zhl.j = new HashSet<>();
        zhl.k = new Path();
        zhl.l = new PathMeasure();
        Path path = new Path();
        path.setFillType(Path.FillType.INVERSE_WINDING);
        zhl.m = path;
        zhl.n = new Path();
        zhl.o = new Path();
        zhl.p = new ArrayList<>();
        zhl.q = LazyKt.lazy(yhl.INSTANCE);
        zhl.r = 6.0f;
        path.reset();
        hashMap.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            mnb mnb = (mnb) it.next();
            nxl nxl = mnb.d;
            PointF pointF = nxl.e;
            PointF pointF2 = nxl.h;
            PointF pointF3 = nxl.f;
            PointF a2 = a(pointF, pointF2, pointF3);
            PointF pointF4 = nxl.g;
            PointF a3 = a(pointF3, pointF4, pointF);
            PointF a4 = a(pointF4, pointF3, pointF2);
            PointF a5 = a(pointF2, pointF, pointF4);
            Path path2 = zhl.k;
            path2.reset();
            path2.moveTo(a2.x, a2.y);
            path2.lineTo(a3.x, a3.y);
            path2.lineTo(a4.x, a4.y);
            path2.lineTo(a5.x, a5.y);
            path2.close();
            float g = cha.g(a2, a3);
            float g2 = cha.g(a3, a4);
            float g3 = cha.g(a4, a5);
            float g4 = cha.g(a5, a2);
            float min = Math.min(g, g2) / ((float) 6);
            PathMeasure pathMeasure = zhl.l;
            pathMeasure.setPath(path2, false);
            float[] fArr = new float[2];
            pathMeasure.getPosTan(min + 0.0f, fArr, null);
            PointF pointF5 = new PointF(fArr[0], fArr[1]);
            float f = g + 0.0f;
            pathMeasure.getPosTan(f - min, fArr, null);
            PointF pointF6 = new PointF(fArr[0], fArr[1]);
            pathMeasure.getPosTan(f + min, fArr, null);
            PointF pointF7 = new PointF(fArr[0], fArr[1]);
            float f2 = f + g2;
            pathMeasure.getPosTan(f2 - min, fArr, null);
            PointF pointF8 = new PointF(fArr[0], fArr[1]);
            pathMeasure.getPosTan(f2 + min, fArr, null);
            PointF pointF9 = new PointF(fArr[0], fArr[1]);
            float f3 = f2 + g3;
            pathMeasure.getPosTan(f3 - min, fArr, null);
            PointF pointF10 = new PointF(fArr[0], fArr[1]);
            pathMeasure.getPosTan(f3 + min, fArr, null);
            PointF pointF11 = new PointF(fArr[0], fArr[1]);
            pathMeasure.getPosTan((f3 + g4) - min, fArr, null);
            PointF pointF12 = new PointF(fArr[0], fArr[1]);
            path.moveTo(pointF5.x, pointF5.y);
            path.lineTo(pointF6.x, pointF6.y);
            path.quadTo(a3.x, a3.y, pointF7.x, pointF7.y);
            path.lineTo(pointF8.x, pointF8.y);
            path.quadTo(a4.x, a4.y, pointF9.x, pointF9.y);
            path.lineTo(pointF10.x, pointF10.y);
            path.quadTo(a5.x, a5.y, pointF11.x, pointF11.y);
            path.lineTo(pointF12.x, pointF12.y);
            path.quadTo(a2.x, a2.y, pointF5.x, pointF5.y);
            for (nxl nxl2 : mnb.e) {
                hashMap.put(Integer.valueOf(nxl2.b), nxl2);
            }
            zhl = this;
            it = it;
            hashMap = hashMap;
        }
        Path path3 = zhl.n;
        path3.reset();
        HashSet<Integer> hashSet2 = zhl.j;
        hashSet2.clear();
        int i4 = 0;
        int i5 = 0;
        float f4 = 0.0f;
        for (Object obj : zhl.e) {
            int i6 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            snb snb = (snb) obj;
            nxl e = zhl.e(snb.f10004a);
            int i7 = snb.b;
            nxl e2 = zhl.e(i7);
            mnb b = zhl.b(snb.f10004a);
            mnb b2 = zhl.b(i7);
            if (e == null || e2 == null || b == null || b2 == null) {
                hashSet2.add(Integer.valueOf(i4));
            } else {
                boolean areEqual = Intrinsics.areEqual(b, b2);
                PointF pointF13 = e.h;
                PointF pointF14 = e2.g;
                if (areEqual) {
                    PointF pointF15 = e2.e;
                    if (cha.g(pointF13, pointF15) <= ((float) zhl.f)) {
                        path3.moveTo(pointF13.x, pointF13.y);
                        path3.lineTo(pointF14.x, pointF14.y);
                        f4 += cha.g(e2.h, pointF15) + cha.g(pointF13, e.e);
                        i5++;
                    } else {
                        hashSet2.add(Integer.valueOf(i4));
                    }
                } else {
                    int i8 = e.f7830a;
                    int i9 = e2.f7830a;
                    if (i8 <= i9) {
                        int i10 = i8;
                        while (true) {
                            Object obj2 = arrayList.get(i10);
                            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                            mnb mnb2 = (mnb) obj2;
                            if (i10 == i8) {
                                path3.moveTo(pointF13.x, pointF13.y);
                                PointF pointF16 = mnb2.d.g;
                                path3.lineTo(pointF16.x, pointF16.y);
                            } else if (i10 == i9) {
                                PointF pointF17 = mnb2.d.h;
                                path3.moveTo(pointF17.x, pointF17.y);
                                path3.lineTo(pointF14.x, pointF14.y);
                            } else {
                                PointF pointF18 = mnb2.d.h;
                                path3.moveTo(pointF18.x, pointF18.y);
                                PointF pointF19 = mnb2.d.g;
                                path3.lineTo(pointF19.x, pointF19.y);
                            }
                            i10 = i10 != i9 ? i10 + 1 : i10;
                        }
                    }
                }
            }
            i4 = i6;
        }
        if (f4 > 0.0f && i5 > 0) {
            float f5 = (f4 / ((float) i5)) / ((float) 30);
            zhl.r = f5;
            if (f5 < 1.0f) {
                zhl.r = 1.0f;
            }
            if (zhl.r > 6.0f) {
                zhl.r = 6.0f;
            }
        }
        if (zhl.g) {
            ((Path) zhl.q.getValue()).reset();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                mnb mnb3 = (mnb) it2.next();
                ((Path) zhl.q.getValue()).addPath(mnb3.d.j);
                for (nxl nxl3 : mnb3.e) {
                    ((Path) zhl.q.getValue()).addPath(nxl3.j);
                }
            }
        }
        ArrayList<Integer> arrayList3 = zhl.i;
        arrayList3.clear();
        int i11 = 0;
        for (Object obj3 : zhl.e) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            snb snb2 = (snb) obj3;
            if (!zhl.j.contains(Integer.valueOf(i11)) && (i2 = snb2.f10004a) <= (i3 = snb2.b)) {
                while (true) {
                    arrayList3.add(Integer.valueOf(i2));
                    i2 = i2 != i3 ? i2 + 1 : i2;
                }
            }
            i11 = i12;
        }
    }

    public static PointF a(PointF pointF, PointF pointF2, PointF pointF3) {
        float g = cha.g(pointF, pointF2);
        float g2 = cha.g(pointF, pointF3);
        float f = (float) 6;
        Pair pair = new Pair(Float.valueOf(((pointF.x - pointF2.x) * f) / g), Float.valueOf(((pointF.y - pointF2.y) * f) / g));
        Pair pair2 = new Pair(Float.valueOf(((pointF.x - pointF3.x) * f) / g2), Float.valueOf(((pointF.y - pointF3.y) * f) / g2));
        return new PointF(((Number) pair2.getFirst()).floatValue() + ((Number) pair.getFirst()).floatValue() + pointF.x, ((Number) pair2.getSecond()).floatValue() + ((Number) pair.getSecond()).floatValue() + pointF.y);
    }

    public final mnb b(int i) {
        for (mnb mnb : this.d) {
            if (i >= mnb.b && i <= mnb.c) {
                return mnb;
            }
        }
        return null;
    }

    public final snb c(int i) {
        for (snb snb : this.e) {
            if (i >= snb.f10004a && i <= snb.b) {
                return snb;
            }
        }
        return null;
    }

    public final nxl d() {
        boolean z;
        ArrayList<mnb> arrayList = this.d;
        if (arrayList == null || arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            c0c.b("SuperTextData", "ocrLineTextDataList size = " + arrayList.size());
            return null;
        }
        nxl nxl = arrayList.get(0).d;
        float f = 0.0f;
        for (mnb mnb : arrayList) {
            nxl nxl2 = mnb.d;
            PointF pointF = nxl2.e;
            Intrinsics.checkNotNullParameter(pointF, "p1");
            PointF pointF2 = nxl2.f;
            Intrinsics.checkNotNullParameter(pointF2, "p2");
            float f2 = pointF.x;
            float f3 = pointF.y;
            float f4 = f2 - pointF2.x;
            float f5 = f3 - pointF2.y;
            float sqrt = (float) Math.sqrt((double) Math.abs((f5 * f5) + (f4 * f4)));
            if (sqrt > f) {
                nxl = nxl2;
                f = sqrt;
            }
        }
        return nxl;
    }

    public final nxl e(int i) {
        return this.h.get(Integer.valueOf(i));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zhl)) {
            return false;
        }
        zhl zhl = (zhl) obj;
        if (Intrinsics.areEqual(this.f13009a, zhl.f13009a) && Intrinsics.areEqual(this.b, zhl.b) && Intrinsics.areEqual(this.c, zhl.c) && Intrinsics.areEqual(this.d, zhl.d) && Intrinsics.areEqual(this.e, zhl.e) && this.f == zhl.f && this.g == zhl.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int b = nl.b(this.b, this.f13009a.hashCode() * 31, 31);
        int hashCode = this.d.hashCode();
        return Boolean.hashCode(this.g) + l65.a(this.f, ra3.a(this.e, (hashCode + ((this.c.hashCode() + b) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SuperTextData(allTextString=");
        sb.append(this.f13009a);
        sb.append(", allFormatTextString=");
        sb.append(this.b);
        sb.append(", wrapIndexSet=");
        sb.append(this.c);
        sb.append(", ocrLineTextDataList=");
        sb.append(this.d);
        sb.append(", linkTextList=");
        sb.append(this.e);
        sb.append(", maxLineLength=");
        sb.append(this.f);
        sb.append(", debug=");
        return lg2.c(sb, this.g, ')');
    }
}
