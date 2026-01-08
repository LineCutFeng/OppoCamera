package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.videoeditor.utils.VideoResolutionType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: IAiFilterInnerStyle.kt */
/* loaded from: classes10.dex */
public final class l2a {
    public static final w1b a(String str, String str2) {
        w1b w1b;
        Intrinsics.checkNotNullParameter(str, "jsonStr");
        Intrinsics.checkNotNullParameter(str2, "type");
        try {
            String jSONObject = new JSONObject(str).getJSONObject(str2).toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
            w1b = (w1b) ydb.c(jSONObject, w1b.class);
        } catch (Exception e) {
            mq1.b("[parseInnerStyleConfig] failed! e=", e, "IAiFilterInnerStyle", null);
            w1b = null;
        }
        kg8.e("IAiFilterInnerStyle", "[parseInnerStyleConfig]:type->".concat(str2), null);
        return w1b;
    }

    public static final Size b(VideoResolutionType videoResolutionType) {
        Intrinsics.checkNotNullParameter(videoResolutionType, "<this>");
        return new Size(videoResolutionType.getWidth(), videoResolutionType.getHeight());
    }
}
