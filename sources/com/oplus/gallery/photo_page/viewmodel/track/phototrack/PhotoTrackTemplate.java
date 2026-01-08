package com.oplus.gallery.photo_page.viewmodel.track.phototrack;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.hmm;
import com.oplus.gallery.foundation.tracing.template.DcsSingleTrackTemplate;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoTrackTemplate.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/track/phototrack/PhotoTrackTemplate;", "Lcom/oplus/gallery/foundation/tracing/template/DcsSingleTrackTemplate;", "", "", "", "trackMap", "<init>", "(Ljava/util/Map;)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PhotoTrackTemplate extends DcsSingleTrackTemplate {
    public final Map<String, Object> c;

    public PhotoTrackTemplate(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "trackMap");
        this.c = map;
    }

    @Override // com.oplus.gallery.foundation.tracing.template.DcsSingleTrackTemplate, com.oplus.gallery.foundation.tracing.template.SingleTrackTemplate
    public final hmm a(String str, String str2, String str3, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(str, "trackId");
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(str3, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(map, TrackHelper.KEY_ENTRY);
        map.putAll(this.c);
        return super.a(str, str2, str3, map);
    }
}
