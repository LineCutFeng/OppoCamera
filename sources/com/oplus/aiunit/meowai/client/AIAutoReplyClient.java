package com.oplus.aiunit.meowai.client;

import android.content.Context;
import com.baidu.mapauto.auth.net.a;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.meowai.detector.AIAutoReplyDetector;
import com.oplus.aiunit.meowai.result.AIAutoReplyResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000b\fB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/meowai/client/AIAutoReplyClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "process", "Lcom/oplus/aiunit/meowai/result/AIAutoReplyResult;", "jsonString", "", "AIAutoReplyProcessAction", "Companion", "Detector_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class AIAutoReplyClient extends AIConnector<FrameInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u000f\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/meowai/client/AIAutoReplyClient$AIAutoReplyProcessAction;", "Lcom/oplus/aiunit/core/AIConnector$Action;", "Lcom/oplus/aiunit/meowai/result/AIAutoReplyResult;", "run", "()Lcom/oplus/aiunit/meowai/result/AIAutoReplyResult;", "", a.b, "Ljava/lang/String;", "getJsonString", "()Ljava/lang/String;", "setJsonString", "(Ljava/lang/String;)V", "jsonString", "<init>", "(Lcom/oplus/aiunit/meowai/client/AIAutoReplyClient;Ljava/lang/String;)V", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public final class AIAutoReplyProcessAction implements AIConnector.Action<AIAutoReplyResult> {

        /* renamed from: a  reason: collision with root package name */
        public String f1693a;
        public final /* synthetic */ AIAutoReplyClient b;

        public AIAutoReplyProcessAction(AIAutoReplyClient aIAutoReplyClient, String str) {
            Intrinsics.checkNotNullParameter(str, "jsonString");
            this.b = aIAutoReplyClient;
            this.f1693a = str;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public AIAutoReplyResult failure(ErrorCode errorCode, String str) {
            return (AIAutoReplyResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
        }

        public final String getJsonString() {
            return this.f1693a;
        }

        public final void setJsonString(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f1693a = str;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public AIAutoReplyResult run() {
            FrameInputSlot createInputSlot = this.b.getDetector().createInputSlot();
            AILog.d(this.b.getTAG(), "AIAutoReplyProcessAction() start");
            createInputSlot.setJsonSource(this.f1693a);
            FrameOutputSlot createOutputSlot = this.b.getDetector().createOutputSlot();
            Intrinsics.checkNotNullExpressionValue(createOutputSlot, "detector.createOutputSlot()");
            this.b.getDetector().process(createInputSlot, createOutputSlot);
            AIAutoReplyResult.Companion companion = AIAutoReplyResult.Companion;
            String jsonResult = createOutputSlot.getJsonResult();
            Intrinsics.checkNotNullExpressionValue(jsonResult, "oSlot.jsonResult");
            AIAutoReplyResult fromJson = companion.fromJson(jsonResult);
            fromJson.setJsonStr(createOutputSlot.getJsonResult());
            String tag = this.b.getTAG();
            AILog.d(tag, "AIAutoReplyProcessAction() end, result:=" + fromJson);
            return fromJson;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/meowai/client/AIAutoReplyClient$Companion;", "", "", "TAG", "Ljava/lang/String;", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIAutoReplyClient(Context context) {
        super(context, new AIAutoReplyDetector(context), "AIAutoReplyClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final AIAutoReplyResult process(String str) {
        Intrinsics.checkNotNullParameter(str, "jsonString");
        return (AIAutoReplyResult) runAction(new AIAutoReplyProcessAction(this, str));
    }
}
