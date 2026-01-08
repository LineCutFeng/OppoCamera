package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SsaQualityScanner.kt */
/* loaded from: classes9.dex */
public final class a6l extends wt1 {
    public final String f = "SsaQualityScanner";
    public final x5l g;
    public final y5l h;

    public a6l(Context context) {
        super(context);
        x5l x5l = new x5l(context);
        this.g = x5l;
        this.h = new y5l(context, x5l);
    }

    @Override // com.oplus.aiunit.vision.io
    public final rxj c() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.io
    public final b3d d() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.io
    public final String f() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.wt1
    public final Map l(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "dataList");
        qxj qxj = qxj.f9206a;
        int i = this.d;
        qxj.getClass();
        Intrinsics.checkNotNullParameter(arrayList, "dataList");
        HashMap hashMap = new HashMap();
        new nxj(i, hashMap, arrayList).a();
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.wt1
    public final void m(HashMap hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "newFeatureMap");
    }
}
