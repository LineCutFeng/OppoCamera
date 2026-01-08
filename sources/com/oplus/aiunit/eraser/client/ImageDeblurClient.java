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
import com.oplus.aiunit.eraser.data.DebluringResult;
import com.oplus.aiunit.eraser.detector.DeblurDetector;
import com.oplus.aiunit.eraser.slot.DeblurOutputSlot;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImageDeblurClient extends AIConnector<BitmapInputSlot, DeblurOutputSlot> {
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
    public final class DeblurAction implements AIConnector.Action<DebluringResult> {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f1638a;
        public int b = 20;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public DeblurAction() {
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public DebluringResult failure(ErrorCode errorCode, String str) {
            Intrinsics.checkNotNullParameter(errorCode, "code");
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            DebluringResult debluringResult = new DebluringResult();
            debluringResult.setCode(errorCode.value());
            debluringResult.setMsg(str);
            return debluringResult;
        }

        public final Bitmap getBitmap() {
            return this.f1638a;
        }

        public final int getTimeout() {
            return this.b;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public DebluringResult run() {
            Bitmap bitmap;
            Bitmap bitmap2 = this.f1638a;
            String str = null;
            if (bitmap2 == null) {
                return null;
            }
            String tag = ImageDeblurClient.this.getTAG();
            int width = bitmap2.getWidth();
            int height = bitmap2.getHeight();
            AILog.d(tag, "process bitmap " + width + " ," + height);
            FrameInputSlot createInputSlot = ImageDeblurClient.this.getDetector().createInputSlot();
            Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
            BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
            if (bitmapInputSlot.setValue(bitmap2, true, true) == 0) {
                bitmapInputSlot.setCustomParam(RequestParamConstant.PARAM_KEY_TIME_OUT, String.valueOf(this.b));
                String tag2 = ImageDeblurClient.this.getTAG();
                int i = this.b;
                AILog.d(tag2, "timeout: " + i);
                FrameOutputSlot createOutputSlot = ImageDeblurClient.this.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                DeblurOutputSlot deblurOutputSlot = (DeblurOutputSlot) createOutputSlot;
                DebluringResult result = deblurOutputSlot.getResult(ImageDeblurClient.this.getDetector().process(bitmapInputSlot, deblurOutputSlot).value());
                ColorSpace colorSpace = bitmap2.getColorSpace();
                if (!(colorSpace == null || (bitmap = result.getBitmap()) == null)) {
                    bitmap.setColorSpace(colorSpace);
                }
                String tag3 = ImageDeblurClient.this.getTAG();
                Bitmap bitmap3 = result.getBitmap();
                if (bitmap3 != null) {
                    str = InpaintClientKt.toSimpleString(bitmap3);
                }
                AILog.d(tag3, "process result = " + str + " , " + result);
                return result;
            }
            DebluringResult debluringResult = new DebluringResult();
            debluringResult.setCode(ErrorCode.kErrorProcessFail.value());
            debluringResult.setMsg("DebluringResult(), set bitmap failed.");
            return debluringResult;
        }

        public final void setBitmap(Bitmap bitmap) {
            this.f1638a = bitmap;
        }

        public final void setTimeout(int i) {
            this.b = i;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImageDeblurClient(Context context) {
        super(context, new DeblurDetector(context), "ImageDeblurClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ DebluringResult process$default(ImageDeblurClient imageDeblurClient, Bitmap bitmap, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 20;
        }
        return imageDeblurClient.process(bitmap, i);
    }

    @JvmOverloads
    public final DebluringResult process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, 0, 2, null);
    }

    public final void stopProcess() {
        AILog.d(getTAG(), "stop process: image deblur.");
        stop();
    }

    @JvmOverloads
    public final DebluringResult process(Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        String tag = getTAG();
        int unstableRunningType = getDetector().getUnstableRunningType();
        AILog.d(tag, "process runType = " + unstableRunningType);
        DeblurAction deblurAction = new DeblurAction();
        deblurAction.setBitmap(bitmap);
        deblurAction.setTimeout(i);
        return (DebluringResult) runAction(deblurAction);
    }
}
