package com.oplus.aiunit.travelalbum.detector;

import android.content.Context;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.travelalbum.slot.TravelAlbumInputSlot;
import com.oplus.aiunit.travelalbum.slot.TravelAlbumOutputSlot;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TravelAlbumDetector extends FrameDetector<TravelAlbumInputSlot, TravelAlbumOutputSlot> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TravelAlbumDetector(Context context) {
        super(context, "travel_album");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public int getApiLevel() {
        return 100;
    }

    @Override // com.oplus.aiunit.core.base.AIContext
    public int[] getConfigMemoryPool() {
        return new int[]{512, 512};
    }

    public final String getVersionName() {
        TravelAlbumInputSlot createInputSlot = createInputSlot();
        TravelAlbumOutputSlot createOutputSlot = createOutputSlot();
        createInputSlot.getVersionName();
        process(createInputSlot, createOutputSlot);
        return createOutputSlot.getVersionName();
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public TravelAlbumInputSlot createInputSlot() {
        AILog.i("TravelAlbumDetector", "createInputSlot");
        return new TravelAlbumInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public TravelAlbumOutputSlot createOutputSlot() {
        AILog.i("TravelAlbumDetector", "createOutputSlot");
        return new TravelAlbumOutputSlot(this);
    }
}
