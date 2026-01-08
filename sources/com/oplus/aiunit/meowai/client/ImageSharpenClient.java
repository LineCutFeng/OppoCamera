package com.oplus.aiunit.meowai.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.meowai.detector.ImageSharpenDetector;
import com.oplus.aiunit.vision.client.VisionClient;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\nB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/meowai/client/ImageSharpenClient;", "Lcom/oplus/aiunit/vision/client/VisionClient;", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "process", "Landroid/graphics/Bitmap;", "bitmap", "Companion", "Detector_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ImageSharpenClient extends VisionClient<BitmapInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/meowai/client/ImageSharpenClient$Companion;", "", "", "TAG", "Ljava/lang/String;", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImageSharpenClient(Context context) {
        super(context, new ImageSharpenDetector(context), "ImageSharpenClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Bitmap process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        FrameOutputSlot frameOutputSlot = (FrameOutputSlot) runAction(new AIConnector.Action<FrameOutputSlot>(this, bitmap) { // from class: com.oplus.aiunit.meowai.client.ImageSharpenClient$process$oSlot$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ImageSharpenClient f1701a;
            public final /* synthetic */ Bitmap b;

            {
                this.f1701a = r1;
                this.b = r2;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public FrameOutputSlot failure(ErrorCode errorCode, String str) {
                return (FrameOutputSlot) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public FrameOutputSlot run() {
                BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) ImageSharpenClient.access$getDetector(this.f1701a).createInputSlot();
                if (bitmapInputSlot.setTargetBitmap(this.b) != 0) {
                    return null;
                }
                FrameOutputSlot createOutputSlot = ImageSharpenClient.access$getDetector(this.f1701a).createOutputSlot();
                ErrorCode process = ImageSharpenClient.access$getDetector(this.f1701a).process(bitmapInputSlot, createOutputSlot);
                if (process == ErrorCode.kErrorNone) {
                    return createOutputSlot;
                }
                String access$getTAG = ImageSharpenClient.access$getTAG(this.f1701a);
                AILog.e(access$getTAG, "process failed(" + process + ')');
                return null;
            }
        });
        if (frameOutputSlot != null) {
            return frameOutputSlot.getOutputBitmap();
        }
        return null;
    }
}
