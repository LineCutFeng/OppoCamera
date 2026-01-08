package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.FeedbackHelper;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.framework.abilities.privacy.FeedBackRequestDataType;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeedBack.kt */
/* loaded from: classes10.dex */
public final class rs7 implements FeedbackHelper.RequestMadeCallback {
    @Override // com.customer.feedback.sdk.FeedbackHelper.RequestMadeCallback
    public final void onRequestMade(List<? extends RequestData> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        bxh bxh = bxh.f2578a;
        Intrinsics.checkNotNullParameter(list, "requestDataList");
        for (RequestData requestData : list) {
            if (requestData instanceof RequestData.OpenId) {
                lxh.c(FeedBackRequestDataType.OPENID);
            } else if (requestData instanceof RequestData.Brand) {
                lxh.c(FeedBackRequestDataType.BRAND);
            } else if (requestData instanceof RequestData.Model) {
                lxh.c(FeedBackRequestDataType.MODEL);
            } else if (requestData instanceof RequestData.Os) {
                lxh.c(FeedBackRequestDataType.OS);
            } else if (requestData instanceof RequestData.Contact) {
                String content = ((RequestData.Contact) requestData).getContent();
                Map<String, String> map = lxh.f6957a;
                Intrinsics.checkNotNullParameter(content, "phoneNumber");
                nxh.f("tel_number", content, jxh.INSTANCE);
            } else if (requestData instanceof RequestData.Log) {
                lxh.c(FeedBackRequestDataType.LOG);
            } else if (requestData instanceof RequestData.Statistics) {
                lxh.c(FeedBackRequestDataType.STATISTICS);
            } else if (requestData instanceof RequestData.Feedback) {
                lxh.c(FeedBackRequestDataType.FEEDBACK);
            } else {
                kg8.b("PrivacyInfoHelper", 3, "dealFeedbackRequestDataList, RequestData = " + requestData);
            }
        }
    }
}
