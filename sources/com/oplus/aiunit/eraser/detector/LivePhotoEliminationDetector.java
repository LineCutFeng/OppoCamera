package com.oplus.aiunit.eraser.detector;

import android.content.Context;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.BuildConfig;
import com.oplus.aiunit.eraser.client.LivePhotoEliminationClient;
import com.oplus.aiunit.eraser.slot.LivePhotoEliminationInputSlot;
import com.oplus.aiunit.eraser.slot.LivePhotoEliminationOutputSlot;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LivePhotoEliminationDetector extends FrameDetector<LivePhotoEliminationInputSlot, LivePhotoEliminationOutputSlot> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public LivePhotoEliminationDetector(Context context) {
        super(context, LivePhotoEliminationClient.DETECTOR_NAME_KEY);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public int getApiLevel() {
        return BuildConfig.API_LEVEL;
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public LivePhotoEliminationInputSlot createInputSlot() {
        AILog.i("LivePhotoEliminationDetector", "createInputSlot");
        return new LivePhotoEliminationInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public LivePhotoEliminationOutputSlot createOutputSlot() {
        AILog.i("LivePhotoEliminationDetector", "createOutputSlot");
        return new LivePhotoEliminationOutputSlot(this);
    }
}
