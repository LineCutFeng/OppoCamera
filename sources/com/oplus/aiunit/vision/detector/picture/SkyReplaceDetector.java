package com.oplus.aiunit.vision.detector.picture;

import android.content.Context;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.vision.k75;
import com.oplus.aiunit.vision.slot.picture.SkyReplaceInputSlot;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SkyReplaceDetector.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0002H\u0016J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH\u0014¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/detector/picture/SkyReplaceDetector;", "Lcom/oplus/aiunit/core/base/FrameDetector;", "Lcom/oplus/aiunit/vision/slot/picture/SkyReplaceInputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createInputSlot", "preProcess", "", "iSlot", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "oSlot", "framePackage", "Lcom/oplus/aiunit/core/FramePackage;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SkyReplaceDetector extends FrameDetector<SkyReplaceInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* compiled from: SkyReplaceDetector.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/detector/picture/SkyReplaceDetector$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SkyReplaceDetector(Context context) {
        super(context, "sky_replace");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    public final void preProcess(FrameInputSlot frameInputSlot, FrameOutputSlot frameOutputSlot, FramePackage framePackage) {
        FrameUnit a2 = k75.a(frameInputSlot, "iSlot", frameOutputSlot, "oSlot", framePackage, "framePackage", 0);
        if (a2 != null && a2.isAutoClean()) {
            FrameUnit applyFrameUnit = applyFrameUnit(a2.getFrameSize());
            applyFrameUnit.setFlag(1);
            frameOutputSlot.addFrameUnit(applyFrameUnit);
        }
        super.preProcess(frameInputSlot, frameOutputSlot, framePackage);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public SkyReplaceInputSlot createInputSlot() {
        return new SkyReplaceInputSlot(this);
    }
}
