package com.oplus.gallery.foundation.tracing.template;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.hmm;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.znm;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: SingleTrackTemplate.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u00002\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/tracing/template/SingleTrackTemplate;", "Lcom/oplus/aiunit/vision/znm;", "", "", "", "<init>", "()V", "libtracing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class SingleTrackTemplate extends znm<Map<String, Object>> {

    /* renamed from: a  reason: collision with root package name */
    public static final SingleTrackTemplate f13989a = new SingleTrackTemplate();

    public hmm a(String str, String str2, String str3, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(str, "trackId");
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(str3, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(map, TrackHelper.KEY_ENTRY);
        hmm hmm = new hmm(str2, str3, map);
        kom.b.e(Reflection.getOrCreateKotlinClass(SingleTrack.class), str);
        return hmm;
    }
}
