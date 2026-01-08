package com.oplus.aiunit.vision;

import com.heytap.nearx.track.TrackContext;
import com.heytap.nearx.track.event.TrackEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: TrackAdapter.kt */
/* loaded from: classes6.dex */
public final class ban extends elm {
    public final j0c c;

    public ban(j0c j0c) {
        Intrinsics.checkNotNullParameter(j0c, "logger");
        this.c = j0c;
    }

    @Override // com.oplus.aiunit.vision.elm
    public final void c() {
        Intrinsics.checkNotNullParameter("10000", "categoryId");
        Intrinsics.checkNotNullParameter("10012", "eventId");
        LinkedHashMap b = b();
        if (b != null) {
            String jSONObject = new JSONObject(b).toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject, "JSONObject(data as Map<*, *>).toString()");
            j0c.b(this.c, "TrackAdapter", lda.b("V2TrackAdapter.track ", flm.b(jSONObject)), null, 12);
            TrackEvent trackEvent = new TrackEvent("", "10012");
            for (Map.Entry entry : b().entrySet()) {
                trackEvent.add((String) entry.getKey(), (String) entry.getValue());
            }
            trackEvent.commit(TrackContext.Companion.get((long) 20214));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<*, *>");
    }
}
