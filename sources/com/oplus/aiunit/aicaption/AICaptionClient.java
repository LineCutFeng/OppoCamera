package com.oplus.aiunit.aicaption;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.aicaption.AICaptionClient;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.callback.AICallback;
import com.oplus.aiunit.core.data.AIConfig;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import java.io.InputStream;
import kotlin.Deprecated;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AICaptionClient extends AIConnector<FrameInputSlot, FrameOutputSlot> {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final String KEY_METHOD = "method";
    @Deprecated
    public static final String METHOD_GET_VERSION = "method_get_version";
    @Deprecated
    public static final String METHOD_PROCESS = "method_process";
    private static final String TAG = "AICaptionClient";
    private final AICaptionClient$callback$1 callback;
    private int psl;

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class ResultBean {
        private String[] outpus;

        public final String[] getOutpus() {
            return this.outpus;
        }

        public final void setOutpus(String[] strArr) {
            this.outpus = strArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AICaptionClient(Context context) {
        super(context, new AICaptionDetector(context), TAG);
        Intrinsics.checkNotNullParameter(context, "context");
        AICaptionClient$callback$1 aICaptionClient$callback$1 = new AICallback(this) { // from class: com.oplus.aiunit.aicaption.AICaptionClient$callback$1
            public final /* synthetic */ AICaptionClient this$0;

            {
                this.this$0 = r1;
            }

            @Override // com.oplus.aiunit.core.callback.DetectStateCallback
            public void onAllDestroy(String str) {
                Intrinsics.checkNotNullParameter(str, "detectName");
                String access$getTAG = AICaptionClient.access$getTAG(this.this$0);
                AILog.i(access$getTAG, "onAllDestroy:: " + str);
            }

            @Override // com.oplus.aiunit.core.callback.DetectStateCallback
            public void onAllFail(String str, int i, String str2) {
                Intrinsics.checkNotNullParameter(str, "detectName");
                String access$getTAG = AICaptionClient.access$getTAG(this.this$0);
                AILog.e(access$getTAG, "onAllFail: err=" + i + " ,msg=" + str2);
            }

            @Override // com.oplus.aiunit.core.callback.DetectStateCallback
            @Deprecated(message = "replace with onDestroy(detectName)")
            public void onDestroy() {
                AICallback.DefaultImpls.onDestroy(this);
            }

            @Override // com.oplus.aiunit.core.callback.DetectStateCallback
            @Deprecated(message = "replace with onFail(detectName, err, msg)")
            public void onFail(int i, String str) {
                AICallback.DefaultImpls.onFail(this, i, str);
            }

            @Override // com.oplus.aiunit.core.callback.DetectStateCallback
            public void onOneDestroy(AIConfig aIConfig) {
                Intrinsics.checkNotNullParameter(aIConfig, "config");
                String access$getTAG = AICaptionClient.access$getTAG(this.this$0);
                String detectName = aIConfig.getDetectName();
                AILog.i(access$getTAG, "onOneDestroy:: " + detectName);
            }

            @Override // com.oplus.aiunit.core.callback.DetectStateCallback
            public void onOneFail(AIConfig aIConfig, int i, String str) {
                Intrinsics.checkNotNullParameter(aIConfig, "config");
                String access$getTAG = AICaptionClient.access$getTAG(this.this$0);
                AILog.e(access$getTAG, "onOneFail err=" + i + " ,msg=" + str);
            }

            @Override // com.oplus.aiunit.core.callback.AICallback, com.oplus.aiunit.core.callback.ConnectionCallback
            public void onServiceConnect() {
                AICallback.DefaultImpls.onServiceConnect(this);
            }

            @Override // com.oplus.aiunit.core.callback.AICallback, com.oplus.aiunit.core.callback.ConnectionCallback
            public void onServiceConnectFailed(int i) {
                AICallback.DefaultImpls.onServiceConnectFailed(this, i);
            }

            @Override // com.oplus.aiunit.core.callback.DetectStateCallback
            public void onStart() {
                AICallback.DefaultImpls.onStart(this);
            }

            @Override // com.oplus.aiunit.core.callback.DetectStateCallback
            public void onStart(AIConfig aIConfig) {
                Intrinsics.checkNotNullParameter(aIConfig, "config");
                String access$getTAG = AICaptionClient.access$getTAG(this.this$0);
                String detectName = aIConfig.getDetectName();
                AILog.i(access$getTAG, "onStart:: " + detectName);
            }
        };
        this.callback = aICaptionClient$callback$1;
        add(aICaptionClient$callback$1);
    }

    public final int getPsl() {
        return this.psl;
    }

    public final String getVersion() {
        AILog.i(getTAG(), "getVersion start");
        return (String) runAction(new AIConnector.Action<String>(this) { // from class: com.oplus.aiunit.aicaption.AICaptionClient$getVersion$1
            public final /* synthetic */ AICaptionClient this$0;

            {
                this.this$0 = r1;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String failure(ErrorCode errorCode, String str) {
                Intrinsics.checkNotNullParameter(errorCode, "code");
                Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
                String access$getTAG = AICaptionClient.access$getTAG(this.this$0);
                AILog.e(access$getTAG, "getVersion runAction: failure: code=" + errorCode + " msg=" + str);
                return null;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String run() {
                FrameInputSlot createInputSlot = AICaptionClient.access$getDetector(this.this$0).createInputSlot();
                FrameOutputSlot createOutputSlot = AICaptionClient.access$getDetector(this.this$0).createOutputSlot();
                createInputSlot.setCustomParam("method", AICaptionClient.METHOD_GET_VERSION);
                AILog.i(AICaptionClient.access$getTAG(this.this$0), "getVersion process");
                ErrorCode process = AICaptionClient.access$getDetector(this.this$0).process(createInputSlot, createOutputSlot);
                if (process == ErrorCode.kErrorNone) {
                    return createOutputSlot.getJsonResult();
                }
                String access$getTAG = AICaptionClient.access$getTAG(this.this$0);
                AILog.e(access$getTAG, "ErrCode = " + process);
                return null;
            }
        });
    }

    public final Result<String[]> process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        String tag = getTAG();
        AILog.i(tag, "process: bitmap :: " + bitmap);
        return process(bitmap, "");
    }

    public final void setPsl(int i) {
        this.psl = i;
    }

    public final Result<String[]> process(Bitmap bitmap, String str) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(str, "extJson");
        String tag = getTAG();
        int length = str.length();
        AILog.i(tag, "process: bitmap :: " + bitmap + " , extJson len ::" + length);
        try {
            jSONObject = new JSONObject(str);
        } catch (Throwable th) {
            th.printStackTrace();
            String tag2 = getTAG();
            int length2 = str.length();
            String message = th.getMessage();
            AILog.e(tag2, "process: parseJsonError ::len=" + length2 + " ::" + message);
            jSONObject = new JSONObject();
        }
        if (jSONObject.isNull("re_predict")) {
            jSONObject.put("re_predict", 3);
        } else {
            String tag3 = getTAG();
            Object obj = jSONObject.get("re_predict");
            AILog.i(tag3, "process: json::re_predict = " + obj);
        }
        return process(bitmap, jSONObject);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.oplus.aiunit.core.protocol.common.ErrorCode, T] */
    private final Result<String[]> process(Bitmap bitmap, JSONObject jSONObject) {
        String[] strArr;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        String tag = getTAG();
        int length = jSONObject2.length();
        AILog.i(tag, "process: inStr::" + length);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = ErrorCode.kErrorNone;
        ResultBean resultBean = (ResultBean) runAction(new AIConnector.Action<ResultBean>(this, bitmap, jSONObject2, objectRef) { // from class: com.oplus.aiunit.aicaption.AICaptionClient$process$result$1
            public final /* synthetic */ Bitmap $bitmap;
            public final /* synthetic */ String $inStr;
            public final /* synthetic */ Ref.ObjectRef<ErrorCode> $returnCode;
            public final /* synthetic */ AICaptionClient this$0;

            {
                this.this$0 = r1;
                this.$bitmap = r2;
                this.$inStr = r3;
                this.$returnCode = r4;
            }

            /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: com.oplus.aiunit.core.protocol.common.ErrorCode */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            public AICaptionClient.ResultBean failure(ErrorCode errorCode, String str) {
                Intrinsics.checkNotNullParameter(errorCode, "code");
                Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
                String access$getTAG = AICaptionClient.access$getTAG(this.this$0);
                ErrorCode errorCode2 = this.$returnCode.element;
                AILog.e(access$getTAG, "process: runAction: failure: code=" + errorCode2 + " msg=" + str);
                this.$returnCode.element = errorCode;
                return null;
            }

            /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: java.lang.StringBuilder */
            /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: java.lang.StringBuilder */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v5, types: [com.oplus.aiunit.core.protocol.common.ErrorCode, T, java.lang.Object] */
            /* JADX WARNING: Unknown variable types count: 1 */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public com.oplus.aiunit.aicaption.AICaptionClient.ResultBean run() {
                /*
                    r5 = this;
                    com.oplus.aiunit.aicaption.AICaptionClient r0 = r5.this$0
                    java.lang.String r0 = com.oplus.aiunit.aicaption.AICaptionClient.access$getTAG(r0)
                    java.lang.String r1 = "process: runAction start"
                    com.oplus.aiunit.core.utils.AILog.i(r0, r1)
                    com.oplus.aiunit.aicaption.AICaptionClient r0 = r5.this$0
                    com.oplus.aiunit.core.base.FrameDetector r0 = com.oplus.aiunit.aicaption.AICaptionClient.access$getDetector(r0)
                    com.oplus.aiunit.core.base.FrameInputSlot r0 = r0.createInputSlot()
                    com.oplus.aiunit.aicaption.AICaptionClient r1 = r5.this$0
                    com.oplus.aiunit.core.base.FrameDetector r1 = com.oplus.aiunit.aicaption.AICaptionClient.access$getDetector(r1)
                    com.oplus.aiunit.core.base.FrameOutputSlot r1 = r1.createOutputSlot()
                    java.lang.String r2 = "method"
                    java.lang.String r3 = "method_process"
                    r0.setCustomParam(r2, r3)
                    android.graphics.Bitmap r2 = r5.$bitmap
                    if (r2 == 0) goto L_0x002d
                    r0.setTargetBitmap(r2)
                L_0x002d:
                    java.lang.String r2 = r5.$inStr
                    r0.setJsonSource(r2)
                    com.oplus.aiunit.aicaption.AICaptionClient r2 = r5.this$0
                    java.lang.String r2 = com.oplus.aiunit.aicaption.AICaptionClient.access$getTAG(r2)
                    java.lang.String r3 = "process: runAction process"
                    com.oplus.aiunit.core.utils.AILog.i(r2, r3)
                    com.oplus.aiunit.aicaption.AICaptionClient r2 = r5.this$0
                    com.oplus.aiunit.core.base.FrameDetector r2 = com.oplus.aiunit.aicaption.AICaptionClient.access$getDetector(r2)
                    com.oplus.aiunit.core.protocol.common.ErrorCode r0 = r2.process(r0, r1)
                    com.oplus.aiunit.aicaption.AICaptionClient r2 = r5.this$0
                    java.lang.String r2 = com.oplus.aiunit.aicaption.AICaptionClient.access$getTAG(r2)
                    java.lang.StringBuilder r3 = new java.lang.StringBuilder
                    java.lang.String r4 = "process: runAction process :: "
                    r3.<init>(r4)
                    r3.append(r0)
                    java.lang.String r3 = r3.toString()
                    com.oplus.aiunit.core.utils.AILog.i(r2, r3)
                    kotlin.jvm.internal.Ref$ObjectRef<com.oplus.aiunit.core.protocol.common.ErrorCode> r2 = r5.$returnCode
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    r2.element = r0
                    com.oplus.aiunit.core.protocol.common.ErrorCode r2 = com.oplus.aiunit.core.protocol.common.ErrorCode.kErrorNone
                    r3 = 0
                    if (r0 == r2) goto L_0x0082
                    com.oplus.aiunit.aicaption.AICaptionClient r5 = r5.this$0
                    java.lang.String r5 = com.oplus.aiunit.aicaption.AICaptionClient.access$getTAG(r5)
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    java.lang.String r2 = "ErrCode = "
                    r1.<init>(r2)
                    r1.append(r0)
                    java.lang.String r0 = r1.toString()
                    com.oplus.aiunit.core.utils.AILog.e(r5, r0)
                    return r3
                L_0x0082:
                    com.google.gson.Gson r5 = new com.google.gson.Gson     // Catch: all -> 0x0094
                    r5.<init>()     // Catch: all -> 0x0094
                    java.lang.String r0 = r1.getJsonResult()     // Catch: all -> 0x0094
                    java.lang.Class<com.oplus.aiunit.aicaption.AICaptionClient$ResultBean> r1 = com.oplus.aiunit.aicaption.AICaptionClient.ResultBean.class
                    java.lang.Object r5 = r5.fromJson(r0, r1)     // Catch: all -> 0x0094
                    com.oplus.aiunit.aicaption.AICaptionClient$ResultBean r5 = (com.oplus.aiunit.aicaption.AICaptionClient.ResultBean) r5     // Catch: all -> 0x0094
                    r3 = r5
                L_0x0094:
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.aicaption.AICaptionClient$process$result$1.run():com.oplus.aiunit.aicaption.AICaptionClient$ResultBean");
            }
        });
        ErrorCode errorCode = (ErrorCode) objectRef.element;
        if (resultBean == null || (strArr = resultBean.getOutpus()) == null) {
            strArr = new String[0];
        }
        return new Result<>(errorCode, strArr);
    }

    public final Result<String[]> process(Uri uri, String str) {
        Throwable th;
        Intrinsics.checkNotNullParameter(uri, "data");
        Intrinsics.checkNotNullParameter(str, "extJson");
        Bitmap bitmap = null;
        try {
            String tag = getTAG();
            AILog.e(tag, "process: uri :: " + uri);
            InputStream openInputStream = getContext().getContentResolver().openInputStream(uri);
            bitmap = BitmapFactory.decodeStream(openInputStream);
            CloseableKt.closeFinally(openInputStream, null);
            try {
                return process(bitmap, str);
            } catch (Throwable th2) {
                th = th2;
                bitmap = bitmap;
                try {
                    th.printStackTrace();
                    String tag2 = getTAG();
                    String message = th.getMessage();
                    AILog.e(tag2, "process: uri error = " + message);
                    Result<String[]> result = new Result<>(ErrorCode.kErrorInvalidParam, new String[0]);
                    AILog.i(getTAG(), "process bitmap recycle");
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    return result;
                } finally {
                    AILog.i(getTAG(), "process bitmap recycle");
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final Result<String[]> process(String str) {
        Intrinsics.checkNotNullParameter(str, "data");
        return process(str, "");
    }

    public final Result<String[]> process(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "data");
        Intrinsics.checkNotNullParameter(str2, "extJson");
        Bitmap bitmap = null;
        try {
            AILog.i(getTAG(), "process file start");
            bitmap = BitmapFactory.decodeFile(str);
            String tag = getTAG();
            AILog.i(tag, "process decodeFile " + bitmap);
            Result<String[]> process = process(bitmap, str2);
            String tag2 = getTAG();
            int code = process.getCode();
            AILog.i(tag2, "process process " + code);
            AILog.i(getTAG(), "process bitmap recycle");
            if (bitmap != null) {
                bitmap.recycle();
            }
            return process;
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                String tag3 = getTAG();
                String message = th.getMessage();
                AILog.e(tag3, "process file error = " + message);
                Result<String[]> result = new Result<>(ErrorCode.kErrorInvalidParam, new String[0]);
                AILog.i(getTAG(), "process bitmap recycle");
                if (bitmap != null) {
                    bitmap.recycle();
                }
                return result;
            } catch (Throwable th2) {
                AILog.i(getTAG(), "process bitmap recycle");
                if (bitmap != null) {
                    bitmap.recycle();
                }
                throw th2;
            }
        }
    }
}
