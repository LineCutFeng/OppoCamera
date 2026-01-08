package com.oplus.aiunit.vision;

import android.app.job.IJobInfoExt;
import android.app.job.JobInfo;
import androidx.annotation.RequiresApi;

/* compiled from: JobInfoNative.java */
/* loaded from: classes7.dex */
public final class jcb {
    @RequiresApi(api = 25)
    public static void a(JobInfo.Builder builder) {
        int i = kbn.f6254a;
        ((IJobInfoExt.JobBuilderExt) kcb.makeBuilderExt.call(builder, new Object[0])).setRequiresBattIdle(true, 0);
    }
}
