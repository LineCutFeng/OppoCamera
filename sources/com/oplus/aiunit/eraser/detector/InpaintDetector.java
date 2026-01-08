package com.oplus.aiunit.eraser.detector;

import android.content.Context;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.BuildConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class InpaintDetector extends FrameDetector<BitmapInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public int f1682a = -1;

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public InpaintDetector(Context context) {
        super(context, "aigc_sdinpainting");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public BitmapInputSlot createInputSlot() {
        return new BitmapInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public int getApiLevel() {
        return BuildConfig.API_LEVEL;
    }

    @Override // com.oplus.aiunit.core.base.AIContext
    public int[] getConfigMemoryPool() {
        if (getRunType() == 1) {
            return new int[]{1024, 1024, ConfigPackage.FRAME_SIZE_4, ConfigPackage.FRAME_SIZE_4, 8192, 8192};
        }
        return new int[]{1024, 1024, ConfigPackage.FRAME_SIZE_4, ConfigPackage.FRAME_SIZE_4, 8192, 8192, 8192};
    }

    public final int getRunType() {
        if (this.f1682a == -1) {
            this.f1682a = getUnstableRunningType();
        }
        int i = this.f1682a;
        AILog.d("InpaintDetector", "runType = " + i);
        return this.f1682a;
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    public void preProcess(FrameInputSlot frameInputSlot, FrameOutputSlot frameOutputSlot, FramePackage framePackage) {
        FrameUnit frameUnit;
        Intrinsics.checkNotNullParameter(frameInputSlot, "iSlot");
        Intrinsics.checkNotNullParameter(frameOutputSlot, "oSlot");
        if (getRunType() == 0 && (frameUnit = frameInputSlot.getFrameUnit(0)) != null && frameUnit.isAutoClean()) {
            FrameUnit applyFrameUnit = applyFrameUnit(frameUnit.getFrameSize());
            applyFrameUnit.setFlag(1);
            applyFrameUnit.setTag("inter_result");
            frameOutputSlot.addFrameUnit(applyFrameUnit);
            FrameUnit applyFrameUnit2 = applyFrameUnit(frameUnit.getFrameSize());
            applyFrameUnit2.setFlag(1);
            applyFrameUnit2.setTag("result");
            frameOutputSlot.addFrameUnit(applyFrameUnit2);
        }
        super.preProcess(frameInputSlot, frameOutputSlot, framePackage);
    }

    public final void release() {
        this.f1682a = -1;
    }

    public final void setRunType(int i) {
        this.f1682a = i;
    }
}
