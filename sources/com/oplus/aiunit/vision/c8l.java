package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.statistics.NearMeStatistics;
import com.heytap.statistics.event.CustomEvent;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StatisticV1.kt */
/* loaded from: classes6.dex */
public final class c8l {
    public static boolean a(Context context, j0c j0c, LinkedHashMap linkedHashMap, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(j0c, "logger");
        Intrinsics.checkNotNullParameter(linkedHashMap, "map");
        Intrinsics.checkNotNullParameter(str, "eventId");
        try {
            NearMeStatistics.onBaseEvent(context, 20214, new CustomEvent("10000", str, linkedHashMap));
            j0c.i("Statistics-Helper", "统计数据已通过1.0上报", null, new Object[0]);
            return true;
        } catch (Exception unused) {
            return true;
        } catch (Throwable th) {
            return true ^ (th instanceof NoClassDefFoundError);
        }
    }
}
