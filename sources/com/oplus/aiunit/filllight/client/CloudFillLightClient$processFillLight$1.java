package com.oplus.aiunit.filllight.client;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.filllight.callback.CloudFillLightCallback;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.filllight.request.CloudFillLightRequest;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nCloudFillLightClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudFillLightClient.kt\ncom/oplus/aiunit/filllight/client/CloudFillLightClient$processFillLight$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,246:1\n1#2:247\n*E\n"})
/* loaded from: classes7.dex */
public final class CloudFillLightClient$processFillLight$1 implements AIConnector.Action<String> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CloudFillLightRequest f1686a;
    public final /* synthetic */ CloudFillLightClient b;
    public final /* synthetic */ CloudFillLightCallback c;

    public CloudFillLightClient$processFillLight$1(CloudFillLightRequest cloudFillLightRequest, CloudFillLightClient cloudFillLightClient, CloudFillLightCallback cloudFillLightCallback) {
        this.f1686a = cloudFillLightRequest;
        this.b = cloudFillLightClient;
        this.c = cloudFillLightCallback;
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public String failure(ErrorCode errorCode, String str) {
        Intrinsics.checkNotNullParameter(errorCode, "code");
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        String access$getTAG = CloudFillLightClient.access$getTAG(this.b);
        AILog.e(access$getTAG, "failure code:" + errorCode + ", msg: " + str);
        this.c.onError(errorCode.value(), str);
        return null;
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public String run() {
        AILog.i(CloudFillLightClient.access$getTAG(this.b), "processFillLight run start");
        return CloudFillLightClient.access$handleFillLightInput(this.b, this.f1686a, this.c, RequestParamConstant.METHOD_FILL_LIGHT, new IAIMessenger.Stub(this.b, this.c, this.f1686a) { // from class: com.oplus.aiunit.filllight.client.CloudFillLightClient$processFillLight$1$run$messenger$1
            public final /* synthetic */ CloudFillLightCallback $callback;
            public final /* synthetic */ CloudFillLightRequest $request;
            public final /* synthetic */ CloudFillLightClient this$0;

            {
                this.this$0 = r1;
                this.$callback = r2;
                this.$request = r3;
            }

            @Override // com.oplus.aiunit.core.callback.IAIMessenger
            public int send(FramePackage framePackage) {
                Unit unit;
                if (framePackage != null) {
                    CloudFillLightClient cloudFillLightClient = this.this$0;
                    cloudFillLightClient.a(framePackage, this.$callback, RequestParamConstant.METHOD_FILL_LIGHT, !cloudFillLightClient.f1684a.containsKey(this.$request.getRequestId()));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit != null) {
                    return ErrorCode.kErrorNone.value();
                }
                AILog.e(this.this$0.getTAG(), "IAIMessenger framePackage null");
                throw new IllegalStateException("IAIMessenger framePackage null");
            }
        });
    }
}
