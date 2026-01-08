package com.oplus.aiunit.vision;

import android.graphics.Rect;
import androidx.collection.ArrayMap;
import com.oplus.aiunit.vision.g18;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.tbluniformeditor.plugins.ipufilter.bean.BasicToneSourceImpl;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilterVM.kt */
@SourceDebugExtension({"SMAP\nFilterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/filter/FilterRecord\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,1379:1\n1#2:1380\n26#3:1381\n*S KotlinDebug\n*F\n+ 1 FilterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/filter/FilterRecord\n*L\n1272#1:1381\n*E\n"})
/* loaded from: classes10.dex */
public final class c08 extends uz5 {
    public final String i;
    public final String j;
    public final float k;
    public final String l;
    public final float m;
    public final int n;
    public final boolean o;
    public boolean p;
    public final Float q;
    public final Float r;
    public final Float s;
    public final Rect[] t;
    public final hz1 u;
    public boolean v;
    public boolean w;
    public final ArrayList x;

    public c08() {
        this((String) null, (String) null, 0.0f, (String) null, 0.0f, 0, false, (Float) null, (Float) null, (Float) null, (Rect[]) null, (hz1) null, 8191);
    }

    public static c08 o(c08 c08, String str, boolean z, int i) {
        String str2;
        String str3;
        float f;
        String str4;
        float f2;
        int i2;
        boolean z2;
        boolean z3;
        Float f3;
        Float f4;
        Float f5;
        Rect[] rectArr;
        hz1 hz1 = null;
        if ((i & 1) != 0) {
            str2 = c08.i;
        } else {
            str2 = null;
        }
        if ((i & 2) != 0) {
            str3 = c08.j;
        } else {
            str3 = str;
        }
        if ((i & 4) != 0) {
            f = c08.k;
        } else {
            f = 0.0f;
        }
        if ((i & 8) != 0) {
            str4 = c08.l;
        } else {
            str4 = null;
        }
        if ((i & 16) != 0) {
            f2 = c08.m;
        } else {
            f2 = 0.0f;
        }
        if ((i & 32) != 0) {
            i2 = c08.n;
        } else {
            i2 = 0;
        }
        if ((i & 64) != 0) {
            z2 = c08.o;
        } else {
            z2 = z;
        }
        if ((i & 128) != 0) {
            z3 = c08.p;
        } else {
            z3 = false;
        }
        if ((i & 256) != 0) {
            f3 = c08.q;
        } else {
            f3 = null;
        }
        if ((i & 512) != 0) {
            f4 = c08.r;
        } else {
            f4 = null;
        }
        if ((i & 1024) != 0) {
            f5 = c08.s;
        } else {
            f5 = null;
        }
        if ((i & 2048) != 0) {
            rectArr = c08.t;
        } else {
            rectArr = null;
        }
        if ((i & 4096) != 0) {
            hz1 = c08.u;
        }
        c08.getClass();
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(str3, "handle");
        Intrinsics.checkNotNullParameter(str4, "oldName");
        return new c08(str2, str3, f, str4, f2, i2, z2, z3, f3, f4, f5, rectArr, hz1);
    }

    @Override // com.oplus.aiunit.vision.yde
    public final Map<String, Object> a(List<AvEffect.n> list) {
        return d();
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean b(ckl ckl) {
        String str;
        Intrinsics.checkNotNullParameter(ckl, "info");
        String valueOf = String.valueOf(d().get(Constants.GLOBAL_KEY_EXECUTE_COMMAND));
        Lazy<Boolean> lazy = g18.S;
        if (Intrinsics.areEqual(valueOf, g18.f.a())) {
            return true;
        }
        Iterator<T> it = xy7.f12325a.entrySet().iterator();
        do {
            str = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (Intrinsics.areEqual(entry.getValue(), valueOf)) {
                str = (String) entry.getKey();
                continue;
            }
        } while (str == null);
        if (str == null) {
            str = valueOf;
        }
        if (!v08.b(str)) {
            return false;
        }
        if (ckl.b().contains(str) || xy7.c.values().contains(valueOf)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c08)) {
            return false;
        }
        c08 c08 = (c08) obj;
        if (Intrinsics.areEqual(this.i, c08.i) && Intrinsics.areEqual(this.j, c08.j) && Float.compare(this.k, c08.k) == 0 && Intrinsics.areEqual(this.l, c08.l) && Float.compare(this.m, c08.m) == 0 && this.n == c08.n && this.o == c08.o && this.p == c08.p && Intrinsics.areEqual((Object) this.q, (Object) c08.q) && Intrinsics.areEqual((Object) this.r, (Object) c08.r) && Intrinsics.areEqual((Object) this.s, (Object) c08.s) && Intrinsics.areEqual(this.t, c08.t) && Intrinsics.areEqual(this.u, c08.u)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean f() {
        return this.p;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int a2 = rd5.a(this.p, rd5.a(this.o, l65.a(this.n, ym4.a(this.m, nl.b(this.l, ym4.a(this.k, nl.b(this.j, this.i.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31);
        int i5 = 0;
        Float f = this.q;
        if (f == null) {
            i = 0;
        } else {
            i = f.hashCode();
        }
        int i6 = (a2 + i) * 31;
        Float f2 = this.r;
        if (f2 == null) {
            i2 = 0;
        } else {
            i2 = f2.hashCode();
        }
        int i7 = (i6 + i2) * 31;
        Float f3 = this.s;
        if (f3 == null) {
            i3 = 0;
        } else {
            i3 = f3.hashCode();
        }
        int i8 = (i7 + i3) * 31;
        Rect[] rectArr = this.t;
        if (rectArr == null) {
            i4 = 0;
        } else {
            i4 = Arrays.hashCode(rectArr);
        }
        int i9 = (i8 + i4) * 31;
        hz1 hz1 = this.u;
        if (hz1 != null) {
            i5 = hz1.hashCode();
        }
        return i9 + i5;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean i() {
        return this.v;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean j() {
        return this.w;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void l(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "operatingRecord");
        if (yde instanceof c08) {
            super.l(yde);
        }
        this.w &= yde.j();
        this.v &= yde.i();
        this.x.addAll(0, yde.m());
    }

    @Override // com.oplus.aiunit.vision.yde
    public final List<yde> m() {
        return this.x;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void n() {
        Rect[] rectArr;
        Number number;
        Integer num;
        Number number2;
        Integer num2;
        Number number3;
        Integer num3;
        Number number4;
        Integer num4;
        Number number5;
        Integer num5;
        List list;
        float[] fArr;
        List list2;
        float[] fArr2;
        List list3;
        super.n();
        ArrayMap<String, Object> d = d();
        int i = d().get(Const.SOFT_LIGHT_TYPE);
        if (i == null) {
            i = -1;
        }
        d.put(Const.SOFT_LIGHT_TYPE, Integer.valueOf(((Number) i).intValue()));
        ArrayMap<String, Object> d2 = d();
        Object obj = d().get(Const.COLOR_TEMPERATURE);
        if (obj == null) {
            obj = Float.valueOf(0.0f);
        }
        d2.put(Const.COLOR_TEMPERATURE, Float.valueOf(((Number) obj).floatValue()));
        ArrayMap<String, Object> d3 = d();
        Object obj2 = d().get(Const.LUX_INDEX);
        if (obj2 == null) {
            obj2 = Float.valueOf(0.0f);
        }
        d3.put(Const.LUX_INDEX, Float.valueOf(((Number) obj2).floatValue()));
        ArrayMap<String, Object> d4 = d();
        Object obj3 = d().get(Const.FILTER_SATURATION);
        if (obj3 == null) {
            obj3 = Float.valueOf(1.0f);
        }
        d4.put(Const.FILTER_SATURATION, Float.valueOf(((Number) obj3).floatValue()));
        ArrayMap<String, Object> d5 = d();
        Object obj4 = d().get(Const.FACE_LIST);
        if (obj4 == null) {
            obj4 = new Rect[0];
        }
        byte[] bArr = null;
        if (obj4 instanceof Rect[]) {
            rectArr = (Rect[]) obj4;
        } else {
            rectArr = null;
        }
        d5.put(Const.FACE_LIST, rectArr);
        Object obj5 = d().get(BasicToneSourceImpl.BASIC_TONE_KEY_MAX_VALUE_IN);
        if (obj5 instanceof Number) {
            number = (Number) obj5;
        } else {
            number = null;
        }
        if (number != null) {
            num = Integer.valueOf(number.intValue());
        } else {
            num = null;
        }
        d().put(BasicToneSourceImpl.BASIC_TONE_KEY_MAX_VALUE_IN, num);
        Object obj6 = d().get(BasicToneSourceImpl.BASIC_TONE_KEY_DITHER_TABLE_WIDTH);
        if (obj6 instanceof Number) {
            number2 = (Number) obj6;
        } else {
            number2 = null;
        }
        if (number2 != null) {
            num2 = Integer.valueOf(number2.intValue());
        } else {
            num2 = null;
        }
        d().put(BasicToneSourceImpl.BASIC_TONE_KEY_DITHER_TABLE_WIDTH, num2);
        Object obj7 = d().get(BasicToneSourceImpl.BASIC_TONE_KEY_DITHER_TABLE_HEIGHT);
        if (obj7 instanceof Number) {
            number3 = (Number) obj7;
        } else {
            number3 = null;
        }
        if (number3 != null) {
            num3 = Integer.valueOf(number3.intValue());
        } else {
            num3 = null;
        }
        d().put(BasicToneSourceImpl.BASIC_TONE_KEY_DITHER_TABLE_HEIGHT, num3);
        Object obj8 = d().get(BasicToneSourceImpl.BASIC_TONE_KEY_VIG_TABLE_WIDTH);
        if (obj8 instanceof Number) {
            number4 = (Number) obj8;
        } else {
            number4 = null;
        }
        if (number4 != null) {
            num4 = Integer.valueOf(number4.intValue());
        } else {
            num4 = null;
        }
        d().put(BasicToneSourceImpl.BASIC_TONE_KEY_VIG_TABLE_WIDTH, num4);
        Object obj9 = d().get(BasicToneSourceImpl.BASIC_TONE_KEY_VIG_TABLE_HEIGHT);
        if (obj9 instanceof Number) {
            number5 = (Number) obj9;
        } else {
            number5 = null;
        }
        if (number5 != null) {
            num5 = Integer.valueOf(number5.intValue());
        } else {
            num5 = null;
        }
        d().put(BasicToneSourceImpl.BASIC_TONE_KEY_VIG_TABLE_HEIGHT, num5);
        Object obj10 = d().get(BasicToneSourceImpl.BASIC_TONE_KEY_DITHER_TABLE);
        if (obj10 instanceof List) {
            list = (List) obj10;
        } else {
            list = null;
        }
        if (list != null) {
            fArr = CollectionsKt.toFloatArray(list);
        } else {
            fArr = null;
        }
        d().put(BasicToneSourceImpl.BASIC_TONE_KEY_DITHER_TABLE, fArr);
        Object obj11 = d().get(BasicToneSourceImpl.BASIC_TONE_KEY_VIG_TABLE);
        if (obj11 instanceof List) {
            list2 = (List) obj11;
        } else {
            list2 = null;
        }
        if (list2 != null) {
            fArr2 = CollectionsKt.toFloatArray(list2);
        } else {
            fArr2 = null;
        }
        d().put(BasicToneSourceImpl.BASIC_TONE_KEY_VIG_TABLE, fArr2);
        Object obj12 = d().get(BasicToneSourceImpl.BASIC_TONE_KEY_LMT_LUT_TABLE);
        if (obj12 instanceof List) {
            list3 = (List) obj12;
        } else {
            list3 = null;
        }
        if (list3 != null) {
            bArr = CollectionsKt.toByteArray(list3);
        }
        d().put(BasicToneSourceImpl.BASIC_TONE_KEY_LMT_LUT_TABLE, bArr);
    }

    public final String toString() {
        return "FilterRecord(name=" + this.i + ", handle=" + this.j + ", value=" + this.k + ", oldName=" + this.l + ", oldValue=" + this.m + ", softLightType=" + this.n + ", shouldCachedForUser=" + this.o + ", isEffect=" + this.p + ", colorTemperature=" + this.q + ", luxIndex=" + this.r + ", filterSaturation=" + this.s + ", faceList=" + Arrays.toString(this.t) + ", basicToneSource=" + this.u + ')';
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public c08(java.lang.String r15, java.lang.String r16, float r17, java.lang.String r18, float r19, int r20, boolean r21, boolean r22, java.lang.Float r23, java.lang.Float r24, java.lang.Float r25, android.graphics.Rect[] r26, com.oplus.aiunit.vision.hz1 r27) {
        /*
        // Method dump skipped, instructions count: 342
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.c08.<init>(java.lang.String, java.lang.String, float, java.lang.String, float, int, boolean, boolean, java.lang.Float, java.lang.Float, java.lang.Float, android.graphics.Rect[], com.oplus.aiunit.vision.hz1):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ c08(java.lang.String r15, java.lang.String r16, float r17, java.lang.String r18, float r19, int r20, boolean r21, java.lang.Float r22, java.lang.Float r23, java.lang.Float r24, android.graphics.Rect[] r25, com.oplus.aiunit.vision.hz1 r26, int r27) {
        /*
            r14 = this;
            r0 = r27
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r1 = r2
            goto L_0x000b
        L_0x000a:
            r1 = r15
        L_0x000b:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0011
            r3 = r2
            goto L_0x0013
        L_0x0011:
            r3 = r16
        L_0x0013:
            r4 = r0 & 4
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r4 == 0) goto L_0x001b
            r4 = r5
            goto L_0x001d
        L_0x001b:
            r4 = r17
        L_0x001d:
            r6 = r0 & 8
            if (r6 == 0) goto L_0x0022
            goto L_0x0024
        L_0x0022:
            r2 = r18
        L_0x0024:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0029
            goto L_0x002b
        L_0x0029:
            r5 = r19
        L_0x002b:
            r6 = r0 & 32
            if (r6 == 0) goto L_0x0031
            r6 = -1
            goto L_0x0033
        L_0x0031:
            r6 = r20
        L_0x0033:
            r7 = r0 & 64
            r8 = 0
            if (r7 == 0) goto L_0x003a
            r7 = r8
            goto L_0x003c
        L_0x003a:
            r7 = r21
        L_0x003c:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x0041
            r8 = 1
        L_0x0041:
            r9 = r0 & 256(0x100, float:3.59E-43)
            r10 = 0
            if (r9 == 0) goto L_0x0048
            r9 = r10
            goto L_0x004a
        L_0x0048:
            r9 = r22
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x0050
            r11 = r10
            goto L_0x0052
        L_0x0050:
            r11 = r23
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            r12 = r10
            goto L_0x005a
        L_0x0058:
            r12 = r24
        L_0x005a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0060
            r13 = r10
            goto L_0x0062
        L_0x0060:
            r13 = r25
        L_0x0062:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L_0x0067
            goto L_0x0069
        L_0x0067:
            r10 = r26
        L_0x0069:
            r15 = r1
            r16 = r3
            r17 = r4
            r18 = r2
            r19 = r5
            r20 = r6
            r21 = r7
            r22 = r8
            r23 = r9
            r24 = r11
            r25 = r12
            r26 = r13
            r27 = r10
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.c08.<init>(java.lang.String, java.lang.String, float, java.lang.String, float, int, boolean, java.lang.Float, java.lang.Float, java.lang.Float, android.graphics.Rect[], com.oplus.aiunit.vision.hz1, int):void");
    }
}
