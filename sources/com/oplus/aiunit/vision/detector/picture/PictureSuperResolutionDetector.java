package com.oplus.aiunit.vision.detector.picture;

import android.content.Context;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.vision.k75;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PictureSuperResolutionDetector.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0014¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/detector/picture/PictureSuperResolutionDetector;", "Lcom/oplus/aiunit/core/base/FrameDetector;", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "preProcess", "", "iSlot", "oSlot", "framePackage", "Lcom/oplus/aiunit/core/FramePackage;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class PictureSuperResolutionDetector extends FrameDetector<FrameInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* compiled from: PictureSuperResolutionDetector.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/detector/picture/PictureSuperResolutionDetector$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PictureSuperResolutionDetector(Context context) {
        super(context, "picture_super_resolution");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    public final void preProcess(FrameInputSlot frameInputSlot, FrameOutputSlot frameOutputSlot, FramePackage framePackage) {
        FrameUnit a2 = k75.a(frameInputSlot, "iSlot", frameOutputSlot, "oSlot", framePackage, "framePackage", 0);
        if (a2 != null && a2.isAutoClean()) {
            FrameUnit applyFrameUnit = applyFrameUnit(a2.getFrameSize() * 4);
            applyFrameUnit.setFlag(1);
            applyFrameUnit.setTag("sr_result");
            frameOutputSlot.addFrameUnit(applyFrameUnit);
        }
        super.preProcess(frameInputSlot, frameOutputSlot, framePackage);
    }
}
