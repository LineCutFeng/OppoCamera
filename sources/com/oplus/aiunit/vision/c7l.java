package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.glm;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: StatExceptionHandler.kt */
/* loaded from: classes11.dex */
public final class c7l extends lc {
    @Override // com.oplus.aiunit.vision.lc
    public final boolean h(yc7 yc7) {
        Intrinsics.checkParameterIsNotNull(yc7, Downloads.Impl.COLUMN_APP_DATA);
        glm.b bVar = glm.v;
        long j = yc7.moduleId;
        bVar.getClass();
        glm a2 = glm.b.a(j);
        JSONObject jSONObject = new JSONObject();
        hnm.c(yc7, jSONObject);
        a2.n(jSONObject, "$preset_event", "$app_crash");
        i0c i0c = tmm.f10424a;
        i0c.b(i0c, "TrackCrash", "recordException----->" + yc7.exception, null, 12);
        return true;
    }
}
