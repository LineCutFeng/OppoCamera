package com.oplus.aiunit.meowai.client;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.baidu.mapauto.auth.net.a;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.meowai.detector.CloudImageSharpenDetector;
import com.oplus.aiunit.meowai.result.CloudImageSharpenResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000b\fB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/meowai/client/CloudImageSharpenClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "process", "Lcom/oplus/aiunit/meowai/result/CloudImageSharpenResult;", "bitmap", "Landroid/graphics/Bitmap;", "Companion", "ImageSharpenProcessAction", "Detector_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class CloudImageSharpenClient extends AIConnector<BitmapInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/meowai/client/CloudImageSharpenClient$Companion;", "", "", "TAG", "Ljava/lang/String;", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u000f\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/meowai/client/CloudImageSharpenClient$ImageSharpenProcessAction;", "Lcom/oplus/aiunit/core/AIConnector$Action;", "Lcom/oplus/aiunit/meowai/result/CloudImageSharpenResult;", "run", "()Lcom/oplus/aiunit/meowai/result/CloudImageSharpenResult;", "Landroid/graphics/Bitmap;", a.b, "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "setBitmap", "(Landroid/graphics/Bitmap;)V", "bitmap", "<init>", "(Lcom/oplus/aiunit/meowai/client/CloudImageSharpenClient;Landroid/graphics/Bitmap;)V", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public final class ImageSharpenProcessAction implements AIConnector.Action<CloudImageSharpenResult> {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f1699a;
        public final /* synthetic */ CloudImageSharpenClient b;

        public ImageSharpenProcessAction(CloudImageSharpenClient cloudImageSharpenClient, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.b = cloudImageSharpenClient;
            this.f1699a = bitmap;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public CloudImageSharpenResult failure(ErrorCode errorCode, String str) {
            return (CloudImageSharpenResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
        }

        public final Bitmap getBitmap() {
            return this.f1699a;
        }

        public final void setBitmap(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "<set-?>");
            this.f1699a = bitmap;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public CloudImageSharpenResult run() {
            FrameInputSlot createInputSlot = this.b.getDetector().createInputSlot();
            Intrinsics.checkNotNullExpressionValue(createInputSlot, "detector.createInputSlot()");
            BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
            AILog.d(this.b.getTAG(), "ImageSharpenProcessAction() start");
            if (bitmapInputSlot.setValue(this.f1699a, true, true) != 0) {
                CloudImageSharpenResult cloudImageSharpenResult = new CloudImageSharpenResult();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", ErrorCode.kErrorProcessFail.value());
                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, "ImageSharpenProcessAction(),set bitmap failed.");
                cloudImageSharpenResult.setJsonStr(jSONObject.toString());
                return cloudImageSharpenResult;
            }
            FrameOutputSlot createOutputSlot = this.b.getDetector().createOutputSlot();
            Intrinsics.checkNotNullExpressionValue(createOutputSlot, "detector.createOutputSlot()");
            ErrorCode process = this.b.getDetector().process(bitmapInputSlot, createOutputSlot);
            CloudImageSharpenResult cloudImageSharpenResult2 = new CloudImageSharpenResult();
            cloudImageSharpenResult2.setJsonStr(createOutputSlot.getJsonResult());
            if (process == ErrorCode.kErrorNone) {
                cloudImageSharpenResult2.setImg(createOutputSlot.getBitmap("result"));
            }
            String tag = this.b.getTAG();
            AILog.d(tag, "ImageSharpenProcessAction() end, result:=" + cloudImageSharpenResult2);
            return cloudImageSharpenResult2;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CloudImageSharpenClient(Context context) {
        super(context, new CloudImageSharpenDetector(context), "CloudImageSharpenClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final CloudImageSharpenResult process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (CloudImageSharpenResult) runAction(new ImageSharpenProcessAction(this, bitmap));
    }
}
