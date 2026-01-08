package com.oplus.gallery.foundation.tracing.track;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.hmm;
import com.oplus.aiunit.vision.kom;
import com.oplus.gallery.foundation.tracing.template.SingleTrackTemplate;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: SingleTrack.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010!\u001a\u00020\u0004\u0012\u0006\u0010\"\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&B\t\b\u0016¢\u0006\u0004\b%\u0010'J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u001c\u0010\f\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\nJ\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\bR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bRH\u0010\u001e\u001a6\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u00040\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0006 \u001d*\u001a\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u00040\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\n0\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fRH\u0010 \u001a6\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u00040\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0006 \u001d*\u001a\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u00040\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\n0\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010\u001f¨\u0006("}, d2 = {"Lcom/oplus/gallery/foundation/tracing/track/SingleTrack;", "Lcom/oplus/gallery/foundation/tracing/track/Track;", "Lcom/oplus/aiunit/vision/hmm;", "dealPack", "", "key", "", "value", "", "putProperty", "", "tracks", "putProperties", "putItemTimeCostStart", "putItemTimeCostEnd", "", "increase", "putItemCountIncrease", "save", "Lcom/oplus/gallery/foundation/tracing/template/SingleTrackTemplate;", "template", "Lcom/oplus/gallery/foundation/tracing/template/SingleTrackTemplate;", "parentTrackId", "Ljava/lang/String;", "getParentTrackId$libtracing_opporealmeDeviceallDomesticApilevelallRelease", "()Ljava/lang/String;", "setParentTrackId$libtracing_opporealmeDeviceallDomesticApilevelallRelease", "(Ljava/lang/String;)V", "", "kotlin.jvm.PlatformType", "trackItems", "Ljava/util/Map;", "tmpItems", NotificationCompat.CATEGORY_EVENT, "type", "", "autoSaveWhenLaunch", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/gallery/foundation/tracing/template/SingleTrackTemplate;Z)V", "()V", "libtracing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class SingleTrack extends Track {
    @SerializedName("parentTrackId")
    private String parentTrackId;
    @SerializedName("template")
    private SingleTrackTemplate template;
    @SerializedName("tmpItems")
    private final Map<String, Object> tmpItems;
    @SerializedName("trackItems")
    private final Map<String, Object> trackItems;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SingleTrack(java.lang.String r1, java.lang.String r2, com.oplus.gallery.foundation.tracing.template.SingleTrackTemplate r3, boolean r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.tracing.track.SingleTrack.<init>(java.lang.String, java.lang.String, com.oplus.gallery.foundation.tracing.template.SingleTrackTemplate, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static /* synthetic */ void putItemCountIncrease$default(SingleTrack singleTrack, String str, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = 1;
            }
            singleTrack.putItemCountIncrease(str, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: putItemCountIncrease");
    }

    @Override // com.oplus.gallery.foundation.tracing.track.Track
    public hmm dealPack() {
        SingleTrackTemplate singleTrackTemplate = this.template;
        String trackId = getTrackId();
        String type = getType();
        String event = getEvent();
        Map<String, Object> map = this.trackItems;
        Intrinsics.checkNotNullExpressionValue(map, "trackItems");
        return singleTrackTemplate.a(trackId, type, event, map);
    }

    public final String getParentTrackId$libtracing_opporealmeDeviceallDomesticApilevelallRelease() {
        return this.parentTrackId;
    }

    public final void putItemCountIncrease(String str, int i) {
        Integer num;
        int i2;
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = this.trackItems.get(str);
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = 0;
        }
        Map<String, Object> map = this.trackItems;
        Intrinsics.checkNotNullExpressionValue(map, "trackItems");
        map.put(str, String.valueOf(i2 + i));
    }

    public final void putItemTimeCostEnd(String str) {
        Long l;
        Intrinsics.checkNotNullParameter(str, "key");
        Object remove = this.tmpItems.remove(str);
        if (remove instanceof Long) {
            l = (Long) remove;
        } else {
            l = null;
        }
        if (l != null) {
            long longValue = l.longValue();
            Map<String, Object> map = this.trackItems;
            Intrinsics.checkNotNullExpressionValue(map, "trackItems");
            map.put(str, String.valueOf(System.currentTimeMillis() - longValue));
        }
    }

    public final void putItemTimeCostStart(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        Map<String, Object> map = this.tmpItems;
        Intrinsics.checkNotNullExpressionValue(map, "tmpItems");
        map.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    public final void putProperties(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "tracks");
        this.trackItems.putAll(map);
    }

    public final void putProperty(String str, Object obj) {
        Intrinsics.checkNotNullParameter(str, "key");
        Map<String, Object> map = this.trackItems;
        Intrinsics.checkNotNullExpressionValue(map, "trackItems");
        map.put(str, obj);
    }

    public final void save() {
        setComplete$libtracing_opporealmeDeviceallDomesticApilevelallRelease(true);
        String str = this.parentTrackId;
        if (str != null) {
            StatisticTrack statisticTrack = (StatisticTrack) kom.b.d(Reflection.getOrCreateKotlinClass(StatisticTrack.class), str);
            if (statisticTrack != null) {
                statisticTrack.save(this);
                return;
            }
            return;
        }
        kom.f6412a.getClass();
        kom.a(this);
    }

    public final void setParentTrackId$libtracing_opporealmeDeviceallDomesticApilevelallRelease(String str) {
        this.parentTrackId = str;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SingleTrack(String str, String str2, SingleTrackTemplate singleTrackTemplate, boolean z) {
        super(str, str2, null, z, 4, null);
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(singleTrackTemplate, "template");
        this.template = singleTrackTemplate;
        this.trackItems = Collections.synchronizedMap(new HashMap());
        this.tmpItems = Collections.synchronizedMap(new HashMap());
    }

    public SingleTrack() {
        this(Track.NONE_EVENT, Track.NONE_TYPE, null, false, 12, null);
    }
}
