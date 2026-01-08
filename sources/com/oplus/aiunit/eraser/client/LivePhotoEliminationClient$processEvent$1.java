package com.oplus.aiunit.eraser.client;

import android.net.Uri;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.eraser.request.LivePhotoEliminationRequest;
import com.oplus.aiunit.eraser.slot.LivePhotoEliminationInputSlot;
import com.oplus.aiunit.eraser.slot.LivePhotoEliminationOutputSlot;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LivePhotoEliminationClient$processEvent$1 implements AIConnector.Action<String> {

    /* renamed from: a  reason: collision with root package name */
    public final String f1658a;
    public final Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ LivePhotoEliminationClient e;
    public final /* synthetic */ Object f;

    public LivePhotoEliminationClient$processEvent$1(String str, Object obj, LivePhotoEliminationClient livePhotoEliminationClient, Object obj2) {
        this.c = str;
        this.d = obj;
        this.e = livePhotoEliminationClient;
        this.f = obj2;
        this.f1658a = str;
        this.b = obj;
    }

    public final Object getSaveCallback() {
        return this.b;
    }

    public final String getSaveMethods() {
        return this.f1658a;
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public String failure(ErrorCode errorCode, String str) {
        return (String) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
    }

    @Override // com.oplus.aiunit.core.AIConnector.Action
    public String run() {
        String str;
        String str2;
        String access$getTAG = LivePhotoEliminationClient.access$getTAG(this.e);
        String str3 = this.c;
        AILog.i(access$getTAG, "LIVEPHOTO process:" + str3);
        FrameInputSlot createInputSlot = LivePhotoEliminationClient.access$getDetector(this.e).createInputSlot();
        Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
        LivePhotoEliminationInputSlot livePhotoEliminationInputSlot = (LivePhotoEliminationInputSlot) createInputSlot;
        String str4 = this.c;
        int hashCode = str4.hashCode();
        if (hashCode == -1554104458) {
            str = RequestParamConstant.METHOD_RELEASE_LIVEPHOTO_ELIMINATION;
            if (str4.equals(str)) {
                str2 = "";
                livePhotoEliminationInputSlot.setMethodInput(str, str2);
            }
        } else if (hashCode == -876220635) {
            str = RequestParamConstant.METHOD_CANCEL_LIVEPHOTO_ELIMINATION;
            if (str4.equals(str)) {
                Object obj = this.f;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                str2 = (String) obj;
                livePhotoEliminationInputSlot.setMethodInput(str, str2);
            }
        } else if (hashCode != 1062240443) {
            if (hashCode == 1435232174 && str4.equals(RequestParamConstant.METHOD_LIVEPHOTO_ELIMINATION)) {
                AILog.i(LivePhotoEliminationClient.access$getTAG(this.e), "LIVEPHOTO process METHOD_LIVEPHOTO_ELIMINATION");
                Object obj2 = this.f;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.oplus.aiunit.eraser.request.LivePhotoEliminationRequest");
                LivePhotoEliminationRequest livePhotoEliminationRequest = (LivePhotoEliminationRequest) obj2;
                livePhotoEliminationInputSlot.setLivePhotoEliminationInput(LivePhotoEliminationClient.access$getContext(this.e), livePhotoEliminationRequest);
                AILog.i(LivePhotoEliminationClient.access$getTAG(this.e), "LIVEPHOTO process grantUriPermission AiSubSystemConstants.AIUNIT_PACKAGE_NAME is com.oplus.aiunit");
                LivePhotoEliminationClient.access$getContext(this.e).grantUriPermission("com.oplus.aiunit", Uri.parse(livePhotoEliminationRequest.getVideoUri()), 1);
                LivePhotoEliminationClient.access$getContext(this.e).grantUriPermission("com.oplus.aiunit", Uri.parse(livePhotoEliminationRequest.getVideoBackUri()), 2);
            }
        } else if (str4.equals(RequestParamConstant.METHOD_INIT_LIVEPHOTO_ELIMINATION)) {
            AILog.i(LivePhotoEliminationClient.access$getTAG(this.e), "LIVEPHOTO process METHOD_INIT_LIVEPHOTO_ELIMINATION");
            livePhotoEliminationInputSlot.setInitInput();
        }
        livePhotoEliminationInputSlot.setMessenger(new IAIMessenger.Stub(this.e, this) { // from class: com.oplus.aiunit.eraser.client.LivePhotoEliminationClient$processEvent$1$run$messenger$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ LivePhotoEliminationClient f1659a;
            public final /* synthetic */ LivePhotoEliminationClient$processEvent$1 b;

            {
                this.f1659a = r1;
                this.b = r2;
            }

            @Override // com.oplus.aiunit.core.callback.IAIMessenger
            public int send(FramePackage framePackage) {
                Unit unit;
                if (framePackage != null) {
                    LivePhotoEliminationClient livePhotoEliminationClient = this.f1659a;
                    LivePhotoEliminationClient$processEvent$1 livePhotoEliminationClient$processEvent$1 = this.b;
                    livePhotoEliminationClient.a(framePackage, (FramePackage) livePhotoEliminationClient$processEvent$1.getSaveCallback(), livePhotoEliminationClient$processEvent$1.getSaveMethods());
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit != null) {
                    return ErrorCode.kErrorNone.value();
                }
                throw new IllegalStateException("IAIMessenger framePackage null");
            }
        });
        FrameOutputSlot createOutputSlot = LivePhotoEliminationClient.access$getDetector(this.e).createOutputSlot();
        Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
        LivePhotoEliminationOutputSlot livePhotoEliminationOutputSlot = (LivePhotoEliminationOutputSlot) createOutputSlot;
        ErrorCode process = LivePhotoEliminationClient.access$getDetector(this.e).process(livePhotoEliminationInputSlot, livePhotoEliminationOutputSlot);
        if (process == ErrorCode.kErrorNotReady || process == ErrorCode.kErrorConfigInvalid) {
            AILog.i(LivePhotoEliminationClient.access$getTAG(this.e), "LIVEPHOTO processEvent: need to recreate config package");
            LivePhotoEliminationClient.access$getDetector(this.e).start();
            LivePhotoEliminationClient.access$getDetector(this.e).process(livePhotoEliminationInputSlot, livePhotoEliminationOutputSlot);
        }
        String jsonResult = livePhotoEliminationOutputSlot.getJsonResult();
        String access$getTAG2 = LivePhotoEliminationClient.access$getTAG(this.e);
        String str5 = this.c;
        AILog.i(access$getTAG2, "LIVEPHOTO process:" + str5 + " return");
        String access$getTAG3 = LivePhotoEliminationClient.access$getTAG(this.e);
        AILog.i(access$getTAG3, "LIVEPHOTO oSlot jsonString:" + jsonResult);
        LivePhotoEliminationClient livePhotoEliminationClient = this.e;
        Intrinsics.checkNotNull(jsonResult);
        LivePhotoEliminationClient.access$handleOSlotResult(livePhotoEliminationClient, jsonResult, this.d);
        return livePhotoEliminationOutputSlot.getJsonResult();
    }
}
