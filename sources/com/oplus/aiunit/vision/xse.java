package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OperatingRecord.kt */
/* loaded from: classes10.dex */
public class xse extends yde {
    public final boolean i = true;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xse(String str, ArrayMap<String, Object> arrayMap, float f) {
        super(str, arrayMap, f, 8);
        Intrinsics.checkNotNullParameter(str, "cmd");
        Intrinsics.checkNotNullParameter(arrayMap, "arguments");
    }

    @Override // com.oplus.aiunit.vision.yde
    public boolean j() {
        return this.i;
    }
}
