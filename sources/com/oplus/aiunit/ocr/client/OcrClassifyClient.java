package com.oplus.aiunit.ocr.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.ocr.detector.OCRTextPreClassifyDetector;
import com.oplus.aiunit.ocr.result.OCRTextPreClassifyResult;
import com.oplus.aiunit.ocr.slot.OCRTextPreClassifyOutputSlot;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OcrClassifyClient.kt */
/* loaded from: classes7.dex */
public final class OcrClassifyClient extends AIConnector<FrameInputSlot, OCRTextPreClassifyOutputSlot> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "OcrClassifyClient";

    /* compiled from: OcrClassifyClient.kt */
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OcrClassifyClient(Context context, OCRTextPreClassifyDetector oCRTextPreClassifyDetector) {
        super(context, oCRTextPreClassifyDetector, TAG);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oCRTextPreClassifyDetector, "detector");
    }

    public final OCRTextPreClassifyResult process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (OCRTextPreClassifyResult) runAction(new AIConnector.Action<OCRTextPreClassifyResult>(this, bitmap) { // from class: com.oplus.aiunit.ocr.client.OcrClassifyClient$process$1
            public final /* synthetic */ Bitmap $bitmap;
            public final /* synthetic */ OcrClassifyClient this$0;

            {
                this.this$0 = r1;
                this.$bitmap = r2;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public OCRTextPreClassifyResult failure(ErrorCode errorCode, String str) {
                return (OCRTextPreClassifyResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public OCRTextPreClassifyResult run() {
                FrameInputSlot createInputSlot = OcrClassifyClient.access$getDetector(this.this$0).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                FrameOutputSlot createOutputSlot = OcrClassifyClient.access$getDetector(this.this$0).createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                OCRTextPreClassifyOutputSlot oCRTextPreClassifyOutputSlot = (OCRTextPreClassifyOutputSlot) createOutputSlot;
                if (createInputSlot.setTargetBitmap(this.$bitmap) != 0) {
                    return null;
                }
                OcrClassifyClient.access$getDetector(this.this$0).process(createInputSlot, oCRTextPreClassifyOutputSlot);
                return oCRTextPreClassifyOutputSlot.getTextPreClassifyResult();
            }
        });
    }
}
