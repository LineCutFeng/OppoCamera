package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.data.Parameters;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.vision.data.MaskRectList;
import com.oplus.aiunit.vision.detector.ocr.OCRDetector;
import com.oplus.aiunit.vision.result.ocr.OCRItem;
import com.oplus.aiunit.vision.result.ocr.OCRResult;
import com.oplus.aiunit.vision.result.ocr.OcrCompatResult;
import com.oplus.aiunit.vision.slot.ocr.OCROutputSlot;
import com.oplus.aiunit.vision.util.OcrCompatUtil;
import com.oplus.ocrclient.OcrClient;
import com.oplus.ocrservice.OcrResult;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: OcrCompatClient.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0003\u0018\u0000 +2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001+B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0011\u001a\u00020\nH\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002JB\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\n2\b\b\u0002\u0010\u001e\u001a\u00020\n2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 H\u0007J\u0010\u0010!\u001a\u0004\u0018\u00010\u00172\u0006\u0010\"\u001a\u00020\u0002J\u001c\u0010#\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001e\u001a\u00020\nH\u0007J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020 H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/client/OcrCompatClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "Lcom/oplus/aiunit/vision/slot/ocr/OCROutputSlot;", "context", "Landroid/content/Context;", "detector", "Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector;", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/detector/ocr/OCRDetector;)V", "compatSupported", "", "ocrClient", "Lcom/oplus/ocrclient/OcrClient;", "getOcrClient", "()Lcom/oplus/ocrclient/OcrClient;", "ocrClient$delegate", "Lkotlin/Lazy;", "checkSupported", "convert2AiUnitResult", "Lcom/oplus/aiunit/vision/result/ocr/OCRResult;", "ocrResult", "Lcom/oplus/ocrservice/OcrResult;", "process", "Lcom/oplus/aiunit/vision/result/ocr/OcrCompatResult;", "bitmap", "Landroid/graphics/Bitmap;", "collectRects", "", "Landroid/graphics/RectF;", "isCompat", "isFastScan", "language", "", "processByAIUnit", "iSlot", "processByOcrService", "setParameters", "", "parameters", "Lcom/oplus/aiunit/core/data/Parameters;", "spiltBoundingBox2Array", "", "boundingBox", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class OcrCompatClient extends AIConnector<FrameInputSlot, OCROutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f2865a;
    public final boolean b;

    /* compiled from: OcrCompatClient.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/client/OcrCompatClient$Companion;", "", "()V", "OCR_TIMEOUT", "", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OcrCompatClient(Context context, OCRDetector oCRDetector) {
        super(context, oCRDetector, "OcrCompatClient");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oCRDetector, "detector");
        this.f2865a = LazyKt.lazy(new Function0<OcrClient>(context) { // from class: com.oplus.aiunit.vision.client.OcrCompatClient$ocrClient$2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Context f2866a;

            {
                this.f2866a = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final OcrClient invoke() {
                OcrClient ocrClient = OcrClient.c.f15952a;
                ocrClient.e(this.f2866a);
                int i = 1;
                if (ocrClient.d() != -1) {
                    i = 1 | ocrClient.d();
                }
                ocrClient.g(i);
                return ocrClient;
            }
        });
        this.b = OcrCompatUtil.isOcr1Supported(context);
    }

    public static OCRResult a(OcrResult ocrResult) {
        OCRResult oCRResult = new OCRResult();
        oCRResult.angle = ocrResult.mTextAngle;
        int size = ocrResult.mRegions.size();
        OCRItem[] oCRItemArr = new OCRItem[size];
        boolean z = false;
        for (int i = 0; i < size; i++) {
            OCRItem oCRItem = new OCRItem();
            oCRItemArr[i] = oCRItem;
            oCRItem.text = ocrResult.mRegions.get(i).mContent;
            OCRItem oCRItem2 = oCRItemArr[i];
            if (oCRItem2 != null) {
                String str = ocrResult.mRegions.get(i).mBoundingBox;
                Intrinsics.checkNotNullExpressionValue(str, "mBoundingBox");
                List list = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null);
                double[] dArr = new double[list.size()];
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    dArr[i2] = Double.parseDouble((String) list.get(i2));
                }
                oCRItem2.rect = dArr;
            }
        }
        if (size == 0) {
            z = true;
        }
        if (z) {
            oCRResult.items = null;
        } else {
            oCRResult.items = oCRItemArr;
        }
        return oCRResult;
    }

    public static /* synthetic */ OcrCompatResult process$default(OcrCompatClient ocrCompatClient, Bitmap bitmap, List list, boolean z, boolean z2, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        if ((i & 16) != 0) {
            str = null;
        }
        return ocrCompatClient.process(bitmap, list, z, z2, str);
    }

    public static /* synthetic */ OcrCompatResult processByOcrService$default(OcrCompatClient ocrCompatClient, Bitmap bitmap, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return ocrCompatClient.processByOcrService(bitmap, z);
    }

    @Override // com.oplus.aiunit.core.AIConnector
    public boolean checkSupported() {
        if (super.checkSupported() || this.b) {
            return true;
        }
        return false;
    }

    @JvmOverloads
    public final OcrCompatResult process(Bitmap bitmap, List<? extends RectF> list) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, list, false, false, null, 28, null);
    }

    public final OcrCompatResult processByAIUnit(FrameInputSlot frameInputSlot) {
        Intrinsics.checkNotNullParameter(frameInputSlot, "iSlot");
        if (isSupported()) {
            return (OcrCompatResult) runAction(new AIConnector.Action<OcrCompatResult>(this, frameInputSlot) { // from class: com.oplus.aiunit.vision.client.OcrCompatClient$processByAIUnit$1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ OcrCompatClient f2869a;
                public final /* synthetic */ FrameInputSlot b;

                {
                    this.f2869a = r1;
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public OcrCompatResult failure(ErrorCode errorCode, String str) {
                    return (OcrCompatResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public OcrCompatResult run() {
                    FrameOutputSlot createOutputSlot = OcrCompatClient.access$getDetector(this.f2869a).createOutputSlot();
                    Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                    OCROutputSlot oCROutputSlot = (OCROutputSlot) createOutputSlot;
                    try {
                        OcrCompatClient.access$getDetector(this.f2869a).process(this.b, oCROutputSlot);
                        OCRResult result = oCROutputSlot.getResult();
                        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                        return new OcrCompatResult(result);
                    } catch (Exception e) {
                        String access$getTAG = OcrCompatClient.access$getTAG(this.f2869a);
                        AILog.e(access$getTAG, "processByAIUnit failed. " + e);
                        return null;
                    }
                }
            });
        }
        return null;
    }

    @JvmOverloads
    public final OcrCompatResult processByOcrService(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return processByOcrService$default(this, bitmap, false, 2, null);
    }

    public final void setParameters(Parameters parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        getDetector().setParameters(parameters);
    }

    @JvmOverloads
    public final OcrCompatResult process(Bitmap bitmap, List<? extends RectF> list, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, list, z, false, null, 24, null);
    }

    @JvmOverloads
    public final OcrCompatResult processByOcrService(Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (this.b) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Object value = this.f2865a.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((OcrClient) value).b = new OcrClient.d(countDownLatch, objectRef) { // from class: com.oplus.aiunit.vision.client.OcrCompatClient$processByOcrService$1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ CountDownLatch f2870a;
                public final /* synthetic */ Ref.ObjectRef<OcrResult> b;

                {
                    this.f2870a = r1;
                    this.b = r2;
                }

                @Override // com.oplus.ocrclient.OcrClient.d
                public void onError(int i, String str) {
                    this.f2870a.countDown();
                }

                /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.ocrservice.OcrResult */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.oplus.ocrclient.OcrClient.d
                public void onResult(OcrResult ocrResult) {
                    this.b.element = ocrResult;
                    this.f2870a.countDown();
                }
            };
            Object value2 = this.f2865a.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((OcrClient) value2).f(bitmap, 0, z);
            countDownLatch.await(10, TimeUnit.SECONDS);
            OcrResult ocrResult = (OcrResult) objectRef.element;
            if (ocrResult != null) {
                OCRResult a2 = a(ocrResult);
                String str = ocrResult.mText;
                Intrinsics.checkNotNullExpressionValue(str, "mText");
                return new OcrCompatResult(a2, str);
            }
        }
        return null;
    }

    @JvmOverloads
    public final OcrCompatResult process(Bitmap bitmap, List<? extends RectF> list, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, list, z, z2, null, 16, null);
    }

    @JvmOverloads
    public final OcrCompatResult process(Bitmap bitmap, List<? extends RectF> list, boolean z, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Context context = getContext();
        String name = getDetector().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (AISettings.getDetectData(context, name, getExtras()).isAvailable()) {
            return (OcrCompatResult) runAction(new AIConnector.Action<OcrCompatResult>(this, str, bitmap, list) { // from class: com.oplus.aiunit.vision.client.OcrCompatClient$process$1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ OcrCompatClient f2867a;
                public final /* synthetic */ String b;
                public final /* synthetic */ Bitmap c;
                public final /* synthetic */ List<RectF> d;

                /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.List<? extends android.graphics.RectF> */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.f2867a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public OcrCompatResult failure(ErrorCode errorCode, String str2) {
                    return (OcrCompatResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str2);
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public OcrCompatResult run() {
                    String json;
                    FrameInputSlot createInputSlot = OcrCompatClient.access$getDetector(this.f2867a).createInputSlot();
                    Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                    String str2 = this.b;
                    if (str2 != null) {
                        createInputSlot.setCustomParam("language", str2);
                    }
                    FrameOutputSlot createOutputSlot = OcrCompatClient.access$getDetector(this.f2867a).createOutputSlot();
                    Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                    OCROutputSlot oCROutputSlot = (OCROutputSlot) createOutputSlot;
                    if (createInputSlot.setTargetBitmap(this.c) != 0) {
                        return null;
                    }
                    List<RectF> list2 = this.d;
                    if (!(list2 == null || list2.isEmpty()) && (json = new MaskRectList(this.d).toJson()) != null) {
                        AILog.d(OcrCompatClient.access$getTAG(this.f2867a), "maskRectJson = ".concat(json));
                        createInputSlot.setCustomParam("roi_rect_mask", json);
                    }
                    OcrCompatClient.access$getDetector(this.f2867a).process(createInputSlot, oCROutputSlot);
                    OCRResult result = oCROutputSlot.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    return new OcrCompatResult(result);
                }
            });
        }
        if (z && this.b) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Object value = this.f2865a.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((OcrClient) value).b = new OcrClient.d(countDownLatch, objectRef) { // from class: com.oplus.aiunit.vision.client.OcrCompatClient$process$2

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ CountDownLatch f2868a;
                public final /* synthetic */ Ref.ObjectRef<OcrResult> b;

                {
                    this.f2868a = r1;
                    this.b = r2;
                }

                @Override // com.oplus.ocrclient.OcrClient.d
                public void onError(int i, String str2) {
                    this.f2868a.countDown();
                }

                /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.ocrservice.OcrResult */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.oplus.ocrclient.OcrClient.d
                public void onResult(OcrResult ocrResult) {
                    this.b.element = ocrResult;
                    this.f2868a.countDown();
                }
            };
            Object value2 = this.f2865a.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((OcrClient) value2).f(bitmap, 0, z2);
            countDownLatch.await(10, TimeUnit.SECONDS);
            OcrResult ocrResult = (OcrResult) objectRef.element;
            if (ocrResult != null) {
                OCRResult a2 = a(ocrResult);
                String str2 = ocrResult.mText;
                Intrinsics.checkNotNullExpressionValue(str2, "mText");
                return new OcrCompatResult(a2, str2);
            }
        }
        return null;
    }
}
