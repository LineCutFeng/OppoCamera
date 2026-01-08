package com.oplus.aiunit.vision;

import android.content.Context;
import com.customer.feedback.sdk.feedbacka;
import com.customer.feedback.sdk.util.LogUtil;
import com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSink;
import java.io.File;

/* loaded from: classes4.dex */
public final class ieo implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f5463a;
    public final /* synthetic */ cfo b;

    public ieo(cfo cfo, String str) {
        this.f5463a = str;
        this.b = cfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f5463a;
        try {
            Long valueOf = Long.valueOf(new File(str).length());
            if (valueOf.longValue() <= CacheDataSink.DEFAULT_FRAGMENT_SIZE) {
                Context context = feedbacka.f1359feedbackf;
                LogUtil.d("FeedbackHelper", "start upload customerLog.");
                this.b.a(s58.z(str, false), veo.e);
                return;
            }
            Context context2 = feedbacka.f1359feedbackf;
            LogUtil.d("FeedbackHelper", String.format("customerLog %.2fM is oversize 5M,can't upload.", Float.valueOf(((float) (valueOf.longValue() / 1024)) / 1024.0f)));
        } catch (Exception e) {
            while (true) {
                Context context3 = feedbacka.f1359feedbackf;
                LogUtil.e("FeedbackHelper", "exceptionInfo:" + e);
                return;
            }
        }
    }
}
