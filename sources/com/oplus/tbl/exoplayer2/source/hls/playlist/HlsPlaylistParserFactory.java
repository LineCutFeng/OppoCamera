package com.oplus.tbl.exoplayer2.source.hls.playlist;

import androidx.annotation.Nullable;
import com.oplus.tbl.exoplayer2.upstream.ParsingLoadable;

/* loaded from: classes11.dex */
public interface HlsPlaylistParserFactory {
    ParsingLoadable.Parser<HlsPlaylist> createPlaylistParser();

    ParsingLoadable.Parser<HlsPlaylist> createPlaylistParser(HlsMasterPlaylist hlsMasterPlaylist, @Nullable HlsMediaPlaylist hlsMediaPlaylist);
}
