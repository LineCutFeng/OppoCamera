package com.oplus.aiunit.meowai.client;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.baidu.mapauto.auth.net.a;
import com.client.platform.opensdk.pay.download.resource.LanUtils;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.meowai.detector.AIGraffitiDetector;
import com.oplus.aiunit.meowai.result.AIGraffitiResult;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.channel.client.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0019\u001a\u001b\u0018B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J=\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/meowai/client/AIGraffitiClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "Landroid/graphics/Bitmap;", "bitmap", "maskBitmap", "", "jsonString", "", RequestParamConstant.PARAM_KEY_TIME_OUT, "Lcom/oplus/aiunit/meowai/client/AIGraffitiClient$AIGraffitiCallback;", Constants.METHOD_CALLBACK, "Lcom/oplus/aiunit/meowai/result/AIGraffitiResult;", "processPhoto", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/Integer;Lcom/oplus/aiunit/meowai/client/AIGraffitiClient$AIGraffitiCallback;)Lcom/oplus/aiunit/meowai/result/AIGraffitiResult;", "processPaint", "(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/Integer;Lcom/oplus/aiunit/meowai/client/AIGraffitiClient$AIGraffitiCallback;)Lcom/oplus/aiunit/meowai/result/AIGraffitiResult;", "queryInfo", "()Lcom/oplus/aiunit/meowai/result/AIGraffitiResult;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Companion", "AIGraffitiCallback", "AIGraffitiProcessAction", "AIGraffitiQueryAction", "Detector_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes7.dex */
public final class AIGraffitiClient extends AIConnector<BitmapInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bæ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/meowai/client/AIGraffitiClient$AIGraffitiCallback;", "", "onProgress", "", "progress", "", "Detector_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public interface AIGraffitiCallback {
        void onProgress(int i);
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\b\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B=\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u0011\u0012\u0006\u0010 \u001a\u00020\u0019\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010/\u001a\u0004\u0018\u00010(¢\u0006\u0004\b0\u00101J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010'\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010/\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/oplus/aiunit/meowai/client/AIGraffitiClient$AIGraffitiProcessAction;", "Lcom/oplus/aiunit/core/AIConnector$Action;", "Lcom/oplus/aiunit/meowai/result/AIGraffitiResult;", "run", "()Lcom/oplus/aiunit/meowai/result/AIGraffitiResult;", "Landroid/graphics/Bitmap;", a.b, "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "setBitmap", "(Landroid/graphics/Bitmap;)V", "bitmap", "b", "getMaskBitmap", "setMaskBitmap", "maskBitmap", "", "c", "Ljava/lang/String;", "getJsonString", "()Ljava/lang/String;", "setJsonString", "(Ljava/lang/String;)V", "jsonString", "", "d", "I", "getType", "()I", "setType", "(I)V", "type", "e", "Ljava/lang/Integer;", "getTimeout", "()Ljava/lang/Integer;", "setTimeout", "(Ljava/lang/Integer;)V", RequestParamConstant.PARAM_KEY_TIME_OUT, "Lcom/oplus/aiunit/meowai/client/AIGraffitiClient$AIGraffitiCallback;", "f", "Lcom/oplus/aiunit/meowai/client/AIGraffitiClient$AIGraffitiCallback;", "getCallback", "()Lcom/oplus/aiunit/meowai/client/AIGraffitiClient$AIGraffitiCallback;", "setCallback", "(Lcom/oplus/aiunit/meowai/client/AIGraffitiClient$AIGraffitiCallback;)V", Constants.METHOD_CALLBACK, "<init>", "(Lcom/oplus/aiunit/meowai/client/AIGraffitiClient;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Ljava/lang/String;ILjava/lang/Integer;Lcom/oplus/aiunit/meowai/client/AIGraffitiClient$AIGraffitiCallback;)V", "Detector_release"}, k = 1, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nAIGraffitiClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIGraffitiClient.kt\ncom/oplus/aiunit/meowai/client/AIGraffitiClient$AIGraffitiProcessAction\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n1#2:156\n*E\n"})
    /* loaded from: classes7.dex */
    public final class AIGraffitiProcessAction implements AIConnector.Action<AIGraffitiResult> {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f1694a;
        public Bitmap b;
        public String c;
        public int d;
        public Integer e;
        public AIGraffitiCallback f;
        public final /* synthetic */ AIGraffitiClient g;

        public AIGraffitiProcessAction(AIGraffitiClient aIGraffitiClient, Bitmap bitmap, Bitmap bitmap2, String str, int i, Integer num, AIGraffitiCallback aIGraffitiCallback) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(str, "jsonString");
            this.g = aIGraffitiClient;
            this.f1694a = bitmap;
            this.b = bitmap2;
            this.c = str;
            this.d = i;
            this.e = num;
            this.f = aIGraffitiCallback;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public AIGraffitiResult failure(ErrorCode errorCode, String str) {
            return (AIGraffitiResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
        }

        public final Bitmap getBitmap() {
            return this.f1694a;
        }

        public final AIGraffitiCallback getCallback() {
            return this.f;
        }

        public final String getJsonString() {
            return this.c;
        }

        public final Bitmap getMaskBitmap() {
            return this.b;
        }

        public final Integer getTimeout() {
            return this.e;
        }

        public final int getType() {
            return this.d;
        }

        public final void setBitmap(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "<set-?>");
            this.f1694a = bitmap;
        }

        public final void setCallback(AIGraffitiCallback aIGraffitiCallback) {
            this.f = aIGraffitiCallback;
        }

        public final void setJsonString(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.c = str;
        }

        public final void setMaskBitmap(Bitmap bitmap) {
            this.b = bitmap;
        }

        public final void setTimeout(Integer num) {
            this.e = num;
        }

        public final void setType(int i) {
            this.d = i;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public AIGraffitiResult run() {
            FrameInputSlot createInputSlot = this.g.getDetector().createInputSlot();
            Intrinsics.checkNotNullExpressionValue(createInputSlot, "detector.createInputSlot()");
            BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
            AILog.d(this.g.getTAG(), "AIGraffitiProcessAction() start");
            if (bitmapInputSlot.setValue(this.f1694a, true, true) != 0) {
                AIGraffitiResult aIGraffitiResult = new AIGraffitiResult();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", ErrorCode.kErrorProcessFail.value());
                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, "AIGraffitiAction(),set bitmap failed.");
                aIGraffitiResult.setJsonStr(jSONObject.toString());
                return aIGraffitiResult;
            } else if (this.d != Companion.GraffitiType.PHOTO.getValue() || bitmapInputSlot.setBitmap(this.b, "mask", Boolean.TRUE) >= 0) {
                FrameOutputSlot createOutputSlot = this.g.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "detector.createOutputSlot()");
                bitmapInputSlot.setMessenger(new AIGraffitiClient$AIGraffitiProcessAction$run$3(this, this.g));
                Integer num = this.e;
                if (num != null) {
                    bitmapInputSlot.setCustomParam(RequestParamConstant.PARAM_KEY_TIME_OUT, String.valueOf(num));
                }
                bitmapInputSlot.setCustomParam("type", String.valueOf(this.d));
                bitmapInputSlot.setJsonSource(this.c);
                ErrorCode process = this.g.getDetector().process(bitmapInputSlot, createOutputSlot);
                AIGraffitiResult aIGraffitiResult2 = new AIGraffitiResult();
                aIGraffitiResult2.setJsonStr(createOutputSlot.getJsonResult());
                if (process == ErrorCode.kErrorNone) {
                    aIGraffitiResult2.setImg(createOutputSlot.getBitmap("result"));
                }
                String tag = this.g.getTAG();
                AILog.d(tag, "AIGraffitiAction() end, result:=" + aIGraffitiResult2);
                return aIGraffitiResult2;
            } else {
                AIGraffitiResult aIGraffitiResult3 = new AIGraffitiResult();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", ErrorCode.kErrorProcessFail.value());
                jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, "AIGraffitiAction(),set mask failed.");
                aIGraffitiResult3.setJsonStr(jSONObject2.toString());
                return aIGraffitiResult3;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/meowai/client/AIGraffitiClient$AIGraffitiQueryAction;", "Lcom/oplus/aiunit/core/AIConnector$Action;", "Lcom/oplus/aiunit/meowai/result/AIGraffitiResult;", "(Lcom/oplus/aiunit/meowai/client/AIGraffitiClient;)V", "run", "Detector_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public final class AIGraffitiQueryAction implements AIConnector.Action<AIGraffitiResult> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public AIGraffitiQueryAction() {
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public AIGraffitiResult failure(ErrorCode errorCode, String str) {
            return (AIGraffitiResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public AIGraffitiResult run() {
            AILog.d(AIGraffitiClient.this.getTAG(), "AIGraffitiQueryAction() start");
            FrameInputSlot createInputSlot = AIGraffitiClient.this.getDetector().createInputSlot();
            Intrinsics.checkNotNullExpressionValue(createInputSlot, "detector.createInputSlot()");
            BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
            FrameOutputSlot createOutputSlot = AIGraffitiClient.this.getDetector().createOutputSlot();
            Intrinsics.checkNotNullExpressionValue(createOutputSlot, "detector.createOutputSlot()");
            bitmapInputSlot.setCustomParam("type", String.valueOf(Companion.GraffitiType.QUERY.getValue()));
            AIGraffitiClient.this.getDetector().process(bitmapInputSlot, createOutputSlot);
            AIGraffitiResult aIGraffitiResult = new AIGraffitiResult();
            aIGraffitiResult.setJsonStr(createOutputSlot.getJsonResult());
            String tag = AIGraffitiClient.this.getTAG();
            AILog.d(tag, "AIGraffitiQueryAction() end, result:=" + aIGraffitiResult);
            return aIGraffitiResult;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/meowai/client/AIGraffitiClient$Companion;", "", "", "PARAM_KEY_PROGRESS", "Ljava/lang/String;", "TAG", "GraffitiType", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/meowai/client/AIGraffitiClient$Companion$GraffitiType;", "", "", a.b, "I", "getValue", "()I", "value", "PHOTO", "PAINT", "QUERY", LanUtils.US.CANCEL, "Detector_release"}, k = 1, mv = {1, 8, 0})
        /* loaded from: classes7.dex */
        public enum GraffitiType {
            PHOTO(0),
            PAINT(1),
            QUERY(2),
            CANCEL(4);
            

            /* renamed from: a  reason: collision with root package name */
            public final int f1696a;

            GraffitiType(int i) {
                this.f1696a = i;
            }

            public final int getValue() {
                return this.f1696a;
            }
        }

        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIGraffitiClient(Context context) {
        super(context, new AIGraffitiDetector(context), "AIGraffitiClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void access$dispatch(AIGraffitiClient aIGraffitiClient, AIGraffitiCallback aIGraffitiCallback, FramePackage framePackage) {
        aIGraffitiClient.getClass();
        int paramInt = framePackage.getParamInt("package:process_progress");
        if (paramInt < 0) {
            paramInt = 0;
        } else if (paramInt > 100) {
            paramInt = 100;
        }
        AILog.d(aIGraffitiClient.getTAG(), "onProgress:= " + paramInt);
        aIGraffitiCallback.onProgress(paramInt);
    }

    public static /* synthetic */ AIGraffitiResult processPaint$default(AIGraffitiClient aIGraffitiClient, Bitmap bitmap, String str, Integer num, AIGraffitiCallback aIGraffitiCallback, int i, Object obj) {
        if ((i & 4) != 0) {
            num = 20;
        }
        return aIGraffitiClient.processPaint(bitmap, str, num, aIGraffitiCallback);
    }

    public static /* synthetic */ AIGraffitiResult processPhoto$default(AIGraffitiClient aIGraffitiClient, Bitmap bitmap, Bitmap bitmap2, String str, Integer num, AIGraffitiCallback aIGraffitiCallback, int i, Object obj) {
        if ((i & 8) != 0) {
            num = 20;
        }
        return aIGraffitiClient.processPhoto(bitmap, bitmap2, str, num, aIGraffitiCallback);
    }

    public final AIGraffitiResult processPaint(Bitmap bitmap, String str, Integer num, AIGraffitiCallback aIGraffitiCallback) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(str, "jsonString");
        return (AIGraffitiResult) runAction(new AIGraffitiProcessAction(this, bitmap, null, str, Companion.GraffitiType.PAINT.getValue(), num, aIGraffitiCallback));
    }

    public final AIGraffitiResult processPhoto(Bitmap bitmap, Bitmap bitmap2, String str, Integer num, AIGraffitiCallback aIGraffitiCallback) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "maskBitmap");
        Intrinsics.checkNotNullParameter(str, "jsonString");
        return (AIGraffitiResult) runAction(new AIGraffitiProcessAction(this, bitmap, bitmap2, str, Companion.GraffitiType.PHOTO.getValue(), num, aIGraffitiCallback));
    }

    public final AIGraffitiResult queryInfo() {
        return (AIGraffitiResult) runAction(new AIGraffitiQueryAction());
    }
}
