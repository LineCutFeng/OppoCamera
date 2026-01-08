package com.oplus.aiunit.eraser.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.data.ImageInteractiveSegmentationResult;
import com.oplus.aiunit.eraser.detector.ImageInteractiveSegDetector;
import com.oplus.aiunit.eraser.slot.ImageInteractiveSegmentationOutputSlot;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImageInteractiveSegClient extends AIConnector<FrameInputSlot, ImageInteractiveSegmentationOutputSlot> {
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
    public ImageInteractiveSegClient(Context context) {
        super(context, new ImageInteractiveSegDetector(context), "ImageInteractiveSegClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final ImageInteractiveSegmentationResult process(Bitmap bitmap, Bitmap bitmap2) {
        Intrinsics.checkNotNullParameter(bitmap, "orgImg");
        Intrinsics.checkNotNullParameter(bitmap2, "circleImg");
        return (ImageInteractiveSegmentationResult) runAction(new AIConnector.Action<ImageInteractiveSegmentationResult>(this, bitmap, bitmap2) { // from class: com.oplus.aiunit.eraser.client.ImageInteractiveSegClient$process$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ImageInteractiveSegClient f1641a;
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ Bitmap c;

            {
                this.f1641a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public ImageInteractiveSegmentationResult failure(ErrorCode errorCode, String str) {
                return (ImageInteractiveSegmentationResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public ImageInteractiveSegmentationResult run() {
                ImageInteractiveSegmentationResult imageInteractiveSegmentationResult;
                AILog.i(ImageInteractiveSegClient.access$getTAG(this.f1641a), "start image interactive seg.");
                String access$getTAG = ImageInteractiveSegClient.access$getTAG(this.f1641a);
                String simpleString = InpaintClientKt.toSimpleString(this.b);
                String simpleString2 = InpaintClientKt.toSimpleString(this.c);
                AILog.i(access$getTAG, "process orgImg = " + simpleString + " , circleImg = " + simpleString2);
                FrameInputSlot createInputSlot = ImageInteractiveSegClient.access$getDetector(this.f1641a).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                Bitmap bitmap3 = this.b;
                Boolean bool = Boolean.TRUE;
                if (createInputSlot.setTargetBitmap(bitmap3, bool) == 0) {
                    createInputSlot.setBitmap(this.c, "mask", bool);
                    FrameOutputSlot createOutputSlot = ImageInteractiveSegClient.access$getDetector(this.f1641a).createOutputSlot();
                    Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                    ImageInteractiveSegmentationOutputSlot imageInteractiveSegmentationOutputSlot = (ImageInteractiveSegmentationOutputSlot) createOutputSlot;
                    imageInteractiveSegmentationResult = imageInteractiveSegmentationOutputSlot.getResult(ImageInteractiveSegClient.access$getDetector(this.f1641a).process(createInputSlot, imageInteractiveSegmentationOutputSlot).value());
                } else {
                    imageInteractiveSegmentationResult = null;
                }
                String access$getTAG2 = ImageInteractiveSegClient.access$getTAG(this.f1641a);
                AILog.i(access$getTAG2, "process result = " + imageInteractiveSegmentationResult);
                return imageInteractiveSegmentationResult;
            }
        });
    }
}
