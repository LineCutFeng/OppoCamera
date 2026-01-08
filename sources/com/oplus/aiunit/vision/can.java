package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.glm;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: TrackAdapter.kt */
/* loaded from: classes6.dex */
public final class can extends elm {
    public final j0c c;

    public can(j0c j0c) {
        Intrinsics.checkNotNullParameter(j0c, "logger");
        this.c = j0c;
    }

    @Override // com.oplus.aiunit.vision.elm
    public final void c() {
        Intrinsics.checkNotNullParameter("10000", "categoryId");
        Intrinsics.checkNotNullParameter("10012", "eventId");
        LinkedHashMap linkedHashMap = this.f3750a;
        if (linkedHashMap != null) {
            String jSONObject = new JSONObject(linkedHashMap).toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject, "JSONObject(data as Map<*, *>).toString()");
            j0c.b(this.c, "TrackAdapter", lda.b("V3TrackAdapter.track ", flm.b(jSONObject)), null, 12);
            if (!elm.b) {
                elm.b = true;
                glm.c cVar = new glm.c(new glm.c.a("1394", "0wKbHszzCGRdLqB4s1oIQzKEjpKCOqyr"));
                glm.v.getClass();
                glm.b.a(20214).k(cVar);
            }
            glm.v.getClass();
            glm.b.a((long) 20214).n(new JSONObject(linkedHashMap), "10000", "10012");
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<*, *>");
    }
}
