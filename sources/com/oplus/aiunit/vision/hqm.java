package com.oplus.aiunit.vision;

import android.util.ArrayMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformParam.kt */
/* loaded from: classes9.dex */
public final class hqm extends ypm<i89> {
    public final ri8 c;
    public final String d = "TransformGpuData";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hqm(i89 i89, i89 i892, ri8 ri8) {
        super(i89, i892);
        Intrinsics.checkNotNullParameter(i89, "inputData");
        Intrinsics.checkNotNullParameter(i892, "outputData");
        Intrinsics.checkNotNullParameter(ri8, "gainData");
        this.c = ri8;
    }

    @Override // com.oplus.aiunit.vision.ypm
    public final void a(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        ((ArrayMap) map).put("gainData", this.c);
    }

    @Override // com.oplus.aiunit.vision.ypm, com.oplus.aiunit.vision.gna
    public final String getTag() {
        return this.d;
    }
}
