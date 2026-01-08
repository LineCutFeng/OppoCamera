package com.oplus.aiunit.vision;

import com.heytap.nearx.track.NearxTrackHelper;
import com.heytap.nearx.track.TrackContext;
import com.heytap.nearx.track.event.TrackEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StatisticV2.kt */
/* loaded from: classes6.dex */
public final class d8l {
    public static boolean a(j0c j0c, LinkedHashMap linkedHashMap, String str) {
        Intrinsics.checkNotNullParameter(j0c, "logger");
        Intrinsics.checkNotNullParameter(linkedHashMap, "map");
        Intrinsics.checkNotNullParameter(str, "eventId");
        try {
            if (NearxTrackHelper.hasInit) {
                TrackEvent trackEvent = new TrackEvent("", str);
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    trackEvent.add((String) entry.getKey(), (String) entry.getValue());
                }
                trackEvent.commit(TrackContext.Companion.get((long) 20214));
                j0c.i("Statistics-Helper", "统计数据已通过2.0上报", null, new Object[0]);
            }
            return true;
        } catch (Exception unused) {
            return true;
        } catch (Throwable th) {
            return true ^ (th instanceof NoClassDefFoundError);
        }
    }
}
