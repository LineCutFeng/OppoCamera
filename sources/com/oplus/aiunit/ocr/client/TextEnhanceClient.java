package com.oplus.aiunit.ocr.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.ocr.detector.TextEnhanceDetector;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextEnhanceClient.kt */
/* loaded from: classes7.dex */
public final class TextEnhanceClient extends AIConnector<FrameInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "TextEnhanceClient";

    /* compiled from: TextEnhanceClient.kt */
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TextEnhanceClient(Context context) {
        super(context, new TextEnhanceDetector(context), TAG);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Bitmap process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (Bitmap) runAction(new AIConnector.Action<Bitmap>(this, bitmap) { // from class: com.oplus.aiunit.ocr.client.TextEnhanceClient$process$1
            public final /* synthetic */ Bitmap $bitmap;
            public final /* synthetic */ TextEnhanceClient this$0;

            {
                this.this$0 = r1;
                this.$bitmap = r2;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Bitmap failure(ErrorCode errorCode, String str) {
                return (Bitmap) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Bitmap run() {
                FrameInputSlot createInputSlot = TextEnhanceClient.access$getDetector(this.this$0).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                FrameOutputSlot createOutputSlot = TextEnhanceClient.access$getDetector(this.this$0).createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                createInputSlot.setTargetBitmap(this.$bitmap);
                TextEnhanceClient.access$getDetector(this.this$0).process(createInputSlot, createOutputSlot);
                return createOutputSlot.getOutputBitmap();
            }
        });
    }
}
