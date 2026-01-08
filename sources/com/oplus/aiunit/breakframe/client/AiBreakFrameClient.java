package com.oplus.aiunit.breakframe.client;

import android.content.Context;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseClient;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseInputSlot;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseOutputSlot;
import com.oplus.aiunit.aikit.base.callback.InnerCallback;
import com.oplus.aiunit.aikit.base.utils.ParserUtil;
import com.oplus.aiunit.breakframe.BuildConfig;
import com.oplus.aiunit.breakframe.callback.BreakFrameCallback;
import com.oplus.aiunit.breakframe.callback.CancelCallback;
import com.oplus.aiunit.breakframe.constants.RequestParamConstant;
import com.oplus.aiunit.breakframe.data.ErrorData;
import com.oplus.aiunit.breakframe.data.ImageRspData;
import com.oplus.aiunit.breakframe.data.ProcessRspData;
import com.oplus.aiunit.breakframe.data.VideoRspData;
import com.oplus.aiunit.breakframe.detector.BreakFrameDetector;
import com.oplus.aiunit.breakframe.request.BreakFrameCancelList;
import com.oplus.aiunit.breakframe.request.BreakFrameRequest;
import com.oplus.aiunit.breakframe.request.CancelRequest;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nAiBreakFrameClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiBreakFrameClient.kt\ncom/oplus/aiunit/breakframe/client/AiBreakFrameClient\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,175:1\n1855#2,2:176\n*S KotlinDebug\n*F\n+ 1 AiBreakFrameClient.kt\ncom/oplus/aiunit/breakframe/client/AiBreakFrameClient\n*L\n143#1:176,2\n*E\n"})
/* loaded from: classes6.dex */
public final class AiBreakFrameClient extends BaseClient<BaseInputSlot, BaseOutputSlot, BreakFrameDetector> {
    public static final Companion Companion = new Companion(null);
    public static final String TAGS = "AiBreakFrameClient";
    private final ConcurrentHashMap<String, Boolean> canceledRequests;

    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AiBreakFrameClient(Context context, String str) {
        this(context, str, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "appTag");
    }

    public final void cancelBreakFrame(List<CancelRequest> list, CancelCallback cancelCallback) {
        AILog.d(getTAG(), "BreakFrame onDispatch  cancelBreakFrame ---------start---------");
        AiBreakFrameClient$cancelBreakFrame$innerCallback$1 aiBreakFrameClient$cancelBreakFrame$innerCallback$1 = new InnerCallback(cancelCallback, this) { // from class: com.oplus.aiunit.breakframe.client.AiBreakFrameClient$cancelBreakFrame$innerCallback$1
            public final /* synthetic */ CancelCallback $callback;
            public final /* synthetic */ AiBreakFrameClient this$0;

            {
                this.$callback = r1;
                this.this$0 = r2;
            }

            @Override // com.oplus.aiunit.aikit.base.callback.InnerCallback
            public void onDispatch(String str, String str2, FramePackage framePackage) {
                CancelCallback cancelCallback2;
                Intrinsics.checkNotNullParameter(str2, "callbackType");
                String access$getTAG = AiBreakFrameClient.access$getTAG(this.this$0);
                AILog.d(access$getTAG, "BreakFrame onDispatch  RspData = " + str + ",callbackType = " + str2);
                if (Intrinsics.areEqual(str2, "method_cancel_break_frame") && (cancelCallback2 = this.$callback) != null) {
                    cancelCallback2.onResult();
                }
            }

            @Override // com.oplus.aiunit.aikit.base.callback.BaseCallback
            public void onError(int i, String str, String str2) {
                CancelCallback cancelCallback2 = this.$callback;
                if (cancelCallback2 != null) {
                    cancelCallback2.onError(i, str, str2);
                }
            }
        };
        if (list != null) {
            for (CancelRequest cancelRequest : list) {
                if (!this.canceledRequests.containsKey(cancelRequest.getRequestId())) {
                    this.canceledRequests.put(cancelRequest.getRequestId(), Boolean.TRUE);
                    String tag = getTAG();
                    String requestId = cancelRequest.getRequestId();
                    AILog.i(tag, "canceledRequests " + requestId + " in " + this);
                    String tag2 = getTAG();
                    boolean containsKey = this.canceledRequests.containsKey(cancelRequest.getRequestId());
                    AILog.i(tag2, "canceledRequests " + containsKey);
                }
            }
        }
        processAsyn(new BreakFrameCancelList(list), aiBreakFrameClient$cancelBreakFrame$innerCallback$1, "method_cancel_break_frame");
    }

    public final void createBreakFrame(BreakFrameRequest breakFrameRequest, BreakFrameCallback breakFrameCallback) {
        Intrinsics.checkNotNullParameter(breakFrameRequest, SearchProtocol.ARG_REQUEST);
        processAsyn(breakFrameRequest, new InnerCallback(breakFrameCallback, this, breakFrameRequest) { // from class: com.oplus.aiunit.breakframe.client.AiBreakFrameClient$createBreakFrame$innerCallback$1
            public final /* synthetic */ BreakFrameCallback $callback;
            public final /* synthetic */ BreakFrameRequest $request;
            public final /* synthetic */ AiBreakFrameClient this$0;

            {
                this.$callback = r1;
                this.this$0 = r2;
                this.$request = r3;
            }

            @Override // com.oplus.aiunit.aikit.base.callback.InnerCallback
            public void onDispatch(String str, String str2, FramePackage framePackage) {
                BreakFrameCallback breakFrameCallback2;
                BreakFrameCallback breakFrameCallback3;
                BreakFrameCallback breakFrameCallback4;
                Map<String, Object> extension;
                BreakFrameCallback breakFrameCallback5;
                BreakFrameCallback breakFrameCallback6;
                BreakFrameCallback breakFrameCallback7;
                Intrinsics.checkNotNullParameter(str2, "callbackType");
                String access$getTAG = AiBreakFrameClient.access$getTAG(this.this$0);
                AILog.i(access$getTAG, "BREAKFRAME onDispatch  RspData = " + str + ",callbackType = " + str2);
                Object obj = null;
                switch (str2.hashCode()) {
                    case 96784904:
                        if (str2.equals("error")) {
                            ErrorData errorData = (ErrorData) ParserUtil.getDataFromJson(str, ErrorData.class);
                            String access$getTAG2 = AiBreakFrameClient.access$getTAG(this.this$0);
                            AILog.i(access$getTAG2, "BREAKFRAME CALLBACK_ERROR  RspData = " + errorData + ",callbackType = " + str2);
                            if (errorData != null && this.this$0.isActive(this.$request) && (breakFrameCallback2 = this.$callback) != null) {
                                breakFrameCallback2.onError(errorData.getErrorCode(), errorData.getErrorMsg(), null);
                                return;
                            }
                            return;
                        }
                        return;
                    case 619326587:
                        if (str2.equals(RequestParamConstant.CALLBACK_METHOD_VIDEO_FINISH) && this.this$0.isActive(this.$request) && (breakFrameCallback3 = this.$callback) != null) {
                            breakFrameCallback3.onVideoFinish();
                            return;
                        }
                        return;
                    case 959342597:
                        if (str2.equals(RequestParamConstant.CALLBACK_METHOD_VIDEO_RESULT)) {
                            VideoRspData videoRspData = (VideoRspData) ParserUtil.getDataFromJson(str, VideoRspData.class);
                            String access$getTAG3 = AiBreakFrameClient.access$getTAG(this.this$0);
                            if (!(videoRspData == null || (extension = videoRspData.getExtension()) == null)) {
                                obj = extension.get("videoType");
                            }
                            AILog.i(access$getTAG3, "BREAKFRAME  RspData = " + obj + ",callbackType = " + str2);
                            if (this.this$0.isActive(this.$request) && (breakFrameCallback4 = this.$callback) != null) {
                                breakFrameCallback4.onVideoDataAvailable(videoRspData);
                                return;
                            }
                            return;
                        }
                        return;
                    case 997958370:
                        if (str2.equals(RequestParamConstant.CALLBACK_METHOD_UPLOAD_DOWNLOAD)) {
                            AILog.i(AiBreakFrameClient.access$getTAG(this.this$0), "BREAKFRAME CALLBACK_METHOD_UPLOAD_DOWNLOAD  upload or download");
                            ProcessRspData processRspData = (ProcessRspData) ParserUtil.getDataFromJson(str, ProcessRspData.class);
                            if (this.this$0.isActive(this.$request) && processRspData != null && (breakFrameCallback5 = this.$callback) != null) {
                                breakFrameCallback5.onProcess(processRspData);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1364745115:
                        if (str2.equals(RequestParamConstant.CALLBACK_METHOD_IMAGE_FINISH)) {
                            AILog.i(AiBreakFrameClient.access$getTAG(this.this$0), "BREAKFRAME  CALLBACK_METHOD_IMAGE_FINISH");
                            if (this.this$0.isActive(this.$request) && (breakFrameCallback6 = this.$callback) != null) {
                                breakFrameCallback6.onImageFinish();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1704761125:
                        if (str2.equals(RequestParamConstant.CALLBACK_METHOD_IMAGE_RESULT)) {
                            ImageRspData imageRspData = (ImageRspData) ParserUtil.getDataFromJson(str, ImageRspData.class);
                            String access$getTAG4 = AiBreakFrameClient.access$getTAG(this.this$0);
                            AILog.i(access$getTAG4, "BREAKFRAME  RspData = " + imageRspData + ",callbackType = " + str2);
                            if (this.this$0.isActive(this.$request) && (breakFrameCallback7 = this.$callback) != null) {
                                breakFrameCallback7.onImageDataAvailable(imageRspData);
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }

            @Override // com.oplus.aiunit.aikit.base.callback.BaseCallback
            public void onError(int i, String str, String str2) {
                BreakFrameCallback breakFrameCallback2 = this.$callback;
                if (breakFrameCallback2 != null) {
                    breakFrameCallback2.onError(i, str, str2);
                }
            }
        }, RequestParamConstant.METHOD_BREAK_FRAME);
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClient, com.oplus.aiunit.aikit.base.aisdk.common.BaseClientInterface
    public String getAlgorithmVersion() {
        return super.getAlgorithmVersion();
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClientInterface
    public String getPluginDetectName() {
        return "cloud_break_frame";
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClientInterface
    public String getPluginSceneName() {
        return "cloud_break_frame";
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClient, com.oplus.aiunit.aikit.base.aisdk.common.BaseClientInterface
    public String getPluginVersion() {
        return super.getPluginVersion();
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClientInterface
    public String getSdkVersion() {
        return BuildConfig.VERSION_NAME;
    }

    public final boolean isActive(BreakFrameRequest breakFrameRequest) {
        Intrinsics.checkNotNullParameter(breakFrameRequest, "requests");
        String videoRequestId = breakFrameRequest.getVideoRequestId();
        String imageRequestId = breakFrameRequest.getImageRequestId();
        if (videoRequestId != null) {
            boolean containsKey = this.canceledRequests.containsKey(videoRequestId);
            String tag = getTAG();
            AILog.i(tag, "isActive " + videoRequestId + " put " + containsKey + " in " + this);
            if (containsKey) {
                return false;
            }
        }
        if (imageRequestId == null) {
            return true;
        }
        boolean containsKey2 = this.canceledRequests.containsKey(imageRequestId);
        String tag2 = getTAG();
        AILog.i(tag2, "isActive " + imageRequestId + " put " + containsKey2 + " in " + this);
        if (containsKey2) {
            return false;
        }
        return true;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AiBreakFrameClient(Context context, String str, BreakFrameDetector breakFrameDetector) {
        super(context, str, breakFrameDetector, TAGS);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "appTag");
        Intrinsics.checkNotNullParameter(breakFrameDetector, "detector");
        this.canceledRequests = new ConcurrentHashMap<>();
    }

    public /* synthetic */ AiBreakFrameClient(Context context, String str, BreakFrameDetector breakFrameDetector, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i & 4) != 0 ? new BreakFrameDetector(context, str, "cloud_break_frame") : breakFrameDetector);
    }
}
