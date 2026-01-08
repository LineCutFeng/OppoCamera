package com.oplus.aiunit.vision;

import android.app.job.JobInfo;
import com.oplus.app.job.OplusJobInfo;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;

/* compiled from: JobInfoWrapper.kt */
/* loaded from: classes6.dex */
public final class lcb {
    @JvmStatic
    public static final void a(JobInfo.Builder builder) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.f(27, 8)) {
                new OplusJobInfo.Builder(builder).setRequiresBattIdle(true);
            } else {
                jcb.a(builder);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            q8j.f("JobInfoWrapper", "setRequiresBattIdle, e:", r2);
        }
    }
}
