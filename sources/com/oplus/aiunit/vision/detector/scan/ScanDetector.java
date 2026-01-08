package com.oplus.aiunit.vision.detector.scan;

import android.content.Context;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.vision.slot.scan.ScanInputSlot;
import com.oplus.aiunit.vision.slot.scan.ScanOutputSlot;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScanDetector.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \r2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\u0002H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/detector/scan/ScanDetector;", "Lcom/oplus/aiunit/core/base/FrameDetector;", "Lcom/oplus/aiunit/vision/slot/scan/ScanInputSlot;", "Lcom/oplus/aiunit/vision/slot/scan/ScanOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "clearTrack", "", "createInputSlot", "createOutputSlot", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ScanDetector extends FrameDetector<ScanInputSlot, ScanOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final Context f3242a;

    /* compiled from: ScanDetector.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/detector/scan/ScanDetector$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ScanDetector(Context context) {
        super(context, "image_scan_code");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3242a = context;
    }

    public final void clearTrack() {
        ScanInputSlot createInputSlot = createInputSlot();
        ScanOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.clearTrack();
        process(createInputSlot, createOutputSlot);
    }

    public final Context getContext() {
        return this.f3242a;
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public ScanInputSlot createInputSlot() {
        return new ScanInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public ScanOutputSlot createOutputSlot() {
        return new ScanOutputSlot(this);
    }
}
