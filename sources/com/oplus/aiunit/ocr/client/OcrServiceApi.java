package com.oplus.aiunit.ocr.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.ocr.result.OCRItem;
import com.oplus.aiunit.ocr.result.OCRResult;
import com.oplus.aiunit.ocr.result.OcrCompatResult;
import com.oplus.aiunit.ocr.util.OcrCompatUtil;
import com.oplus.aiunit.vision.pz9;
import com.oplus.ocrclient.OcrClient;
import com.oplus.ocrservice.OcrResult;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: OcrServiceApi.kt */
/* loaded from: classes7.dex */
public final class OcrServiceApi {
    public static final Companion Companion = new Companion(null);
    private static final long OCR_TIMEOUT = 10;
    private static final String TAG = "OcrServiceApi";
    private final boolean compatSupported;
    private final Lazy ocrClient$delegate;

    /* compiled from: OcrServiceApi.kt */
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public OcrServiceApi(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.ocrClient$delegate = LazyKt.lazy(new Function0<OcrClient>(context) { // from class: com.oplus.aiunit.ocr.client.OcrServiceApi$ocrClient$2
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
        this.compatSupported = OcrCompatUtil.isOcr1Supported(context);
    }

    private final OCRResult convert2AiUnitResult(OcrResult ocrResult) {
        OCRResult oCRResult = new OCRResult();
        oCRResult.angle = ocrResult.mTextAngle;
        int size = ocrResult.mRegions.size();
        OCRItem[] oCRItemArr = new OCRItem[size];
        for (int i = 0; i < size; i++) {
            OCRItem oCRItem = oCRItemArr[i];
            if (oCRItem != null) {
                oCRItem.text = ocrResult.mRegions.get(i).mContent;
            }
            OCRItem oCRItem2 = oCRItemArr[i];
            if (oCRItem2 != null) {
                String str = ocrResult.mRegions.get(i).mBoundingBox;
                Intrinsics.checkNotNullExpressionValue(str, "mBoundingBox");
                oCRItem2.rect = spiltBoundingBox2Array(str);
            }
        }
        oCRResult.items = oCRItemArr;
        return oCRResult;
    }

    private final OcrClient getOcrClient() {
        Object value = this.ocrClient$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (OcrClient) value;
    }

    public static /* synthetic */ OcrCompatResult process$default(OcrServiceApi ocrServiceApi, Bitmap bitmap, int i, boolean z, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = true;
        }
        if ((i2 & 8) != 0) {
            j = OCR_TIMEOUT;
        }
        return ocrServiceApi.process(bitmap, i, z, j);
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

    public final boolean checkSupported() {
        return this.compatSupported;
    }

    @JvmOverloads
    public final OcrCompatResult process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, 0, false, 0, 14, null);
    }

    public final void shutdown() {
        AILog.d(TAG, "shutdown");
        OcrClient ocrClient = getOcrClient();
        synchronized (ocrClient.f15949a) {
            pz9.a(3, "OcrClient", "shutdown");
            OcrClient.Connection connection = ocrClient.c;
            if (connection != null) {
                OcrClient.Connection.b(connection);
            }
            ocrClient.c();
        }
    }

    @JvmOverloads
    public final OcrCompatResult process(Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, i, false, 0, 12, null);
    }

    @JvmOverloads
    public final OcrCompatResult process(Bitmap bitmap, int i, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, i, z, 0, 8, null);
    }

    @JvmOverloads
    public final OcrCompatResult process(Bitmap bitmap, int i, boolean z, long j) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (this.compatSupported) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            getOcrClient().b = new OcrClient.d(countDownLatch, objectRef) { // from class: com.oplus.aiunit.ocr.client.OcrServiceApi$process$1
                public final /* synthetic */ CountDownLatch $countDownLatch;
                public final /* synthetic */ Ref.ObjectRef<OcrResult> $ocrResult;

                {
                    this.$countDownLatch = r1;
                    this.$ocrResult = r2;
                }

                @Override // com.oplus.ocrclient.OcrClient.d
                public void onError(int i2, String str) {
                    AILog.e("OcrServiceApi", "onError " + i2 + ", " + str);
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
            getOcrClient().f(bitmap, i, z);
            countDownLatch.await(j, TimeUnit.SECONDS);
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
}
