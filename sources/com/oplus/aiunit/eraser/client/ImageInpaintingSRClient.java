package com.oplus.aiunit.eraser.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.detector.ImageInpaintingSRDetector;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImageInpaintingSRClient extends AIConnector<FrameInputSlot, FrameOutputSlot> {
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
    public ImageInpaintingSRClient(Context context) {
        super(context, new ImageInpaintingSRDetector(context), "ImageInpaintingSRClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @JvmOverloads
    public final Bitmap superResolution(Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "img");
        if (!bitmap.isRecycled() && bitmap.getByteCount() != 0) {
            return (Bitmap) runAction(new AIConnector.Action<Bitmap>(this, bitmap, i) { // from class: com.oplus.aiunit.eraser.client.ImageInpaintingSRClient$superResolution$1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ ImageInpaintingSRClient f1640a;
                public final /* synthetic */ Bitmap b;
                public final /* synthetic */ int c;

                {
                    this.f1640a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public Bitmap failure(ErrorCode errorCode, String str) {
                    return (Bitmap) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public Bitmap run() {
                    FrameInputSlot createInputSlot = ImageInpaintingSRClient.access$getDetector(this.f1640a).createInputSlot();
                    Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                    String str = null;
                    if (createInputSlot.setTargetBitmap(this.b, Boolean.TRUE) == 0) {
                        createInputSlot.setCustomParam("input_source", String.valueOf(this.c));
                        FrameOutputSlot createOutputSlot = ImageInpaintingSRClient.access$getDetector(this.f1640a).createOutputSlot();
                        ImageInpaintingSRClient.access$getDetector(this.f1640a).process(createInputSlot, createOutputSlot);
                        String access$getTAG = ImageInpaintingSRClient.access$getTAG(this.f1640a);
                        Bitmap outputBitmap = createOutputSlot.getOutputBitmap();
                        if (outputBitmap != null) {
                            str = InpaintClientKt.toSimpleString(outputBitmap);
                        }
                        AILog.d(access$getTAG, "superResolution() end , " + str);
                        return createOutputSlot.getOutputBitmap();
                    }
                    AILog.d(ImageInpaintingSRClient.access$getTAG(this.f1640a), "superResolution() end , result null.");
                    return null;
                }
            });
        }
        AILog.d(getTAG(), "superResolution() param is invalid.");
        return null;
    }
}
