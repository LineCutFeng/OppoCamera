package com.oplus.aiunit.vision;

import android.util.ArrayMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransformParam.kt */
@SourceDebugExtension({"SMAP\nTransformParam.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformParam.kt\ncom/oplus/gallery/foundation/hdrtransform/data/TransformParam\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,232:1\n1#2:233\n*E\n"})
/* loaded from: classes9.dex */
public final class rqm implements gna {

    /* renamed from: a  reason: collision with root package name */
    public final ypm<?> f9584a;
    public final int b;
    public final int c;
    public final float d;
    public final int e;
    public final float f;
    public final int[] g;
    public final int[] h;
    public final Integer i;
    public final Float j;
    public final float[] k;
    public final float[] l;
    public final String m = "TransformParam";

    public rqm(ypm<?> ypm, int i, int i2, float f, int i3, float f2, int[] iArr, int[] iArr2, Integer num, Float f3, float[] fArr, float[] fArr2) {
        Intrinsics.checkNotNullParameter(ypm, "transformData");
        this.f9584a = ypm;
        this.b = i;
        this.c = i2;
        this.d = f;
        this.e = i3;
        this.f = f2;
        this.g = iArr;
        this.h = iArr2;
        this.i = num;
        this.j = f3;
        this.k = fArr;
        this.l = fArr2;
    }

    public final ypm<?> a() {
        return this.f9584a;
    }

    @Override // com.oplus.aiunit.vision.gna
    public final String getTag() {
        return this.m;
    }

    public final String toString() {
        Integer num;
        StringBuilder sb = new StringBuilder();
        sb.append(this.m);
        sb.append('(');
        ArrayMap arrayMap = new ArrayMap();
        Intrinsics.checkNotNullParameter(arrayMap, "map");
        arrayMap.put("cameraMode", Integer.valueOf(this.b));
        arrayMap.put("luxIndex", Integer.valueOf(this.c));
        arrayMap.put("faceLumaRatio", Float.valueOf(this.d));
        arrayMap.put("faceNum", Integer.valueOf(this.e));
        Integer num2 = null;
        int[] iArr = this.g;
        if (iArr != null) {
            num = Integer.valueOf(iArr.length);
        } else {
            num = null;
        }
        arrayMap.put("hlgGammaArray", num);
        int[] iArr2 = this.h;
        if (iArr2 != null) {
            num2 = Integer.valueOf(iArr2.length);
        }
        arrayMap.put("srgbGammaArray", num2);
        arrayMap.put("sharpenRadius", this.i);
        arrayMap.put("sharpenSigma", this.j);
        arrayMap.put("ccmData", this.k);
        arrayMap.put("imageCeoff", this.l);
        return q15.a(sb, CollectionsKt___CollectionsKt.joinToString$default(arrayMap.entrySet(), null, null, null, 0, null, null, 63, null), ')');
    }
}
