package com.oplus.aiunit.vision;

import android.util.ArrayMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveChangeCoverCorrectUriTask.kt */
/* loaded from: classes10.dex */
public final class mwd extends jv1 {
    public final String b = "OliveChangeCoverCorrectUriTask";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mwd(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        ArrayMap<String, Object> arrayMap = this.f6060a.f6685a;
        arrayMap.put("KEY_TEMP_FILE_URI", arrayMap.get("KEY_RESULT_URI"));
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
