package com.oplus.aiunit.filllight.detector;

import android.content.Context;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.filllight.client.CloudFillLightClient;
import com.oplus.aiunit.filllight.slot.FillLightInputSlot;
import com.oplus.aiunit.filllight.slot.FillLightOutputSlot;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class FillLightDetector extends FrameDetector<FillLightInputSlot, FillLightOutputSlot> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FillLightDetector(Context context) {
        super(context, CloudFillLightClient.DETECTOR_NAME_KEY);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public int getApiLevel() {
        return 100;
    }

    @Override // com.oplus.aiunit.core.base.AIContext
    public int[] getConfigMemoryPool() {
        return new int[]{1024, 1024, ConfigPackage.FRAME_SIZE_4, ConfigPackage.FRAME_SIZE_4, 8192, 8192};
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public FillLightInputSlot createInputSlot() {
        AILog.i("FillLightDetector", "createInputSlot");
        return new FillLightInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public FillLightOutputSlot createOutputSlot() {
        AILog.i("FillLightDetector", "createOutputSlot");
        return new FillLightOutputSlot(this);
    }
}
