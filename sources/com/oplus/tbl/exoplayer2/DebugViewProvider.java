package com.oplus.tbl.exoplayer2;

import android.view.SurfaceView;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.k85;
import com.oplus.tbl.exoplayer2.util.UnstableApi;

@UnstableApi
/* loaded from: classes11.dex */
public interface DebugViewProvider {
    public static final DebugViewProvider NONE = new k85();

    static /* synthetic */ SurfaceView lambda$static$0(int i, int i2) {
        return null;
    }

    @Nullable
    SurfaceView getDebugPreviewSurfaceView(int i, int i2);
}
