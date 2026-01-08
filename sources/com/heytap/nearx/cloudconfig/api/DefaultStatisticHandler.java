package com.heytap.nearx.cloudconfig.api;

import android.content.Context;
import com.heytap.nearx.cloudconfig.stat.TrackApi_20246;
import com.heytap.nearx.track.NearxTrackHelper;
import com.heytap.statistics.NearMeStatistics;
import com.heytap.statistics.event.CustomEvent;
import com.oplus.aiunit.vision.glm;
import com.oplus.aiunit.vision.j0c;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultStatisticHandler.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ<\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\tH\u0002J,\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\tH\u0002J4\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\tH\u0002J<\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\tH\u0016R\u0016\u0010\u0011\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/heytap/nearx/cloudconfig/api/DefaultStatisticHandler;", "Lcom/heytap/nearx/cloudconfig/api/StatisticHandler;", "Landroid/content/Context;", "context", "", "appId", "", "categoryId", "eventId", "", "map", "", "reportStatisticV1", "reportStatisticV2", "reportStatisticV3", "", "recordCustomEvent", "isV1Enable", "Z", "isV2Enable", "isV3Enable", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasRemind", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/oplus/aiunit/vision/j0c;", "logger", "Lcom/oplus/aiunit/vision/j0c;", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/j0c;)V", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class DefaultStatisticHandler implements StatisticHandler {
    private final j0c logger;
    private boolean isV1Enable = true;
    private boolean isV2Enable = true;
    private boolean isV3Enable = true;
    private AtomicBoolean hasRemind = new AtomicBoolean(false);

    public DefaultStatisticHandler(Context context, j0c j0c) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(j0c, "logger");
        this.logger = j0c;
    }

    private final boolean reportStatisticV1(Context context, int i, String str, String str2, Map<String, String> map) {
        if (!this.isV1Enable) {
            return false;
        }
        try {
            NearMeStatistics.onBaseEvent(context, i, new CustomEvent(str, str2, map));
        } catch (NoClassDefFoundError unused) {
            this.isV1Enable = false;
            return false;
        } catch (Throwable unused2) {
        }
        return true;
    }

    private final boolean reportStatisticV2(String str, String str2, Map<String, String> map) {
        if (!this.isV2Enable) {
            return false;
        }
        try {
        } catch (NoClassDefFoundError unused) {
            this.isV2Enable = false;
            return false;
        } catch (Throwable unused2) {
        }
        if (!NearxTrackHelper.hasInit) {
            return false;
        }
        TrackApi_20246.NearxTrack obtain = TrackApi_20246.NearxTrack.obtain(str, str2);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            obtain.add(entry.getKey(), entry.getValue());
        }
        obtain.commit();
        return true;
    }

    private final boolean reportStatisticV3(int i, String str, String str2, Map<String, String> map) {
        if (!this.isV3Enable) {
            return false;
        }
        try {
            j0c j0c = this.logger;
            StringBuilder sb = new StringBuilder("统计SDK使用版本V3，统计上报数据为 ");
            long j = (long) i;
            glm.v.getClass();
            sb.append(glm.b.a(j));
            j0c.b(j0c, "Track", sb.toString(), null, 12);
            glm.b.a(j).m(str, str2, map);
            j0c j0c2 = this.logger;
            j0c.b(j0c2, "Track", "统计SDK使用版本V3，统计上报数据为 " + glm.b.a(j), null, 12);
        } catch (NoClassDefFoundError unused) {
            this.isV3Enable = false;
            return false;
        } catch (Throwable unused2) {
        }
        return true;
    }

    @Override // com.heytap.nearx.cloudconfig.api.StatisticHandler
    public void recordCustomEvent(Context context, int i, String str, String str2, Map<String, String> map) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(str, "categoryId");
        Intrinsics.checkParameterIsNotNull(str2, "eventId");
        Intrinsics.checkParameterIsNotNull(map, "map");
        if (reportStatisticV3(i, str, str2, map) || reportStatisticV2(str, str2, map) || reportStatisticV1(context, i, str, str2, map)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            j0c.d(this.logger, "DefaultStatisticHandler", "统计上报库未接入->强烈建议引入统计上报，用以分析各项数据指标。", null, 12);
            if (!this.hasRemind.compareAndSet(false, true)) {
                return;
            }
            if (!this.isV3Enable) {
                j0c.d(this.logger, "DefaultStatisticHandler", "使用统计 V3.0 增加下方依赖即可：\n    implementation 'com.oplus.nearx:track:3.3.5'", null, 12);
            } else if (!this.isV2Enable) {
                j0c.d(this.logger, "DefaultStatisticHandler", "使用统计 V2.0 增加下方依赖即可：\n    implementation 'com.heytap.nearx:track:1.0.8'\n    implementation 'androidx.annotation:annotation:1.1.0'", null, 12);
            } else {
                j0c.d(this.logger, "DefaultStatisticHandler", "使用统计 V1.0 增加下方依赖即可：\n    implementation('com.android.statistics.v2:statistics:5.4.13')", null, 12);
            }
        }
    }
}
