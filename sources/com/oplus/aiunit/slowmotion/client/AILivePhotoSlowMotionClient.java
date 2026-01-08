package com.oplus.aiunit.slowmotion.client;

import android.content.Context;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseClient;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseInputSlot;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseOutputSlot;
import com.oplus.aiunit.aikit.base.callback.InnerCallback;
import com.oplus.aiunit.aikit.base.utils.ParserUtil;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.slowmotion.BuildConfig;
import com.oplus.aiunit.slowmotion.callback.CancelCallback;
import com.oplus.aiunit.slowmotion.callback.SlowMotionCallback;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.slowmotion.data.AvailableRspData;
import com.oplus.aiunit.slowmotion.data.ErrorData;
import com.oplus.aiunit.slowmotion.data.ProcessRspData;
import com.oplus.aiunit.slowmotion.detector.SlowMotionDetector;
import com.oplus.aiunit.slowmotion.request.CancelRequest;
import com.oplus.aiunit.slowmotion.request.SlowMotionCancelList;
import com.oplus.aiunit.slowmotion.request.SlowMotionRequest;
import com.oplus.aiunit.slowmotion.request.SlowMotionRequestList;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nAILivePhotoSlowMotionClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AILivePhotoSlowMotionClient.kt\ncom/oplus/aiunit/slowmotion/client/AILivePhotoSlowMotionClient\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,175:1\n1855#2,2:176\n1855#2,2:178\n*S KotlinDebug\n*F\n+ 1 AILivePhotoSlowMotionClient.kt\ncom/oplus/aiunit/slowmotion/client/AILivePhotoSlowMotionClient\n*L\n151#1:176,2\n164#1:178,2\n*E\n"})
/* loaded from: classes7.dex */
public final class AILivePhotoSlowMotionClient extends BaseClient<BaseInputSlot, BaseOutputSlot, SlowMotionDetector> {
    public static final Companion Companion = new Companion(null);
    private static final String TAGG = "AILivePhotoSlowMotionClient";
    private final ConcurrentHashMap<String, Boolean> canceledRequests;

    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AILivePhotoSlowMotionClient(Context context, String str) {
        this(context, str, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "appTag");
    }

    public final void cancelSlowMotion(List<CancelRequest> list, CancelCallback cancelCallback) {
        AILivePhotoSlowMotionClient$cancelSlowMotion$innerCallback$1 aILivePhotoSlowMotionClient$cancelSlowMotion$innerCallback$1 = new InnerCallback(cancelCallback, this) { // from class: com.oplus.aiunit.slowmotion.client.AILivePhotoSlowMotionClient$cancelSlowMotion$innerCallback$1
            public final /* synthetic */ CancelCallback $callback;
            public final /* synthetic */ AILivePhotoSlowMotionClient this$0;

            {
                this.$callback = r1;
                this.this$0 = r2;
            }

            @Override // com.oplus.aiunit.aikit.base.callback.InnerCallback
            public void onDispatch(String str, String str2, FramePackage framePackage) {
                CancelCallback cancelCallback2;
                Intrinsics.checkNotNullParameter(str2, "callbackType");
                String access$getTAG = AILivePhotoSlowMotionClient.access$getTAG(this.this$0);
                AILog.d(access$getTAG, "SLOWMOTION onDispatch  RspData = " + str + ",callbackType = " + str2);
                if (Intrinsics.areEqual(str2, RequestParamConstant.CALLBACK_FINISH) && (cancelCallback2 = this.$callback) != null) {
                    cancelCallback2.onFinish();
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
        processAsyn(new SlowMotionCancelList(list), aILivePhotoSlowMotionClient$cancelSlowMotion$innerCallback$1, RequestParamConstant.METHOD_CANCEL_SLOW_MOTION);
    }

    public final void createSlowMotion(List<SlowMotionRequest> list, SlowMotionCallback slowMotionCallback) {
        Intrinsics.checkNotNullParameter(list, SearchProtocol.ARG_REQUEST);
        processAsyn(new SlowMotionRequestList(list), new InnerCallback(slowMotionCallback, this, list) { // from class: com.oplus.aiunit.slowmotion.client.AILivePhotoSlowMotionClient$createSlowMotion$innerCallback$1
            public final /* synthetic */ SlowMotionCallback $callback;
            public final /* synthetic */ List<SlowMotionRequest> $request;
            public final /* synthetic */ AILivePhotoSlowMotionClient this$0;

            {
                this.$callback = r1;
                this.this$0 = r2;
                this.$request = r3;
            }

            @Override // com.oplus.aiunit.aikit.base.callback.InnerCallback
            public void onDispatch(String str, String str2, FramePackage framePackage) {
                ProcessRspData processRspData;
                SlowMotionCallback slowMotionCallback2;
                SlowMotionCallback slowMotionCallback3;
                SlowMotionCallback slowMotionCallback4;
                Intrinsics.checkNotNullParameter(str2, "callbackType");
                String access$getTAG = AILivePhotoSlowMotionClient.access$getTAG(this.this$0);
                AILog.d(access$getTAG, "SLOWMOTION onDispatch  RspData = " + str + ",callbackType = " + str2);
                int hashCode = str2.hashCode();
                if (hashCode != -209386693) {
                    if (hashCode != 96784904) {
                        if (hashCode != 506681154) {
                            if (hashCode == 1783213012 && str2.equals(RequestParamConstant.CALLBACK_INFER)) {
                                AvailableRspData availableRspData = (AvailableRspData) ParserUtil.getDataFromJson(str, AvailableRspData.class);
                                String access$getTAG2 = AILivePhotoSlowMotionClient.access$getTAG(this.this$0);
                                AILog.i(access$getTAG2, "slowMotionRspData = " + availableRspData + ",callbackType = " + str2);
                                if (availableRspData != null && this.this$0.isActive(this.$request) && (slowMotionCallback4 = this.$callback) != null) {
                                    slowMotionCallback4.onDataAvailable(availableRspData);
                                    return;
                                }
                                return;
                            }
                            return;
                        } else if (str2.equals(RequestParamConstant.CALLBACK_DOWNLOAD)) {
                            processRspData = (ProcessRspData) ParserUtil.getDataFromJson(str, ProcessRspData.class);
                            String access$getTAG3 = AILivePhotoSlowMotionClient.access$getTAG(this.this$0);
                            AILog.i(access$getTAG3, "SLOWMOTION  RspData = " + processRspData + ",callbackType = " + str2);
                            if (processRspData == null || !this.this$0.isActive(this.$request) || (slowMotionCallback2 = this.$callback) == null) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else if (str2.equals("error")) {
                        ErrorData errorData = (ErrorData) ParserUtil.getDataFromJson(str, ErrorData.class);
                        String access$getTAG4 = AILivePhotoSlowMotionClient.access$getTAG(this.this$0);
                        AILog.i(access$getTAG4, "SLOWMOTION  RspData = " + errorData + ",callbackType = " + str2);
                        if (errorData != null && this.this$0.isActive(this.$request) && (slowMotionCallback3 = this.$callback) != null) {
                            slowMotionCallback3.onError(errorData.getErrorCode(), errorData.getErrorMsg(), null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (str2.equals(RequestParamConstant.CALLBACK_UPLOAD)) {
                    processRspData = (ProcessRspData) ParserUtil.getDataFromJson(str, ProcessRspData.class);
                    String access$getTAG5 = AILivePhotoSlowMotionClient.access$getTAG(this.this$0);
                    AILog.i(access$getTAG5, "SLOWMOTION  RspData = " + processRspData + ",callbackType = " + str2);
                    if (processRspData == null || !this.this$0.isActive(this.$request) || (slowMotionCallback2 = this.$callback) == null) {
                        return;
                    }
                } else {
                    return;
                }
                slowMotionCallback2.onProcess(processRspData);
            }

            @Override // com.oplus.aiunit.aikit.base.callback.BaseCallback
            public void onError(int i, String str, String str2) {
                SlowMotionCallback slowMotionCallback2 = this.$callback;
                if (slowMotionCallback2 != null) {
                    slowMotionCallback2.onError(i, str, str2);
                }
            }
        }, RequestParamConstant.METHOD_SLOW_MOTION);
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClient, com.oplus.aiunit.aikit.base.aisdk.common.BaseClientInterface
    public String getAlgorithmVersion() {
        return super.getAlgorithmVersion();
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClientInterface
    public String getPluginDetectName() {
        return "cloud_slow_motion";
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClientInterface
    public String getPluginSceneName() {
        return "cloud_slow_motion";
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClient, com.oplus.aiunit.aikit.base.aisdk.common.BaseClientInterface
    public String getPluginVersion() {
        return super.getPluginVersion();
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClientInterface
    public String getSdkVersion() {
        return BuildConfig.VERSION_NAME;
    }

    public final boolean isActive(List<SlowMotionRequest> list) {
        Intrinsics.checkNotNullParameter(list, "requests");
        for (SlowMotionRequest slowMotionRequest : list) {
            boolean containsKey = this.canceledRequests.containsKey(slowMotionRequest.getRequestId());
            String tag = getTAG();
            String requestId = slowMotionRequest.getRequestId();
            AILog.i(tag, "isActive " + requestId + " put " + containsKey + " in " + this);
            if (containsKey) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AILivePhotoSlowMotionClient(Context context, String str, SlowMotionDetector slowMotionDetector) {
        super(context, str, slowMotionDetector, TAGG);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "appTag");
        Intrinsics.checkNotNullParameter(slowMotionDetector, "detector");
        this.canceledRequests = new ConcurrentHashMap<>();
    }

    public /* synthetic */ AILivePhotoSlowMotionClient(Context context, String str, SlowMotionDetector slowMotionDetector, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i & 4) != 0 ? new SlowMotionDetector(context, str, "cloud_slow_motion") : slowMotionDetector);
    }
}
