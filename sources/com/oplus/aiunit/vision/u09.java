package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.util.Log;
import android.webkit.JavascriptInterface;
import com.google.gson.Gson;
import com.oplus.gallery.questionnaire.data.entity.IgnoredRecord;
import com.oplus.gallery.questionnaire.data.entity.SubmitResult;
import com.oplus.gallery.questionnaire.data.local.AppDatabase;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuestionnaireActivity.kt */
/* loaded from: classes10.dex */
public final class u09 {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f10599a;
    public final Integer b;

    public u09(Activity activity, Integer num) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f10599a = activity;
        this.b = num;
    }

    @JavascriptInterface
    @SuppressLint({"JavascriptInterface"})
    public final void submitHeytapWenjuan(String str) {
        Intrinsics.checkNotNullParameter(str, "result");
        int i = lzb.f6985a;
        String b = lda.b("submitHeytapWenjuan result is =", str);
        int i2 = lzb.f6985a;
        if (i2 <= 3) {
            Log.d("question::", lzb.c(b));
        }
        SubmitResult submitResult = (SubmitResult) new Gson().fromJson(str, (Class<Object>) SubmitResult.class);
        StringBuilder sb = new StringBuilder("submitHeytapWenjuan submitResult is =");
        sb.append(submitResult);
        sb.append(" ; serviceId = ");
        Integer num = this.b;
        sb.append(num);
        String sb2 = sb.toString();
        if (i2 <= 3) {
            Log.d("question::", lzb.c(sb2));
        }
        Activity activity = this.f10599a;
        if (!activity.isDestroyed() && !activity.isFinishing() && submitResult.getSuccess() && num != null) {
            int intValue = num.intValue();
            AppDatabase.Companion companion = AppDatabase.Companion;
            companion.getInstance(activity).questionnaireDao().deleteQuestionnaireByServiceId(intValue);
            companion.getInstance(activity).ignoredServiceDao().insertIgnoredService(new IgnoredRecord(intValue, System.currentTimeMillis()));
            pmh.d(activity, "ignoreTimestamp", Long.valueOf(System.currentTimeMillis()));
        }
    }
}
