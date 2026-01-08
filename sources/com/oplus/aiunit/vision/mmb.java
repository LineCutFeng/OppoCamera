package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.Bundleable;
import androidx.media3.session.LibraryResult;
import androidx.media3.session.SessionCommands;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.extractor.ExtractorInput;
import com.oplus.tbl.exoplayer2.source.hls.HlsExtractorFactory;
import com.oplus.tbl.exoplayer2.source.hls.HlsMediaChunkExtractor;
import com.oplus.tbl.exoplayer2.source.hls.MediaParserHlsMediaChunkExtractor;
import com.oplus.tbl.exoplayer2.util.TimestampAdjuster;
import java.util.List;
import java.util.Map;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class mmb implements Bundleable.Creator, HlsExtractorFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7234a;

    public /* synthetic */ mmb(int i) {
        this.f7234a = i;
    }

    @Override // com.oplus.tbl.exoplayer2.source.hls.HlsExtractorFactory
    public final HlsMediaChunkExtractor createExtractor(Uri uri, Format format, List list, TimestampAdjuster timestampAdjuster, Map map, ExtractorInput extractorInput) {
        return MediaParserHlsMediaChunkExtractor.a(uri, format, list, timestampAdjuster, map, extractorInput);
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.f7234a) {
            case 0:
                return LibraryResult.a(bundle);
            default:
                return SessionCommands.lambda$static$0(bundle);
        }
    }
}
