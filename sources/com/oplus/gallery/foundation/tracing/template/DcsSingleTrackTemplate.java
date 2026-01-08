package com.oplus.gallery.foundation.tracing.template;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.hmm;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DcsSingleTrackTemplate.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/foundation/tracing/template/DcsSingleTrackTemplate;", "Lcom/oplus/gallery/foundation/tracing/template/SingleTrackTemplate;", "", "b", "J", "clientTimeStamp", "<init>", "()V", "libtracing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class DcsSingleTrackTemplate extends SingleTrackTemplate {
    @SerializedName("clientTimeStamp")
    private long b = System.currentTimeMillis();

    @Override // com.oplus.gallery.foundation.tracing.template.SingleTrackTemplate
    public hmm a(String str, String str2, String str3, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(str, "trackId");
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(str3, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(map, TrackHelper.KEY_ENTRY);
        return super.a(str, str2, str3, map);
    }
}
