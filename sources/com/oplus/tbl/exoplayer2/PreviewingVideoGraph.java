package com.oplus.tbl.exoplayer2;

import android.content.Context;
import com.oplus.tbl.exoplayer2.VideoGraph;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import java.util.List;
import java.util.concurrent.Executor;

@UnstableApi
/* loaded from: classes11.dex */
public interface PreviewingVideoGraph extends VideoGraph {

    /* loaded from: classes11.dex */
    public interface Factory {
        PreviewingVideoGraph create(Context context, ColorInfo colorInfo, ColorInfo colorInfo2, DebugViewProvider debugViewProvider, VideoGraph.Listener listener, Executor executor, List<Effect> list, long j);
    }

    void renderOutputFrame(long j);
}
