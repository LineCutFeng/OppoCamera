package com.oplus.tbl.exoplayer2.source.smoothstreaming;

import androidx.annotation.Nullable;
import com.oplus.tbl.exoplayer2.source.chunk.ChunkSource;
import com.oplus.tbl.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.oplus.tbl.exoplayer2.trackselection.ExoTrackSelection;
import com.oplus.tbl.exoplayer2.upstream.LoaderErrorThrower;
import com.oplus.tbl.exoplayer2.upstream.TransferListener;

/* loaded from: classes11.dex */
public interface SsChunkSource extends ChunkSource {

    /* loaded from: classes11.dex */
    public interface Factory {
        SsChunkSource createChunkSource(LoaderErrorThrower loaderErrorThrower, SsManifest ssManifest, int i, ExoTrackSelection exoTrackSelection, @Nullable TransferListener transferListener);
    }

    void updateManifest(SsManifest ssManifest);

    void updateTrackSelection(ExoTrackSelection exoTrackSelection);
}
