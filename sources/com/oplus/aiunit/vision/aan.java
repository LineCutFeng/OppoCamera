package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.statistics.NearMeStatistics;
import com.heytap.statistics.event.CustomEvent;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: TrackAdapter.kt */
/* loaded from: classes6.dex */
public final class aan extends elm {
    public final Context c;
    public final j0c d;

    public aan(Context context, j0c j0c) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(j0c, "logger");
        this.c = context;
        this.d = j0c;
    }

    @Override // com.oplus.aiunit.vision.elm
    public final void c() {
        Intrinsics.checkNotNullParameter("10000", "categoryId");
        Intrinsics.checkNotNullParameter("10012", "eventId");
        LinkedHashMap b = b();
        if (b != null) {
            String jSONObject = new JSONObject(b).toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject, "JSONObject(data as Map<*, *>).toString()");
            j0c.b(this.d, "TrackAdapter", lda.b("V1TrackAdapter.track ", flm.b(jSONObject)), null, 12);
            NearMeStatistics.onBaseEvent(this.c, 20214, new CustomEvent("10000", "10012", b()));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<*, *>");
    }
}
