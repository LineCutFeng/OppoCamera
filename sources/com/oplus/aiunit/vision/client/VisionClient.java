package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VisionClient.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B)\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0015\u0010\r\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u001f\u0010\u0011\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/client/VisionClient;", "I", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "O", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "Lcom/oplus/aiunit/core/AIConnector;", "context", "Landroid/content/Context;", "detector", "Lcom/oplus/aiunit/core/base/FrameDetector;", TriggerEvent.NOTIFICATION_TAG, "", "(Landroid/content/Context;Lcom/oplus/aiunit/core/base/FrameDetector;Ljava/lang/String;)V", "processEngine", "bitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;)Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "processInner", "useShMem", "", "(Landroid/graphics/Bitmap;Z)Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public class VisionClient<I extends BitmapInputSlot, O extends FrameOutputSlot> extends AIConnector<I, O> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public VisionClient(Context context, FrameDetector<I, O> frameDetector, String str) {
        super(context, frameDetector, str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(frameDetector, "detector");
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
    }

    public static /* synthetic */ FrameOutputSlot processInner$default(VisionClient visionClient, Bitmap bitmap, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            return visionClient.processInner(bitmap, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processInner");
    }

    public final O processEngine(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (O) ((FrameOutputSlot) runAction(new AIConnector.Action<O>(this, bitmap) { // from class: com.oplus.aiunit.vision.client.VisionClient$processEngine$1
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ VisionClient<I, O> this$0;

            {
                this.this$0 = r1;
                this.$bitmap = r2;
            }

            /* JADX WARN: Incorrect return type in method signature: (Lcom/oplus/aiunit/core/protocol/common/ErrorCode;Ljava/lang/String;)TO; */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            public FrameOutputSlot failure(ErrorCode errorCode, String str) {
                return (FrameOutputSlot) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            /* JADX WARN: Incorrect return type in method signature: ()TO; */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            public FrameOutputSlot run() {
                FrameInputSlot createInputSlot = this.this$0.getDetector().createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
                if (bitmapInputSlot.setTargetBitmap(this.$bitmap) != 0) {
                    return null;
                }
                FrameOutputSlot createOutputSlot = this.this$0.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                this.this$0.getDetector().process(bitmapInputSlot, createOutputSlot);
                return createOutputSlot;
            }
        }));
    }

    public final O processInner(Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (O) ((FrameOutputSlot) runAction(new AIConnector.Action<O>(this, bitmap, z) { // from class: com.oplus.aiunit.vision.client.VisionClient$processInner$1
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ boolean $useShMem;
            final /* synthetic */ VisionClient<I, O> this$0;

            {
                this.this$0 = r1;
                this.$bitmap = r2;
                this.$useShMem = r3;
            }

            /* JADX WARN: Incorrect return type in method signature: (Lcom/oplus/aiunit/core/protocol/common/ErrorCode;Ljava/lang/String;)TO; */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            public FrameOutputSlot failure(ErrorCode errorCode, String str) {
                return (FrameOutputSlot) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            /* JADX WARN: Incorrect return type in method signature: ()TO; */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            public FrameOutputSlot run() {
                FrameInputSlot createInputSlot = this.this$0.getDetector().createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
                if (bitmapInputSlot.setValue(this.$bitmap, this.$useShMem) != 0) {
                    return null;
                }
                FrameOutputSlot createOutputSlot = this.this$0.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                this.this$0.getDetector().process(bitmapInputSlot, createOutputSlot);
                return createOutputSlot;
            }
        }));
    }
}
