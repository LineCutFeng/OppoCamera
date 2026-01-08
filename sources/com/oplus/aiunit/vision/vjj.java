package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.extractor.mp3.Mp3Extractor;
import com.oplus.tbl.exoplayer2.metadata.id3.Id3Decoder;
import com.oplus.tbl.exoplayer2.source.hls.HlsDataSourceFactory;
import com.oplus.tbl.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker;
import com.oplus.tbl.exoplayer2.source.hls.playlist.HlsPlaylistParserFactory;
import com.oplus.tbl.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.oplus.tbl.exoplayer2.upstream.LoadErrorHandlingPolicy;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class vjj implements o35, Id3Decoder.FramePredicate, HlsPlaylistTracker.Factory {
    @Override // com.oplus.tbl.exoplayer2.source.hls.playlist.HlsPlaylistTracker.Factory
    public final HlsPlaylistTracker createTracker(HlsDataSourceFactory hlsDataSourceFactory, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistParserFactory hlsPlaylistParserFactory) {
        return new DefaultHlsPlaylistTracker(hlsDataSourceFactory, loadErrorHandlingPolicy, hlsPlaylistParserFactory);
    }

    @Override // com.oplus.tbl.exoplayer2.metadata.id3.Id3Decoder.FramePredicate
    public final boolean evaluate(int i, int i2, int i3, int i4, int i5) {
        return Mp3Extractor.a(i, i2, i3, i4, i5);
    }

    @Override // com.oplus.aiunit.vision.o35
    public final void onResult(int i) {
        nu0.e.b.i.h = true;
    }
}
