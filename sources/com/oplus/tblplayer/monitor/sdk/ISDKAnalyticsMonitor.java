package com.oplus.tblplayer.monitor.sdk;

import com.oplus.tbl.exoplayer2.Renderer;
import com.oplus.tbl.exoplayer2.SimpleExoPlayer;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import com.oplus.tbl.exoplayer2.upstream.DataSource;
import com.oplus.tbl.exoplayer2.upstream.DataSpec;
import com.oplus.tbl.exoplayer2.upstream.TransferListener;
import com.oplus.tbl.exoplayer2.video.MediaCodecVideoRenderer;
import com.oplus.tblplayer.ffmpeg.SimpleDecoderVideoRenderer;
import com.oplus.tblplayer.utils.ReflectUtil;

/* loaded from: classes10.dex */
public class ISDKAnalyticsMonitor implements AnalyticsListener, TransferListener {
    public int getDecoderType(SimpleExoPlayer simpleExoPlayer) {
        boolean z;
        if (simpleExoPlayer == null) {
            return 2;
        }
        int rendererCount = simpleExoPlayer.getRendererCount();
        Renderer[] rendererArr = (Renderer[]) ReflectUtil.getField(simpleExoPlayer, Renderer[].class, "renderers");
        if (rendererCount > 0 && rendererArr != null) {
            for (int i = 0; i < rendererCount; i++) {
                Renderer renderer = rendererArr[i];
                if (renderer.getState() >= 1 && renderer.getTrackType() == 2) {
                    try {
                        int i2 = SimpleDecoderVideoRenderer.VIDEO_RENDER_MODE_NONE;
                        z = SimpleDecoderVideoRenderer.class.isInstance(renderer);
                    } catch (ClassNotFoundException unused) {
                        z = false;
                    }
                    if (renderer instanceof MediaCodecVideoRenderer) {
                        return 0;
                    }
                    if (z) {
                        return 1;
                    }
                    return 2;
                }
            }
        }
        return 2;
    }

    @Override // com.oplus.tbl.exoplayer2.upstream.TransferListener
    public void onTransferEnd(DataSource dataSource, DataSpec dataSpec, boolean z) {
    }

    @Override // com.oplus.tbl.exoplayer2.upstream.TransferListener
    public void onTransferInitializing(DataSource dataSource, DataSpec dataSpec, boolean z) {
    }

    @Override // com.oplus.tbl.exoplayer2.upstream.TransferListener
    public void onTransferStart(DataSource dataSource, DataSpec dataSpec, boolean z) {
    }

    @Override // com.oplus.tbl.exoplayer2.upstream.TransferListener
    public void onBytesTransferred(DataSource dataSource, DataSpec dataSpec, boolean z, int i) {
    }
}
