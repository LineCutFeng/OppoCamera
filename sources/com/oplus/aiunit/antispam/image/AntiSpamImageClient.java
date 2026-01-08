package com.oplus.aiunit.antispam.image;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.oplus.aisubsystem.core.client.AiClient;
import com.oplus.aisubsystem.sdk.common.tasks.Task;
import com.oplus.aisubsystem.sdk.common.tasks.Tasks;
import com.oplus.aiunit.antispam.image.AntiSpamImageCallback;
import com.oplus.aiunit.antispam.image.AntiSpamImageClient;
import com.oplus.aiunit.antispam.image.AntiSpamImageRequest;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AIImage;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.mqa;
import com.oplus.cardwidget.domain.pack.BaseDataPack;
import com.oplus.channel.client.utils.Constants;
import java.util.UUID;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AntiSpamImageClient.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0002\u0018\u0019B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J*\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J6\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\rH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/antispam/image/AntiSpamImageClient;", "Lcom/oplus/aisubsystem/core/client/AiClient;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "gson", "Lcom/google/gson/Gson;", "checkImage", "Lcom/oplus/aisubsystem/sdk/common/tasks/Task;", "", "bitmap", "Landroid/graphics/Bitmap;", "sceneId", "", Constants.METHOD_CALLBACK, "Lcom/oplus/aiunit/antispam/image/AntiSpamImageCallback;", "checkImageSync", "inBitmap", RequestParamConstant.RSP_KEY_SESSIONDID, BaseDataPack.KEY_DATA_COMPRESS, "", "getAntiSpamImageFinalResult", "Lcom/oplus/aiunit/antispam/image/AntiSpamImageResult;", "jsonStr", "AntiSpamImageFinishCallback", "Companion", "aiunit.sdk.antispam_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AntiSpamImageClient extends AiClient {
    private static final String ANTISPAM_IMAGE_DETECT_NAME = "vision_image_antispam";
    private static final String ANTISPAM_IMAGE_JSON_RESULT = "custom::antispam_image_json_result";
    private static final int CLIENT_VERSION_NO = 1001;
    public static final Companion Companion = new Companion(null);
    private static final int MAX_HEIGHT_SIZE = 512;
    private static final int MAX_WIDTH_SIZE = 512;
    private static final String METHOD_CHECK_IMAGE = "method_check_image";
    private static final String SDK_TYPE_AISDK = "AISDK";
    private static final String TAG = "AntiSpamImageClient";
    private final Gson gson = new Gson();

    /* compiled from: AntiSpamImageClient.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/antispam/image/AntiSpamImageClient$AntiSpamImageFinishCallback;", "Lcom/oplus/aisubsystem/core/client/AiClient$InferenceCallback;", "Lcom/oplus/aisubsystem/core/client/AiClient;", "iSlot", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "oSlot", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", Constants.METHOD_CALLBACK, "Lcom/oplus/aiunit/antispam/image/AntiSpamImageCallback;", "(Lcom/oplus/aiunit/antispam/image/AntiSpamImageClient;Lcom/oplus/aiunit/core/base/FrameInputSlot;Lcom/oplus/aiunit/core/base/FrameOutputSlot;Lcom/oplus/aiunit/antispam/image/AntiSpamImageCallback;)V", "onInferenceFailure", "", "errCode", "", NotificationCompat.CATEGORY_MESSAGE, "", "onInferenceSuccess", "outputSlot", "aiunit.sdk.antispam_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public final class AntiSpamImageFinishCallback extends AiClient.InferenceCallback {
        private final AntiSpamImageCallback callback;
        final /* synthetic */ AntiSpamImageClient this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public AntiSpamImageFinishCallback(AntiSpamImageClient antiSpamImageClient, FrameInputSlot frameInputSlot, FrameOutputSlot frameOutputSlot, AntiSpamImageCallback antiSpamImageCallback) {
            super(antiSpamImageClient, frameInputSlot, frameOutputSlot);
            Intrinsics.checkNotNullParameter(frameInputSlot, "iSlot");
            Intrinsics.checkNotNullParameter(frameOutputSlot, "oSlot");
            this.this$0 = antiSpamImageClient;
            this.callback = antiSpamImageCallback;
        }

        @Override // com.oplus.aisubsystem.core.client.AiClient.InferenceCallback
        public void onInferenceFailure(int i, String str) {
            AILog.e(AntiSpamImageClient.TAG, "onInferenceFailure: err = " + i + ", msg = " + str);
            AntiSpamImageCallback antiSpamImageCallback = this.callback;
            if (antiSpamImageCallback != null) {
                antiSpamImageCallback.onFailure(i, str);
            }
        }

        @Override // com.oplus.aisubsystem.core.client.AiClient.InferenceCallback
        public void onInferenceSuccess(FrameOutputSlot frameOutputSlot) {
            Integer num;
            Intrinsics.checkNotNullParameter(frameOutputSlot, "outputSlot");
            String paramStr = frameOutputSlot.getFramePackage().getParamStr(AntiSpamImageClient.ANTISPAM_IMAGE_JSON_RESULT);
            AILog.i(AntiSpamImageClient.TAG, "onInferenceSuccess: jsonResult = " + paramStr);
            AntiSpamImageClient antiSpamImageClient = this.this$0;
            Intrinsics.checkNotNull(paramStr);
            AntiSpamImageResult antiSpamImageFinalResult = antiSpamImageClient.getAntiSpamImageFinalResult(paramStr);
            AILog.i(AntiSpamImageClient.TAG, "onInferenceSuccess: final result = " + antiSpamImageFinalResult);
            if (antiSpamImageFinalResult != null) {
                num = antiSpamImageFinalResult.getStatus();
            } else {
                num = null;
            }
            if (num == null) {
                AntiSpamImageCallback antiSpamImageCallback = this.callback;
                if (antiSpamImageCallback != null) {
                    antiSpamImageCallback.onFailure(ErrorCode.kErrorProcessFail.value(), "AntiSpamResult is null");
                    return;
                }
                return;
            }
            AntiSpamImageCallback antiSpamImageCallback2 = this.callback;
            if (antiSpamImageCallback2 != null) {
                antiSpamImageCallback2.onSuccess(antiSpamImageFinalResult);
            }
        }
    }

    /* compiled from: AntiSpamImageClient.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u0007H\u0007J\b\u0010\u000e\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/antispam/image/AntiSpamImageClient$Companion;", "", "()V", "ANTISPAM_IMAGE_DETECT_NAME", "", "ANTISPAM_IMAGE_JSON_RESULT", "CLIENT_VERSION_NO", "", "MAX_HEIGHT_SIZE", "MAX_WIDTH_SIZE", "METHOD_CHECK_IMAGE", "SDK_TYPE_AISDK", "TAG", "getClientVersion", "getDetectName", "aiunit.sdk.antispam_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final int getClientVersion() {
            return 1001;
        }

        @JvmStatic
        public final String getDetectName() {
            return AntiSpamImageClient.ANTISPAM_IMAGE_DETECT_NAME;
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AntiSpamImageClient(Context context) {
        super(context, ANTISPAM_IMAGE_DETECT_NAME, new AntiSpamImageSettings());
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ Task checkImage$default(AntiSpamImageClient antiSpamImageClient, Bitmap bitmap, String str, AntiSpamImageCallback antiSpamImageCallback, int i, Object obj) {
        if ((i & 4) != 0) {
            antiSpamImageCallback = null;
        }
        return antiSpamImageClient.checkImage(bitmap, str, antiSpamImageCallback);
    }

    /* access modifiers changed from: private */
    public static final Unit checkImage$lambda$0(AntiSpamImageClient antiSpamImageClient, Bitmap bitmap, String str, AntiSpamImageCallback antiSpamImageCallback) {
        Intrinsics.checkNotNullParameter(antiSpamImageClient, "this$0");
        Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
        Intrinsics.checkNotNullParameter(str, "$sceneId");
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        antiSpamImageClient.checkImageSync(bitmap, str, uuid, true, antiSpamImageCallback);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void checkImageSync$default(AntiSpamImageClient antiSpamImageClient, Bitmap bitmap, String str, String str2, boolean z, AntiSpamImageCallback antiSpamImageCallback, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        if ((i & 16) != 0) {
            antiSpamImageCallback = null;
        }
        antiSpamImageClient.checkImageSync(bitmap, str, str2, z, antiSpamImageCallback);
    }

    /* access modifiers changed from: private */
    public final AntiSpamImageResult getAntiSpamImageFinalResult(String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            return (AntiSpamImageResult) this.gson.fromJson(str, (Class<Object>) AntiSpamImageResult.class);
        } catch (JsonSyntaxException e) {
            AILog.e(TAG, "getAntiSpamImageFinalResult", e);
            return null;
        }
    }

    @JvmStatic
    public static final int getClientVersion() {
        return Companion.getClientVersion();
    }

    @JvmStatic
    public static final String getDetectName() {
        return Companion.getDetectName();
    }

    @JvmOverloads
    public final Task<Unit> checkImage(Bitmap bitmap, String str) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(str, "sceneId");
        return checkImage$default(this, bitmap, str, null, 4, null);
    }

    @JvmOverloads
    public final void checkImageSync(Bitmap bitmap, String str, String str2) {
        Intrinsics.checkNotNullParameter(bitmap, "inBitmap");
        Intrinsics.checkNotNullParameter(str, "sceneId");
        Intrinsics.checkNotNullParameter(str2, RequestParamConstant.RSP_KEY_SESSIONDID);
        checkImageSync$default(this, bitmap, str, str2, false, null, 24, null);
    }

    @JvmOverloads
    public final Task<Unit> checkImage(Bitmap bitmap, String str, AntiSpamImageCallback antiSpamImageCallback) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(str, "sceneId");
        return Tasks.executeInCoroutine(new Supplier(bitmap, str, antiSpamImageCallback) { // from class: com.oplus.aiunit.vision.c01
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ String c;
            public final /* synthetic */ AntiSpamImageCallback d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return AntiSpamImageClient.a(AntiSpamImageClient.this, this.b, this.c, this.d);
            }
        });
    }

    @JvmOverloads
    public final void checkImageSync(Bitmap bitmap, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "inBitmap");
        Intrinsics.checkNotNullParameter(str, "sceneId");
        Intrinsics.checkNotNullParameter(str2, RequestParamConstant.RSP_KEY_SESSIONDID);
        checkImageSync$default(this, bitmap, str, str2, z, null, 16, null);
    }

    @JvmOverloads
    public final void checkImageSync(Bitmap bitmap, String str, String str2, boolean z, AntiSpamImageCallback antiSpamImageCallback) {
        Intrinsics.checkNotNullParameter(bitmap, "inBitmap");
        Intrinsics.checkNotNullParameter(str, "sceneId");
        Intrinsics.checkNotNullParameter(str2, RequestParamConstant.RSP_KEY_SESSIONDID);
        runAction(new AiClient.Action<Unit>(bitmap, z, this, antiSpamImageCallback, str, str2) { // from class: com.oplus.aiunit.antispam.image.AntiSpamImageClient$checkImageSync$1
            final /* synthetic */ AntiSpamImageCallback $callback;
            final /* synthetic */ boolean $compress;
            final /* synthetic */ Bitmap $inBitmap;
            final /* synthetic */ String $sceneId;
            final /* synthetic */ String $sessionId;
            final /* synthetic */ AntiSpamImageClient this$0;

            {
                this.$inBitmap = r1;
                this.$compress = r2;
                this.this$0 = r3;
                this.$callback = r4;
                this.$sceneId = r5;
                this.$sessionId = r6;
            }

            @Override // com.oplus.aisubsystem.core.client.AiClient.Action
            public Unit failure(ErrorCode errorCode, String str3) {
                Intrinsics.checkNotNullParameter(errorCode, "code");
                Intrinsics.checkNotNullParameter(str3, NotificationCompat.CATEGORY_MESSAGE);
                AILog.e("AntiSpamImageClient", "process failure: errCode = " + errorCode + ", errMsg = " + str3);
                AntiSpamImageCallback antiSpamImageCallback2 = this.$callback;
                if (antiSpamImageCallback2 == null) {
                    return null;
                }
                antiSpamImageCallback2.onFailure(errorCode.value(), str3);
                return null;
            }

            @Override // com.oplus.aisubsystem.core.client.AiClient.Action
            public void run() {
                Bitmap bitmap2 = this.$inBitmap;
                if (this.$compress) {
                    StringBuilder sb = new StringBuilder("process bitmap ");
                    mqa.a(this.$inBitmap, sb, " ,");
                    sb.append(this.$inBitmap.getHeight());
                    AILog.i("AntiSpamImageClient", sb.toString());
                    bitmap2 = AIImage.Companion.scale(this.$inBitmap, 512, 512);
                    AILog.i("AntiSpamImageClient", "process compressBitmap " + AntiSpamImageClientKt.toSimpleString(bitmap2));
                }
                FrameInputSlot access$createInputSlot = AntiSpamImageClient.access$createInputSlot(this.this$0);
                FrameOutputSlot access$createOutputSlot = AntiSpamImageClient.access$createOutputSlot(this.this$0);
                int targetBitmap = access$createInputSlot.setTargetBitmap(bitmap2, Boolean.TRUE);
                if (targetBitmap != 0) {
                    AntiSpamImageCallback antiSpamImageCallback2 = this.$callback;
                    if (antiSpamImageCallback2 != null) {
                        antiSpamImageCallback2.onFailure(targetBitmap, "InputSlot bitmap failed");
                        return;
                    }
                    return;
                }
                AntiSpamImageRequest.Companion companion = AntiSpamImageRequest.Companion;
                String str3 = this.$sceneId;
                String str4 = this.$sessionId;
                AntiSpamImageClient antiSpamImageClient = this.this$0;
                AntiSpamImageCallback antiSpamImageCallback3 = this.$callback;
                AntiSpamImageRequest.Builder builder = new AntiSpamImageRequest.Builder();
                builder.setMethod("method_check_image");
                builder.setSceneId(str3);
                builder.setSessionId(str4);
                builder.setSDKVersionNo("1001");
                builder.setSDKType("AISDK");
                builder.setInferenceCallback(new AntiSpamImageClient.AntiSpamImageFinishCallback(antiSpamImageClient, access$createInputSlot, access$createOutputSlot, antiSpamImageCallback3));
                this.this$0.infer(access$createInputSlot, access$createOutputSlot, builder.build().getFramePackage());
            }
        });
    }
}
