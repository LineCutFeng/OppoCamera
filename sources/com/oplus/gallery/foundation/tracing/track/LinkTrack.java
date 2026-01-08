package com.oplus.gallery.foundation.tracing.track;

import androidx.core.app.NotificationCompat;
import com.oplus.gallery.foundation.tracing.template.SingleTrackTemplate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LinkTrack.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/foundation/tracing/track/LinkTrack;", "Lcom/oplus/gallery/foundation/tracing/track/SingleTrack;", "()V", NotificationCompat.CATEGORY_EVENT, "", "type", "template", "Lcom/oplus/gallery/foundation/tracing/template/SingleTrackTemplate;", "autoSaveWhenLaunch", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/gallery/foundation/tracing/template/SingleTrackTemplate;Z)V", "libtracing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class LinkTrack extends SingleTrack {
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public LinkTrack(java.lang.String r1, java.lang.String r2, com.oplus.gallery.foundation.tracing.template.SingleTrackTemplate r3, boolean r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
        /*
            r0 = this;
            r6 = r5 & 4
            if (r6 == 0) goto L_0x0008
            com.oplus.gallery.foundation.tracing.template.SingleTrackTemplate r3 = com.oplus.gallery.foundation.tracing.template.SingleTrackTemplate.f13989a
            com.oplus.gallery.foundation.tracing.template.SingleTrackTemplate r3 = com.oplus.gallery.foundation.tracing.template.SingleTrackTemplate.f13989a
        L_0x0008:
            r5 = r5 & 8
            if (r5 == 0) goto L_0x000d
            r4 = 0
        L_0x000d:
            r0.<init>(r1, r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.tracing.track.LinkTrack.<init>(java.lang.String, java.lang.String, com.oplus.gallery.foundation.tracing.template.SingleTrackTemplate, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public LinkTrack(String str, String str2, SingleTrackTemplate singleTrackTemplate, boolean z) {
        super(str, str2, singleTrackTemplate, z);
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(singleTrackTemplate, "template");
    }

    public LinkTrack() {
        this(Track.NONE_EVENT, Track.NONE_TYPE, null, false, 12, null);
    }
}
