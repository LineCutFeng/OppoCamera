package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.channel.client.utils.Constants;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: TrackAdapter.kt */
/* loaded from: classes6.dex */
public final class o15 extends elm {
    public final a8l c;
    public final j0c d;

    public o15(Context context, a8l a8l, j0c j0c) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(a8l, Constants.METHOD_CALLBACK);
        Intrinsics.checkNotNullParameter(j0c, "logger");
        this.c = a8l;
        this.d = j0c;
    }

    @Override // com.oplus.aiunit.vision.elm
    public final void c() {
        Intrinsics.checkNotNullParameter("10000", "categoryId");
        Intrinsics.checkNotNullParameter("10012", "eventId");
        LinkedHashMap linkedHashMap = this.f3750a;
        if (linkedHashMap != null) {
            String jSONObject = new JSONObject(linkedHashMap).toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject, "JSONObject(data as Map<*, *>).toString()");
            j0c.b(this.d, "TrackAdapter", lda.b("CustomTrackAdapter.track ", flm.b(jSONObject)), null, 12);
            this.c.a();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<*, *>");
    }
}
