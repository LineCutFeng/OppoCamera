package com.oplus.tbluniformeditor.plugins.ailighting;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.filllight.callback.CloudFillLightCallback;
import com.oplus.aiunit.filllight.client.CloudFillLightClient;
import com.oplus.aiunit.filllight.request.CancelRequest;
import com.oplus.aiunit.filllight.request.CloudFillLightRequest;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.cj0;
import com.oplus.channel.client.data.Action;
import com.oplus.channel.client.utils.Constants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiLightingAlgoImpl.kt */
@Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\b\u001a\u00020\tH\u0002J.\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\tJ\u0006\u0010\u0014\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"com/oplus/tbluniformeditor/plugins/ailighting/AiLightingAlgoImpl$algoClientWrapper$1", "", "aiLightingClient", "Lcom/oplus/aiunit/filllight/client/CloudFillLightClient;", "currentCallback", "Lcom/oplus/aiunit/filllight/callback/CloudFillLightCallback;", "currentRequestId", "", "cancelCallBack", "", "process", "bitmap", "Landroid/graphics/Bitmap;", RequestParamConstant.PARAM_KEY_TIME_OUT, "", "isNeedGainmap", "", Constants.METHOD_CALLBACK, com.oplus.aiunit.filllight.data.RequestParamConstant.PARAM_KEY_RELIGHTAGAIN, "release", Action.LIFE_CIRCLE_VALUE_STOP, "libailightingplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class AiLightingAlgoImpl$algoClientWrapper$1 {
    private final CloudFillLightClient aiLightingClient;
    private CloudFillLightCallback currentCallback;
    private String currentRequestId;
    final /* synthetic */ AiLightingAlgoImpl this$0;

    public AiLightingAlgoImpl$algoClientWrapper$1(AiLightingAlgoImpl aiLightingAlgoImpl) {
        this.this$0 = aiLightingAlgoImpl;
        CloudFillLightClient cloudFillLightClient = new CloudFillLightClient(aiLightingAlgoImpl.mContext.getContext());
        Context context = aiLightingAlgoImpl.mContext.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "mContext.context");
        AILog.init(context, true);
        this.aiLightingClient = cloudFillLightClient;
    }

    private final void cancelCallBack() {
        CloudFillLightCallback cloudFillLightCallback;
        String str = this.currentRequestId;
        if (str != null && (cloudFillLightCallback = this.currentCallback) != null) {
            this.aiLightingClient.cancelFillLight(new CancelRequest(str, 0), cloudFillLightCallback);
        }
    }

    public final void process(Bitmap bitmap, long j, boolean z, CloudFillLightCallback cloudFillLightCallback, boolean z2) {
        Object obj;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(cloudFillLightCallback, Constants.METHOD_CALLBACK);
        AiLightingAlgoImpl aiLightingAlgoImpl = this.this$0;
        try {
            Result.Companion companion = Result.Companion;
            String str = AiLightingAlgoImpl.TAG;
            cj0.c(str, "process isNeedGainmap:" + z + ", relightAgain:" + z2);
            CloudFillLightRequest createFillLightRequest = aiLightingAlgoImpl.createFillLightRequest(bitmap, j, z, z2);
            this.aiLightingClient.cloudFillLight(createFillLightRequest, cloudFillLightCallback);
            this.currentRequestId = createFillLightRequest.getRequestId();
            this.currentCallback = cloudFillLightCallback;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            String str2 = AiLightingAlgoImpl.TAG;
            cj0.f(str2, "process.Exception msg = " + r8, r8);
        }
    }

    public final void release() {
        cancelCallBack();
        this.aiLightingClient.stopAndClear();
    }

    public final void stop() {
        cancelCallBack();
    }
}
