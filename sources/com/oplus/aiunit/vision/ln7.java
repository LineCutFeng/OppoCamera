package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ld5;
import kotlin.jvm.JvmStatic;

/* compiled from: FaceDataHelper.kt */
/* loaded from: classes8.dex */
public final class ln7 {
    @JvmStatic
    public static final void a() {
        kg8.e("FaceDataHelper", "deleteAllRecycledFile", null);
        try {
            ld5.a aVar = new ld5.a();
            aVar.f6623a = 0;
            aVar.b = 6;
            aVar.f = "is_recycled = 1  AND invalid != 1";
            new ld5(aVar).a();
        } catch (Exception e) {
            mq1.b("deleteAllRecycledFile, error: ", e, "FaceDataHelper", null);
        }
    }
}
