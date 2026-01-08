package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OperatingRecord.kt */
/* loaded from: classes10.dex */
public class ald extends yde {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ald(ArrayMap arrayMap, String str) {
        super(str, arrayMap, 0.0f, 12);
        Intrinsics.checkNotNullParameter(str, "cmd");
        Intrinsics.checkNotNullParameter(arrayMap, "arguments");
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean j() {
        return false;
    }
}
