package com.oplus.aiunit.eraser.slot;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.eraser.request.LivePhotoEliminationRequest;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LivePhotoEliminationInputSlot extends FrameInputSlot {
    public static final Companion Companion = new Companion(null);

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public LivePhotoEliminationInputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "context");
    }

    public final void setInitInput() {
        AILog.i("LivePhotoEliminationInputSlot", "LIVEPHOTO setInitInput");
        setCustomParam(RequestParamConstant.KEY_LIVEPHOTO_ELIMINATION_METHOD, RequestParamConstant.METHOD_INIT_LIVEPHOTO_ELIMINATION);
    }

    public final void setLivePhotoEliminationInput(Context context, LivePhotoEliminationRequest livePhotoEliminationRequest) {
        Intrinsics.checkNotNullParameter(context, "mContext");
        Intrinsics.checkNotNullParameter(livePhotoEliminationRequest, SearchProtocol.ARG_REQUEST);
        AILog.i("LivePhotoEliminationInputSlot", "LIVEPHOTO setLivePhotoEliminationInput");
        setCustomParam(RequestParamConstant.KEY_LIVEPHOTO_ELIMINATION_METHOD, RequestParamConstant.METHOD_LIVEPHOTO_ELIMINATION);
        String pkg = livePhotoEliminationRequest.getPkg();
        Integer num = null;
        if (pkg == null) {
            pkg = null;
        }
        livePhotoEliminationRequest.getParams();
        String requestId = livePhotoEliminationRequest.getRequestId();
        String appVersion = livePhotoEliminationRequest.getAppVersion();
        String videoUri = livePhotoEliminationRequest.getVideoUri();
        String videoBackUri = livePhotoEliminationRequest.getVideoBackUri();
        int timeoutValue = livePhotoEliminationRequest.getTimeoutValue();
        Log.d("LivePhotoEliminationInputSlot", "LIVEPHOTO packageName  " + context.getPackageName() + ", timeoutValue: " + timeoutValue + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        setCustomParam("pkg", pkg);
        setCustomParam("requestId", requestId);
        setCustomParam(RequestParamConstant.PARAM_KEY_APP_VERSION, appVersion);
        setCustomParam(RequestParamConstant.PARAM_KEY_VIDEO_URI, videoUri);
        setCustomParam(RequestParamConstant.PARAM_KEY_VIDEO_BACK_URI, videoBackUri);
        setParamInt("timeoutValue", timeoutValue);
        Bitmap image = livePhotoEliminationRequest.getImage();
        String requestId2 = livePhotoEliminationRequest.getRequestId();
        if (image != null) {
            num = Integer.valueOf(image.getByteCount());
        }
        AILog.d("LivePhotoEliminationInputSlot", "LIVEPHOTO requestId :" + requestId2 + ", bitmap byteCount: " + num);
        if (image != null) {
            setJsonSource(RequestParamConstant.INSTANCE.bitmap2base64(image));
        }
    }

    public final void setMethodInput(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "method");
        Intrinsics.checkNotNullParameter(str2, "requestId");
        AILog.i("LivePhotoEliminationInputSlot", "setCustomParam setMethodInput:" + str + ",requestId:" + str2);
        setCustomParam(RequestParamConstant.KEY_LIVEPHOTO_ELIMINATION_METHOD, str);
        setCustomParam("requestId", str2);
    }
}
