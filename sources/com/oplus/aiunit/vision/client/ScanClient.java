package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.protocol.common.ImageFormat;
import com.oplus.aiunit.vision.a;
import com.oplus.aiunit.vision.detector.scan.ScanDetector;
import com.oplus.aiunit.vision.result.scan.ScanResult;
import com.oplus.aiunit.vision.slot.scan.ScanInputSlot;
import com.oplus.aiunit.vision.slot.scan.ScanOutputSlot;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScanClient.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J6\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/client/ScanClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot;", "Lcom/oplus/aiunit/vision/slot/scan/ScanOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "scanTrack", "Lcom/oplus/aiunit/vision/scan/ScanTrack;", "clearTrack", "", "process", "Lcom/oplus/aiunit/vision/result/scan/ScanResult;", "bitmap", "Landroid/graphics/Bitmap;", "options", "Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot$ScanOptions;", "bytes", "", "width", "", "height", "format", "Lcom/oplus/aiunit/core/protocol/common/ImageFormat;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ScanClient extends AIConnector<ScanInputSlot, ScanOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final a f2878a = new a();

    /* compiled from: ScanClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/client/ScanClient$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ScanClient(Context context) {
        super(context, new ScanDetector(context), "ScanClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ ScanResult process$default(ScanClient scanClient, Bitmap bitmap, ScanInputSlot.ScanOptions scanOptions, int i, Object obj) {
        if ((i & 2) != 0) {
            scanOptions = null;
        }
        return scanClient.process(bitmap, scanOptions);
    }

    public final void clearTrack() {
        runAction(new AIConnector.Action<Unit>(this) { // from class: com.oplus.aiunit.vision.client.ScanClient$clearTrack$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ScanClient f2879a;

            {
                this.f2879a = r1;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Unit failure(ErrorCode errorCode, String str) {
                return (Unit) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public void run() {
                FrameDetector access$getDetector = ScanClient.access$getDetector(this.f2879a);
                ScanDetector scanDetector = access$getDetector instanceof ScanDetector ? (ScanDetector) access$getDetector : null;
                if (scanDetector != null) {
                    scanDetector.clearTrack();
                }
            }
        });
    }

    @JvmOverloads
    public final ScanResult process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, null, 2, null);
    }

    public static /* synthetic */ ScanResult process$default(ScanClient scanClient, byte[] bArr, int i, int i2, ImageFormat imageFormat, ScanInputSlot.ScanOptions scanOptions, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            scanOptions = null;
        }
        return scanClient.process(bArr, i, i2, imageFormat, scanOptions);
    }

    @JvmOverloads
    public final ScanResult process(byte[] bArr, int i, int i2, ImageFormat imageFormat) {
        Intrinsics.checkNotNullParameter(bArr, "bytes");
        Intrinsics.checkNotNullParameter(imageFormat, "format");
        return process$default(this, bArr, i, i2, imageFormat, null, 16, null);
    }

    @JvmOverloads
    public final ScanResult process(Bitmap bitmap, ScanInputSlot.ScanOptions scanOptions) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (ScanResult) runAction(new AIConnector.Action<ScanResult>(this, bitmap, scanOptions) { // from class: com.oplus.aiunit.vision.client.ScanClient$process$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ScanClient f2880a;
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ ScanInputSlot.ScanOptions c;

            {
                this.f2880a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public ScanResult failure(ErrorCode errorCode, String str) {
                return (ScanResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public ScanResult run() {
                FrameInputSlot createInputSlot = ScanClient.access$getDetector(this.f2880a).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                ScanInputSlot scanInputSlot = (ScanInputSlot) createInputSlot;
                FrameOutputSlot createOutputSlot = ScanClient.access$getDetector(this.f2880a).createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                ScanOutputSlot scanOutputSlot = (ScanOutputSlot) createOutputSlot;
                scanInputSlot.setValue(this.b, this.c);
                ScanClient.access$getDetector(this.f2880a).process(scanInputSlot, scanOutputSlot);
                return scanOutputSlot.getResult();
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, com.oplus.aiunit.vision.result.scan.ScanResult] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.result.scan.ScanResult process(byte[] r20, int r21, int r22, com.oplus.aiunit.core.protocol.common.ImageFormat r23, com.oplus.aiunit.vision.slot.scan.ScanInputSlot.ScanOptions r24) {
        /*
        // Method dump skipped, instructions count: 270
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.client.ScanClient.process(byte[], int, int, com.oplus.aiunit.core.protocol.common.ImageFormat, com.oplus.aiunit.vision.slot.scan.ScanInputSlot$ScanOptions):com.oplus.aiunit.vision.result.scan.ScanResult");
    }
}
