package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.FeedbackHelper;
import com.customer.feedback.sdk.log.CustomerLogCallback;
import com.oplus.aiunit.vision.jle;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class jt7 implements CustomerLogCallback, haa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f6041a;

    public /* synthetic */ jt7(Object obj) {
        this.f6041a = obj;
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.q2.invoke$lambda$0((jle) this.f6041a);
    }

    @Override // com.customer.feedback.sdk.log.CustomerLogCallback
    public final void startUploadCustomerLog() {
        FeedbackHelper.Companion.setCustomerLogCallback$lambda$1((FeedbackHelper.CustomerLogCallback) this.f6041a);
    }
}
