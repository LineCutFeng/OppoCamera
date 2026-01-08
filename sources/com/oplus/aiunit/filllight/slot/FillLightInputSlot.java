package com.oplus.aiunit.filllight.slot;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.filllight.request.CloudFillLightRequest;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class FillLightInputSlot extends BitmapInputSlot {
    public static final Companion Companion = new Companion(null);

    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FillLightInputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "context");
    }

    public final void setFillLightInput(Context context, CloudFillLightRequest cloudFillLightRequest) {
        Intrinsics.checkNotNullParameter(context, "mContext");
        Intrinsics.checkNotNullParameter(cloudFillLightRequest, SearchProtocol.ARG_REQUEST);
        AILog.i("FillLightInputSlot", "FILLLIGHT setFillLightInput start");
        setCustomParam(RequestParamConstant.KEY_FILL_LIGHT_METHOD, RequestParamConstant.METHOD_FILL_LIGHT);
        String pkg = cloudFillLightRequest.getPkg();
        if (pkg == null) {
            pkg = null;
        }
        String requestId = cloudFillLightRequest.getRequestId();
        Bitmap image = cloudFillLightRequest.getImage();
        int width = image.getWidth();
        int height = image.getHeight();
        AILog.i("FillLightInputSlot", "FILLLIGHT image width：" + width + ",height:" + height);
        String uid = cloudFillLightRequest.getUid();
        long timeout = cloudFillLightRequest.getTimeout();
        String packageName = context.getPackageName();
        Bitmap image2 = cloudFillLightRequest.getImage();
        AILog.i("FillLightInputSlot", "FILLLIGHT packageName  " + packageName + ", timeoutValue: " + timeout + ",getImage:" + image2 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        int needGainmap = cloudFillLightRequest.getNeedGainmap();
        setCustomParam("pkg", pkg);
        setCustomParam("uid", uid);
        setCustomParam("requestId", requestId);
        setParamInt("timeoutValue", (int) timeout);
        setParamInt(RequestParamConstant.PARAM_KEY_NEEDGAINMAP, needGainmap);
        setParam(RequestParamConstant.PARAM_KEY_RELIGHTAGAIN, Boolean.valueOf(cloudFillLightRequest.getRelightAgain()));
        AILog.i("FillLightInputSlot", "FILLLIGHT setFillLightInput finish");
    }
}
