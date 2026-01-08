package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.editingvvm.transform.Ratio;
import com.oplus.gallery.photoeditor.editingvvm.transform.RotateOrientation;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.transform.Const;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransformRecord.kt */
@SourceDebugExtension({"SMAP\nTransformRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/TransformRecord\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,457:1\n22#2:458\n1#3:459\n13309#4:460\n13309#4,2:461\n13310#4:463\n478#5,7:464\n*S KotlinDebug\n*F\n+ 1 TransformRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/TransformRecord\n*L\n95#1:458\n200#1:460\n201#1:461,2\n200#1:463\n214#1:464,7\n*E\n"})
/* loaded from: classes10.dex */
public final class tqm extends uz5 {
    public static final Pair<gpa<? extends Serializable>, String[]>[] C = {TuplesKt.to(new ks5(), new String[]{"key_transform_matrix", "key_transform_base_matrix"}), TuplesKt.to(new m38(), new String[]{Const.TRANSFORM_KEY_VIEWPORT_WIDTH, Const.TRANSFORM_KEY_VIEWPORT_HEIGHT, "ruleAngle", "horizontalTilt", "verticalTilt"})};
    public boolean A;
    public final ArrayList B;
    public final Matrix i;
    public final List<Float> j;
    public final List<Float> k;
    public final int l;
    public final int m;
    public final RotateOrientation n;
    public final int o;
    public final boolean p;
    public final boolean q;
    public final Ratio r;
    public final int s;
    public final boolean t;
    public final int u;
    public final boolean v;
    public final boolean w;
    public final AxisAngleTransform x;
    public final Matrix y;
    public boolean z;

    /* compiled from: TransformRecord.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10477a;

        static {
            int[] iArr = new int[Ratio.values().length];
            try {
                iArr[Ratio.RATIO_FREE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Ratio.RATIO_ORIGINAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10477a = iArr;
        }
    }

    /* compiled from: TransformRecord.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;
        final /* synthetic */ String $key;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Throwable th) {
            super(0);
            this.$key = str;
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[standardize] error in convert argument: " + this.$key + ", error: " + this.$it;
        }
    }

    public tqm() {
        this(null, null, null, 0, 0, null, 0, false, null, 0, 0, false, null, null, 131071);
    }

    @Override // com.oplus.aiunit.vision.yde
    public final Map<String, Object> a(List<AvEffect.n> list) {
        boolean z;
        ArrayMap<String, Object> d = d();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : d.entrySet()) {
            String key = entry.getKey();
            if (Intrinsics.areEqual(key, "key_transform_matrix") || Intrinsics.areEqual(key, "key_transform_clip_rect") || Intrinsics.areEqual(key, "key_transform_display_bounds") || Intrinsics.areEqual(key, Const.TRANSFORM_KEY_VIEWPORT_WIDTH) || Intrinsics.areEqual(key, Const.TRANSFORM_KEY_VIEWPORT_HEIGHT) || Intrinsics.areEqual(key, Constants.GLOBAL_KEY_EXECUTE_COMMAND)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Map<String, Object> mutableMap = MapsKt.toMutableMap(linkedHashMap);
        yde.c("key_transform_clip_rect", mutableMap);
        yde.c("key_transform_display_bounds", mutableMap);
        return mutableMap;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean i() {
        return this.A;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean j() {
        return this.z;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void l(yde yde) {
        List<yde> list;
        Intrinsics.checkNotNullParameter(yde, "operatingRecord");
        this.z &= yde.j();
        this.A &= yde.i();
        boolean z = yde instanceof tqm;
        ArrayList arrayList = this.B;
        if (z) {
            arrayList.clear();
            list = yde.m();
        } else if (yde instanceof eva) {
            this.A = false;
            list = yde.m();
        } else {
            list = yde.m();
        }
        arrayList.addAll(0, list);
    }

    @Override // com.oplus.aiunit.vision.yde
    public final List<yde> m() {
        return this.B;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void n() {
        Object obj;
        super.n();
        Pair<gpa<? extends Serializable>, String[]>[] pairArr = C;
        for (Pair<gpa<? extends Serializable>, String[]> pair : pairArr) {
            String[] second = pair.getSecond();
            for (String str : second) {
                try {
                    Result.Companion companion = Result.Companion;
                    d().put(str, pair.getFirst().convert(d().get(str)));
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r9 = Result.m102exceptionOrNullimpl(obj);
                if (r9 != null) {
                    kg8.s("OperatingRecord", 3, null, new b(str, r9), 4);
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Parametric(ruleAngle: ");
        int i = this.o;
        sb.append(i);
        sb.append(",\nruleAngleSwitch: ");
        sb.append(this.p);
        sb.append(", \nhorizontalTilt:");
        sb.append(this.s);
        sb.append(",\nhorizontalSwitch:");
        sb.append(this.t);
        sb.append(",\nverticalTilt:");
        sb.append(this.u);
        sb.append(",\nverticalTiltSwitch:");
        sb.append(this.v);
        sb.append(",\nmatrix=");
        sb.append(this.i);
        sb.append(", \nimageRect = ");
        sb.append(this.k);
        sb.append(" clipRect=");
        sb.append(this.j);
        sb.append(", \nviewportWidth=");
        sb.append(this.l);
        sb.append(", viewportHeight=");
        sb.append(this.m);
        sb.append(", \nrotate=");
        sb.append(this.n);
        sb.append(", ruleAngle=");
        sb.append(i);
        sb.append(", isHorizontalMirror=");
        sb.append(this.q);
        sb.append(", ratio=");
        sb.append(this.r);
        sb.append("), isModifiable=");
        return lg2.c(sb, this.A, '\n');
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ tqm(com.oplus.gallery.foundation.opengl.transform.Matrix r21, java.util.List r22, java.util.List r23, int r24, int r25, com.oplus.gallery.photoeditor.editingvvm.transform.RotateOrientation r26, int r27, boolean r28, com.oplus.gallery.photoeditor.editingvvm.transform.Ratio r29, int r30, int r31, boolean r32, com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform r33, com.oplus.gallery.foundation.opengl.transform.Matrix r34, int r35) {
        /*
            r20 = this;
            r0 = r35
            r1 = r0 & 1
            if (r1 == 0) goto L_0x000d
            com.oplus.gallery.foundation.opengl.transform.Matrix r1 = new com.oplus.gallery.foundation.opengl.transform.Matrix
            r1.<init>()
            r3 = r1
            goto L_0x000f
        L_0x000d:
            r3 = r21
        L_0x000f:
            r1 = r0 & 2
            if (r1 == 0) goto L_0x0019
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r4 = r1
            goto L_0x001b
        L_0x0019:
            r4 = r22
        L_0x001b:
            r1 = r0 & 4
            if (r1 == 0) goto L_0x0025
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r5 = r1
            goto L_0x0027
        L_0x0025:
            r5 = r23
        L_0x0027:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x002d
            r6 = 0
            goto L_0x002f
        L_0x002d:
            r6 = r24
        L_0x002f:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0035
            r7 = 0
            goto L_0x0037
        L_0x0035:
            r7 = r25
        L_0x0037:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x003f
            com.oplus.gallery.photoeditor.editingvvm.transform.RotateOrientation r1 = com.oplus.gallery.photoeditor.editingvvm.transform.RotateOrientation.ROTATE_TOP
            r8 = r1
            goto L_0x0041
        L_0x003f:
            r8 = r26
        L_0x0041:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0047
            r9 = 0
            goto L_0x0049
        L_0x0047:
            r9 = r27
        L_0x0049:
            r1 = r0 & 128(0x80, float:1.8E-43)
            r10 = 1
            if (r1 == 0) goto L_0x0050
            r1 = r10
            goto L_0x0051
        L_0x0050:
            r1 = 0
        L_0x0051:
            r11 = r0 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x0057
            r11 = 0
            goto L_0x0059
        L_0x0057:
            r11 = r28
        L_0x0059:
            r12 = r0 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L_0x0060
            com.oplus.gallery.photoeditor.editingvvm.transform.Ratio r12 = com.oplus.gallery.photoeditor.editingvvm.transform.Ratio.RATIO_FREE
            goto L_0x0062
        L_0x0060:
            r12 = r29
        L_0x0062:
            r13 = r0 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L_0x0068
            r13 = 0
            goto L_0x006a
        L_0x0068:
            r13 = r30
        L_0x006a:
            r14 = r0 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L_0x0070
            r14 = r10
            goto L_0x0071
        L_0x0070:
            r14 = 0
        L_0x0071:
            r15 = r0 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L_0x0077
            r15 = 0
            goto L_0x0079
        L_0x0077:
            r15 = r31
        L_0x0079:
            r2 = r0 & 8192(0x2000, float:1.148E-41)
            if (r2 == 0) goto L_0x0080
            r16 = r10
            goto L_0x0082
        L_0x0080:
            r16 = 0
        L_0x0082:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0089
            r17 = 0
            goto L_0x008b
        L_0x0089:
            r17 = r32
        L_0x008b:
            r2 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 & r0
            if (r2 == 0) goto L_0x0095
            r2 = 0
            r18 = r2
            goto L_0x0097
        L_0x0095:
            r18 = r33
        L_0x0097:
            r2 = 65536(0x10000, float:9.1835E-41)
            r0 = r0 & r2
            if (r0 == 0) goto L_0x009f
            r19 = r3
            goto L_0x00a1
        L_0x009f:
            r19 = r34
        L_0x00a1:
            r2 = r20
            r10 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tqm.<init>(com.oplus.gallery.foundation.opengl.transform.Matrix, java.util.List, java.util.List, int, int, com.oplus.gallery.photoeditor.editingvvm.transform.RotateOrientation, int, boolean, com.oplus.gallery.photoeditor.editingvvm.transform.Ratio, int, int, boolean, com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform, com.oplus.gallery.foundation.opengl.transform.Matrix, int):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public tqm(com.oplus.gallery.foundation.opengl.transform.Matrix r15, java.util.List<java.lang.Float> r16, java.util.List<java.lang.Float> r17, int r18, int r19, com.oplus.gallery.photoeditor.editingvvm.transform.RotateOrientation r20, int r21, boolean r22, boolean r23, com.oplus.gallery.photoeditor.editingvvm.transform.Ratio r24, int r25, boolean r26, int r27, boolean r28, boolean r29, com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform r30, com.oplus.gallery.foundation.opengl.transform.Matrix r31) {
        /*
        // Method dump skipped, instructions count: 355
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tqm.<init>(com.oplus.gallery.foundation.opengl.transform.Matrix, java.util.List, java.util.List, int, int, com.oplus.gallery.photoeditor.editingvvm.transform.RotateOrientation, int, boolean, boolean, com.oplus.gallery.photoeditor.editingvvm.transform.Ratio, int, boolean, int, boolean, boolean, com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform, com.oplus.gallery.foundation.opengl.transform.Matrix):void");
    }
}
