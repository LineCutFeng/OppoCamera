package com.oplus.aiunit.filllight.client;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.filllight.callback.CloudFillLightCallback;
import com.oplus.aiunit.filllight.detector.FillLightDetector;
import com.oplus.aiunit.filllight.request.CancelRequest;
import com.oplus.aiunit.filllight.request.CloudFillLightRequest;
import com.oplus.aiunit.filllight.slot.FillLightInputSlot;
import com.oplus.aiunit.filllight.slot.FillLightOutputSlot;
import com.oplus.aiunit.vision.qf3;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CloudFillLightClient extends AIConnector<FillLightInputSlot, FillLightOutputSlot> {
    public static final Companion Companion = new Companion(null);
    public static final String DETECTOR_NAME_KEY;
    public static final String SCENE_NAME_KEY;

    /* renamed from: a */
    public final ConcurrentHashMap<String, Boolean> f1684a = new ConcurrentHashMap<>();

    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CloudFillLightClient(Context context) {
        super(context, new FillLightDetector(context), "CloudFillLightClient");
        Intrinsics.checkNotNullParameter(context, "context");
        AILog.init(context, true);
    }

    public static final String access$handleFillLightInput(CloudFillLightClient cloudFillLightClient, CloudFillLightRequest cloudFillLightRequest, CloudFillLightCallback cloudFillLightCallback, String str, IAIMessenger iAIMessenger) {
        FillLightInputSlot createInputSlot = cloudFillLightClient.getDetector().createInputSlot();
        Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
        FillLightInputSlot fillLightInputSlot = createInputSlot;
        FillLightOutputSlot createOutputSlot = cloudFillLightClient.getDetector().createOutputSlot();
        Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
        FillLightOutputSlot fillLightOutputSlot = createOutputSlot;
        fillLightInputSlot.setFillLightInput(cloudFillLightClient.getContext(), cloudFillLightRequest);
        fillLightInputSlot.setValue(cloudFillLightRequest.getImage(), false);
        fillLightInputSlot.setMessenger(iAIMessenger);
        cloudFillLightClient.getDetector().process(fillLightInputSlot, fillLightOutputSlot);
        AILog.i(cloudFillLightClient.getTAG(), "handleFillLightInput  detector.process");
        String jsonResult = fillLightOutputSlot.getJsonResult();
        Intrinsics.checkNotNullExpressionValue(jsonResult, "getJsonResult(...)");
        return jsonResult;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x00a2 A[Catch: Exception -> 0x009c, TryCatch #1 {Exception -> 0x009c, blocks: (B:18:0x0093, B:26:0x00a2, B:28:0x00ad, B:30:0x00b4, B:32:0x0119, B:35:0x0139, B:37:0x015d, B:39:0x0166, B:41:0x018a, B:42:0x0191, B:44:0x01a8), top: B:59:0x0093 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b4 A[Catch: Exception -> 0x009c, TryCatch #1 {Exception -> 0x009c, blocks: (B:18:0x0093, B:26:0x00a2, B:28:0x00ad, B:30:0x00b4, B:32:0x0119, B:35:0x0139, B:37:0x015d, B:39:0x0166, B:41:0x018a, B:42:0x0191, B:44:0x01a8), top: B:59:0x0093 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.oplus.aiunit.core.FramePackage r20, com.oplus.aiunit.filllight.callback.CloudFillLightCallback r21, java.lang.String r22, boolean r23) {
        /*
        // Method dump skipped, instructions count: 562
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.filllight.client.CloudFillLightClient.a(com.oplus.aiunit.core.FramePackage, com.oplus.aiunit.filllight.callback.CloudFillLightCallback, java.lang.String, boolean):void");
    }

    public final Bitmap byteArrayToBitmap(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
    }

    public final void cancelFillLight(CancelRequest cancelRequest, CloudFillLightCallback cloudFillLightCallback) {
        Intrinsics.checkNotNullParameter(cancelRequest, SearchProtocol.ARG_REQUEST);
        Intrinsics.checkNotNullParameter(cloudFillLightCallback, Constants.METHOD_CALLBACK);
        runAction(new AIConnector.Action<Object>(this, cancelRequest, cloudFillLightCallback) { // from class: com.oplus.aiunit.filllight.client.CloudFillLightClient$cancelFillLight$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CloudFillLightClient f1685a;
            public final /* synthetic */ CancelRequest b;
            public final /* synthetic */ CloudFillLightCallback c;

            {
                this.f1685a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Object failure(ErrorCode errorCode, String str) {
                Intrinsics.checkNotNullParameter(errorCode, "code");
                Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
                String access$getTAG = CloudFillLightClient.access$getTAG(this.f1685a);
                AILog.w(access$getTAG, "failure in FillLightCancelAction " + errorCode + ", " + str);
                if (!(!CloudFillLightClient.access$getCanceledRequests$p(this.f1685a).containsKey(this.b.getRequestId()))) {
                    return null;
                }
                this.c.onError(errorCode.value(), str);
                return null;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Object run() {
                AILog.i(CloudFillLightClient.access$getTAG(this.f1685a), "run in FillLightCancelAction");
                if (!CloudFillLightClient.access$getCanceledRequests$p(this.f1685a).containsKey(this.b.getRequestId())) {
                    String access$getTAG = CloudFillLightClient.access$getTAG(this.f1685a);
                    String requestId = this.b.getRequestId();
                    AILog.i(access$getTAG, "run ----------put request_id " + requestId);
                    CloudFillLightClient.access$getCanceledRequests$p(this.f1685a).put(this.b.getRequestId(), Boolean.TRUE);
                    String access$getTAG2 = CloudFillLightClient.access$getTAG(this.f1685a);
                    boolean containsKey = CloudFillLightClient.access$getCanceledRequests$p(this.f1685a).containsKey(this.b.getRequestId());
                    AILog.i(access$getTAG2, "canceledRequests put " + containsKey);
                }
                return new Object();
            }
        });
    }

    public final void cloudFillLight(CloudFillLightRequest cloudFillLightRequest, CloudFillLightCallback cloudFillLightCallback) {
        Intrinsics.checkNotNullParameter(cloudFillLightRequest, SearchProtocol.ARG_REQUEST);
        Intrinsics.checkNotNullParameter(cloudFillLightCallback, Constants.METHOD_CALLBACK);
        String tag = getTAG();
        int apiLevel = getDetector().getApiLevel();
        AILog.i(tag, "FILLLIGHT cloudFillLight() sdk version: " + apiLevel);
        if (Intrinsics.areEqual(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            new Thread(new qf3(0, this, cloudFillLightRequest, cloudFillLightCallback)).start();
        } else {
            runAction(new CloudFillLightClient$processFillLight$1(cloudFillLightRequest, this, cloudFillLightCallback));
        }
    }

    public static final void a(CloudFillLightClient cloudFillLightClient, CloudFillLightRequest cloudFillLightRequest, CloudFillLightCallback cloudFillLightCallback) {
        Intrinsics.checkNotNullParameter(cloudFillLightClient, "this$0");
        Intrinsics.checkNotNullParameter(cloudFillLightRequest, "$request");
        Intrinsics.checkNotNullParameter(cloudFillLightCallback, "$callback");
        cloudFillLightClient.getClass();
        cloudFillLightClient.runAction(new CloudFillLightClient$processFillLight$1(cloudFillLightRequest, cloudFillLightClient, cloudFillLightCallback));
    }
}
