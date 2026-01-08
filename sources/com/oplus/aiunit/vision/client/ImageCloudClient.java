package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.data.ImageCloudResult;
import com.oplus.aiunit.vision.detector.picture.ImageCloudDetector;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: ImageCloudClient.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \r2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/client/ImageCloudClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getAlgorithmBitmapWithResult", "Lcom/oplus/aiunit/vision/data/ImageCloudResult;", "orgImg", "Landroid/graphics/Bitmap;", "uri", "", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ImageCloudClient extends AIConnector<BitmapInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);
    public static final String SUFFIX_CLARITY_IMAGE = "/imageClarity/infer";
    public static final String SUFFIX_DE_HAND_WRITING = "/deHandWriting/infer";
    public static final String SUFFIX_DE_MOIRE = "/demoire/infer";
    public static final String SUFFIX_DE_SHADOW = "/deshadow/infer";
    public static final String SUFFIX_OPTIMIZE_IMAGE = "/optimizeImage/infer";

    /* compiled from: ImageCloudClient.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/client/ImageCloudClient$Companion;", "", "()V", "KEY_URI", "", "RESULT", "SUFFIX_CLARITY_IMAGE", "SUFFIX_DE_HAND_WRITING", "SUFFIX_DE_MOIRE", "SUFFIX_DE_SHADOW", "SUFFIX_OPTIMIZE_IMAGE", "TAG", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImageCloudClient(Context context) {
        super(context, new ImageCloudDetector(context), "ImageCloudClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final ImageCloudResult getAlgorithmBitmapWithResult(Bitmap bitmap, String str) {
        Intrinsics.checkNotNullParameter(bitmap, "orgImg");
        Intrinsics.checkNotNullParameter(str, "uri");
        return (ImageCloudResult) runAction(new AIConnector.Action<ImageCloudResult>(this, bitmap, str) { // from class: com.oplus.aiunit.vision.client.ImageCloudClient$getAlgorithmBitmapWithResult$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ImageCloudClient f2854a;
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ String c;

            {
                this.f2854a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public ImageCloudResult failure(ErrorCode errorCode, String str2) {
                return (ImageCloudResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str2);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public ImageCloudResult run() {
                FrameInputSlot createInputSlot = ImageCloudClient.access$getDetector(this.f2854a).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
                FrameOutputSlot createOutputSlot = ImageCloudClient.access$getDetector(this.f2854a).createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                bitmapInputSlot.setValue(this.b, false);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uri", this.c);
                bitmapInputSlot.setJsonSource(jSONObject.toString());
                ImageCloudClient.access$getDetector(this.f2854a).process(bitmapInputSlot, createOutputSlot);
                String jsonResult = createOutputSlot.getJsonResult();
                ParamPackage paramPackage = createOutputSlot.getFramePackage().getParamPackage();
                Bitmap bitmap2 = null;
                IBitmap iBitmap = paramPackage != null ? (IBitmap) paramPackage.getParamCallback("result") : null;
                if (iBitmap != null) {
                    bitmap2 = iBitmap.getBitmap();
                }
                String access$getTAG = ImageCloudClient.access$getTAG(this.f2854a);
                AILog.d(access$getTAG, "getAlgorithmBitmapWithResult, bitmap = " + bitmap2 + ",resultJson = " + jsonResult);
                return new ImageCloudResult(jsonResult, bitmap2);
            }
        });
    }
}
