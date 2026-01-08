package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.pz9;
import com.oplus.aiunit.vision.result.ocr.OCRItem;
import com.oplus.aiunit.vision.result.ocr.OCRResult;
import com.oplus.aiunit.vision.result.ocr.OcrCompatResult;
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

/* compiled from: OcrServiceApi.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 !2\u00020\u0001:\u0001!B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\r\u001a\u00020\u0006J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J0\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0007J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/client/OcrServiceApi;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "compatSupported", "", "ocrClient", "Lcom/oplus/ocrclient/OcrClient;", "getOcrClient", "()Lcom/oplus/ocrclient/OcrClient;", "ocrClient$delegate", "Lkotlin/Lazy;", "checkSupported", "convert2AiUnitResult", "Lcom/oplus/aiunit/vision/result/ocr/OCRResult;", "ocrResult", "Lcom/oplus/ocrservice/OcrResult;", "process", "Lcom/oplus/aiunit/vision/result/ocr/OcrCompatResult;", "bitmap", "Landroid/graphics/Bitmap;", "language", "", "isFastScan", RequestParamConstant.PARAM_KEY_TIME_OUT, "", "shutdown", "", "spiltBoundingBox2Array", "", "boundingBox", "", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class OcrServiceApi {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f2871a;
    public final boolean b;

    /* compiled from: OcrServiceApi.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/client/OcrServiceApi$Companion;", "", "()V", "OCR_TIMEOUT", "", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public OcrServiceApi(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f2871a = LazyKt.lazy(new Function0<OcrClient>(context) { // from class: com.oplus.aiunit.vision.client.OcrServiceApi$ocrClient$2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Context f2872a;

            {
                this.f2872a = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final OcrClient invoke() {
                OcrClient ocrClient = OcrClient.c.f15952a;
                ocrClient.e(this.f2872a);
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

    public static /* synthetic */ OcrCompatResult process$default(OcrServiceApi ocrServiceApi, Bitmap bitmap, int i, boolean z, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = true;
        }
        if ((i2 & 8) != 0) {
            j = 10;
        }
        return ocrServiceApi.process(bitmap, i, z, j);
    }

    public final boolean checkSupported() {
        return this.b;
    }

    @JvmOverloads
    public final OcrCompatResult process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, 0, false, 0, 14, null);
    }

    public final void shutdown() {
        AILog.d("OcrServiceApi", "shutdown");
        Object value = this.f2871a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        OcrClient ocrClient = (OcrClient) value;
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
        if (this.b) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Object value = this.f2871a.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((OcrClient) value).b = new OcrClient.d(countDownLatch, objectRef) { // from class: com.oplus.aiunit.vision.client.OcrServiceApi$process$1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ CountDownLatch f2873a;
                public final /* synthetic */ Ref.ObjectRef<OcrResult> b;

                {
                    this.f2873a = r1;
                    this.b = r2;
                }

                @Override // com.oplus.ocrclient.OcrClient.d
                public void onError(int i2, String str) {
                    AILog.e("OcrServiceApi", "onError " + i2 + ", " + str);
                    this.f2873a.countDown();
                }

                /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.ocrservice.OcrResult */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.oplus.ocrclient.OcrClient.d
                public void onResult(OcrResult ocrResult) {
                    this.b.element = ocrResult;
                    this.f2873a.countDown();
                }
            };
            Object value2 = this.f2871a.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((OcrClient) value2).f(bitmap, i, z);
            countDownLatch.await(j, TimeUnit.SECONDS);
            OcrResult ocrResult = (OcrResult) objectRef.element;
            if (ocrResult != null) {
                OCRResult oCRResult = new OCRResult();
                oCRResult.angle = ocrResult.mTextAngle;
                int size = ocrResult.mRegions.size();
                OCRItem[] oCRItemArr = new OCRItem[size];
                for (int i2 = 0; i2 < size; i2++) {
                    OCRItem oCRItem = oCRItemArr[i2];
                    if (oCRItem != null) {
                        oCRItem.text = ocrResult.mRegions.get(i2).mContent;
                    }
                    OCRItem oCRItem2 = oCRItemArr[i2];
                    if (oCRItem2 != null) {
                        String str = ocrResult.mRegions.get(i2).mBoundingBox;
                        Intrinsics.checkNotNullExpressionValue(str, "mBoundingBox");
                        List list = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null);
                        double[] dArr = new double[list.size()];
                        int size2 = list.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            dArr[i3] = Double.parseDouble((String) list.get(i3));
                        }
                        oCRItem2.rect = dArr;
                    }
                }
                oCRResult.items = oCRItemArr;
                String str2 = ocrResult.mText;
                Intrinsics.checkNotNullExpressionValue(str2, "mText");
                return new OcrCompatResult(oCRResult, str2);
            }
        }
        return null;
    }
}
