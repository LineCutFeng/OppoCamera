package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* compiled from: ICloudSyncDM.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/y6a;", "", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public interface y6a {
    @Deprecated(message = "知道每个图集已同步的数量有什么分析的实际意义呢？", replaceWith = @ReplaceWith(expression = "考虑删除", imports = {}))
    String N0();

    @Deprecated(message = "云同步资产埋点，数据库查询无需依赖云同步能力", replaceWith = @ReplaceWith(expression = "业务层通用埋点", imports = {}))
    String h1(Context context);
}
