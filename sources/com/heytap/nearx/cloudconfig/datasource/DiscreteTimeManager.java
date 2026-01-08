package com.heytap.nearx.cloudconfig.datasource;

import android.text.TextUtils;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.basekit.sp.SPUtils;
import com.oplus.aiunit.vision.j0c;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: DiscreteTimeManager.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000  2\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0016\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006J\u0006\u0010\u0011\u001a\u00020\u0010J\u0006\u0010\u0012\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\u0002J\u001e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/DiscreteTimeManager;", "", "", "lastCheckUpdateTime", "", "updateLastCheckUpdateTime", "", "timeParams", "updateIntervalTimeParams", "", "analyzeParams", "lastCheckUpdateTimeKey", "updateLastCheckUpdateTimeWithSP", "intervalParamsKey", "partingProductMinutes", "updateIntervalTimeParamsWithSP", "", "enableRandomTimeRequest", "isAllowRequestWithLimit", "getDiscreteTime", "initProductTimeParams", "Lcom/heytap/nearx/cloudconfig/datasource/IntervalTimeParams;", "intervalTimeParams", "Lcom/heytap/nearx/cloudconfig/datasource/IntervalTimeParams;", "J", "Lcom/oplus/aiunit/vision/j0c;", "logger", "Lcom/oplus/aiunit/vision/j0c;", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfigCtrl", "<init>", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;)V", "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class DiscreteTimeManager {
    private static final String BLANK_INTERVAL_PARAMETER = "0,0,0,0,0,0";
    private static final String DEFAULT_INTERVAL_PARAMETER = "1,1440,2880,10080,3,10";
    private static final String TAG_DELAY = "Delay";
    private static final int discreteTimeParamsSize = 6;
    private IntervalTimeParams intervalTimeParams = new IntervalTimeParams(0, 0, 0, 0, 0, 31, null);
    private long lastCheckUpdateTime;
    private final j0c logger;
    public static final Companion Companion = new Companion(null);
    private static final List<Long> BLANK_INTERVAL_PARAMETER_LIST = CollectionsKt.listOf((Object[]) new Long[]{0L, 0L, 0L, 0L, 0L, 0L});

    /* compiled from: DiscreteTimeManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bXT¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/DiscreteTimeManager$Companion;", "", "()V", "BLANK_INTERVAL_PARAMETER", "", "BLANK_INTERVAL_PARAMETER_LIST", "", "", "DEFAULT_INTERVAL_PARAMETER", "TAG_DELAY", "discreteTimeParamsSize", "", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DiscreteTimeManager(CloudConfigCtrl cloudConfigCtrl) {
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfigCtrl");
        this.logger = cloudConfigCtrl.getLogger();
    }

    private final List<Long> analyzeParams(String str) {
        try {
            List list = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null);
            if (list.size() != 6) {
                j0c.b(this.logger, TAG_DELAY, "服务端设置未配置离散参数或格式不正确", null, 12);
                return BLANK_INTERVAL_PARAMETER_LIST;
            }
            long j = (long) 60;
            long j2 = (long) 1000;
            return CollectionsKt.listOf((Object[]) new Long[]{Long.valueOf(Long.parseLong((String) list.get(0))), Long.valueOf(RangesKt.i(new LongRange(Long.parseLong((String) list.get(1)) * j * j2, Long.parseLong((String) list.get(2)) * j * j2), Random.Default)), Long.valueOf(Long.parseLong((String) list.get(3)) * j * j2), Long.valueOf(Long.parseLong((String) list.get(4)) * j * j2), Long.valueOf(Long.parseLong((String) list.get(5)) * j * j2)});
        } catch (Exception unused) {
            j0c.b(this.logger, TAG_DELAY, "服务端设置未配置离散参数或格式不正确", null, 12);
            return BLANK_INTERVAL_PARAMETER_LIST;
        }
    }

    private final void updateIntervalTimeParams(String str) {
        IntervalTimeParams intervalTimeParams = new IntervalTimeParams(0, 0, 0, 0, 0, 31, null);
        List<Long> analyzeParams = analyzeParams(str);
        intervalTimeParams.setDecentralizedSwitch(analyzeParams.get(0).longValue());
        intervalTimeParams.setIntervalRandom(analyzeParams.get(1).longValue());
        intervalTimeParams.setMaxInterval(analyzeParams.get(2).longValue());
        intervalTimeParams.setDiscreteTime1(analyzeParams.get(3).longValue());
        intervalTimeParams.setDiscreteTime2(analyzeParams.get(4).longValue());
        this.intervalTimeParams = intervalTimeParams;
    }

    private final void updateLastCheckUpdateTime(long j) {
        this.lastCheckUpdateTime = j;
    }

    public final boolean enableRandomTimeRequest() {
        if (this.intervalTimeParams.getDecentralizedSwitch() == 1) {
            return true;
        }
        return false;
    }

    public final long getDiscreteTime() {
        long j;
        long j2 = this.lastCheckUpdateTime;
        IntervalTimeParams intervalTimeParams = this.intervalTimeParams;
        if (System.currentTimeMillis() - j2 >= intervalTimeParams.getMaxInterval()) {
            j0c j0c = this.logger;
            j0c.b(j0c, TAG_DELAY, "离散时间1: " + (intervalTimeParams.getDiscreteTime1() / ((long) 1000)) + "seconds", null, 12);
            j = intervalTimeParams.getDiscreteTime1();
        } else {
            j0c j0c2 = this.logger;
            j0c.b(j0c2, TAG_DELAY, "离散时间2: " + (intervalTimeParams.getDiscreteTime2() / ((long) 1000)) + "seconds", null, 12);
            j = intervalTimeParams.getDiscreteTime2();
        }
        long i = RangesKt.i(new LongRange(0, j), Random.Default);
        j0c j0c3 = this.logger;
        j0c.b(j0c3, TAG_DELAY, "请求延迟时间: " + (i / ((long) 1000)) + "seconds", null, 12);
        return i;
    }

    public final void initProductTimeParams(boolean z, String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "intervalParamsKey");
        Intrinsics.checkParameterIsNotNull(str2, "lastCheckUpdateTimeKey");
        SPUtils sPUtils = SPUtils.INSTANCE;
        String spString$default = SPUtils.getSpString$default(sPUtils, str, null, 2, null);
        updateLastCheckUpdateTime(SPUtils.getSpLong$default(sPUtils, str2, 0, 2, null));
        if (TextUtils.isEmpty(spString$default)) {
            if (z) {
                updateIntervalTimeParams(DEFAULT_INTERVAL_PARAMETER);
            } else {
                updateIntervalTimeParams(BLANK_INTERVAL_PARAMETER);
            }
        } else if (spString$default != null) {
            updateIntervalTimeParams(spString$default);
        }
        j0c j0c = this.logger;
        j0c.b(j0c, TAG_DELAY, "intervalParameter is " + this.intervalTimeParams, null, 12);
    }

    public final boolean isAllowRequestWithLimit() {
        long j = this.lastCheckUpdateTime;
        long intervalRandom = this.intervalTimeParams.getIntervalRandom();
        if (System.currentTimeMillis() - j >= intervalRandom) {
            return true;
        }
        j0c j0c = this.logger;
        j0c.b(j0c, TAG_DELAY, "当前时间不满足请求必须间隔时间:" + ((intervalRandom / ((long) 1000)) / ((long) 60)) + "minutes", null, 12);
        return false;
    }

    public final void updateIntervalTimeParamsWithSP(String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "intervalParamsKey");
        Intrinsics.checkParameterIsNotNull(str2, "partingProductMinutes");
        updateIntervalTimeParams(str2);
        SPUtils.INSTANCE.updateSpString(str, str2);
    }

    public final void updateLastCheckUpdateTimeWithSP(String str, long j) {
        Intrinsics.checkParameterIsNotNull(str, "lastCheckUpdateTimeKey");
        updateLastCheckUpdateTime(j);
        SPUtils.INSTANCE.updateSpLong(str, j);
    }
}
