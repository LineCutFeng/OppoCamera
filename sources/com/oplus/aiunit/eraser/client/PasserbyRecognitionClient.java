package com.oplus.aiunit.eraser.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.data.PasserbyRecognitionResult;
import com.oplus.aiunit.eraser.data.SegmentData;
import com.oplus.aiunit.eraser.detector.PasserbyRecognitionDetector;
import com.oplus.aiunit.eraser.slot.PasserbyRecognitionOutputSlot;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PasserbyRecognitionClient extends AIConnector<FrameInputSlot, PasserbyRecognitionOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public String f1661a = "";

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PasserbyRecognitionClient(Context context) {
        super(context, new PasserbyRecognitionDetector(context), "PasserbyRecognitionClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final String getJsonResult() {
        return this.f1661a;
    }

    public final PasserbyRecognitionResult processStage(Bitmap bitmap, Bitmap bitmap2, SegmentData segmentData) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "segmentMask");
        Intrinsics.checkNotNullParameter(segmentData, "segmentData");
        return (PasserbyRecognitionResult) runAction(new AIConnector.Action<PasserbyRecognitionResult>(this, bitmap, bitmap2, segmentData) { // from class: com.oplus.aiunit.eraser.client.PasserbyRecognitionClient$processStage$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ PasserbyRecognitionClient f1662a;
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ Bitmap c;
            public final /* synthetic */ SegmentData d;

            {
                this.f1662a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public PasserbyRecognitionResult failure(ErrorCode errorCode, String str) {
                return (PasserbyRecognitionResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public PasserbyRecognitionResult run() {
                FrameInputSlot createInputSlot = PasserbyRecognitionClient.access$getDetector(this.f1662a).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                FrameOutputSlot createOutputSlot = PasserbyRecognitionClient.access$getDetector(this.f1662a).createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                PasserbyRecognitionOutputSlot passerbyRecognitionOutputSlot = (PasserbyRecognitionOutputSlot) createOutputSlot;
                createInputSlot.setTargetBitmap(this.b);
                createInputSlot.setBitmap(this.c, "maskImage", Boolean.TRUE);
                createInputSlot.setJsonSource(this.d.toJson());
                String access$getTAG = PasserbyRecognitionClient.access$getTAG(this.f1662a);
                String jsonSource = createInputSlot.getJsonSource();
                AILog.d(access$getTAG, "segmentData = " + jsonSource);
                ErrorCode process = PasserbyRecognitionClient.access$getDetector(this.f1662a).process(createInputSlot, passerbyRecognitionOutputSlot);
                PasserbyRecognitionClient passerbyRecognitionClient = this.f1662a;
                String jsonResult = passerbyRecognitionOutputSlot.getJsonResult();
                Intrinsics.checkNotNullExpressionValue(jsonResult, "getJsonResult(...)");
                PasserbyRecognitionClient.access$setJsonResult$p(passerbyRecognitionClient, jsonResult);
                String access$getTAG2 = PasserbyRecognitionClient.access$getTAG(this.f1662a);
                String access$getJsonResult$p = PasserbyRecognitionClient.access$getJsonResult$p(this.f1662a);
                AILog.d(access$getTAG2, "jsonResult = " + access$getJsonResult$p);
                return passerbyRecognitionOutputSlot.getResult(process.value());
            }
        });
    }
}
