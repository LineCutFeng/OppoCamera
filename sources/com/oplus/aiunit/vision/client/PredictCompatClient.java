package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.detector.picture.PredictDetector;
import com.oplus.aiunit.vision.result.picture.PredictResult;
import com.oplus.aiunit.vision.slot.picture.PredictOutputSlot;
import com.oplus.aiunit.vision.u9n;
import com.oplus.ocrclient.OcrClient;
import com.oplus.ocrclient.f;
import com.oplus.ocrservice.PaddleResult;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PredictCompatClient.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000f\u001a\u00020\bH\u0016J&\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\bH\u0007R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/client/PredictCompatClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "Lcom/oplus/aiunit/vision/slot/picture/PredictOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "compatSupported", "", "ocrClient", "Lcom/oplus/ocrclient/OcrClient;", "getOcrClient", "()Lcom/oplus/ocrclient/OcrClient;", "ocrClient$delegate", "Lkotlin/Lazy;", "checkSupported", "process", "Lcom/oplus/aiunit/vision/result/picture/PredictResult;", "bitmap", "Landroid/graphics/Bitmap;", "isCompat", "useShMem", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class PredictCompatClient extends AIConnector<BitmapInputSlot, PredictOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f2875a;
    public final boolean b;

    /* compiled from: PredictCompatClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/client/PredictCompatClient$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PredictCompatClient(Context context) {
        super(context, new PredictDetector(context), "PredictCompatClient");
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        this.f2875a = LazyKt.lazy(new Function0<OcrClient>(context) { // from class: com.oplus.aiunit.vision.client.PredictCompatClient$ocrClient$2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Context f2876a;

            {
                this.f2876a = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final OcrClient invoke() {
                OcrClient ocrClient = OcrClient.c.f15952a;
                ocrClient.e(this.f2876a);
                int i = 4;
                if (ocrClient.d() != -1) {
                    i = 4 | ocrClient.d();
                }
                ocrClient.g(i);
                return ocrClient;
            }
        });
        if (u9n.b(context) != null) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
    }

    public static /* synthetic */ PredictResult process$default(PredictCompatClient predictCompatClient, Bitmap bitmap, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return predictCompatClient.process(bitmap, z, z2);
    }

    @Override // com.oplus.aiunit.core.AIConnector
    public boolean checkSupported() {
        if (super.checkSupported() || this.b) {
            return true;
        }
        return false;
    }

    @JvmOverloads
    public final PredictResult process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, false, false, 6, null);
    }

    @JvmOverloads
    public final PredictResult process(Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, z, false, 4, null);
    }

    @JvmOverloads
    public final PredictResult process(Bitmap bitmap, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (isSupported()) {
            return (PredictResult) runAction(new AIConnector.Action<PredictResult>(this, bitmap, z2) { // from class: com.oplus.aiunit.vision.client.PredictCompatClient$process$1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ PredictCompatClient f2877a;
                public final /* synthetic */ Bitmap b;
                public final /* synthetic */ boolean c;

                {
                    this.f2877a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public PredictResult failure(ErrorCode errorCode, String str) {
                    return (PredictResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public PredictResult run() {
                    FrameInputSlot createInputSlot = PredictCompatClient.access$getDetector(this.f2877a).createInputSlot();
                    Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                    BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
                    FrameOutputSlot createOutputSlot = PredictCompatClient.access$getDetector(this.f2877a).createOutputSlot();
                    Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                    PredictOutputSlot predictOutputSlot = (PredictOutputSlot) createOutputSlot;
                    if (bitmapInputSlot.setValue(this.b, this.c) != 0) {
                        return null;
                    }
                    PredictCompatClient.access$getDetector(this.f2877a).process(bitmapInputSlot, predictOutputSlot);
                    return predictOutputSlot.getResult();
                }
            });
        }
        if (z && this.b) {
            Object value = this.f2875a.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            OcrClient ocrClient = (OcrClient) value;
            ocrClient.getClass();
            PaddleResult paddleResult = (PaddleResult) ocrClient.b(new f(ocrClient, bitmap), null, "predictBlocking");
            if (paddleResult != null) {
                return new PredictResult(paddleResult.mResultRectF, paddleResult.mImageWidth, paddleResult.mImageHeight);
            }
        }
        return null;
    }
}
