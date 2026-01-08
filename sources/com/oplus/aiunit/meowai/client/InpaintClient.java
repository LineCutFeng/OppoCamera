package com.oplus.aiunit.meowai.client;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import androidx.core.app.NotificationCompat;
import com.baidu.mapauto.auth.net.a;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AIImage;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.client.ImageInpaintingSRClient;
import com.oplus.aiunit.eraser.client.ImageProcessClient;
import com.oplus.aiunit.eraser.client.PaintingCallback;
import com.oplus.aiunit.eraser.data.InpaintingResult;
import com.oplus.aiunit.eraser.data.PreProcessResult;
import com.oplus.aiunit.eraser.data.SegmentData;
import com.oplus.aiunit.eraser.detector.InpaintDetector;
import com.oplus.aiunit.meowai.client.InpaintClient;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.c2b;
import com.oplus.aiunit.vision.de3;
import com.oplus.aiunit.vision.e2b;
import com.oplus.aiunit.vision.xmk;
import com.oplus.backup.sdk.common.utils.ModuleType;
import com.oplus.channel.client.data.Action;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import java.nio.ByteBuffer;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 )2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003)*+B\u000f\u0012\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006JW\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\f\u0010\u0011\u001a\b\u0018\u00010\u0010R\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016Jg\u0010\u001c\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJe\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/meowai/client/InpaintClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "", "init", "()Ljava/lang/String;", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/oplus/aiunit/eraser/data/PreProcessResult;", "preData", "Lcom/oplus/aiunit/eraser/data/SegmentData;", "segmentData", "", "type", RequestParamConstant.PARAM_KEY_TIME_OUT, "Lcom/oplus/aiunit/meowai/client/InpaintClient$InternalPaintCallback;", Constants.METHOD_CALLBACK, "", "needDilate", "Lcom/oplus/aiunit/eraser/data/InpaintingResult;", "process", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/eraser/data/PreProcessResult;Lcom/oplus/aiunit/eraser/data/SegmentData;ILjava/lang/Integer;Lcom/oplus/aiunit/meowai/client/InpaintClient$InternalPaintCallback;Z)Lcom/oplus/aiunit/eraser/data/InpaintingResult;", "oriBitmap", "mask", "segmentMask", "Lcom/oplus/aiunit/eraser/client/PaintingCallback;", "specificMask", "processStage", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/eraser/data/SegmentData;ILcom/oplus/aiunit/eraser/client/PaintingCallback;Landroid/graphics/Bitmap;Ljava/lang/Integer;Z)Lcom/oplus/aiunit/eraser/data/InpaintingResult;", "expandBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", "processStageAsync", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/eraser/data/SegmentData;ILcom/oplus/aiunit/eraser/client/PaintingCallback;Landroid/graphics/Bitmap;Ljava/lang/Integer;Z)V", Action.LIFE_CIRCLE_VALUE_STOP, "()V", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Companion", "InternalPaintCallback", "PaintAction", "Detector_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes7.dex */
public final class InpaintClient extends AIConnector<BitmapInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f1703a;
    public final Lazy b;
    public InternalPaintCallback c;
    public final Handler d = new Handler(de3.a("inpaint-client").getLooper());

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/meowai/client/InpaintClient$Companion;", "", "", "MAXSIZE", "I", "", "PARAM_KEY_PROGRESS", "Ljava/lang/String;", "TAG", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B7\u0012\u0006\u0010\u0012\u001a\u00020\u000b\u0012\u0006\u0010\u0016\u001a\u00020\u000b\u0012\u0006\u0010\u001a\u001a\u00020\u000b\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u001b\u0012\f\u0010+\u001a\b\u0018\u00010#R\u00020$¢\u0006\u0004\b,\u0010-J!\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\"\u0010\u001a\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010+\u001a\b\u0018\u00010#R\u00020$8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/oplus/aiunit/meowai/client/InpaintClient$PaintAction;", "Lcom/oplus/aiunit/core/AIConnector$Action;", "Lcom/oplus/aiunit/eraser/data/InpaintingResult;", "Lcom/oplus/aiunit/core/protocol/common/ErrorCode;", "code", "", NotificationCompat.CATEGORY_MESSAGE, "failure", "(Lcom/oplus/aiunit/core/protocol/common/ErrorCode;Ljava/lang/String;)Lcom/oplus/aiunit/eraser/data/InpaintingResult;", "run", "()Lcom/oplus/aiunit/eraser/data/InpaintingResult;", "Landroid/graphics/Bitmap;", a.b, "Landroid/graphics/Bitmap;", "getOriBitmap", "()Landroid/graphics/Bitmap;", "setOriBitmap", "(Landroid/graphics/Bitmap;)V", "oriBitmap", "b", "getBitmap", "setBitmap", "bitmap", "c", "getMask", "setMask", "mask", "", "d", "[I", "getCoords", "()[I", "setCoords", "([I)V", "coords", "Lcom/oplus/aiunit/meowai/client/InpaintClient$InternalPaintCallback;", "Lcom/oplus/aiunit/meowai/client/InpaintClient;", "e", "Lcom/oplus/aiunit/meowai/client/InpaintClient$InternalPaintCallback;", "getCallback", "()Lcom/oplus/aiunit/meowai/client/InpaintClient$InternalPaintCallback;", "setCallback", "(Lcom/oplus/aiunit/meowai/client/InpaintClient$InternalPaintCallback;)V", Constants.METHOD_CALLBACK, "<init>", "(Lcom/oplus/aiunit/meowai/client/InpaintClient;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;[ILcom/oplus/aiunit/meowai/client/InpaintClient$InternalPaintCallback;)V", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public final class PaintAction implements AIConnector.Action<InpaintingResult> {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f1705a;
        public Bitmap b;
        public Bitmap c;
        public int[] d;
        public InternalPaintCallback e;
        public final /* synthetic */ InpaintClient f;

        public PaintAction(InpaintClient inpaintClient, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, int[] iArr, InternalPaintCallback internalPaintCallback) {
            Intrinsics.checkNotNullParameter(bitmap, "oriBitmap");
            Intrinsics.checkNotNullParameter(bitmap2, "bitmap");
            Intrinsics.checkNotNullParameter(bitmap3, "mask");
            this.f = inpaintClient;
            this.f1705a = bitmap;
            this.b = bitmap2;
            this.c = bitmap3;
            this.d = iArr;
            this.e = internalPaintCallback;
        }

        public final Bitmap getBitmap() {
            return this.b;
        }

        public final InternalPaintCallback getCallback() {
            return this.e;
        }

        public final int[] getCoords() {
            return this.d;
        }

        public final Bitmap getMask() {
            return this.c;
        }

        public final Bitmap getOriBitmap() {
            return this.f1705a;
        }

        public final void setBitmap(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "<set-?>");
            this.b = bitmap;
        }

        public final void setCallback(InternalPaintCallback internalPaintCallback) {
            this.e = internalPaintCallback;
        }

        public final void setCoords(int[] iArr) {
            this.d = iArr;
        }

        public final void setMask(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "<set-?>");
            this.c = bitmap;
        }

        public final void setOriBitmap(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "<set-?>");
            this.f1705a = bitmap;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public InpaintingResult failure(ErrorCode errorCode, String str) {
            Intrinsics.checkNotNullParameter(errorCode, "code");
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            InpaintingResult inpaintingResult = new InpaintingResult();
            inpaintingResult.setCode(errorCode.value());
            inpaintingResult.setMsg(str);
            inpaintingResult.setSpecificCode(0);
            InternalPaintCallback internalPaintCallback = this.e;
            if (internalPaintCallback != null) {
                internalPaintCallback.onComplete(1, inpaintingResult);
            }
            return inpaintingResult;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public InpaintingResult run() {
            PaintingCallback callback;
            PaintingCallback callback2;
            Bitmap bitmap;
            InternalPaintCallback internalPaintCallback;
            PaintingCallback callback3;
            PaintingCallback callback4;
            PaintingCallback callback5;
            FrameInputSlot createInputSlot = this.f.getDetector().createInputSlot();
            Intrinsics.checkNotNullExpressionValue(createInputSlot, "detector.createInputSlot()");
            BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
            AILog.d(this.f.getTAG(), "PaintAction() start");
            if (bitmapInputSlot.setValue(this.b, true, true) != 0) {
                InpaintingResult inpaintingResult = new InpaintingResult();
                inpaintingResult.setCode(ErrorCode.kErrorProcessFail.value());
                inpaintingResult.setMsg("PaintAction(),set bitmap failed.");
                InternalPaintCallback internalPaintCallback2 = this.e;
                if (!(internalPaintCallback2 == null || (callback5 = internalPaintCallback2.getCallback()) == null)) {
                    callback5.onComplete(0, inpaintingResult);
                }
                return inpaintingResult;
            }
            Bitmap bitmap2 = this.c;
            Boolean bool = Boolean.TRUE;
            if (bitmapInputSlot.setBitmap(bitmap2, "mask", bool) < 0) {
                InpaintingResult inpaintingResult2 = new InpaintingResult();
                inpaintingResult2.setCode(ErrorCode.kErrorProcessFail.value());
                inpaintingResult2.setMsg("PaintAction(),set mask failed.");
                InternalPaintCallback internalPaintCallback3 = this.e;
                if (!(internalPaintCallback3 == null || (callback4 = internalPaintCallback3.getCallback()) == null)) {
                    callback4.onComplete(0, inpaintingResult2);
                }
                return inpaintingResult2;
            } else if (bitmapInputSlot.setBitmap(this.f1705a, "oriBitmap", bool) < 0) {
                InpaintingResult inpaintingResult3 = new InpaintingResult();
                inpaintingResult3.setCode(ErrorCode.kErrorProcessFail.value());
                inpaintingResult3.setMsg("PaintAction(),set oriBitmap failed.");
                InternalPaintCallback internalPaintCallback4 = this.e;
                if (!(internalPaintCallback4 == null || (callback3 = internalPaintCallback4.getCallback()) == null)) {
                    callback3.onComplete(0, inpaintingResult3);
                }
                return inpaintingResult3;
            } else {
                FrameOutputSlot createOutputSlot = this.f.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "detector.createOutputSlot()");
                bitmapInputSlot.setMessenger(new InpaintClient$PaintAction$run$4(this, this.f));
                JSONObject jSONObject = new JSONObject();
                int[] iArr = this.d;
                if (iArr != null) {
                    Intrinsics.checkNotNull(iArr);
                    if (iArr.length != 0) {
                        int[] iArr2 = this.d;
                        Intrinsics.checkNotNull(iArr2);
                        int i = iArr2[3];
                        int[] iArr3 = this.d;
                        Intrinsics.checkNotNull(iArr3);
                        int i2 = i - iArr3[2];
                        int[] iArr4 = this.d;
                        Intrinsics.checkNotNull(iArr4);
                        int i3 = iArr4[1];
                        int[] iArr5 = this.d;
                        Intrinsics.checkNotNull(iArr5);
                        int[] iArr6 = this.d;
                        Intrinsics.checkNotNull(iArr6);
                        Integer valueOf = Integer.valueOf(iArr6[2]);
                        int[] iArr7 = this.d;
                        Intrinsics.checkNotNull(iArr7);
                        jSONObject.putOpt("roi", new JSONArray((Collection) CollectionsKt.listOf((Object[]) new Integer[]{valueOf, Integer.valueOf(iArr7[0]), Integer.valueOf(i2), Integer.valueOf(i3 - iArr5[0])})));
                        bitmapInputSlot.setJsonSource(jSONObject.toString());
                        InternalPaintCallback internalPaintCallback5 = this.e;
                        if (!(internalPaintCallback5 == null || internalPaintCallback5.getRunType() != 0 || (internalPaintCallback = this.e) == null)) {
                            internalPaintCallback.startThresholdAnimation();
                        }
                        ErrorCode process = this.f.getDetector().process(bitmapInputSlot, createOutputSlot);
                        FramePackage framePackage = createOutputSlot.getFramePackage();
                        IBitmap iBitmap = null;
                        ParamPackage paramPackage = framePackage != null ? framePackage.getParamPackage() : null;
                        if (paramPackage != null) {
                            iBitmap = (IBitmap) paramPackage.getParamCallback("result");
                        }
                        InpaintingResult fromJson = InpaintingResult.fromJson(process.value(), createOutputSlot.getJsonResult());
                        InpaintClient inpaintClient = this.f;
                        if (fromJson.getCode() == 0) {
                            if (iBitmap == null || (bitmap = iBitmap.getBitmap()) == null) {
                                bitmap = createOutputSlot.getBitmap("result");
                            }
                            fromJson.setImg(bitmap);
                            String tag = inpaintClient.getTAG();
                            AILog.d(tag, "process result = " + fromJson);
                            Intrinsics.checkNotNullExpressionValue(fromJson, "fromJson(errorCode.value…          }\n            }");
                            InternalPaintCallback internalPaintCallback6 = this.e;
                            if (internalPaintCallback6 != null) {
                                internalPaintCallback6.onComplete(1, fromJson);
                            }
                            return fromJson;
                        }
                        InternalPaintCallback internalPaintCallback7 = this.e;
                        if (!(internalPaintCallback7 == null || (callback2 = internalPaintCallback7.getCallback()) == null)) {
                            callback2.onComplete(0, fromJson);
                        }
                        return fromJson;
                    }
                }
                InpaintingResult inpaintingResult4 = new InpaintingResult();
                inpaintingResult4.setCode(ErrorCode.kErrorProcessFail.value());
                inpaintingResult4.setMsg("PaintAction(),coords empty failed.");
                InternalPaintCallback internalPaintCallback8 = this.e;
                if (!(internalPaintCallback8 == null || (callback = internalPaintCallback8.getCallback()) == null)) {
                    callback.onComplete(0, inpaintingResult4);
                }
                return inpaintingResult4;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public InpaintClient(Context context) {
        super(context, new InpaintDetector(context), "InpaintClient");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f1703a = LazyKt.lazy(new Function0<ImageProcessClient>(context) { // from class: com.oplus.aiunit.meowai.client.InpaintClient$imageProcessClient$2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Context f1706a;

            {
                this.f1706a = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final ImageProcessClient invoke() {
                return new ImageProcessClient(this.f1706a);
            }
        });
        this.b = LazyKt.lazy(new Function0<ImageInpaintingSRClient>(context) { // from class: com.oplus.aiunit.meowai.client.InpaintClient$imageSRClient$2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Context f1707a;

            {
                this.f1707a = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final ImageInpaintingSRClient invoke() {
                return new ImageInpaintingSRClient(this.f1707a);
            }
        });
    }

    public static final void a(InpaintClient inpaintClient, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(inpaintClient, "this$0");
        Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "$mask");
        Intrinsics.checkNotNullParameter(paintingCallback, "$callback");
        inpaintClient.processStage(bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, bitmap4, num, z);
    }

    public static final void access$dispatch(InpaintClient inpaintClient, PaintingCallback paintingCallback, FramePackage framePackage) {
        inpaintClient.getClass();
        int paramInt = framePackage.getParamInt("package:process_progress");
        if (paramInt < 0) {
            paramInt = 0;
        } else if (paramInt > 100) {
            paramInt = 100;
        }
        paintingCallback.onProgress(paramInt);
    }

    public static /* synthetic */ InpaintingResult process$default(InpaintClient inpaintClient, Bitmap bitmap, PreProcessResult preProcessResult, SegmentData segmentData, int i, Integer num, InternalPaintCallback internalPaintCallback, boolean z, int i2, Object obj) {
        int i3;
        Integer num2;
        boolean z2;
        if ((i2 & 8) != 0) {
            i3 = 1;
        } else {
            i3 = i;
        }
        if ((i2 & 16) != 0) {
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i2 & 64) != 0) {
            z2 = true;
        } else {
            z2 = z;
        }
        return inpaintClient.process(bitmap, preProcessResult, segmentData, i3, num2, internalPaintCallback, z2);
    }

    public static /* synthetic */ InpaintingResult processStage$default(InpaintClient inpaintClient, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4, Integer num, boolean z, int i2, Object obj) {
        Bitmap bitmap5;
        Integer num2;
        boolean z2;
        if ((i2 & 64) != 0) {
            bitmap5 = null;
        } else {
            bitmap5 = bitmap4;
        }
        if ((i2 & 128) != 0) {
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i2 & 256) != 0) {
            z2 = true;
        } else {
            z2 = z;
        }
        return inpaintClient.processStage(bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, bitmap5, num2, z2);
    }

    public static /* synthetic */ void processStageAsync$default(InpaintClient inpaintClient, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4, Integer num, boolean z, int i2, Object obj) {
        Bitmap bitmap5;
        Integer num2;
        boolean z2;
        if ((i2 & 64) != 0) {
            bitmap5 = null;
        } else {
            bitmap5 = bitmap4;
        }
        if ((i2 & 128) != 0) {
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i2 & 256) != 0) {
            z2 = true;
        } else {
            z2 = z;
        }
        inpaintClient.processStageAsync(bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, bitmap5, num2, z2);
    }

    public final Bitmap expandBitmap(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.isRecycled() || bitmap.getByteCount() <= 1) {
            return null;
        }
        return ((ImageProcessClient) this.f1703a.getValue()).expandMask(bitmap);
    }

    public final String init() {
        return ((ImageProcessClient) this.f1703a.getValue()).init();
    }

    public final InpaintingResult process(Bitmap bitmap, PreProcessResult preProcessResult, SegmentData segmentData, int i, Integer num, InternalPaintCallback internalPaintCallback, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(preProcessResult, "preData");
        Bitmap img512 = preProcessResult.getImg512();
        Intrinsics.checkNotNullExpressionValue(img512, "preData.img512");
        Bitmap mask512 = preProcessResult.getMask512();
        Intrinsics.checkNotNullExpressionValue(mask512, "preData.mask512");
        return (InpaintingResult) runAction(new PaintAction(this, bitmap, img512, mask512, preProcessResult.getCoords(), internalPaintCallback));
    }

    @JvmOverloads
    public final InpaintingResult processStage(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback) {
        Intrinsics.checkNotNullParameter(bitmap, "oriBitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "mask");
        Intrinsics.checkNotNullParameter(paintingCallback, Constants.METHOD_CALLBACK);
        return processStage$default(this, bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, null, null, false, 448, null);
    }

    @JvmOverloads
    public final void processStageAsync(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "mask");
        Intrinsics.checkNotNullParameter(paintingCallback, Constants.METHOD_CALLBACK);
        processStageAsync$default(this, bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, null, null, false, 448, null);
    }

    @Override // com.oplus.aiunit.core.AIConnector
    public void stop() {
        InternalPaintCallback internalPaintCallback = this.c;
        InpaintDetector inpaintDetector = null;
        if (internalPaintCallback != null) {
            internalPaintCallback.destroy();
            this.c = null;
        }
        this.d.removeCallbacksAndMessages(null);
        ((ImageInpaintingSRClient) this.b.getValue()).stop();
        ((ImageProcessClient) this.f1703a.getValue()).stop();
        FrameDetector<BitmapInputSlot, FrameOutputSlot> detector = getDetector();
        if (detector instanceof InpaintDetector) {
            inpaintDetector = (InpaintDetector) detector;
        }
        if (inpaintDetector != null) {
            inpaintDetector.release();
        }
        super.stop();
    }

    @JvmOverloads
    public final InpaintingResult processStage(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4) {
        Intrinsics.checkNotNullParameter(bitmap, "oriBitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "mask");
        Intrinsics.checkNotNullParameter(paintingCallback, Constants.METHOD_CALLBACK);
        return processStage$default(this, bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, bitmap4, null, false, ModuleType.TYPE_SYSTEM_SETTING, null);
    }

    @JvmOverloads
    public final void processStageAsync(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "mask");
        Intrinsics.checkNotNullParameter(paintingCallback, Constants.METHOD_CALLBACK);
        processStageAsync$default(this, bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, bitmap4, null, false, ModuleType.TYPE_SYSTEM_SETTING, null);
    }

    @JvmOverloads
    public final InpaintingResult processStage(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4, Integer num) {
        Intrinsics.checkNotNullParameter(bitmap, "oriBitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "mask");
        Intrinsics.checkNotNullParameter(paintingCallback, Constants.METHOD_CALLBACK);
        return processStage$default(this, bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, bitmap4, num, false, 256, null);
    }

    @JvmOverloads
    public final void processStageAsync(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4, Integer num) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "mask");
        Intrinsics.checkNotNullParameter(paintingCallback, Constants.METHOD_CALLBACK);
        processStageAsync$default(this, bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, bitmap4, num, false, 256, null);
    }

    @JvmOverloads
    public final InpaintingResult processStage(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4, Integer num, boolean z) {
        Bitmap bitmap5;
        Bitmap bitmap6;
        Intrinsics.checkNotNullParameter(bitmap, "oriBitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "mask");
        Intrinsics.checkNotNullParameter(paintingCallback, Constants.METHOD_CALLBACK);
        String tag = getTAG();
        AILog.d(tag, "processStage() start , bitmap = " + InpaintClientKt.toSimpleString(bitmap) + " , callback = " + paintingCallback.hashCode());
        AIImage.Companion companion = AIImage.Companion;
        float minEdgeScaleToSpecificValue = companion.minEdgeScaleToSpecificValue(bitmap.getWidth(), bitmap.getHeight(), 2048);
        if (minEdgeScaleToSpecificValue <= 1.0f) {
            bitmap5 = bitmap;
        } else {
            bitmap5 = companion.scale(bitmap, 1.0f / minEdgeScaleToSpecificValue);
        }
        if (bitmap4 == null) {
            int width = bitmap5.getWidth();
            int height = bitmap5.getHeight();
            String tag2 = getTAG();
            AILog.d(tag2, "transformBlankBitmap() " + width + FileHighlighter.PARAMS_DIVIDER + height);
            Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(width, height, Bitmap.Config.ALPHA_8)");
            createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(new byte[ByteBuffer.allocate(createBitmap.getByteCount()).array().length]));
            bitmap6 = createBitmap;
        } else {
            bitmap6 = bitmap4;
        }
        if (this.c != null) {
            stop();
        }
        this.c = new InternalPaintCallback(bitmap, paintingCallback);
        String tag3 = getTAG();
        AILog.d(tag3, "processStage() preProcess start , type = " + i);
        PreProcessResult preProcess = ((ImageProcessClient) this.f1703a.getValue()).preProcess(bitmap5, bitmap2, bitmap6, bitmap3, z);
        InternalPaintCallback internalPaintCallback = this.c;
        if (internalPaintCallback == null || !internalPaintCallback.isRunning()) {
            AILog.d(getTAG(), "processStage() preProcess canceled by user.");
            return null;
        } else if (preProcess == null) {
            InpaintingResult inpaintingResult = new InpaintingResult();
            inpaintingResult.setCode(ErrorCode.kErrorProcessFail.value());
            inpaintingResult.setMsg("processStage() preProcess result is null.");
            Unit unit = Unit.INSTANCE;
            paintingCallback.onComplete(0, inpaintingResult);
            AILog.e(getTAG(), "processStage() preProcess result is null.");
            return null;
        } else {
            String tag4 = getTAG();
            AILog.d(tag4, "processStage() preProcess end. " + preProcess.getImg512().getWidth() + ' ' + preProcess.getImg512().getHeight());
            int i2 = i == 0 ? 30 : 5;
            InternalPaintCallback internalPaintCallback2 = this.c;
            if (internalPaintCallback2 != null) {
                internalPaintCallback2.setPreData(preProcess);
                internalPaintCallback2.setTotalProgress(i2);
                internalPaintCallback2.setRunType(internalPaintCallback2.getRunType());
            }
            paintingCallback.onProgress(i2);
            String tag5 = getTAG();
            AILog.d(tag5, "processStage() type = " + i + " inpaint start.");
            InpaintingResult process = process(bitmap5, preProcess, segmentData, i, num, this.c, z);
            String tag6 = getTAG();
            AILog.d(tag6, "processStage() type = " + i + " inpaint end. " + process);
            return process;
        }
    }

    @JvmOverloads
    public final void processStageAsync(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "mask");
        Intrinsics.checkNotNullParameter(paintingCallback, Constants.METHOD_CALLBACK);
        getDetector().getExecutor().execute(new Runnable(bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, bitmap4, num, z) { // from class: com.oplus.aiunit.vision.a2b
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ Bitmap c;
            public final /* synthetic */ Bitmap d;
            public final /* synthetic */ SegmentData e;
            public final /* synthetic */ int f;
            public final /* synthetic */ PaintingCallback g;
            public final /* synthetic */ Bitmap h;
            public final /* synthetic */ Integer i;
            public final /* synthetic */ boolean j;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
                this.g = r7;
                this.h = r8;
                this.i = r9;
                this.j = r10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                InpaintClient.a(InpaintClient.this, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
            }
        });
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\b\u00108\u001a\u0004\u0018\u000107\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b9\u0010:J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004J!\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eR$\u0010\u0015\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010#\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\u000eR\"\u0010'\u001a\u00020$8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u00102\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00106\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b3\u0010\u001f\u001a\u0004\b4\u0010!\"\u0004\b5\u0010\u000e¨\u0006;"}, d2 = {"Lcom/oplus/aiunit/meowai/client/InpaintClient$InternalPaintCallback;", "Lcom/oplus/aiunit/eraser/client/PaintingCallback;", "", "startThresholdAnimation", "()V", Action.LIFE_CIRCLE_VALUE_DESTROY, "", "stage", "Lcom/oplus/aiunit/eraser/data/InpaintingResult;", "result", "onComplete", "(ILcom/oplus/aiunit/eraser/data/InpaintingResult;)V", "progress", "onProgress", "(I)V", "b", "Lcom/oplus/aiunit/eraser/client/PaintingCallback;", "getCallback", "()Lcom/oplus/aiunit/eraser/client/PaintingCallback;", "setCallback", "(Lcom/oplus/aiunit/eraser/client/PaintingCallback;)V", Constants.METHOD_CALLBACK, "Lcom/oplus/aiunit/eraser/data/PreProcessResult;", "c", "Lcom/oplus/aiunit/eraser/data/PreProcessResult;", "getPreData", "()Lcom/oplus/aiunit/eraser/data/PreProcessResult;", "setPreData", "(Lcom/oplus/aiunit/eraser/data/PreProcessResult;)V", "preData", "d", "I", "getTotalProgress", "()I", "setTotalProgress", "totalProgress", "", "e", "Z", "isRunning", "()Z", "setRunning", "(Z)V", "Landroid/animation/ValueAnimator;", "f", "Landroid/animation/ValueAnimator;", "getThresholdAnimator", "()Landroid/animation/ValueAnimator;", "setThresholdAnimator", "(Landroid/animation/ValueAnimator;)V", "thresholdAnimator", "g", "getRunType", "setRunType", "runType", "Landroid/graphics/Bitmap;", "bitmap", "<init>", "(Lcom/oplus/aiunit/meowai/client/InpaintClient;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/eraser/client/PaintingCallback;)V", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public final class InternalPaintCallback implements PaintingCallback {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f1704a;
        public PaintingCallback b;
        public PreProcessResult c;
        public int d;
        public ValueAnimator f;
        public volatile boolean e = true;
        public int g = 1;

        public InternalPaintCallback(Bitmap bitmap, PaintingCallback paintingCallback) {
            this.f1704a = bitmap;
            this.b = paintingCallback;
        }

        public static final void a(InternalPaintCallback internalPaintCallback) {
            Intrinsics.checkNotNullParameter(internalPaintCallback, "this$0");
            ValueAnimator valueAnimator = internalPaintCallback.f;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                valueAnimator.cancel();
            }
            ValueAnimator ofInt = ValueAnimator.ofInt(internalPaintCallback.d, 95);
            ofInt.setDuration(8000L);
            ofInt.addUpdateListener(new e2b(internalPaintCallback, 0));
            internalPaintCallback.f = ofInt;
            ofInt.start();
        }

        public final void destroy() {
            AILog.d(InpaintClient.this.getTAG(), "InternalPaintCallback destroy()");
            this.f1704a = null;
            this.c = null;
            this.b = null;
            this.e = false;
            ValueAnimator valueAnimator = this.f;
            if (valueAnimator != null) {
                InpaintClient.this.d.post(new xmk(1, valueAnimator, this));
            }
        }

        public final PaintingCallback getCallback() {
            return this.b;
        }

        public final PreProcessResult getPreData() {
            return this.c;
        }

        public final int getRunType() {
            return this.g;
        }

        public final ValueAnimator getThresholdAnimator() {
            return this.f;
        }

        public final int getTotalProgress() {
            return this.d;
        }

        public final boolean isRunning() {
            return this.e;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:18:0x005c, code lost:
            if (r2.getHeight() != r0.getHeight()) goto L_0x005e;
         */
        @Override // com.oplus.aiunit.eraser.client.PaintingCallback
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onComplete(int r6, com.oplus.aiunit.eraser.data.InpaintingResult r7) {
            /*
                r5 = this;
                com.oplus.aiunit.meowai.client.InpaintClient r0 = com.oplus.aiunit.meowai.client.InpaintClient.this
                java.lang.String r0 = com.oplus.aiunit.meowai.client.InpaintClient.access$getTAG(r0)
                java.lang.String r1 = "onComplete = "
                java.lang.String r2 = " ,callback = "
                java.lang.StringBuilder r1 = com.oplus.aiunit.vision.be8.a(r1, r6, r2)
                com.oplus.aiunit.eraser.client.PaintingCallback r2 = r5.b
                r3 = 0
                if (r2 == 0) goto L_0x0018
                int r2 = r2.hashCode()
                goto L_0x0019
            L_0x0018:
                r2 = r3
            L_0x0019:
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                com.oplus.aiunit.core.utils.AILog.d(r0, r1)
                boolean r0 = r5.e
                if (r0 != 0) goto L_0x0033
                com.oplus.aiunit.meowai.client.InpaintClient r5 = com.oplus.aiunit.meowai.client.InpaintClient.this
                java.lang.String r5 = com.oplus.aiunit.meowai.client.InpaintClient.access$getTAG(r5)
                java.lang.String r6 = "onComplete() call back canceled by user."
                com.oplus.aiunit.core.utils.AILog.d(r5, r6)
                return
            L_0x0033:
                android.graphics.Bitmap r0 = r5.f1704a
                r1 = 1
                if (r0 == 0) goto L_0x007a
                if (r7 == 0) goto L_0x007a
                android.graphics.Bitmap r0 = r7.getImg()
                if (r0 == 0) goto L_0x007a
                android.graphics.Bitmap r2 = r5.f1704a
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                int r2 = r2.getWidth()
                int r4 = r0.getWidth()
                if (r2 != r4) goto L_0x005e
                android.graphics.Bitmap r2 = r5.f1704a
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                int r2 = r2.getHeight()
                int r4 = r0.getHeight()
                if (r2 == r4) goto L_0x007a
            L_0x005e:
                android.graphics.Bitmap r2 = r5.f1704a
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                int r2 = r2.getWidth()
                android.graphics.Bitmap r4 = r5.f1704a
                kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
                int r4 = r4.getHeight()
                android.graphics.Bitmap r2 = android.graphics.Bitmap.createScaledBitmap(r0, r2, r4, r1)
                r7.setImg(r2)
                r0.recycle()
            L_0x007a:
                com.oplus.aiunit.eraser.client.PaintingCallback r0 = r5.b
                if (r0 == 0) goto L_0x008e
                r0.onComplete(r3, r7)
                if (r6 != r1) goto L_0x008b
                r5.destroy()
                r5 = 100
                r0.onProgress(r5)
            L_0x008b:
                r0.onComplete(r6, r7)
            L_0x008e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.meowai.client.InpaintClient.InternalPaintCallback.onComplete(int, com.oplus.aiunit.eraser.data.InpaintingResult):void");
        }

        @Override // com.oplus.aiunit.eraser.client.PaintingCallback
        public void onProgress(int i) {
            int i2;
            String tag = InpaintClient.this.getTAG();
            AILog.d(tag, "onProgress = " + i);
            PaintingCallback paintingCallback = this.b;
            if (paintingCallback != null && (i2 = this.d + i) <= 95) {
                this.d = i2;
                paintingCallback.onProgress(i2);
            }
        }

        public final void setCallback(PaintingCallback paintingCallback) {
            this.b = paintingCallback;
        }

        public final void setPreData(PreProcessResult preProcessResult) {
            this.c = preProcessResult;
        }

        public final void setRunType(int i) {
            this.g = i;
        }

        public final void setRunning(boolean z) {
            this.e = z;
        }

        public final void setThresholdAnimator(ValueAnimator valueAnimator) {
            this.f = valueAnimator;
        }

        public final void setTotalProgress(int i) {
            this.d = i;
        }

        public final void startThresholdAnimation() {
            AILog.d(InpaintClient.this.getTAG(), "startThresholdAnimation()");
            InpaintClient.this.d.post(new c2b(this, 0));
        }

        public static final void a(InternalPaintCallback internalPaintCallback, ValueAnimator valueAnimator) {
            Intrinsics.checkNotNullParameter(internalPaintCallback, "this$0");
            Intrinsics.checkNotNullParameter(valueAnimator, "it");
            PaintingCallback paintingCallback = internalPaintCallback.b;
            if (paintingCallback != null) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                paintingCallback.onProgress(((Integer) animatedValue).intValue());
            }
        }

        public static final void a(ValueAnimator valueAnimator, InternalPaintCallback internalPaintCallback) {
            Intrinsics.checkNotNullParameter(valueAnimator, "$this_apply");
            Intrinsics.checkNotNullParameter(internalPaintCallback, "this$0");
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            internalPaintCallback.f = null;
        }
    }
}
