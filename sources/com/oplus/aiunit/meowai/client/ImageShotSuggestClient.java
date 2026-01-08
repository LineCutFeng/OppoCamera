package com.oplus.aiunit.meowai.client;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.baidu.mapauto.auth.net.a;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.meowai.client.ImageShotSuggestClient;
import com.oplus.aiunit.meowai.detector.ImageShotSuggestDetector;
import com.oplus.aiunit.meowai.result.ImageShotSuggestResult;
import com.oplus.channel.client.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0011\u0012\u0013B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J(\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eJ\"\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/meowai/client/ImageShotSuggestClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "processSuggest", "Lcom/oplus/aiunit/meowai/result/ImageShotSuggestResult;", "bitmap", "Landroid/graphics/Bitmap;", "jsonString", "", Constants.METHOD_CALLBACK, "Lcom/oplus/aiunit/meowai/client/ImageShotSuggestClient$SuggestCallback;", "processSuggestAsync", "", "Companion", "SuggestCallback", "SuggestProcessAction", "Detector_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ImageShotSuggestClient extends AIConnector<BitmapInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/meowai/client/ImageShotSuggestClient$Companion;", "", "", "TAG", "Ljava/lang/String;", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/meowai/client/ImageShotSuggestClient$SuggestCallback;", "", "onComplete", "", "suggestionResult", "Lcom/oplus/aiunit/meowai/result/ImageShotSuggestResult;", "Detector_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public interface SuggestCallback {
        void onComplete(ImageShotSuggestResult imageShotSuggestResult);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/meowai/client/ImageShotSuggestClient$SuggestProcessAction;", "Lcom/oplus/aiunit/core/AIConnector$Action;", "Lcom/oplus/aiunit/meowai/result/ImageShotSuggestResult;", "run", "()Lcom/oplus/aiunit/meowai/result/ImageShotSuggestResult;", "Landroid/graphics/Bitmap;", a.b, "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "setBitmap", "(Landroid/graphics/Bitmap;)V", "bitmap", "", "b", "Ljava/lang/String;", "getJsonString", "()Ljava/lang/String;", "setJsonString", "(Ljava/lang/String;)V", "jsonString", "Lcom/oplus/aiunit/meowai/client/ImageShotSuggestClient$SuggestCallback;", "c", "Lcom/oplus/aiunit/meowai/client/ImageShotSuggestClient$SuggestCallback;", "getCallback", "()Lcom/oplus/aiunit/meowai/client/ImageShotSuggestClient$SuggestCallback;", "setCallback", "(Lcom/oplus/aiunit/meowai/client/ImageShotSuggestClient$SuggestCallback;)V", Constants.METHOD_CALLBACK, "<init>", "(Lcom/oplus/aiunit/meowai/client/ImageShotSuggestClient;Landroid/graphics/Bitmap;Ljava/lang/String;Lcom/oplus/aiunit/meowai/client/ImageShotSuggestClient$SuggestCallback;)V", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public final class SuggestProcessAction implements AIConnector.Action<ImageShotSuggestResult> {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f1702a;
        public String b;
        public SuggestCallback c;
        public final /* synthetic */ ImageShotSuggestClient d;

        public SuggestProcessAction(ImageShotSuggestClient imageShotSuggestClient, Bitmap bitmap, String str, SuggestCallback suggestCallback) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.d = imageShotSuggestClient;
            this.f1702a = bitmap;
            this.b = str;
            this.c = suggestCallback;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public ImageShotSuggestResult failure(ErrorCode errorCode, String str) {
            return (ImageShotSuggestResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
        }

        public final Bitmap getBitmap() {
            return this.f1702a;
        }

        public final SuggestCallback getCallback() {
            return this.c;
        }

        public final String getJsonString() {
            return this.b;
        }

        public final void setBitmap(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "<set-?>");
            this.f1702a = bitmap;
        }

        public final void setCallback(SuggestCallback suggestCallback) {
            this.c = suggestCallback;
        }

        public final void setJsonString(String str) {
            this.b = str;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public ImageShotSuggestResult run() {
            BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) this.d.getDetector().createInputSlot();
            AILog.d(this.d.getTAG(), "SuggestProcessAction() start");
            if (bitmapInputSlot.setValue(this.f1702a, true, true) != 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", ErrorCode.kErrorProcessFail.value());
                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, "set bitmap failed.");
                String jSONObject2 = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "JSONObject().apply {\n   …             }.toString()");
                AILog.e(this.d.getTAG(), "set bitmap failed.");
                return ImageShotSuggestResult.Companion.fromJson(jSONObject2);
            }
            FrameOutputSlot createOutputSlot = this.d.getDetector().createOutputSlot();
            Intrinsics.checkNotNullExpressionValue(createOutputSlot, "detector.createOutputSlot()");
            String str = this.b;
            if (str != null) {
                bitmapInputSlot.setJsonSource(str);
            }
            ErrorCode process = this.d.getDetector().process(bitmapInputSlot, createOutputSlot);
            ImageShotSuggestResult.Companion companion = ImageShotSuggestResult.Companion;
            String jsonResult = createOutputSlot.getJsonResult();
            Intrinsics.checkNotNullExpressionValue(jsonResult, "oSlot.jsonResult");
            ImageShotSuggestResult fromJson = companion.fromJson(jsonResult);
            if (process == ErrorCode.kErrorNone) {
                IBitmap iBitmap = (IBitmap) createOutputSlot.getFramePackage().getParamPackage().getParamCallback("lineDrawBitmap");
                fromJson.setImg(iBitmap != null ? iBitmap.getBitmap() : null);
            }
            AILog.d(this.d.getTAG(), "SuggestProcessAction() end");
            return fromJson;
        }

        public /* synthetic */ SuggestProcessAction(ImageShotSuggestClient imageShotSuggestClient, Bitmap bitmap, String str, SuggestCallback suggestCallback, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(imageShotSuggestClient, bitmap, (i & 2) != 0 ? null : str, suggestCallback);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImageShotSuggestClient(Context context) {
        super(context, new ImageShotSuggestDetector(context), "ImageShotSuggestClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void a(ImageShotSuggestClient imageShotSuggestClient, Bitmap bitmap, String str, SuggestCallback suggestCallback) {
        Intrinsics.checkNotNullParameter(imageShotSuggestClient, "this$0");
        Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
        Intrinsics.checkNotNullParameter(suggestCallback, "$callback");
        ImageShotSuggestResult processSuggest = imageShotSuggestClient.processSuggest(bitmap, str, suggestCallback);
        if (processSuggest == null) {
            processSuggest = new ImageShotSuggestResult();
        }
        suggestCallback.onComplete(processSuggest);
    }

    public static /* synthetic */ ImageShotSuggestResult processSuggest$default(ImageShotSuggestClient imageShotSuggestClient, Bitmap bitmap, String str, SuggestCallback suggestCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            suggestCallback = null;
        }
        return imageShotSuggestClient.processSuggest(bitmap, str, suggestCallback);
    }

    public static /* synthetic */ void processSuggestAsync$default(ImageShotSuggestClient imageShotSuggestClient, Bitmap bitmap, String str, SuggestCallback suggestCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        imageShotSuggestClient.processSuggestAsync(bitmap, str, suggestCallback);
    }

    public final ImageShotSuggestResult processSuggest(Bitmap bitmap, String str, SuggestCallback suggestCallback) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (ImageShotSuggestResult) runAction(new SuggestProcessAction(this, bitmap, str, suggestCallback));
    }

    public final void processSuggestAsync(Bitmap bitmap, String str, SuggestCallback suggestCallback) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(suggestCallback, Constants.METHOD_CALLBACK);
        getDetector().getExecutor().execute(new Runnable(bitmap, str, suggestCallback) { // from class: com.oplus.aiunit.vision.qxa
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ String c;
            public final /* synthetic */ ImageShotSuggestClient.SuggestCallback d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ImageShotSuggestClient.a(ImageShotSuggestClient.this, this.b, this.c, this.d);
            }
        });
    }
}
