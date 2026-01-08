package com.oplus.aiunit.vision;

import android.app.job.IJobInfoExt;
import android.app.job.JobInfo;
import com.oplus.utils.reflect.RefClass;
import com.oplus.utils.reflect.RefMethod;
import com.oplus.utils.reflect.RefObject;

/* compiled from: JobInfoNative.java */
/* loaded from: classes7.dex */
public final class kcb {
    private static RefObject<IJobInfoExt.JobBuilderExt> mBuilderExt;
    private static RefMethod<IJobInfoExt.JobBuilderExt> makeBuilderExt;

    static {
        int i = kbn.f6254a;
        RefClass.load(kcb.class, JobInfo.Builder.class);
    }
}
