package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.drm.ExoMediaDrm;
import com.oplus.tbl.exoplayer2.drm.FrameworkMediaDrm;
import java.util.UUID;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class wb8 implements ExoMediaDrm.Provider {
    @Override // com.oplus.tbl.exoplayer2.drm.ExoMediaDrm.Provider
    public final ExoMediaDrm acquireExoMediaDrm(UUID uuid) {
        return FrameworkMediaDrm.lambda$static$0(uuid);
    }
}
