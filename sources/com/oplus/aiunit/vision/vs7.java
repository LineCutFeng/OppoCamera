package com.oplus.aiunit.vision;

import android.webkit.ValueCallback;
import com.customer.feedback.sdk.activity.FeedbackActivity;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class vs7 implements ValueCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FeedbackActivity f11395a;

    public /* synthetic */ vs7(FeedbackActivity feedbackActivity) {
        this.f11395a = feedbackActivity;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        FeedbackActivity.feedbackq.feedbacka(this.f11395a, (String) obj);
    }
}
