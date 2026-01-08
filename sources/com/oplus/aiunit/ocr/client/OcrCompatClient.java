package com.oplus.aiunit.ocr.client;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import com.google.gson.Gson;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.data.DetectData;
import com.oplus.aiunit.core.data.Parameters;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.ocr.data.MaskRectList;
import com.oplus.aiunit.ocr.detector.OCRDetector;
import com.oplus.aiunit.ocr.detector.SRWDetector;
import com.oplus.aiunit.ocr.result.OCRItem;
import com.oplus.aiunit.ocr.result.OCRResult;
import com.oplus.aiunit.ocr.result.OcrCompatResult;
import com.oplus.aiunit.ocr.slot.OCROutputSlot;
import com.oplus.aiunit.ocr.util.OcrCompatUtil;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.ocrclient.OcrClient;
import com.oplus.ocrservice.OcrResult;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: OcrCompatClient.kt */
/* loaded from: classes7.dex */
public final class OcrCompatClient extends AIConnector<FrameInputSlot, OCROutputSlot> {
    public static final Companion Companion = new Companion(null);
    private static final long OCR_TIMEOUT = 10;
    private static final String TAG = "OcrCompatClient";
    private boolean compatSupported;
    private final Lazy ocrClient$delegate;

    /* compiled from: OcrCompatClient.kt */
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OcrCompatClient(Context context, OCRDetector oCRDetector) {
        super(context, oCRDetector, TAG);
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oCRDetector, "detector");
        this.ocrClient$delegate = LazyKt.lazy(new Function0<OcrClient>(context) { // from class: com.oplus.aiunit.ocr.client.OcrCompatClient$ocrClient$2
            public final /* synthetic */ Context $context;

            {
                this.$context = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final OcrClient invoke() {
                OcrClient ocrClient = OcrClient.c.f15952a;
                ocrClient.e(this.$context);
                int i = 1;
                if (ocrClient.d() != -1) {
                    i = 1 | ocrClient.d();
                }
                ocrClient.g(i);
                return ocrClient;
            }
        });
        try {
            Result.Companion companion = Result.Companion;
            this.compatSupported = OcrCompatUtil.isOcr1Supported(context);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            this.compatSupported = false;
            String tag = getTAG();
            String message = r2.getMessage();
            AILog.e(tag, "init failure. " + message);
        }
    }

    private final OCRResult convert2AiUnitResult(OcrResult ocrResult) {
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
                oCRItem2.rect = spiltBoundingBox2Array(str);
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

    private final OcrClient getOcrClient() {
        Object value = this.ocrClient$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (OcrClient) value;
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

    public static /* synthetic */ String processWifi$default(OcrCompatClient ocrCompatClient, Bitmap bitmap, List list, String[] strArr, String str, int i, Object obj) {
        if ((i & 8) != 0) {
            str = null;
        }
        return ocrCompatClient.processWifi(bitmap, list, strArr, str);
    }

    private final double[] spiltBoundingBox2Array(String str) {
        List list = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null);
        double[] dArr = new double[list.size()];
        int size = list.size();
        for (int i = 0; i < size; i++) {
            dArr[i] = Double.parseDouble((String) list.get(i));
        }
        return dArr;
    }

    @Override // com.oplus.aiunit.core.AIConnector
    public boolean checkSupported() {
        if (super.checkSupported() || this.compatSupported) {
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
            return (OcrCompatResult) runAction(new AIConnector.Action<OcrCompatResult>(this, frameInputSlot) { // from class: com.oplus.aiunit.ocr.client.OcrCompatClient$processByAIUnit$1
                public final /* synthetic */ FrameInputSlot $iSlot;
                public final /* synthetic */ OcrCompatClient this$0;

                {
                    this.this$0 = r1;
                    this.$iSlot = r2;
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public OcrCompatResult failure(ErrorCode errorCode, String str) {
                    return (OcrCompatResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public OcrCompatResult run() {
                    FrameOutputSlot createOutputSlot = OcrCompatClient.access$getDetector(this.this$0).createOutputSlot();
                    Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                    OCROutputSlot oCROutputSlot = (OCROutputSlot) createOutputSlot;
                    try {
                        OcrCompatClient.access$getDetector(this.this$0).process(this.$iSlot, oCROutputSlot);
                        OCRResult result = oCROutputSlot.getResult();
                        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                        return new OcrCompatResult(result);
                    } catch (Exception e) {
                        String access$getTAG = OcrCompatClient.access$getTAG(this.this$0);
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

    @JvmOverloads
    public final String processWifi(Bitmap bitmap, List<? extends RectF> list, String[] strArr) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(strArr, "ssidList");
        return processWifi$default(this, bitmap, list, strArr, null, 8, null);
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
        if (this.compatSupported) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            getOcrClient().b = new OcrClient.d(countDownLatch, objectRef) { // from class: com.oplus.aiunit.ocr.client.OcrCompatClient$processByOcrService$1
                public final /* synthetic */ CountDownLatch $countDownLatch;
                public final /* synthetic */ Ref.ObjectRef<OcrResult> $ocrResult;

                {
                    this.$countDownLatch = r1;
                    this.$ocrResult = r2;
                }

                @Override // com.oplus.ocrclient.OcrClient.d
                public void onError(int i, String str) {
                    this.$countDownLatch.countDown();
                }

                /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.ocrservice.OcrResult */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.oplus.ocrclient.OcrClient.d
                public void onResult(OcrResult ocrResult) {
                    this.$ocrResult.element = ocrResult;
                    this.$countDownLatch.countDown();
                }
            };
            getOcrClient().f(bitmap, 0, z);
            countDownLatch.await(OCR_TIMEOUT, TimeUnit.SECONDS);
            OcrResult ocrResult = (OcrResult) objectRef.element;
            if (ocrResult != null) {
                OCRResult convert2AiUnitResult = convert2AiUnitResult(ocrResult);
                String str = ocrResult.mText;
                Intrinsics.checkNotNullExpressionValue(str, "mText");
                return new OcrCompatResult(convert2AiUnitResult, str);
            }
        }
        return null;
    }

    @JvmOverloads
    public final String processWifi(Bitmap bitmap, List<? extends RectF> list, String[] strArr, String str) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(strArr, "ssidList");
        String tag = getTAG();
        String name = getDetector().getName();
        AILog.d(tag, "SRW detector.name: " + name);
        Context context = getContext();
        String name2 = getDetector().getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        if (AISettings.getDetectData(context, name2, getExtras()).isAvailable()) {
            return (String) runAction(new AIConnector.Action<String>(this, str, bitmap, list, strArr) { // from class: com.oplus.aiunit.ocr.client.OcrCompatClient$processWifi$1
                public final /* synthetic */ Bitmap $bitmap;
                public final /* synthetic */ List<RectF> $collectRects;
                public final /* synthetic */ String $language;
                public final /* synthetic */ String[] $ssidList;
                public final /* synthetic */ OcrCompatClient this$0;

                /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.List<? extends android.graphics.RectF> */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.this$0 = r1;
                    this.$language = r2;
                    this.$bitmap = r3;
                    this.$collectRects = r4;
                    this.$ssidList = r5;
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public String failure(ErrorCode errorCode, String str2) {
                    return (String) AIConnector.Action.DefaultImpls.failure(this, errorCode, str2);
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public String run() {
                    String json;
                    FrameInputSlot createInputSlot = OcrCompatClient.access$getDetector(this.this$0).createInputSlot();
                    Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                    String str2 = this.$language;
                    if (str2 != null) {
                        createInputSlot.setCustomParam("language", str2);
                    }
                    FrameOutputSlot createOutputSlot = OcrCompatClient.access$getDetector(this.this$0).createOutputSlot();
                    Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                    OCROutputSlot oCROutputSlot = (OCROutputSlot) createOutputSlot;
                    int targetBitmap = createInputSlot.setTargetBitmap(this.$bitmap);
                    if (targetBitmap == 0) {
                        List<RectF> list2 = this.$collectRects;
                        if (!(list2 == null || list2.isEmpty()) && (json = new MaskRectList(this.$collectRects).toJson()) != null) {
                            AILog.d(OcrCompatClient.access$getTAG(this.this$0), "maskRectJson = ".concat(json));
                            createInputSlot.setCustomParam("roi_rect_mask", json);
                        }
                        AILog.d(OcrCompatClient.access$getTAG(this.this$0), "SRW OcrCompatClient processWifi");
                        OcrCompatClient.access$getDetector(this.this$0).process(createInputSlot, oCROutputSlot);
                        OCRResult result = oCROutputSlot.getResult();
                        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                        OcrCompatResult ocrCompatResult = new OcrCompatResult(result);
                        SemRecWifiClient semRecWifiClient = new SemRecWifiClient(OcrCompatClient.access$getContext(this.this$0), new SRWDetector(OcrCompatClient.access$getContext(this.this$0), "semantic_rec"));
                        if (ocrCompatResult.getOcrResult() == null) {
                            return null;
                        }
                        OcrCompatClient ocrCompatClient = this.this$0;
                        String[] strArr2 = this.$ssidList;
                        String str3 = this.$language;
                        String access$getTAG = OcrCompatClient.access$getTAG(ocrCompatClient);
                        AILog.d(access$getTAG, "SRW ocrCompatResult = " + ocrCompatResult);
                        return semRecWifiClient.process(new Gson().toJson(ocrCompatResult), new Gson().toJson(strArr2), str3);
                    }
                    String access$getTAG2 = OcrCompatClient.access$getTAG(this.this$0);
                    AILog.e(access$getTAG2, "SRW [process] setTargetBitmap error. value:  " + targetBitmap);
                    return null;
                }
            });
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
        String tag = getTAG();
        String name = getDetector().getName();
        AILog.d(tag, "SRW detector.name: " + name);
        Context context = getContext();
        String name2 = getDetector().getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        DetectData detectData = AISettings.getDetectData(context, name2, getExtras());
        String tag2 = getTAG();
        boolean isAvailable = detectData.isAvailable();
        AILog.d(tag2, "SRW queryData.isAvailable: " + isAvailable + ", isCompat: " + z);
        if (detectData.isAvailable()) {
            return (OcrCompatResult) runAction(new AIConnector.Action<OcrCompatResult>(this, str, bitmap, list) { // from class: com.oplus.aiunit.ocr.client.OcrCompatClient$process$1
                public final /* synthetic */ Bitmap $bitmap;
                public final /* synthetic */ List<RectF> $collectRects;
                public final /* synthetic */ String $language;
                public final /* synthetic */ OcrCompatClient this$0;

                /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.List<? extends android.graphics.RectF> */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.this$0 = r1;
                    this.$language = r2;
                    this.$bitmap = r3;
                    this.$collectRects = r4;
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public OcrCompatResult failure(ErrorCode errorCode, String str2) {
                    return (OcrCompatResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str2);
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public OcrCompatResult run() {
                    String json;
                    FrameInputSlot createInputSlot = OcrCompatClient.access$getDetector(this.this$0).createInputSlot();
                    Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                    String str2 = this.$language;
                    if (str2 != null) {
                        createInputSlot.setCustomParam("language", str2);
                    }
                    FrameOutputSlot createOutputSlot = OcrCompatClient.access$getDetector(this.this$0).createOutputSlot();
                    Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                    OCROutputSlot oCROutputSlot = (OCROutputSlot) createOutputSlot;
                    if (createInputSlot.setTargetBitmap(this.$bitmap) == 0) {
                        AILog.i(OcrCompatClient.access$getTAG(this.this$0), "SRW setTargetBitmap 0");
                        List<RectF> list2 = this.$collectRects;
                        if (!(list2 == null || list2.isEmpty()) && (json = new MaskRectList(this.$collectRects).toJson()) != null) {
                            AILog.d(OcrCompatClient.access$getTAG(this.this$0), "maskRectJson = ".concat(json));
                            createInputSlot.setCustomParam("roi_rect_mask", json);
                        }
                        AILog.d(OcrCompatClient.access$getTAG(this.this$0), "SRW OcrCompatClient process");
                        OcrCompatClient.access$getDetector(this.this$0).process(createInputSlot, oCROutputSlot);
                        OCRResult result = oCROutputSlot.getResult();
                        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                        return new OcrCompatResult(result);
                    }
                    AILog.i(OcrCompatClient.access$getTAG(this.this$0), "SRW OcrCompatClient process error");
                    return null;
                }
            });
        }
        if (z && this.compatSupported) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            getOcrClient().b = new OcrClient.d(countDownLatch, objectRef) { // from class: com.oplus.aiunit.ocr.client.OcrCompatClient$process$2
                public final /* synthetic */ CountDownLatch $countDownLatch;
                public final /* synthetic */ Ref.ObjectRef<OcrResult> $ocrResult;

                {
                    this.$countDownLatch = r1;
                    this.$ocrResult = r2;
                }

                @Override // com.oplus.ocrclient.OcrClient.d
                public void onError(int i, String str2) {
                    this.$countDownLatch.countDown();
                }

                /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.ocrservice.OcrResult */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.oplus.ocrclient.OcrClient.d
                public void onResult(OcrResult ocrResult) {
                    this.$ocrResult.element = ocrResult;
                    this.$countDownLatch.countDown();
                }
            };
            getOcrClient().f(bitmap, 0, z2);
            countDownLatch.await(OCR_TIMEOUT, TimeUnit.SECONDS);
            OcrResult ocrResult = (OcrResult) objectRef.element;
            if (ocrResult != null) {
                OCRResult convert2AiUnitResult = convert2AiUnitResult(ocrResult);
                String str2 = ocrResult.mText;
                Intrinsics.checkNotNullExpressionValue(str2, "mText");
                return new OcrCompatResult(convert2AiUnitResult, str2);
            }
        }
        return null;
    }
}
