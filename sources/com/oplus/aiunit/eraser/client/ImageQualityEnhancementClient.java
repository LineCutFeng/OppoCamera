package com.oplus.aiunit.eraser.client;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.data.ImageQualityEnhancementResult;
import com.oplus.aiunit.eraser.detector.ImageQualityEnhancementDetector;
import com.oplus.aiunit.eraser.slot.ImageQualityEnhancementOutputSlot;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImageQualityEnhancementClient extends AIConnector<BitmapInputSlot, ImageQualityEnhancementOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* loaded from: classes6.dex */
    public final class ImageQualityEnhancementAction implements AIConnector.Action<ImageQualityEnhancementResult> {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f1646a;
        public String b = "";
        public double c;
        public double d;
        public double e;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public ImageQualityEnhancementAction() {
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public ImageQualityEnhancementResult failure(ErrorCode errorCode, String str) {
            Intrinsics.checkNotNullParameter(errorCode, "code");
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            ImageQualityEnhancementResult imageQualityEnhancementResult = new ImageQualityEnhancementResult();
            imageQualityEnhancementResult.setCode(errorCode.value());
            imageQualityEnhancementResult.setMsg(str);
            return imageQualityEnhancementResult;
        }

        public final Bitmap getBitmap() {
            return this.f1646a;
        }

        public final String getBitmapId() {
            return this.b;
        }

        public final double getDigitalZoomRatio() {
            return this.e;
        }

        public final double getFocalLength() {
            return this.c;
        }

        public final double getFocalLength35mm() {
            return this.d;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public ImageQualityEnhancementResult run() {
            Bitmap bitmap;
            Bitmap bitmap2 = this.f1646a;
            String str = null;
            if (bitmap2 == null) {
                return null;
            }
            String tag = ImageQualityEnhancementClient.this.getTAG();
            int width = bitmap2.getWidth();
            int height = bitmap2.getHeight();
            AILog.d(tag, "process bitmap " + width + " ," + height);
            FrameInputSlot createInputSlot = ImageQualityEnhancementClient.this.getDetector().createInputSlot();
            Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
            BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
            if (bitmapInputSlot.setValue(bitmap2, true, true) == 0) {
                bitmapInputSlot.setCustomParam("focalLength", String.valueOf(this.c));
                bitmapInputSlot.setCustomParam("focalLength35mm", String.valueOf(this.d));
                bitmapInputSlot.setCustomParam("digitalZoomRatio", String.valueOf(this.e));
                String tag2 = ImageQualityEnhancementClient.this.getTAG();
                double d = this.c;
                double d2 = this.d;
                double d3 = this.e;
                AILog.d(tag2, "focalLength: " + d + ", focalLength35mm: " + d2 + ", digitalZoomRatio: " + d3);
                FrameOutputSlot createOutputSlot = ImageQualityEnhancementClient.this.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                ImageQualityEnhancementOutputSlot imageQualityEnhancementOutputSlot = (ImageQualityEnhancementOutputSlot) createOutputSlot;
                ImageQualityEnhancementResult result = imageQualityEnhancementOutputSlot.getResult(ImageQualityEnhancementClient.this.getDetector().process(bitmapInputSlot, imageQualityEnhancementOutputSlot).value());
                ColorSpace colorSpace = bitmap2.getColorSpace();
                if (!(colorSpace == null || (bitmap = result.getBitmap()) == null)) {
                    bitmap.setColorSpace(colorSpace);
                }
                String tag3 = ImageQualityEnhancementClient.this.getTAG();
                Bitmap bitmap3 = result.getBitmap();
                if (bitmap3 != null) {
                    str = InpaintClientKt.toSimpleString(bitmap3);
                }
                AILog.d(tag3, "process result = " + str + " , " + result);
                return result;
            }
            ImageQualityEnhancementResult imageQualityEnhancementResult = new ImageQualityEnhancementResult();
            imageQualityEnhancementResult.setCode(ErrorCode.kErrorProcessFail.value());
            imageQualityEnhancementResult.setMsg("ImageQualityEnhancementResult(), set bitmap failed.");
            return imageQualityEnhancementResult;
        }

        public final void setBitmap(Bitmap bitmap) {
            this.f1646a = bitmap;
        }

        public final void setBitmapId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.b = str;
        }

        public final void setDigitalZoomRatio(double d) {
            this.e = d;
        }

        public final void setFocalLength(double d) {
            this.c = d;
        }

        public final void setFocalLength35mm(double d) {
            this.d = d;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImageQualityEnhancementClient(Context context) {
        super(context, new ImageQualityEnhancementDetector(context), "ImageQualityEnhancementClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ ImageQualityEnhancementResult process$default(ImageQualityEnhancementClient imageQualityEnhancementClient, Bitmap bitmap, String str, double d, double d2, double d3, int i, Object obj) {
        double d4;
        if ((i & 16) != 0) {
            d4 = -1.0d;
        } else {
            d4 = d3;
        }
        return imageQualityEnhancementClient.process(bitmap, str, d, d2, d4);
    }

    @JvmOverloads
    public final ImageQualityEnhancementResult process(Bitmap bitmap, String str, double d, double d2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(str, "bitmapId");
        return process$default(this, bitmap, str, d, d2, 0.0d, 16, null);
    }

    public final void stopProcess() {
        AILog.d(getTAG(), "stop process: image quality enhancement.");
        stop();
    }

    @JvmOverloads
    public final ImageQualityEnhancementResult process(Bitmap bitmap, String str, double d, double d2, double d3) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(str, "bitmapId");
        String tag = getTAG();
        int unstableRunningType = getDetector().getUnstableRunningType();
        AILog.d(tag, "process runType = " + unstableRunningType);
        ImageQualityEnhancementAction imageQualityEnhancementAction = new ImageQualityEnhancementAction();
        imageQualityEnhancementAction.setBitmap(bitmap);
        imageQualityEnhancementAction.setBitmapId(str);
        imageQualityEnhancementAction.setFocalLength(d);
        imageQualityEnhancementAction.setFocalLength35mm(d2);
        imageQualityEnhancementAction.setDigitalZoomRatio(d3);
        return (ImageQualityEnhancementResult) runAction(imageQualityEnhancementAction);
    }
}
