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
import com.oplus.aiunit.eraser.data.DeReflectionResult;
import com.oplus.aiunit.eraser.detector.DeReflectionDetector;
import com.oplus.aiunit.eraser.slot.DeReflectionOutputSlot;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImageDeReflectionClient extends AIConnector<BitmapInputSlot, DeReflectionOutputSlot> {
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
    public final class DeReflectionAction implements AIConnector.Action<DeReflectionResult> {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f1637a;
        public int b = 20;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public DeReflectionAction() {
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public DeReflectionResult failure(ErrorCode errorCode, String str) {
            Intrinsics.checkNotNullParameter(errorCode, "code");
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            DeReflectionResult deReflectionResult = new DeReflectionResult();
            deReflectionResult.setCode(errorCode.value());
            deReflectionResult.setMsg(str);
            return deReflectionResult;
        }

        public final Bitmap getBitmap() {
            return this.f1637a;
        }

        public final int getTimeout() {
            return this.b;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public DeReflectionResult run() {
            Bitmap bitmap;
            Bitmap bitmap2 = this.f1637a;
            String str = null;
            if (bitmap2 == null) {
                return null;
            }
            String tag = ImageDeReflectionClient.this.getTAG();
            int width = bitmap2.getWidth();
            int height = bitmap2.getHeight();
            AILog.d(tag, "process bitmap " + width + " ," + height);
            FrameInputSlot createInputSlot = ImageDeReflectionClient.this.getDetector().createInputSlot();
            Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
            BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
            if (bitmapInputSlot.setValue(bitmap2, true, true) == 0) {
                bitmapInputSlot.setCustomParam(RequestParamConstant.PARAM_KEY_TIME_OUT, String.valueOf(this.b));
                String tag2 = ImageDeReflectionClient.this.getTAG();
                int i = this.b;
                AILog.d(tag2, "timeout: " + i);
                FrameOutputSlot createOutputSlot = ImageDeReflectionClient.this.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                DeReflectionOutputSlot deReflectionOutputSlot = (DeReflectionOutputSlot) createOutputSlot;
                DeReflectionResult result = deReflectionOutputSlot.getResult(ImageDeReflectionClient.this.getDetector().process(bitmapInputSlot, deReflectionOutputSlot).value());
                ColorSpace colorSpace = bitmap2.getColorSpace();
                if (!(colorSpace == null || (bitmap = result.getBitmap()) == null)) {
                    bitmap.setColorSpace(colorSpace);
                }
                String tag3 = ImageDeReflectionClient.this.getTAG();
                Bitmap bitmap3 = result.getBitmap();
                if (bitmap3 != null) {
                    str = InpaintClientKt.toSimpleString(bitmap3);
                }
                AILog.d(tag3, "process result = " + str + " , " + result);
                return result;
            }
            DeReflectionResult deReflectionResult = new DeReflectionResult();
            deReflectionResult.setCode(ErrorCode.kErrorProcessFail.value());
            deReflectionResult.setMsg("DeReflectionResult(), set bitmap failed.");
            return deReflectionResult;
        }

        public final void setBitmap(Bitmap bitmap) {
            this.f1637a = bitmap;
        }

        public final void setTimeout(int i) {
            this.b = i;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImageDeReflectionClient(Context context) {
        super(context, new DeReflectionDetector(context), "ImageDeReflectionClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ DeReflectionResult process$default(ImageDeReflectionClient imageDeReflectionClient, Bitmap bitmap, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 20;
        }
        return imageDeReflectionClient.process(bitmap, i);
    }

    @JvmOverloads
    public final DeReflectionResult process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, 0, 2, null);
    }

    public final void stopProcess() {
        AILog.d(getTAG(), "stop process: image deReflection.");
        stop();
    }

    @JvmOverloads
    public final DeReflectionResult process(Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        String tag = getTAG();
        int unstableRunningType = getDetector().getUnstableRunningType();
        AILog.d(tag, "process runType = " + unstableRunningType);
        DeReflectionAction deReflectionAction = new DeReflectionAction();
        deReflectionAction.setBitmap(bitmap);
        deReflectionAction.setTimeout(i);
        return (DeReflectionResult) runAction(deReflectionAction);
    }
}
