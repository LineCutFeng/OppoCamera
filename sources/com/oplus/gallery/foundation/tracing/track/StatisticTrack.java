package com.oplus.gallery.foundation.tracing.track;

import androidx.collection.ArraySet;
import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.hmm;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.ynm;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.tracing.template.SingleTrackTemplate;
import com.oplus.gallery.foundation.tracing.template.StatisticTrackTemplate;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* compiled from: StatisticTrack.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0015\u001a\u00020\u000e\u0012\u0006\u0010\u0016\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aB\t\b\u0016¢\u0006\u0004\b\u0019\u0010\u001bJ\u0010\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0014J\u0012\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004R\u0016\u0010\u0003\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\fR>\u0010\u0011\u001a&\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u000e0\u000e \u000f*\u0012\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u000e0\u000e\u0018\u00010\u00100\r8\u0000X\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/oplus/gallery/foundation/tracing/track/StatisticTrack;", "Lcom/oplus/gallery/foundation/tracing/track/Track;", "Lcom/oplus/gallery/foundation/tracing/template/SingleTrackTemplate;", "template", "Lcom/oplus/gallery/foundation/tracing/track/SingleTrack;", "createTrack", "Lcom/oplus/aiunit/vision/hmm;", "dealPack", FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK, "", "save", "Lcom/oplus/gallery/foundation/tracing/template/StatisticTrackTemplate;", "Lcom/oplus/gallery/foundation/tracing/template/StatisticTrackTemplate;", "", "", "kotlin.jvm.PlatformType", "", "trackIdSet", "Ljava/util/Set;", "getTrackIdSet$libtracing_opporealmeDeviceallDomesticApilevelallRelease", "()Ljava/util/Set;", NotificationCompat.CATEGORY_EVENT, "type", "", "autoSaveWhenLaunch", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/gallery/foundation/tracing/template/StatisticTrackTemplate;Z)V", "()V", "libtracing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nStatisticTrack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatisticTrack.kt\ncom/oplus/gallery/foundation/tracing/track/StatisticTrack\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1603#2,9:78\n1855#2:87\n1856#2:89\n1612#2:90\n1#3:88\n*S KotlinDebug\n*F\n+ 1 StatisticTrack.kt\ncom/oplus/gallery/foundation/tracing/track/StatisticTrack\n*L\n60#1:78,9\n60#1:87\n60#1:89\n60#1:90\n60#1:88\n*E\n"})
/* loaded from: classes9.dex */
public final class StatisticTrack extends Track {
    @SerializedName("template")
    private StatisticTrackTemplate template;
    @SerializedName("trackIdSet")
    private final Set<String> trackIdSet;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public StatisticTrack(java.lang.String r1, java.lang.String r2, com.oplus.gallery.foundation.tracing.template.StatisticTrackTemplate r3, boolean r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
        /*
            r0 = this;
            r6 = r5 & 4
            if (r6 == 0) goto L_0x0008
            com.oplus.gallery.foundation.tracing.template.StatisticTrackTemplate r3 = com.oplus.gallery.foundation.tracing.template.StatisticTrackTemplate.f13990a
            com.oplus.gallery.foundation.tracing.template.StatisticTrackTemplate r3 = com.oplus.gallery.foundation.tracing.template.StatisticTrackTemplate.f13990a
        L_0x0008:
            r5 = r5 & 8
            if (r5 == 0) goto L_0x000d
            r4 = 1
        L_0x000d:
            r0.<init>(r1, r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.tracing.track.StatisticTrack.<init>(java.lang.String, java.lang.String, com.oplus.gallery.foundation.tracing.template.StatisticTrackTemplate, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static SingleTrack createTrack$default(StatisticTrack statisticTrack, SingleTrackTemplate singleTrackTemplate, int i, Object obj) {
        if ((i & 1) != 0) {
            SingleTrackTemplate singleTrackTemplate2 = SingleTrackTemplate.f13989a;
            singleTrackTemplate = SingleTrackTemplate.f13989a;
        }
        return statisticTrack.createTrack(singleTrackTemplate);
    }

    public static /* synthetic */ void save$default(StatisticTrack statisticTrack, SingleTrack singleTrack, int i, Object obj) {
        if ((i & 1) != 0) {
            singleTrack = null;
        }
        statisticTrack.save(singleTrack);
    }

    public final SingleTrack createTrack(SingleTrackTemplate singleTrackTemplate) {
        Intrinsics.checkNotNullParameter(singleTrackTemplate, "template");
        SingleTrack c = ynm.c(kom.b, getEvent(), getType(), singleTrackTemplate, true, null, 16);
        c.setParentTrackId$libtracing_opporealmeDeviceallDomesticApilevelallRelease(getTrackId());
        this.trackIdSet.add(c.getTrackId());
        return c;
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r6v0 java.lang.Object), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (r3v4 java.lang.Object)] */
    @Override // com.oplus.gallery.foundation.tracing.track.Track
    public hmm dealPack() {
        hmm hmm;
        Set<String> set = this.trackIdSet;
        Intrinsics.checkNotNull(set);
        ArrayList arrayList = new ArrayList();
        for (String str : set) {
            ynm ynm = kom.b;
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(SingleTrack.class);
            Intrinsics.checkNotNull(str);
            SingleTrack singleTrack = (SingleTrack) ynm.d(orCreateKotlinClass, str);
            if (singleTrack != null) {
                hmm = singleTrack.pack$libtracing_opporealmeDeviceallDomesticApilevelallRelease();
            } else {
                hmm = null;
            }
            if (hmm != null) {
                arrayList.add(hmm);
            }
        }
        this.trackIdSet.clear();
        StatisticTrackTemplate statisticTrackTemplate = this.template;
        String trackId = getTrackId();
        String type = getType();
        String event = getEvent();
        statisticTrackTemplate.getClass();
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(arrayList, TrackHelper.KEY_ENTRY);
        hmm hmm2 = new hmm(type, event, new HashMap());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            for (Map.Entry<String, Object> entry : ((hmm) it.next()).c.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                Map<String, Object> map = hmm2.c;
                Object obj = map.get(key);
                if (obj != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(obj);
                    sb.append(FileHighlighter.PARAMS_DIVIDER);
                    sb.append(value);
                    map.put(key, sb.toString());
                } else {
                    map.put(key, value);
                }
            }
        }
        kom.b.e(Reflection.getOrCreateKotlinClass(StatisticTrack.class), trackId);
        return hmm2;
    }

    public final Set<String> getTrackIdSet$libtracing_opporealmeDeviceallDomesticApilevelallRelease() {
        return this.trackIdSet;
    }

    public final void save(SingleTrack singleTrack) {
        boolean z;
        if (singleTrack != null) {
            this.trackIdSet.add(singleTrack.getTrackId());
        }
        this.template.getClass();
        Intrinsics.checkNotNullParameter(this, "statisticTrack");
        if (getTrackIdSet$libtracing_opporealmeDeviceallDomesticApilevelallRelease().size() % 100 == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kom.f6412a.getClass();
            kom.a(this);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public StatisticTrack(String str, String str2, StatisticTrackTemplate statisticTrackTemplate, boolean z) {
        super(str, str2, str, z);
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(statisticTrackTemplate, "template");
        this.template = statisticTrackTemplate;
        this.trackIdSet = Collections.synchronizedSet(new ArraySet());
    }

    public StatisticTrack() {
        this(Track.NONE_EVENT, Track.NONE_TYPE, null, false, 12, null);
    }
}
