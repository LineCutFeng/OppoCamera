package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.FeedbackHelper;

/* compiled from: FeedBack.kt */
/* loaded from: classes10.dex */
public final class qs7 implements FeedbackHelper.NetworkStatusListener {
    @Override // com.customer.feedback.sdk.FeedbackHelper.NetworkStatusListener
    public final void returnNetworkStatus(boolean z) {
        kg8.e("FeedbackUtils", "initFeedback, in the feedback, users’ opinions on using the Internet are " + z, null);
        vid.h(z);
    }
}
