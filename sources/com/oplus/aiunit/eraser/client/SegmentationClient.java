package com.oplus.aiunit.eraser.client;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AIImage;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.client.SegmentationCallback;
import com.oplus.aiunit.eraser.client.SegmentationClient;
import com.oplus.aiunit.eraser.data.SegmentationResult;
import com.oplus.aiunit.eraser.detector.SegmentationDetector;
import com.oplus.aiunit.eraser.slot.SegmentationOutputSlot;
import com.oplus.channel.client.utils.Constants;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SegmentationClient extends AIConnector<BitmapInputSlot, SegmentationOutputSlot> {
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
    public final class SegAction implements AIConnector.Action<SegmentationResult> {

        /* renamed from: a */
        public Bitmap f1663a;
        public boolean b;
        public SegmentationCallback c;

        public SegAction() {
            SegmentationClient.this = r1;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public SegmentationResult failure(ErrorCode errorCode, String str) {
            Intrinsics.checkNotNullParameter(errorCode, "code");
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            SegmentationResult segmentationResult = new SegmentationResult();
            segmentationResult.setCode(errorCode.value());
            segmentationResult.setMsg(str);
            return segmentationResult;
        }

        public final Bitmap getBitmap() {
            return this.f1663a;
        }

        public final SegmentationCallback getCallback() {
            return this.c;
        }

        public final boolean getCompress() {
            return this.b;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public SegmentationResult run() {
            Bitmap bitmap = this.f1663a;
            String str = null;
            if (bitmap == null) {
                return null;
            }
            String tag = SegmentationClient.this.getTAG();
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            AILog.d(tag, "process bitmap " + width + " ," + height);
            float f = 1.0f;
            if (this.b) {
                AIImage.Companion companion = AIImage.Companion;
                float minEdgeScaleToSpecificValue = companion.minEdgeScaleToSpecificValue(bitmap.getWidth(), bitmap.getHeight(), 512);
                if (minEdgeScaleToSpecificValue > 1.0f) {
                    bitmap = companion.scale(bitmap, 1.0f / minEdgeScaleToSpecificValue);
                    f = minEdgeScaleToSpecificValue;
                }
            }
            String tag2 = SegmentationClient.this.getTAG();
            String simpleString = InpaintClientKt.toSimpleString(bitmap);
            AILog.d(tag2, "process compressBitmap " + simpleString + " ,scale =" + f);
            FrameInputSlot createInputSlot = SegmentationClient.this.getDetector().createInputSlot();
            Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
            BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
            if (bitmapInputSlot.setValue(bitmap, true, true) == 0) {
                if (this.c != null) {
                    bitmapInputSlot.setMessenger(new SegmentationClient$SegAction$run$1(SegmentationClient.this, this));
                }
                FrameOutputSlot createOutputSlot = SegmentationClient.this.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                SegmentationOutputSlot segmentationOutputSlot = (SegmentationOutputSlot) createOutputSlot;
                SegmentationResult result = segmentationOutputSlot.getResult(SegmentationClient.this.getDetector().process(bitmapInputSlot, segmentationOutputSlot).value());
                String tag3 = SegmentationClient.this.getTAG();
                Bitmap bitmap2 = result.getBitmap();
                if (bitmap2 != null) {
                    str = InpaintClientKt.toSimpleString(bitmap2);
                }
                AILog.d(tag3, "process result = " + str + " , " + result);
                return result;
            }
            SegmentationResult segmentationResult = new SegmentationResult();
            segmentationResult.setCode(ErrorCode.kErrorProcessFail.value());
            segmentationResult.setMsg("SegmentationResult(),set bitmap failed.");
            return segmentationResult;
        }

        public final void setBitmap(Bitmap bitmap) {
            this.f1663a = bitmap;
        }

        public final void setCallback(SegmentationCallback segmentationCallback) {
            this.c = segmentationCallback;
        }

        public final void setCompress(boolean z) {
            this.b = z;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentationClient(Context context) {
        super(context, new SegmentationDetector(context), "SegmentationClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ SegmentationResult process$default(SegmentationClient segmentationClient, Bitmap bitmap, boolean z, SegmentationCallback segmentationCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            segmentationCallback = null;
        }
        return segmentationClient.process(bitmap, z, segmentationCallback);
    }

    public static /* synthetic */ void processAsync$default(SegmentationClient segmentationClient, Bitmap bitmap, SegmentationCallback segmentationCallback, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        segmentationClient.processAsync(bitmap, segmentationCallback, z);
    }

    public final void a(SegmentationCallback segmentationCallback, FramePackage framePackage) {
        int paramInt = framePackage.getParamInt("package:process_progress");
        if (paramInt < 0) {
            paramInt = 0;
        } else if (paramInt > 100) {
            paramInt = 100;
        }
        AILog.d(getTAG(), "dispatch progress: " + paramInt);
        segmentationCallback.onProgress(paramInt);
    }

    @JvmOverloads
    public final SegmentationResult process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, false, null, 6, null);
    }

    public final void processAsync(Bitmap bitmap, SegmentationCallback segmentationCallback, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(segmentationCallback, Constants.METHOD_CALLBACK);
        getDetector().getExecutor().execute(new Runnable(bitmap, z, segmentationCallback) { // from class: com.oplus.aiunit.vision.xqj
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ boolean c;
            public final /* synthetic */ SegmentationCallback d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                SegmentationClient.a(SegmentationClient.this, this.b, this.c, this.d);
            }
        });
    }

    public static final void a(SegmentationClient segmentationClient, Bitmap bitmap, boolean z, SegmentationCallback segmentationCallback) {
        Intrinsics.checkNotNullParameter(segmentationClient, "this$0");
        Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
        Intrinsics.checkNotNullParameter(segmentationCallback, "$callback");
        segmentationCallback.onComplete(segmentationClient.process(bitmap, z, segmentationCallback));
    }

    @JvmOverloads
    public final SegmentationResult process(Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, z, null, 4, null);
    }

    @JvmOverloads
    public final SegmentationResult process(Bitmap bitmap, boolean z, SegmentationCallback segmentationCallback) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        String tag = getTAG();
        int unstableRunningType = getDetector().getUnstableRunningType();
        AILog.d(tag, "process runType = " + unstableRunningType);
        SegAction segAction = new SegAction();
        segAction.setBitmap(bitmap);
        segAction.setCompress(z);
        segAction.setCallback(segmentationCallback);
        return (SegmentationResult) runAction(segAction);
    }
}
