package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BeautyModelLoadingTemplate.kt */
/* loaded from: classes10.dex */
public final class wz1 extends hm4 {
    public final String s = "BeautyModelLoadingTemplate";
    public final String t = "BeautySource";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wz1(Context context, uz1 uz1) {
        super(context, uz1, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uz1, "modelConfig");
    }

    @Override // com.oplus.aiunit.vision.rn
    public final String c() {
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.b3d
    public final String m() {
        return this.t;
    }
}
