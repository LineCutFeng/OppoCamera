package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustState;
import com.oplus.gallery.videoeditorpage.video.business.adjust.FxProgressType;
import com.oplus.gallery.videoeditorpage.video.business.adjust.ProgressType;
import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AdjustRecord.kt */
@SourceDebugExtension({"SMAP\nAdjustRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdjustRecord.kt\ncom/oplus/gallery/videoeditorpage/video/business/adjust/AdjustRecord\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,590:1\n215#2,2:591\n215#2,2:593\n215#2,2:597\n215#2,2:604\n1855#3,2:595\n1855#3,2:600\n1855#3,2:602\n1#4:599\n*S KotlinDebug\n*F\n+ 1 AdjustRecord.kt\ncom/oplus/gallery/videoeditorpage/video/business/adjust/AdjustRecord\n*L\n257#1:591,2\n271#1:593,2\n314#1:597,2\n546#1:604,2\n295#1:595,2\n475#1:600,2\n530#1:602,2\n*E\n"})
/* loaded from: classes11.dex */
public final class fv {

    /* renamed from: a */
    public final LinkedHashMap f4288a;
    public final av b;
    public final av c;
    public final av d;
    public final av e;
    public final av f;
    public final av g;
    public final av h;
    public final av i;
    public final av j;
    public final av k;
    public final av l;
    public final av m;
    public final av n;
    public final av o;
    public final av p;
    public final av q;
    public final List<Integer> r;
    public int s;
    public int t;

    public fv() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f4288a = linkedHashMap;
        ProgressType progressType = ProgressType.TYPE_NEGATIVE_100;
        FxProgressType fxProgressType = FxProgressType.TYPE_NEGATIVE_1;
        av avVar = new av(0, progressType, fxProgressType, 8);
        this.b = avVar;
        av avVar2 = new av(1, progressType, fxProgressType, 24);
        this.c = avVar2;
        av avVar3 = new av(2, progressType, fxProgressType, 24);
        this.d = avVar3;
        av avVar4 = new av(3, progressType, fxProgressType, 24);
        this.e = avVar4;
        av avVar5 = new av(4, progressType, fxProgressType, 24);
        this.f = avVar5;
        av avVar6 = new av(5, progressType, fxProgressType, 24);
        this.g = avVar6;
        av avVar7 = new av(6, progressType, fxProgressType, 24);
        this.h = avVar7;
        av avVar8 = new av(7, progressType, fxProgressType, 24);
        this.i = avVar8;
        av avVar9 = new av(8, progressType, fxProgressType, 24);
        this.j = avVar9;
        av avVar10 = new av(9, progressType, fxProgressType, 24);
        this.k = avVar10;
        av avVar11 = new av(10, progressType, fxProgressType, 24);
        this.l = avVar11;
        av avVar12 = new av(11, progressType, fxProgressType, 24);
        this.m = avVar12;
        ProgressType progressType2 = ProgressType.TYPE_POSITIVE_100;
        av avVar13 = new av(12, progressType2, FxProgressType.TYPE_POSITIVE_5, 24);
        this.n = avVar13;
        FxProgressType fxProgressType2 = FxProgressType.TYPE_POSITIVE_1;
        av avVar14 = new av(13, progressType2, fxProgressType2, 24);
        this.o = avVar14;
        av avVar15 = new av(14, progressType2, fxProgressType2, 24);
        this.p = avVar15;
        av avVar16 = new av(15, progressType, fxProgressType, 24);
        this.q = avVar16;
        int i = avVar6.f2097a;
        int i2 = avVar10.f2097a;
        int i3 = avVar2.f2097a;
        int i4 = avVar5.f2097a;
        int i5 = avVar7.f2097a;
        int i6 = avVar8.f2097a;
        int i7 = avVar9.f2097a;
        int i8 = avVar11.f2097a;
        int i9 = avVar12.f2097a;
        this.r = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(avVar4.f2097a), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(avVar3.f2097a), Integer.valueOf(i8), Integer.valueOf(i9)});
        int i10 = avVar.f2097a;
        this.s = i10;
        this.t = i10;
        linkedHashMap.put(Integer.valueOf(i10), avVar);
        linkedHashMap.put(Integer.valueOf(i3), avVar2);
        linkedHashMap.put(2, avVar3);
        linkedHashMap.put(3, avVar4);
        linkedHashMap.put(Integer.valueOf(i4), avVar5);
        linkedHashMap.put(Integer.valueOf(i), avVar6);
        linkedHashMap.put(Integer.valueOf(i5), avVar7);
        linkedHashMap.put(Integer.valueOf(i6), avVar8);
        linkedHashMap.put(Integer.valueOf(i2), avVar10);
        linkedHashMap.put(Integer.valueOf(i8), avVar11);
        linkedHashMap.put(Integer.valueOf(i9), avVar12);
        linkedHashMap.put(Integer.valueOf(avVar13.f2097a), avVar13);
        linkedHashMap.put(Integer.valueOf(avVar14.f2097a), avVar14);
        linkedHashMap.put(Integer.valueOf(avVar15.f2097a), avVar15);
        linkedHashMap.put(Integer.valueOf(avVar16.f2097a), avVar16);
        linkedHashMap.put(Integer.valueOf(i7), avVar9);
    }

    public static /* synthetic */ Pair e(fv fvVar, Integer num, int i) {
        if ((i & 1) != 0) {
            num = Integer.valueOf(fvVar.s);
        }
        return fvVar.d(num, null);
    }

    public static fv h(Map map, boolean z) {
        Pair pair;
        Intrinsics.checkNotNullParameter(map, "effectDataMap");
        fv fvVar = new fv();
        LinkedHashMap linkedHashMap = fvVar.f4288a;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            av avVar = (av) entry.getValue();
            if (map.keySet().contains(Integer.valueOf(intValue)) && (pair = (Pair) map.get(Integer.valueOf(intValue))) != null) {
                avVar.d = ((Number) pair.getFirst()).floatValue();
                avVar.e = ((Boolean) pair.getSecond()).booleanValue();
            }
        }
        av avVar2 = (av) linkedHashMap.get(0);
        if (avVar2 != null) {
            avVar2.e = z;
        }
        return fvVar;
    }

    public static void i(fv fvVar, float f, int i, AdjustState adjustState, int i2) {
        boolean z;
        boolean z2;
        Object obj = null;
        if ((i2 & 4) != 0) {
            adjustState = null;
        }
        Iterator it = fvVar.f4288a.entrySet().iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Number) ((Map.Entry) next).getKey()).intValue() == i) {
                z2 = true;
                continue;
            } else {
                z2 = false;
                continue;
            }
            if (z2) {
                obj = next;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            ((av) entry.getValue()).d = f * ((float) 100);
            if (adjustState != null) {
                av avVar = (av) entry.getValue();
                if (adjustState == AdjustState.ENABLE) {
                    z = true;
                }
                avVar.e = z;
            }
        }
    }

    public final ArrayList a(int i) {
        ArrayList arrayList = new ArrayList();
        if (i == 0) {
            for (Number number : this.r) {
                int intValue = number.intValue();
                Pair<Float, Boolean> d = d(Integer.valueOf(intValue), Boolean.TRUE);
                arrayList.add(new Triple(Integer.valueOf(intValue), d.getFirst(), d.getSecond()));
            }
        } else {
            Pair<Float, Boolean> d2 = d(Integer.valueOf(i), Boolean.TRUE);
            arrayList.add(new Triple(Integer.valueOf(i), d2.getFirst(), d2.getSecond()));
        }
        return arrayList;
    }

    public final ArrayList b(Integer num) {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        if (num != null) {
            i = num.intValue();
        } else {
            i = this.s;
        }
        boolean z10 = false;
        if (i == this.h.f2097a || i == this.g.f2097a) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i != this.j.f2097a) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && i != this.k.f2097a) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3 && i != this.c.f2097a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z4 && i != this.e.f2097a) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z5 && i != this.f.f2097a) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (!z6 && i != this.i.f2097a) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (!z7 && i != this.d.f2097a) {
            z8 = false;
        } else {
            z8 = true;
        }
        if (!z8 && i != this.o.f2097a) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (z9) {
            return CollectionsKt.arrayListOf(Const.NVE_INDEX_FX_BASIC);
        }
        if (i == this.l.f2097a || i == this.m.f2097a) {
            z10 = true;
        }
        if (z10) {
            return CollectionsKt.arrayListOf("Tint");
        }
        if (i == this.n.f2097a) {
            return CollectionsKt.arrayListOf(Const.NVE_INDEX_FX_SHARPEN);
        }
        if (i == this.q.f2097a) {
            return CollectionsKt.arrayListOf(Const.NVE_INDEX_FX_VIGNETTE);
        }
        if (i == this.p.f2097a) {
            return CollectionsKt.arrayListOf(Const.NVE_INDEX_FX_DENOISE);
        }
        if (i == this.b.f2097a) {
            ArrayList arrayList = new ArrayList();
            for (Number number : this.r) {
                arrayList.addAll(b(Integer.valueOf(number.intValue())));
            }
            return arrayList;
        }
        ArrayList arrayListOf = CollectionsKt.arrayListOf(Const.NVE_INDEX_FX_BASIC);
        kg8.c("AdjustRecord", 3, new dv(num));
        return arrayListOf;
    }

    public final ArrayList c(int i) {
        if (i == this.h.f2097a) {
            return CollectionsKt.arrayListOf(MapsKt.hashMapOf(new Pair(Const.NVE_KEY_ADJUSTMENT_BRIGHTNESS, Float.valueOf(f(i)))));
        }
        if (i == this.g.f2097a) {
            return CollectionsKt.arrayListOf(MapsKt.hashMapOf(new Pair("Contrast", Float.valueOf(f(i)))));
        }
        if (i == this.j.f2097a) {
            return CollectionsKt.arrayListOf(MapsKt.hashMapOf(new Pair("Saturation", Float.valueOf(f(i)))));
        }
        if (i == this.k.f2097a) {
            return CollectionsKt.arrayListOf(MapsKt.hashMapOf(new Pair(Const.NVE_KEY_ADJUSTMENT_VIBRANCE, Float.valueOf(f(i)))));
        }
        if (i == this.c.f2097a) {
            return CollectionsKt.arrayListOf(MapsKt.hashMapOf(new Pair(Const.NVE_KEY_ADJUSTMENT_EXPOSURE, Float.valueOf(f(i)))));
        }
        if (i == this.e.f2097a) {
            return CollectionsKt.arrayListOf(MapsKt.hashMapOf(new Pair(Const.NVE_KEY_ADJUSTMENT_HIGHLIGHT, Float.valueOf(f(i)))));
        }
        if (i == this.f.f2097a) {
            return CollectionsKt.arrayListOf(MapsKt.hashMapOf(new Pair(Const.NVE_KEY_ADJUSTMENT_SHADOW, Float.valueOf(f(i)))));
        }
        if (i == this.i.f2097a) {
            return CollectionsKt.arrayListOf(MapsKt.hashMapOf(new Pair(Const.NVE_KEY_ADJUSTMENT_BLACKPOINT, Float.valueOf(f(i)))));
        }
        if (i == this.d.f2097a) {
            return CollectionsKt.arrayListOf(MapsKt.hashMapOf(new Pair(Const.NVE_KEY_ADJUSTMENT_BRILLIANCE, Float.valueOf(f(i)))));
        }
        if (i == this.l.f2097a) {
            return CollectionsKt.arrayListOf(MapsKt.hashMapOf(new Pair(Const.NVE_KEY_TINT_TEMPERATURE, Float.valueOf(f(i)))));
        }
        if (i == this.m.f2097a) {
            return CollectionsKt.arrayListOf(MapsKt.hashMapOf(new Pair("Tint", Float.valueOf(f(i)))));
        }
        if (i == this.o.f2097a) {
            return CollectionsKt.arrayListOf(MapsKt.hashMapOf(new Pair(Const.NVE_KEY_ADJUSTMENT_DEFINITION, Float.valueOf(f(i)))));
        }
        if (i == this.n.f2097a) {
            return CollectionsKt.arrayListOf(MapsKt.hashMapOf(new Pair(Const.NVE_KEY_SHARPEN_AMOUNT, Float.valueOf(f(i))), new Pair("Radius", Float.valueOf(5.0f))));
        }
        if (i == this.q.f2097a) {
            return CollectionsKt.arrayListOf(MapsKt.hashMapOf(new Pair("Intensity", Float.valueOf(f(i)))));
        }
        if (i == this.p.f2097a) {
            return CollectionsKt.arrayListOf(MapsKt.hashMapOf(new Pair("Intensity", Float.valueOf(f(i))), new Pair(Const.NVE_KEY_DENOISE_TYPE, 1)));
        }
        if (i != this.b.f2097a) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (Number number : this.r) {
            arrayList.addAll(c(number.intValue()));
        }
        return arrayList;
    }

    public final Pair<Float, Boolean> d(Integer num, Boolean bool) {
        av avVar;
        boolean z;
        boolean z2;
        Object obj;
        float f;
        boolean z3;
        Iterator it = this.f4288a.entrySet().iterator();
        while (true) {
            avVar = null;
            z = false;
            z2 = true;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            int intValue = ((Number) ((Map.Entry) obj).getKey()).intValue();
            if (num != null && intValue == num.intValue()) {
                z3 = true;
                continue;
            } else {
                z3 = false;
                continue;
            }
            if (z3) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            avVar = (av) entry.getValue();
        }
        if (avVar != null && avVar.e) {
            z = true;
        }
        if ((z || Intrinsics.areEqual(bool, Boolean.TRUE)) && avVar != null) {
            f = avVar.d;
        } else {
            f = 0.0f;
        }
        if (avVar != null) {
            z2 = avVar.e;
        }
        return new Pair<>(Float.valueOf(f), Boolean.valueOf(z2));
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r7 instanceof com.oplus.aiunit.vision.fv
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            com.oplus.aiunit.vision.fv r7 = (com.oplus.aiunit.vision.fv) r7
            java.util.LinkedHashMap r6 = r6.f4288a
            int r1 = r6.size()
            java.util.LinkedHashMap r3 = r7.f4288a
            int r3 = r3.size()
            if (r1 == r3) goto L_0x001b
            return r2
        L_0x001b:
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x0023:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L_0x005d
            java.lang.Object r1 = r6.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r1.getKey()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Object r1 = r1.getValue()
            com.oplus.aiunit.vision.av r1 = (com.oplus.aiunit.vision.av) r1
            java.util.LinkedHashMap r4 = r7.f4288a
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            boolean r5 = r4.containsKey(r5)
            if (r5 != 0) goto L_0x004c
            return r2
        L_0x004c:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r4.get(r3)
            com.oplus.aiunit.vision.av r3 = (com.oplus.aiunit.vision.av) r3
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L_0x0023
            return r2
        L_0x005d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fv.equals(java.lang.Object):boolean");
    }

    public final float f(int i) {
        int i2;
        av avVar;
        Object obj;
        av avVar2;
        Object obj2;
        int i3;
        ProgressType progressType;
        ProgressType progressType2;
        boolean z;
        boolean z2;
        LinkedHashMap linkedHashMap = this.f4288a;
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            i2 = 0;
            avVar = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((Number) ((Map.Entry) obj).getKey()).intValue() == i) {
                z2 = true;
                continue;
            } else {
                z2 = false;
                continue;
            }
            if (z2) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        float f = 0.0f;
        if (entry == null || (avVar2 = (av) entry.getValue()) == null || !avVar2.e) {
            return 0.0f;
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it2.next();
            if (((Number) ((Map.Entry) obj2).getKey()).intValue() == i) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                break;
            }
        }
        Map.Entry entry2 = (Map.Entry) obj2;
        if (entry2 != null) {
            avVar = (av) entry2.getValue();
        }
        if (avVar != null) {
            f = avVar.d;
        }
        if (avVar == null || (progressType2 = avVar.b) == null) {
            i3 = 0;
        } else {
            i3 = progressType2.getMinProgress();
        }
        if (!(avVar == null || (progressType = avVar.b) == null)) {
            i2 = progressType.getMaxProgress();
        }
        kg8.c("AdjustRecord", 3, new ev(avVar, f, i3, i2));
        float f2 = (f - ((float) i3)) / ((float) (i2 - i3));
        FxProgressType fxProgressType = avVar2.c;
        float minProgress = (float) fxProgressType.getMinProgress();
        return kw5.a((float) fxProgressType.getMaxProgress(), minProgress, f2, minProgress);
    }

    public final boolean g() {
        boolean z;
        boolean z2 = true;
        for (Map.Entry entry : this.f4288a.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            av avVar = (av) entry.getValue();
            if (intValue == 0) {
                if (avVar.e) {
                    z2 = false;
                }
            } else if (avVar.e) {
                if (avVar.d == 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    z2 = false;
                }
            }
        }
        return z2;
    }

    public final int hashCode() {
        int i = 0;
        for (av avVar : this.f4288a.values()) {
            i += avVar.hashCode();
        }
        return i;
    }

    public final void j(int i, Boolean bool) {
        Object obj;
        av avVar;
        boolean z;
        boolean z2;
        Iterator it = this.f4288a.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((Number) ((Map.Entry) obj).getKey()).intValue() == i) {
                z2 = true;
                continue;
            } else {
                z2 = false;
                continue;
            }
            if (z2) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            avVar = (av) entry.getValue();
        } else {
            avVar = null;
        }
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            if (avVar != null) {
                avVar.e = booleanValue;
                return;
            }
            return;
        }
        if (avVar == null || avVar.e) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            avVar.e = true;
            return;
        }
        if (avVar != null) {
            avVar.e = false;
        }
        int i2 = this.b.f2097a;
        if (i == i2) {
            i(this, 0.0f, i2, null, 12);
        }
    }
}
