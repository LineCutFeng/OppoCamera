package com.oplus.aiunit.antispam.client;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.oplus.aisubsystem.core.client.AiClient;
import com.oplus.aisubsystem.sdk.common.tasks.Task;
import com.oplus.aisubsystem.sdk.common.tasks.Tasks;
import com.oplus.aiunit.antispam.client.AntiSpamCallback;
import com.oplus.aiunit.antispam.client.AntiSpamClient;
import com.oplus.aiunit.antispam.client.AntiSpamRequest;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.callback.IInferenceCallback;
import com.oplus.aiunit.core.callback.IProcessCallback;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.channel.client.utils.Constants;
import java.util.UUID;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AntiSpamClient.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0003\u0017\u0018\u0019B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J6\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J2\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/antispam/client/AntiSpamClient;", "Lcom/oplus/aisubsystem/core/client/AiClient;", "context", "Landroid/content/Context;", "detectorName", "", "(Landroid/content/Context;Ljava/lang/String;)V", "gson", "Lcom/google/gson/Gson;", "checkText", "", "content", "sceneId", "sample", "", Constants.METHOD_CALLBACK, "Lcom/oplus/aiunit/antispam/client/AntiSpamCallback;", "Lcom/oplus/aisubsystem/sdk/common/tasks/Task;", RequestParamConstant.RSP_KEY_SESSIONDID, "checkTextSync", "getAntiSpamFinalResult", "Lcom/oplus/aiunit/antispam/client/AntiSpamResult;", "jsonStr", "AntiSpamFinishCallback", "AntiSpamProcessCallback", "Companion", "aiunit.sdk.antispam_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AntiSpamClient extends AiClient {
    private static final String ANTISPAM_DETECT_NAME = "nlp_base_antispam_schedule";
    private static final String ANTISPAM_DETECT_NAME_OVERSEA = "nlp_base_antispam_schedule_oversea";
    private static final String ANTISPAM_JSON_RESULT = "custom::antispam_json_result";
    private static final int CLIENT_VERSION_NO = 1001;
    public static final Companion Companion = new Companion(null);
    private static final String METHOD_CHECK_TEXT = "method_check_text";
    private static final String PROCESS_CALLBACK_NAME = "antispam_process_callback";
    private static final String SDK_TYPE_AISDK = "AISDK";
    private static final String TAG = "AntiSpamClient";
    private final Gson gson;

    /* compiled from: AntiSpamClient.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/antispam/client/AntiSpamClient$AntiSpamFinishCallback;", "Lcom/oplus/aiunit/core/callback/IInferenceCallback$Stub;", Constants.METHOD_CALLBACK, "Lcom/oplus/aiunit/antispam/client/AntiSpamCallback;", "(Lcom/oplus/aiunit/antispam/client/AntiSpamClient;Lcom/oplus/aiunit/antispam/client/AntiSpamCallback;)V", "onInferenceCallback", "", "framePackage", "Lcom/oplus/aiunit/core/FramePackage;", "onInferenceFailure", "errCode", "", NotificationCompat.CATEGORY_MESSAGE, "", "onInferenceSuccess", "aiunit.sdk.antispam_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public final class AntiSpamFinishCallback extends IInferenceCallback.Stub {
        private final AntiSpamCallback callback;

        public AntiSpamFinishCallback(AntiSpamCallback antiSpamCallback) {
            this.callback = antiSpamCallback;
        }

        private final void onInferenceFailure(int i, String str) {
            AILog.e(AntiSpamClient.TAG, "onInferenceFailure: err = " + i + ", msg = " + str);
            AntiSpamCallback antiSpamCallback = this.callback;
            if (antiSpamCallback != null) {
                antiSpamCallback.onFailure(i, str);
            }
        }

        private final void onInferenceSuccess(FramePackage framePackage) {
            Integer num;
            String paramStr = framePackage.getParamStr(AntiSpamClient.ANTISPAM_JSON_RESULT);
            AILog.d(AntiSpamClient.TAG, "onInferenceSuccess: jsonResult = " + paramStr);
            AntiSpamClient antiSpamClient = AntiSpamClient.this;
            Intrinsics.checkNotNull(paramStr);
            AntiSpamResult antiSpamFinalResult = antiSpamClient.getAntiSpamFinalResult(paramStr);
            AILog.i(AntiSpamClient.TAG, "onInferenceSuccess: final result = " + antiSpamFinalResult);
            if (antiSpamFinalResult != null) {
                num = antiSpamFinalResult.getStatus();
            } else {
                num = null;
            }
            if (num == null) {
                AntiSpamCallback antiSpamCallback = this.callback;
                if (antiSpamCallback != null) {
                    antiSpamCallback.onFailure(ErrorCode.kErrorProcessFail.value(), "AntiSpamResult is null");
                    return;
                }
                return;
            }
            AntiSpamCallback antiSpamCallback2 = this.callback;
            if (antiSpamCallback2 != null) {
                antiSpamCallback2.onSuccess(antiSpamFinalResult);
            }
        }

        @Override // com.oplus.aiunit.core.callback.IInferenceCallback
        public void onInferenceCallback(FramePackage framePackage) {
            if (framePackage == null) {
                onInferenceFailure(ErrorCode.kErrorProcessFail.value(), "framePackage is null");
                return;
            }
            int intErrorCode = framePackage.getIntErrorCode();
            if (intErrorCode == ErrorCode.kErrorNone.value()) {
                onInferenceSuccess(framePackage);
            } else {
                onInferenceFailure(intErrorCode, framePackage.getErrorMessage());
            }
        }
    }

    /* compiled from: AntiSpamClient.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/antispam/client/AntiSpamClient$AntiSpamProcessCallback;", "Lcom/oplus/aiunit/core/callback/IProcessCallback$Stub;", Constants.METHOD_CALLBACK, "Lcom/oplus/aiunit/antispam/client/AntiSpamCallback;", "(Lcom/oplus/aiunit/antispam/client/AntiSpamClient;Lcom/oplus/aiunit/antispam/client/AntiSpamCallback;)V", "name", "", "onCallback", "", "paramPackage", "Lcom/oplus/aiunit/core/ParamPackage;", "aiunit.sdk.antispam_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public final class AntiSpamProcessCallback extends IProcessCallback.Stub {
        private final AntiSpamCallback callback;

        public AntiSpamProcessCallback(AntiSpamCallback antiSpamCallback) {
            this.callback = antiSpamCallback;
        }

        @Override // com.oplus.aiunit.core.callback.IProcessCallback
        public String name() {
            return AntiSpamClient.PROCESS_CALLBACK_NAME;
        }

        @Override // com.oplus.aiunit.core.callback.IProcessCallback
        public int onCallback(ParamPackage paramPackage) {
            Integer num;
            if (paramPackage == null) {
                AILog.e(AntiSpamClient.TAG, "onCallback: paramPackage is null");
                return ErrorCode.kErrorProcessFail.value();
            }
            String paramStr = paramPackage.getParamStr(AntiSpamClient.ANTISPAM_JSON_RESULT);
            if (paramStr == null) {
                AILog.e(AntiSpamClient.TAG, "onCallback: jsonResult is null");
                return ErrorCode.kErrorProcessFail.value();
            }
            AntiSpamClient antiSpamClient = AntiSpamClient.this;
            AILog.i(AntiSpamClient.TAG, "onCallback: jsonResult = ".concat(paramStr));
            AntiSpamResult antiSpamFinalResult = antiSpamClient.getAntiSpamFinalResult(paramStr);
            AILog.i(AntiSpamClient.TAG, "onCallback: final result = " + antiSpamFinalResult);
            if (antiSpamFinalResult != null) {
                num = antiSpamFinalResult.getStatus();
            } else {
                num = null;
            }
            if (num == null) {
                return ErrorCode.kErrorProcessFail.value();
            }
            AntiSpamCallback antiSpamCallback = this.callback;
            if (antiSpamCallback != null) {
                antiSpamCallback.onProcess(antiSpamFinalResult);
            }
            return ErrorCode.kErrorNone.value();
        }
    }

    /* compiled from: AntiSpamClient.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\bH\u0007J\b\u0010\u000e\u001a\u00020\u0004H\u0007J\b\u0010\u000f\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/antispam/client/AntiSpamClient$Companion;", "", "()V", "ANTISPAM_DETECT_NAME", "", "ANTISPAM_DETECT_NAME_OVERSEA", "ANTISPAM_JSON_RESULT", "CLIENT_VERSION_NO", "", "METHOD_CHECK_TEXT", "PROCESS_CALLBACK_NAME", "SDK_TYPE_AISDK", "TAG", "getClientVersion", "getDetectName", "getDetectNameOversea", "aiunit.sdk.antispam_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
            return AntiSpamClient.ANTISPAM_DETECT_NAME;
        }

        @JvmStatic
        public final String getDetectNameOversea() {
            return AntiSpamClient.ANTISPAM_DETECT_NAME_OVERSEA;
        }

        private Companion() {
        }
    }

    public /* synthetic */ AntiSpamClient(Context context, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? ANTISPAM_DETECT_NAME : str);
    }

    /* access modifiers changed from: private */
    public static final Unit checkText$lambda$0(AntiSpamClient antiSpamClient, String str, String str2, String str3, boolean z, AntiSpamCallback antiSpamCallback) {
        Intrinsics.checkNotNullParameter(antiSpamClient, "this$0");
        Intrinsics.checkNotNullParameter(str, "$content");
        Intrinsics.checkNotNullParameter(str2, "$sceneId");
        Intrinsics.checkNotNullParameter(str3, "$sessionId");
        antiSpamClient.checkTextSync(str, str2, str3, z, antiSpamCallback);
        return Unit.INSTANCE;
    }

    private final void checkTextSync(String str, String str2, String str3, boolean z, AntiSpamCallback antiSpamCallback) {
        runAction(new AiClient.Action<String>(this, str, str2, str3, z, antiSpamCallback) { // from class: com.oplus.aiunit.antispam.client.AntiSpamClient$checkTextSync$1
            final /* synthetic */ AntiSpamCallback $callback;
            final /* synthetic */ String $content;
            final /* synthetic */ boolean $sample;
            final /* synthetic */ String $sceneId;
            final /* synthetic */ String $sessionId;
            final /* synthetic */ AntiSpamClient this$0;

            {
                this.this$0 = r1;
                this.$content = r2;
                this.$sceneId = r3;
                this.$sessionId = r4;
                this.$sample = r5;
                this.$callback = r6;
            }

            @Override // com.oplus.aisubsystem.core.client.AiClient.Action
            public String failure(ErrorCode errorCode, String str4) {
                Intrinsics.checkNotNullParameter(errorCode, "code");
                Intrinsics.checkNotNullParameter(str4, NotificationCompat.CATEGORY_MESSAGE);
                AILog.e("AntiSpamClient", "checkTextSync failure: errCode = " + errorCode + ", errMsg = " + str4);
                AntiSpamCallback antiSpamCallback2 = this.$callback;
                if (antiSpamCallback2 == null) {
                    return null;
                }
                antiSpamCallback2.onFailure(errorCode.value(), str4);
                return null;
            }

            @Override // com.oplus.aisubsystem.core.client.AiClient.Action
            public String run() {
                AILog.i("AntiSpamClient", "antispam sdk version = 1001");
                FrameInputSlot access$createInputSlot = AntiSpamClient.access$createInputSlot(this.this$0);
                FrameOutputSlot access$createOutputSlot = AntiSpamClient.access$createOutputSlot(this.this$0);
                AntiSpamRequest.Companion companion = AntiSpamRequest.Companion;
                String str4 = this.$content;
                String str5 = this.$sceneId;
                String str6 = this.$sessionId;
                boolean z2 = this.$sample;
                AntiSpamClient antiSpamClient = this.this$0;
                AntiSpamCallback antiSpamCallback2 = this.$callback;
                AntiSpamRequest.Builder builder = new AntiSpamRequest.Builder();
                builder.setMethod("method_check_text");
                builder.setContent(str4);
                builder.setSceneId(str5);
                builder.setSessionId(str6);
                builder.setSample(z2);
                builder.setSDKVersionNo("1001");
                builder.setSDKType("AISDK");
                builder.addProcessCallback(new AntiSpamClient.AntiSpamProcessCallback(antiSpamCallback2));
                builder.setInferenceCallback(new AntiSpamClient.AntiSpamFinishCallback(antiSpamCallback2));
                FramePackage framePackage = builder.build().getFramePackage();
                AILog.i("AntiSpamClient", "run: content = " + this.$content + ", sceneId = " + this.$sceneId);
                this.this$0.infer(access$createInputSlot, access$createOutputSlot, framePackage);
                return this.$sessionId;
            }
        });
    }

    /* access modifiers changed from: private */
    public final AntiSpamResult getAntiSpamFinalResult(String str) {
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
            return (AntiSpamResult) this.gson.fromJson(str, (Class<Object>) AntiSpamResult.class);
        } catch (JsonSyntaxException e) {
            AILog.e(TAG, "getAntiSpamFinalResult", e);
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

    @JvmStatic
    public static final String getDetectNameOversea() {
        return Companion.getDetectNameOversea();
    }

    public final void checkText(String str, String str2, boolean z, AntiSpamCallback antiSpamCallback) {
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(str2, "sceneId");
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        checkText(str, str2, uuid, z, antiSpamCallback);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AntiSpamClient(Context context, String str) {
        super(context, str, new AntiSpamSettings());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectorName");
        this.gson = new Gson();
    }

    public final Task<Unit> checkText(String str, String str2, String str3, boolean z, AntiSpamCallback antiSpamCallback) {
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(str2, "sceneId");
        Intrinsics.checkNotNullParameter(str3, RequestParamConstant.RSP_KEY_SESSIONDID);
        return Tasks.executeInCoroutine(new Supplier(str, str2, str3, z, antiSpamCallback) { // from class: com.oplus.aiunit.vision.b01
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ boolean e;
            public final /* synthetic */ AntiSpamCallback f;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return AntiSpamClient.a(AntiSpamClient.this, this.b, this.c, this.d, this.e, this.f);
            }
        });
    }
}
