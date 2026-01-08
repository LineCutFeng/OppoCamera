package com.oplus.aiunit.meowai.client;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.baidu.mapauto.auth.net.a;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.meowai.client.PicGenieClient;
import com.oplus.aiunit.meowai.detector.PicGenieDetector;
import com.oplus.aiunit.meowai.result.ASRResult;
import com.oplus.aiunit.meowai.result.ImageSuggestionResult;
import com.oplus.aiunit.meowai.result.PicFixResult;
import com.oplus.aiunit.meowai.slot.PicGenieInputSlot;
import com.oplus.channel.client.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001c2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0006\u001b\u001c\u001d\u001e\u001f B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eJ(\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\"\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u0014J(\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0019J\"\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u0019¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/meowai/client/PicGenieClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/meowai/slot/PicGenieInputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "processASR", "Lcom/oplus/aiunit/meowai/result/ASRResult;", "pcmData", "", "samplerate", "", "jsonString", "", "processPicFix", "Lcom/oplus/aiunit/meowai/result/PicFixResult;", "bitmap", "Landroid/graphics/Bitmap;", Constants.METHOD_CALLBACK, "Lcom/oplus/aiunit/meowai/client/PicGenieClient$PicFixCallback;", "processPicFixAsync", "", "processSuggest", "Lcom/oplus/aiunit/meowai/result/ImageSuggestionResult;", "Lcom/oplus/aiunit/meowai/client/PicGenieClient$SuggestCallback;", "processSuggestAsync", "ASRProcessAction", "Companion", "PicFixCallback", "PicFixProcessAction", "SuggestCallback", "SuggestProcessAction", "Detector_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class PicGenieClient extends AIConnector<PicGenieInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/meowai/client/PicGenieClient$ASRProcessAction;", "Lcom/oplus/aiunit/core/AIConnector$Action;", "Lcom/oplus/aiunit/meowai/result/ASRResult;", "run", "()Lcom/oplus/aiunit/meowai/result/ASRResult;", "", "pcmData", "", "samplerate", "", "jsonString", "<init>", "(Lcom/oplus/aiunit/meowai/client/PicGenieClient;[BJLjava/lang/String;)V", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public final class ASRProcessAction implements AIConnector.Action<ASRResult> {

        /* renamed from: a  reason: collision with root package name */
        public final byte[] f1708a;
        public final long b;
        public final String c;
        public final /* synthetic */ PicGenieClient d;

        public ASRProcessAction(PicGenieClient picGenieClient, byte[] bArr, long j, String str) {
            Intrinsics.checkNotNullParameter(bArr, "pcmData");
            this.d = picGenieClient;
            this.f1708a = bArr;
            this.b = j;
            this.c = str;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public ASRResult failure(ErrorCode errorCode, String str) {
            return (ASRResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public ASRResult run() {
            PicGenieInputSlot picGenieInputSlot = (PicGenieInputSlot) this.d.getDetector().createInputSlot();
            AILog.d(this.d.getTAG(), "ASRProcessAction() start");
            picGenieInputSlot.setPCMData(this.f1708a, this.b);
            FrameOutputSlot createOutputSlot = this.d.getDetector().createOutputSlot();
            Intrinsics.checkNotNullExpressionValue(createOutputSlot, "detector.createOutputSlot()");
            picGenieInputSlot.setCustomParam("type", String.valueOf(Companion.PicGenieType.ASR.getValue()));
            String str = this.c;
            if (str != null) {
                picGenieInputSlot.setJsonSource(str);
            }
            this.d.getDetector().process(picGenieInputSlot, createOutputSlot);
            ASRResult.Companion companion = ASRResult.Companion;
            String jsonResult = createOutputSlot.getJsonResult();
            Intrinsics.checkNotNullExpressionValue(jsonResult, "oSlot.jsonResult");
            ASRResult fromJson = companion.fromJson(jsonResult);
            AILog.d(this.d.getTAG(), "ASRProcessAction() end");
            return fromJson;
        }

        public /* synthetic */ ASRProcessAction(PicGenieClient picGenieClient, byte[] bArr, long j, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(picGenieClient, bArr, j, (i & 4) != 0 ? null : str);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/meowai/client/PicGenieClient$Companion;", "", "", "TAG", "Ljava/lang/String;", "PicGenieType", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/meowai/client/PicGenieClient$Companion$PicGenieType;", "", "", a.b, "I", "getValue", "()I", "value", "SUGGEST", "ASR", "PICFIX", "QUERY", "Detector_release"}, k = 1, mv = {1, 8, 0})
        /* loaded from: classes7.dex */
        public enum PicGenieType {
            SUGGEST(0),
            ASR(1),
            PICFIX(2),
            QUERY(3);
            

            /* renamed from: a  reason: collision with root package name */
            public final int f1709a;

            PicGenieType(int i) {
                this.f1709a = i;
            }

            public final int getValue() {
                return this.f1709a;
            }
        }

        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/meowai/client/PicGenieClient$PicFixCallback;", "", "onComplete", "", "stage", "", "picFixResult", "Lcom/oplus/aiunit/meowai/result/PicFixResult;", "Detector_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public interface PicFixCallback {
        void onComplete(int i, PicFixResult picFixResult);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/meowai/client/PicGenieClient$PicFixProcessAction;", "Lcom/oplus/aiunit/core/AIConnector$Action;", "Lcom/oplus/aiunit/meowai/result/PicFixResult;", "run", "()Lcom/oplus/aiunit/meowai/result/PicFixResult;", "Landroid/graphics/Bitmap;", a.b, "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "setBitmap", "(Landroid/graphics/Bitmap;)V", "bitmap", "", "b", "Ljava/lang/String;", "getJsonString", "()Ljava/lang/String;", "setJsonString", "(Ljava/lang/String;)V", "jsonString", "Lcom/oplus/aiunit/meowai/client/PicGenieClient$PicFixCallback;", "c", "Lcom/oplus/aiunit/meowai/client/PicGenieClient$PicFixCallback;", "getCallback", "()Lcom/oplus/aiunit/meowai/client/PicGenieClient$PicFixCallback;", "setCallback", "(Lcom/oplus/aiunit/meowai/client/PicGenieClient$PicFixCallback;)V", Constants.METHOD_CALLBACK, "<init>", "(Lcom/oplus/aiunit/meowai/client/PicGenieClient;Landroid/graphics/Bitmap;Ljava/lang/String;Lcom/oplus/aiunit/meowai/client/PicGenieClient$PicFixCallback;)V", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public final class PicFixProcessAction implements AIConnector.Action<PicFixResult> {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f1710a;
        public String b;
        public PicFixCallback c;
        public final /* synthetic */ PicGenieClient d;

        public PicFixProcessAction(PicGenieClient picGenieClient, Bitmap bitmap, String str, PicFixCallback picFixCallback) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.d = picGenieClient;
            this.f1710a = bitmap;
            this.b = str;
            this.c = picFixCallback;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public PicFixResult failure(ErrorCode errorCode, String str) {
            return (PicFixResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
        }

        public final Bitmap getBitmap() {
            return this.f1710a;
        }

        public final PicFixCallback getCallback() {
            return this.c;
        }

        public final String getJsonString() {
            return this.b;
        }

        public final void setBitmap(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "<set-?>");
            this.f1710a = bitmap;
        }

        public final void setCallback(PicFixCallback picFixCallback) {
            this.c = picFixCallback;
        }

        public final void setJsonString(String str) {
            this.b = str;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public PicFixResult run() {
            PicGenieInputSlot picGenieInputSlot = (PicGenieInputSlot) this.d.getDetector().createInputSlot();
            AILog.d(this.d.getTAG(), "PicFixProcessAction() start");
            if (picGenieInputSlot.setValue(this.f1710a, true, true) != 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", ErrorCode.kErrorProcessFail.value());
                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, "set bitmap failed.");
                String jSONObject2 = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "JSONObject().apply {\n   …             }.toString()");
                AILog.e(this.d.getTAG(), "set bitmap failed.");
                return PicFixResult.Companion.fromJson(jSONObject2);
            }
            FrameOutputSlot createOutputSlot = this.d.getDetector().createOutputSlot();
            Intrinsics.checkNotNullExpressionValue(createOutputSlot, "detector.createOutputSlot()");
            picGenieInputSlot.setMessenger(new PicGenieClient$PicFixProcessAction$run$1(this));
            picGenieInputSlot.setCustomParam("type", String.valueOf(Companion.PicGenieType.PICFIX.getValue()));
            String str = this.b;
            if (str != null) {
                picGenieInputSlot.setJsonSource(str);
            }
            ErrorCode process = this.d.getDetector().process(picGenieInputSlot, createOutputSlot);
            PicFixResult.Companion companion = PicFixResult.Companion;
            String jsonResult = createOutputSlot.getJsonResult();
            Intrinsics.checkNotNullExpressionValue(jsonResult, "oSlot.jsonResult");
            PicFixResult fromJson = companion.fromJson(jsonResult);
            if (process == ErrorCode.kErrorNone) {
                IBitmap iBitmap = (IBitmap) createOutputSlot.getFramePackage().getParamPackage().getParamCallback("picFixImg");
                fromJson.setImg(iBitmap != null ? iBitmap.getBitmap() : null);
            }
            AILog.d(this.d.getTAG(), "PicFixProcessAction() end");
            return fromJson;
        }

        public /* synthetic */ PicFixProcessAction(PicGenieClient picGenieClient, Bitmap bitmap, String str, PicFixCallback picFixCallback, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(picGenieClient, bitmap, (i & 2) != 0 ? null : str, picFixCallback);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/meowai/client/PicGenieClient$SuggestCallback;", "", "onComplete", "", "stage", "", "suggestionResult", "Lcom/oplus/aiunit/meowai/result/ImageSuggestionResult;", "Detector_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public interface SuggestCallback {
        void onComplete(int i, ImageSuggestionResult imageSuggestionResult);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/meowai/client/PicGenieClient$SuggestProcessAction;", "Lcom/oplus/aiunit/core/AIConnector$Action;", "Lcom/oplus/aiunit/meowai/result/ImageSuggestionResult;", "run", "()Lcom/oplus/aiunit/meowai/result/ImageSuggestionResult;", "Landroid/graphics/Bitmap;", a.b, "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "setBitmap", "(Landroid/graphics/Bitmap;)V", "bitmap", "", "b", "Ljava/lang/String;", "getJsonString", "()Ljava/lang/String;", "setJsonString", "(Ljava/lang/String;)V", "jsonString", "Lcom/oplus/aiunit/meowai/client/PicGenieClient$SuggestCallback;", "c", "Lcom/oplus/aiunit/meowai/client/PicGenieClient$SuggestCallback;", "getCallback", "()Lcom/oplus/aiunit/meowai/client/PicGenieClient$SuggestCallback;", "setCallback", "(Lcom/oplus/aiunit/meowai/client/PicGenieClient$SuggestCallback;)V", Constants.METHOD_CALLBACK, "<init>", "(Lcom/oplus/aiunit/meowai/client/PicGenieClient;Landroid/graphics/Bitmap;Ljava/lang/String;Lcom/oplus/aiunit/meowai/client/PicGenieClient$SuggestCallback;)V", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public final class SuggestProcessAction implements AIConnector.Action<ImageSuggestionResult> {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f1711a;
        public String b;
        public SuggestCallback c;
        public final /* synthetic */ PicGenieClient d;

        public SuggestProcessAction(PicGenieClient picGenieClient, Bitmap bitmap, String str, SuggestCallback suggestCallback) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.d = picGenieClient;
            this.f1711a = bitmap;
            this.b = str;
            this.c = suggestCallback;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public ImageSuggestionResult failure(ErrorCode errorCode, String str) {
            return (ImageSuggestionResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
        }

        public final Bitmap getBitmap() {
            return this.f1711a;
        }

        public final SuggestCallback getCallback() {
            return this.c;
        }

        public final String getJsonString() {
            return this.b;
        }

        public final void setBitmap(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "<set-?>");
            this.f1711a = bitmap;
        }

        public final void setCallback(SuggestCallback suggestCallback) {
            this.c = suggestCallback;
        }

        public final void setJsonString(String str) {
            this.b = str;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public ImageSuggestionResult run() {
            PicGenieInputSlot picGenieInputSlot = (PicGenieInputSlot) this.d.getDetector().createInputSlot();
            AILog.d(this.d.getTAG(), "SuggestProcessAction() start");
            if (picGenieInputSlot.setValue(this.f1711a, true, true) != 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", ErrorCode.kErrorProcessFail.value());
                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, "set bitmap failed.");
                String jSONObject2 = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "JSONObject().apply {\n   …             }.toString()");
                AILog.e(this.d.getTAG(), "set bitmap failed.");
                return ImageSuggestionResult.Companion.fromJson(jSONObject2);
            }
            FrameOutputSlot createOutputSlot = this.d.getDetector().createOutputSlot();
            Intrinsics.checkNotNullExpressionValue(createOutputSlot, "detector.createOutputSlot()");
            picGenieInputSlot.setMessenger(new PicGenieClient$SuggestProcessAction$run$1(this));
            picGenieInputSlot.setCustomParam("type", String.valueOf(Companion.PicGenieType.SUGGEST.getValue()));
            String str = this.b;
            if (str != null) {
                picGenieInputSlot.setJsonSource(str);
            }
            ErrorCode process = this.d.getDetector().process(picGenieInputSlot, createOutputSlot);
            ImageSuggestionResult.Companion companion = ImageSuggestionResult.Companion;
            String jsonResult = createOutputSlot.getJsonResult();
            Intrinsics.checkNotNullExpressionValue(jsonResult, "oSlot.jsonResult");
            ImageSuggestionResult fromJson = companion.fromJson(jsonResult);
            if (process == ErrorCode.kErrorNone) {
                IBitmap iBitmap = (IBitmap) createOutputSlot.getFramePackage().getParamPackage().getParamCallback("suggestImg");
                fromJson.setImg(iBitmap != null ? iBitmap.getBitmap() : null);
            }
            AILog.d(this.d.getTAG(), "SuggestProcessAction() end");
            return fromJson;
        }

        public /* synthetic */ SuggestProcessAction(PicGenieClient picGenieClient, Bitmap bitmap, String str, SuggestCallback suggestCallback, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(picGenieClient, bitmap, (i & 2) != 0 ? null : str, suggestCallback);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PicGenieClient(Context context) {
        super(context, new PicGenieDetector(context), "PicGenieClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void a(PicGenieClient picGenieClient, Bitmap bitmap, String str, SuggestCallback suggestCallback) {
        Intrinsics.checkNotNullParameter(picGenieClient, "this$0");
        Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
        Intrinsics.checkNotNullParameter(suggestCallback, "$callback");
        ImageSuggestionResult processSuggest = picGenieClient.processSuggest(bitmap, str, suggestCallback);
        if (processSuggest == null) {
            processSuggest = new ImageSuggestionResult();
        }
        suggestCallback.onComplete(1, processSuggest);
    }

    public static /* synthetic */ ASRResult processASR$default(PicGenieClient picGenieClient, byte[] bArr, long j, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return picGenieClient.processASR(bArr, j, str);
    }

    public static /* synthetic */ PicFixResult processPicFix$default(PicGenieClient picGenieClient, Bitmap bitmap, String str, PicFixCallback picFixCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            picFixCallback = null;
        }
        return picGenieClient.processPicFix(bitmap, str, picFixCallback);
    }

    public static /* synthetic */ void processPicFixAsync$default(PicGenieClient picGenieClient, Bitmap bitmap, String str, PicFixCallback picFixCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        picGenieClient.processPicFixAsync(bitmap, str, picFixCallback);
    }

    public static /* synthetic */ ImageSuggestionResult processSuggest$default(PicGenieClient picGenieClient, Bitmap bitmap, String str, SuggestCallback suggestCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            suggestCallback = null;
        }
        return picGenieClient.processSuggest(bitmap, str, suggestCallback);
    }

    public static /* synthetic */ void processSuggestAsync$default(PicGenieClient picGenieClient, Bitmap bitmap, String str, SuggestCallback suggestCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        picGenieClient.processSuggestAsync(bitmap, str, suggestCallback);
    }

    public final ASRResult processASR(byte[] bArr, long j, String str) {
        Intrinsics.checkNotNullParameter(bArr, "pcmData");
        return (ASRResult) runAction(new ASRProcessAction(this, bArr, j, str));
    }

    public final PicFixResult processPicFix(Bitmap bitmap, String str, PicFixCallback picFixCallback) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (PicFixResult) runAction(new PicFixProcessAction(this, bitmap, str, picFixCallback));
    }

    public final void processPicFixAsync(Bitmap bitmap, String str, PicFixCallback picFixCallback) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(picFixCallback, Constants.METHOD_CALLBACK);
        getDetector().getExecutor().execute(new Runnable(bitmap, str, picFixCallback) { // from class: com.oplus.aiunit.vision.c3h
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ String c;
            public final /* synthetic */ PicGenieClient.PicFixCallback d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                PicGenieClient.a(PicGenieClient.this, this.b, this.c, this.d);
            }
        });
    }

    public final ImageSuggestionResult processSuggest(Bitmap bitmap, String str, SuggestCallback suggestCallback) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (ImageSuggestionResult) runAction(new SuggestProcessAction(this, bitmap, str, suggestCallback));
    }

    public final void processSuggestAsync(Bitmap bitmap, String str, SuggestCallback suggestCallback) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(suggestCallback, Constants.METHOD_CALLBACK);
        getDetector().getExecutor().execute(new Runnable(bitmap, str, suggestCallback) { // from class: com.oplus.aiunit.vision.b3h
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ String c;
            public final /* synthetic */ PicGenieClient.SuggestCallback d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                PicGenieClient.a(PicGenieClient.this, this.b, this.c, this.d);
            }
        });
    }

    public static final void a(PicGenieClient picGenieClient, Bitmap bitmap, String str, PicFixCallback picFixCallback) {
        Intrinsics.checkNotNullParameter(picGenieClient, "this$0");
        Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
        Intrinsics.checkNotNullParameter(picFixCallback, "$callback");
        PicFixResult processPicFix = picGenieClient.processPicFix(bitmap, str, picFixCallback);
        if (processPicFix == null) {
            processPicFix = new PicFixResult();
        }
        picFixCallback.onComplete(1, processPicFix);
    }
}
