package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.videoeditor.requestconverter.utils.TextUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: SlimmingCloudParamManager.kt */
/* loaded from: classes9.dex */
public final class gvk extends Lambda implements Function0<Long> {
    public static final gvk INSTANCE = new gvk();

    public gvk() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        long j;
        po3.f8587a.getClass();
        Object b = po3.b("cloud_slimming", "last_file_usage_time_threshold", "", "cloud_service");
        if ((b instanceof String) && !TextUtils.isEmpty((CharSequence) b)) {
            kg8.e("SlimmingCloudParamManager", " init, file usage is " + b, null);
            Long longOrNull = StringsKt.toLongOrNull((String) b);
            if (longOrNull != null) {
                j = longOrNull.longValue() * TextUtil.ONE_DAY;
                return Long.valueOf(j);
            }
        }
        j = 2592000000L;
        return Long.valueOf(j);
    }
}
