package com.oplus.aiunit.eraser.detector;

import android.content.Context;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.data.DetectName;
import com.oplus.aiunit.eraser.BuildConfig;
import com.oplus.aiunit.eraser.slot.ImageInteractiveSegmentationOutputSlot;
import com.oplus.aiunit.vision.k75;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImageInteractiveSegDetector extends FrameDetector<FrameInputSlot, ImageInteractiveSegmentationOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImageInteractiveSegDetector(Context context) {
        super(context, DetectName.VISION_IMAGE_INTERACTIVE_SEG);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public FrameInputSlot createInputSlot() {
        return new FrameInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public int getApiLevel() {
        return BuildConfig.API_LEVEL;
    }

    @Override // com.oplus.aiunit.core.base.AIContext
    public int[] getConfigMemoryPool() {
        return new int[]{1024, 1024, ConfigPackage.FRAME_SIZE_4, ConfigPackage.FRAME_SIZE_4, 8192, 8192, 8192, 8192};
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    public void preProcess(FrameInputSlot frameInputSlot, FrameOutputSlot frameOutputSlot, FramePackage framePackage) {
        FrameUnit a2 = k75.a(frameInputSlot, "iSlot", frameOutputSlot, "oSlot", framePackage, "framePackage", 0);
        if (a2 != null && a2.isAutoClean()) {
            FrameUnit applyFrameUnit = applyFrameUnit(a2.getFrameSize());
            applyFrameUnit.setFlag(1);
            applyFrameUnit.setTag("result");
            frameOutputSlot.addFrameUnit(applyFrameUnit);
        }
        super.preProcess(frameInputSlot, frameOutputSlot, framePackage);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public ImageInteractiveSegmentationOutputSlot createOutputSlot() {
        return new ImageInteractiveSegmentationOutputSlot(this);
    }
}
