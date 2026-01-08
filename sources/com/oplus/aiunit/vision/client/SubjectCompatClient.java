package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.detector.picture.SubjectDetector;
import com.oplus.aiunit.vision.result.classify.SubjectResult;
import com.oplus.aiunit.vision.slot.picture.SubjectOutputSlot;
import com.oplus.aiunit.vision.u9n;
import com.oplus.ocrclient.OcrClient;
import com.oplus.ocrclient.e;
import com.oplus.ocrservice.DetResult;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SubjectCompatClient.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000f\u001a\u00020\bH\u0016J&\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\bH\u0007R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/client/SubjectCompatClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "Lcom/oplus/aiunit/vision/slot/picture/SubjectOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "compatSupported", "", "ocrClient", "Lcom/oplus/ocrclient/OcrClient;", "getOcrClient", "()Lcom/oplus/ocrclient/OcrClient;", "ocrClient$delegate", "Lkotlin/Lazy;", "checkSupported", "process", "Lcom/oplus/aiunit/vision/result/classify/SubjectResult;", "bitmap", "Landroid/graphics/Bitmap;", "isCompat", "useShMem", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SubjectCompatClient extends AIConnector<BitmapInputSlot, SubjectOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f2882a;
    public final boolean b;

    /* compiled from: SubjectCompatClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/client/SubjectCompatClient$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SubjectCompatClient(Context context) {
        super(context, new SubjectDetector(context), "SubjectCompatClient");
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        this.f2882a = LazyKt.lazy(new Function0<OcrClient>(context) { // from class: com.oplus.aiunit.vision.client.SubjectCompatClient$ocrClient$2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Context f2883a;

            {
                this.f2883a = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final OcrClient invoke() {
                OcrClient ocrClient = OcrClient.c.f15952a;
                ocrClient.e(this.f2883a);
                int i = 8;
                if (ocrClient.d() != -1) {
                    i = 8 | ocrClient.d();
                }
                ocrClient.g(i);
                return ocrClient;
            }
        });
        Intrinsics.checkNotNullParameter(context, "context");
        String b = u9n.b(context);
        if (b == null) {
            z = false;
        } else {
            z = Boolean.parseBoolean(u9n.c(context, b, "supportDetObject"));
        }
        this.b = z;
    }

    public static /* synthetic */ SubjectResult process$default(SubjectCompatClient subjectCompatClient, Bitmap bitmap, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return subjectCompatClient.process(bitmap, z, z2);
    }

    @Override // com.oplus.aiunit.core.AIConnector
    public boolean checkSupported() {
        if (super.checkSupported() || this.b) {
            return true;
        }
        return false;
    }

    @JvmOverloads
    public final SubjectResult process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, false, false, 6, null);
    }

    @JvmOverloads
    public final SubjectResult process(Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, z, false, 4, null);
    }

    @JvmOverloads
    public final SubjectResult process(Bitmap bitmap, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (isSupported()) {
            return (SubjectResult) runAction(new AIConnector.Action<SubjectResult>(this, bitmap, z2) { // from class: com.oplus.aiunit.vision.client.SubjectCompatClient$process$1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ SubjectCompatClient f2884a;
                public final /* synthetic */ Bitmap b;
                public final /* synthetic */ boolean c;

                {
                    this.f2884a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public SubjectResult failure(ErrorCode errorCode, String str) {
                    return (SubjectResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public SubjectResult run() {
                    FrameInputSlot createInputSlot = SubjectCompatClient.access$getDetector(this.f2884a).createInputSlot();
                    Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                    BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
                    FrameOutputSlot createOutputSlot = SubjectCompatClient.access$getDetector(this.f2884a).createOutputSlot();
                    Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                    SubjectOutputSlot subjectOutputSlot = (SubjectOutputSlot) createOutputSlot;
                    if (bitmapInputSlot.setValue(this.b, this.c) != 0) {
                        return null;
                    }
                    SubjectCompatClient.access$getDetector(this.f2884a).process(bitmapInputSlot, subjectOutputSlot);
                    return subjectOutputSlot.getResult();
                }
            });
        }
        if (z && this.b) {
            Object value = this.f2882a.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            OcrClient ocrClient = (OcrClient) value;
            ocrClient.getClass();
            DetResult detResult = (DetResult) ocrClient.b(new e(bitmap), null, "predictBlocking");
            if (detResult != null) {
                return new SubjectResult(detResult.getmObjectCls(), detResult.getmConf(), detResult.getmLeft(), detResult.getmTop(), detResult.getmRight(), detResult.getmBottom(), detResult.getmImageWidth(), detResult.getmImageHeight(), detResult.getmCls(), detResult.getmArea(), detResult.getmCenterness(), detResult.ismIsMajor());
            }
        }
        return null;
    }
}
