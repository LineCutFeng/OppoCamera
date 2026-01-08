package com.oplus.aiunit.ocr.client;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.Base64;
import com.google.gson.Gson;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.AIUnit;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.data.DetectData;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.ocr.client.OcrCloudClient;
import com.oplus.aiunit.ocr.data.MaskRectList;
import com.oplus.aiunit.ocr.detector.OCRDetector;
import com.oplus.aiunit.ocr.detector.SRWDetector;
import com.oplus.aiunit.ocr.result.OCRCloudParams;
import com.oplus.aiunit.ocr.result.OCRItem;
import com.oplus.aiunit.ocr.result.OCRResult;
import com.oplus.aiunit.ocr.result.OcrCompatResult;
import com.oplus.aiunit.ocr.slot.OCROutputSlot;
import com.oplus.aiunit.ocr.util.FileUtil;
import com.oplus.aiunit.ocr.util.PropUtil;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.tools.odinheader.OdinHeaderTools;
import com.oplus.ocrclient.OcrClient;
import com.oplus.ocrservice.OcrResult;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.DebugKt;

/* compiled from: OcrCloudClient.kt */
@SourceDebugExtension({"SMAP\nOcrCloudClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrCloudClient.kt\ncom/oplus/aiunit/ocr/client/OcrCloudClient\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,377:1\n13309#2,2:378\n13309#2,2:380\n*S KotlinDebug\n*F\n+ 1 OcrCloudClient.kt\ncom/oplus/aiunit/ocr/client/OcrCloudClient\n*L\n202#1:378,2\n210#1:380,2\n*E\n"})
/* loaded from: classes7.dex */
public final class OcrCloudClient extends AIConnector<FrameInputSlot, OCROutputSlot> {
    private static final String TAG = "OcrCloudClient";
    private final long OCR_TIMEOUT;
    private final Lazy ocrClient$delegate;
    private long timeOut;
    public static final Companion Companion = new Companion(null);
    private static final Map<String, String> languageMap = MapsKt.mapOf(TuplesKt.to("zh", "ch"), TuplesKt.to("en", "en"), TuplesKt.to("ch_en", "ch_en"), TuplesKt.to("ja", "ja"), TuplesKt.to("ko", "ko"), TuplesKt.to("ja_ko", "ja_ko"));

    /* compiled from: OcrCloudClient.kt */
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ OcrCloudClient(Context context, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? "ocr_ar" : str);
    }

    private final String base64Bitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return "";
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        byte[] encode = Base64.encode(byteArrayOutputStream.toByteArray(), 0);
        Intrinsics.checkNotNull(encode);
        return StringsKt.decodeToString(encode);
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

    private final boolean isSupportOcrStatic(Context context) {
        AIUnit.Companion companion = AIUnit.Companion;
        String name = getDetector().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Bundle extras = AIProtocol.getExtras(context);
        extras.putInt("ai::key::ocr::ocr_type", 1);
        Unit unit = Unit.INSTANCE;
        DetectData detectData = companion.getDetectData(context, name, extras);
        String tag = getTAG();
        boolean isSupport = detectData.isSupport();
        boolean isAvailable = detectData.isAvailable();
        AILog.d(tag, "ocrStaticSupport = " + isSupport + " ocrStaticAvailable = " + isAvailable);
        if (!detectData.isSupport() || !detectData.isAvailable()) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiunit.ocr.client.OcrCloudClient */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OcrCompatResult process$default(OcrCloudClient ocrCloudClient, Bitmap bitmap, List list, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            list = null;
        }
        if ((i2 & 4) != 0) {
            str = "zh";
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return ocrCloudClient.process(bitmap, list, str, i);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, com.oplus.aiunit.ocr.result.OcrCompatResult] */
    /* access modifiers changed from: private */
    public static final void process$lambda$3(Bitmap bitmap, Ref.ObjectRef objectRef, String str, OcrCloudClient ocrCloudClient, Ref.ObjectRef objectRef2) {
        Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
        Intrinsics.checkNotNullParameter(objectRef, "$cloudOcrResult");
        Intrinsics.checkNotNullParameter(str, "$language");
        Intrinsics.checkNotNullParameter(ocrCloudClient, "this$0");
        Intrinsics.checkNotNullParameter(objectRef2, "$countDownLatch");
        PropUtil propUtil = PropUtil.INSTANCE;
        if (propUtil.isDebug()) {
            FileUtil.INSTANCE.writeBitmap(String.valueOf(System.currentTimeMillis()), bitmap);
        }
        objectRef.element = OcrHttpClient.Companion.initClient().process(new OCRCloudParams(bitmap, null, str, 0, propUtil.getRequireTextAlignment(), 0, 0, 106, null));
        String tag = ocrCloudClient.getTAG();
        Object obj = objectRef.element;
        AILog.d(tag, "[process] Cloud api request completed. cloudOcrResult: " + obj);
        ((CountDownLatch) objectRef2.element).countDown();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiunit.ocr.client.OcrCloudClient */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String processWifi$default(OcrCloudClient ocrCloudClient, Bitmap bitmap, List list, String[] strArr, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 8) != 0) {
            str = "zh";
        }
        return ocrCloudClient.processWifi(bitmap, list, strArr, str);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, com.oplus.aiunit.ocr.result.OcrCompatResult] */
    /* access modifiers changed from: private */
    public static final void processWifi$lambda$10(Bitmap bitmap, Ref.ObjectRef objectRef, String str, OcrCloudClient ocrCloudClient, CountDownLatch countDownLatch) {
        Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
        Intrinsics.checkNotNullParameter(objectRef, "$cloudOcrResult");
        Intrinsics.checkNotNullParameter(str, "$language");
        Intrinsics.checkNotNullParameter(ocrCloudClient, "this$0");
        Intrinsics.checkNotNullParameter(countDownLatch, "$countDownLatch");
        PropUtil propUtil = PropUtil.INSTANCE;
        if (propUtil.isDebug()) {
            FileUtil.INSTANCE.writeBitmap(String.valueOf(System.currentTimeMillis()), bitmap);
        }
        objectRef.element = OcrHttpClient.Companion.initClient().processWifi(new OCRCloudParams(bitmap, null, str, 0, propUtil.getRequireTextAlignment(), 0, 0, 106, null));
        String tag = ocrCloudClient.getTAG();
        Object obj = objectRef.element;
        AILog.d(tag, "[process] Cloud api request completed. cloudOcrResult: " + obj);
        countDownLatch.countDown();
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

    @JvmOverloads
    public final OcrCompatResult process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, null, null, 0, 14, null);
    }

    @JvmOverloads
    public final String processWifi(Bitmap bitmap, List<? extends RectF> list, String[] strArr) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(strArr, "ssidList");
        return processWifi$default(this, bitmap, list, strArr, null, 8, null);
    }

    public final void setDetectorParameters(int i, int i2, int i3) {
        OCRDetector.OcrParameters.Builder builder = new OCRDetector.OcrParameters.Builder();
        builder.setPerformanceDetection(i);
        builder.setPerformanceRecognition(i2);
        builder.setPerformanceAR(i3);
        getDetector().setParameters(builder.build());
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OcrCloudClient(Context context, String str) {
        super(context, new OCRDetector(context, str), TAG);
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        this.timeOut = PropUtil.INSTANCE.getTimeoutPeriod();
        this.OCR_TIMEOUT = 10;
        this.ocrClient$delegate = LazyKt.lazy(new Function0<OcrClient>(context) { // from class: com.oplus.aiunit.ocr.client.OcrCloudClient$ocrClient$2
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
            OdinHeaderTools odinHeaderTools = OdinHeaderTools.INSTANCE;
            String valueOf = String.valueOf(context.getPackageManager().getPackageInfo("com.oplus.aiunit", PackageManager.PackageInfoFlags.of(0)).getLongVersionCode());
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            OdinHeaderTools.init$default(odinHeaderTools, context, valueOf, "150", packageName, false, null, 48, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r10 = Result.m102exceptionOrNullimpl(obj);
        if (r10 != null) {
            String tag = getTAG();
            String message = r10.getMessage();
            AILog.e(tag, "init failure. " + message);
        }
    }

    @JvmOverloads
    public final OcrCompatResult process(Bitmap bitmap, List<? extends RectF> list) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, list, null, 0, 12, null);
    }

    @JvmOverloads
    public final String processWifi(Bitmap bitmap, String[] strArr) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(strArr, "ssidList");
        return processWifi$default(this, bitmap, null, strArr, null, 10, null);
    }

    @JvmOverloads
    public final OcrCompatResult process(Bitmap bitmap, List<? extends RectF> list, String str) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(str, "language");
        return process$default(this, bitmap, list, str, 0, 8, null);
    }

    @JvmOverloads
    public final String processWifi(Bitmap bitmap, List<? extends RectF> list, String[] strArr, String str) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(strArr, "ssidList");
        Intrinsics.checkNotNullParameter(str, "language");
        AILog.init(getContext(), true);
        long currentTimeMillis = System.currentTimeMillis();
        Context context = getContext();
        String name = getDetector().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        DetectData detectData = AISettings.getDetectData(context, name, getExtras());
        String tag = getTAG();
        String name2 = getDetector().getName();
        boolean isAvailable = detectData.isAvailable();
        AILog.d(tag, "[process] name:" + name2 + " isAvailable: " + isAvailable);
        if (!detectData.isAvailable()) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (Intrinsics.areEqual(getDetector().getName(), "ocr_ar")) {
            new Thread(new Runnable(bitmap, objectRef, str, this, countDownLatch) { // from class: com.oplus.aiunit.vision.gtd

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Bitmap f4735a;
                public final /* synthetic */ Ref.ObjectRef b;
                public final /* synthetic */ String c;
                public final /* synthetic */ OcrCloudClient d;
                public final /* synthetic */ CountDownLatch e;

                {
                    this.f4735a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    OcrCloudClient.c(this.f4735a, this.b, this.c, this.d, this.e);
                }
            }).start();
        } else {
            String tag2 = getTAG();
            String name3 = getDetector().getName();
            AILog.d(tag2, "[process] name:" + name3 + " can not request cloud.");
            countDownLatch.countDown();
        }
        countDownLatch.await(this.timeOut, TimeUnit.SECONDS);
        String tag3 = getTAG();
        AILog.d(tag3, "[process] end process. time: " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
        OcrCompatResult ocrCompatResult = (OcrCompatResult) objectRef.element;
        if (ocrCompatResult == null) {
            return null;
        }
        ocrCompatResult.setSource("cloud");
        String tag4 = getTAG();
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        String source = ocrCompatResult.getSource();
        AILog.d(tag4, "[process] end process. time: " + currentTimeMillis2 + "ms. source: " + source);
        SemRecWifiClient semRecWifiClient = new SemRecWifiClient(getContext(), new SRWDetector(getContext(), "semantic_rec"));
        if (ocrCompatResult.getOcrResult() != null) {
            return semRecWifiClient.process(new Gson().toJson(ocrCompatResult), new Gson().toJson(strArr), str);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.concurrent.CountDownLatch, T] */
    @JvmOverloads
    public final OcrCompatResult process(Bitmap bitmap, List<? extends RectF> list, String str, int i) {
        OCRItem[] oCRItemArr;
        OCRResult ocrResult;
        OCRItem[] oCRItemArr2;
        CountDownLatch countDownLatch;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(str, "language");
        AILog.init(getContext(), PropUtil.INSTANCE.isDebug());
        long currentTimeMillis = System.currentTimeMillis();
        FrameDetector<FrameInputSlot, OCROutputSlot> detector = getDetector();
        OCRDetector oCRDetector = detector instanceof OCRDetector ? (OCRDetector) detector : null;
        if (oCRDetector != null) {
            oCRDetector.setOcrType(i);
        }
        DetectData detectData = getDetector().getDetectData();
        String tag = getTAG();
        String name = getDetector().getName();
        boolean isAvailable = detectData.isAvailable();
        AILog.d(tag, "[process] name:" + name + " isAvailable: " + isAvailable);
        AILog.i(getTAG(), "SRW OcrCloudClient process");
        if (!detectData.isAvailable()) {
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new CountDownLatch(1);
        if (Intrinsics.areEqual(getDetector().getName(), "ocr_ar")) {
            new Thread(new Runnable(bitmap, objectRef, str, this, objectRef2) { // from class: com.oplus.aiunit.vision.htd

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Bitmap f5222a;
                public final /* synthetic */ Ref.ObjectRef b;
                public final /* synthetic */ String c;
                public final /* synthetic */ OcrCloudClient d;
                public final /* synthetic */ Ref.ObjectRef e;

                {
                    this.f5222a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    OcrCloudClient.d(this.f5222a, this.b, this.c, this.d, this.e);
                }
            }).start();
        } else {
            String tag2 = getTAG();
            String name2 = getDetector().getName();
            AILog.d(tag2, "[process] name:" + name2 + " can not request cloud.");
            ((CountDownLatch) objectRef2.element).countDown();
        }
        String tag3 = getTAG();
        String name3 = getDetector().getName();
        AILog.d(tag3, "[process] start to process local detector. name: " + name3);
        OcrCompatResult ocrCompatResult = (OcrCompatResult) runAction(new AIConnector.Action<OcrCompatResult>(this, bitmap, list, str) { // from class: com.oplus.aiunit.ocr.client.OcrCloudClient$process$locationResult$1
            public final /* synthetic */ Bitmap $bitmap;
            public final /* synthetic */ List<RectF> $collectRectList;
            public final /* synthetic */ String $language;
            public final /* synthetic */ OcrCloudClient this$0;

            /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends android.graphics.RectF> */
            /* JADX WARN: Multi-variable type inference failed */
            {
                this.this$0 = r1;
                this.$bitmap = r2;
                this.$collectRectList = r3;
                this.$language = r4;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public OcrCompatResult failure(ErrorCode errorCode, String str2) {
                return (OcrCompatResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str2);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public OcrCompatResult run() {
                String json;
                FrameInputSlot createInputSlot = OcrCloudClient.access$getDetector(this.this$0).createInputSlot();
                String str2 = (String) OcrCloudClient.access$getLanguageMap$cp().get(this.$language);
                if (str2 == null) {
                    str2 = DebugKt.DEBUG_PROPERTY_VALUE_AUTO;
                }
                createInputSlot.setCustomParam("language", str2);
                OCROutputSlot oCROutputSlot = (OCROutputSlot) OcrCloudClient.access$getDetector(this.this$0).createOutputSlot();
                int targetBitmap = createInputSlot.setTargetBitmap(this.$bitmap);
                if (targetBitmap == 0) {
                    List<RectF> list2 = this.$collectRectList;
                    if (!(list2 == null || list2.isEmpty()) && (json = new MaskRectList(this.$collectRectList).toJson()) != null) {
                        AILog.d(OcrCloudClient.access$getTAG(this.this$0), "maskRectJson = ".concat(json));
                        createInputSlot.setCustomParam("roi_rect_mask", json);
                    }
                    OcrCloudClient.access$getDetector(this.this$0).process(createInputSlot, oCROutputSlot);
                    OCRResult result = oCROutputSlot.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    return new OcrCompatResult(result);
                }
                String access$getTAG = OcrCloudClient.access$getTAG(this.this$0);
                AILog.e(access$getTAG, "[process] setTargetBitmap error. value: " + targetBitmap);
                return null;
            }
        });
        String tag4 = getTAG();
        AILog.d(tag4, "[process] location api request completed. locationResult: " + ocrCompatResult);
        if (detectData.isAvailable() && (countDownLatch = (CountDownLatch) objectRef2.element) != null) {
            countDownLatch.await(this.timeOut, TimeUnit.SECONDS);
        }
        String tag5 = getTAG();
        AILog.d(tag5, "[process] end process. time: " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
        T t = objectRef.element;
        int i2 = 0;
        if (t != 0) {
            ocrCompatResult = (OcrCompatResult) t;
            ocrCompatResult.setSource("cloud");
            OcrCompatResult ocrCompatResult2 = (OcrCompatResult) objectRef.element;
            if (!(ocrCompatResult2 == null || (ocrResult = ocrCompatResult2.getOcrResult()) == null || (oCRItemArr2 = ocrResult.items) == null)) {
                Intrinsics.checkNotNull(oCRItemArr2);
                int length = oCRItemArr2.length;
                while (i2 < length) {
                    OCRItem oCRItem = oCRItemArr2[i2];
                    String tag6 = ocrCompatResult.getTAG();
                    String str2 = oCRItem.text;
                    AILog.i(tag6, "SRW cloudOcrResult item: " + str2);
                    i2++;
                }
            }
        } else if (ocrCompatResult != null) {
            ocrCompatResult.setSource("local");
            OCRResult ocrResult2 = ocrCompatResult.getOcrResult();
            if (!(ocrResult2 == null || (oCRItemArr = ocrResult2.items) == null)) {
                Intrinsics.checkNotNull(oCRItemArr);
                int length2 = oCRItemArr.length;
                while (i2 < length2) {
                    OCRItem oCRItem2 = oCRItemArr[i2];
                    String tag7 = ocrCompatResult.getTAG();
                    String str3 = oCRItem2.text;
                    AILog.i(tag7, "SRW locationResult item： " + str3);
                    i2++;
                }
            }
        } else {
            ocrCompatResult = null;
        }
        String tag8 = getTAG();
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        String source = ocrCompatResult != null ? ocrCompatResult.getSource() : null;
        AILog.d(tag8, "[process] end process. time: " + currentTimeMillis2 + "ms. source: " + source);
        return ocrCompatResult;
    }
}
