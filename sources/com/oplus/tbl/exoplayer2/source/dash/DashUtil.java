package com.oplus.tbl.exoplayer2.source.dash;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.extractor.ChunkIndex;
import com.oplus.tbl.exoplayer2.extractor.Extractor;
import com.oplus.tbl.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.oplus.tbl.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.oplus.tbl.exoplayer2.source.chunk.BundledChunkExtractor;
import com.oplus.tbl.exoplayer2.source.chunk.ChunkExtractor;
import com.oplus.tbl.exoplayer2.source.chunk.InitializationChunk;
import com.oplus.tbl.exoplayer2.source.dash.manifest.DashManifest;
import com.oplus.tbl.exoplayer2.source.dash.manifest.DashManifestParser;
import com.oplus.tbl.exoplayer2.source.dash.manifest.Period;
import com.oplus.tbl.exoplayer2.source.dash.manifest.RangedUri;
import com.oplus.tbl.exoplayer2.source.dash.manifest.Representation;
import com.oplus.tbl.exoplayer2.upstream.DataSource;
import com.oplus.tbl.exoplayer2.upstream.DataSpec;
import com.oplus.tbl.exoplayer2.upstream.ParsingLoadable;
import com.oplus.tbl.exoplayer2.util.Assertions;
import java.util.List;

/* loaded from: classes11.dex */
public final class DashUtil {
    private DashUtil() {
    }

    public static DataSpec buildDataSpec(Representation representation, RangedUri rangedUri, int i) {
        return new DataSpec.Builder().setUri(rangedUri.resolveUri(representation.baseUrl)).setPosition(rangedUri.start).setLength(rangedUri.length).setKey(representation.getCacheKey()).setFlags(i).build();
    }

    @Nullable
    private static Representation getFirstRepresentation(Period period, int i) {
        int adaptationSetIndex = period.getAdaptationSetIndex(i);
        if (adaptationSetIndex == -1) {
            return null;
        }
        List<Representation> list = period.adaptationSets.get(adaptationSetIndex).representations;
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* JADX INFO: finally extract failed */
    @Nullable
    public static ChunkIndex loadChunkIndex(DataSource dataSource, int i, Representation representation) {
        if (representation.getInitializationUri() == null) {
            return null;
        }
        ChunkExtractor newChunkExtractor = newChunkExtractor(i, representation.format);
        try {
            loadInitializationData(newChunkExtractor, dataSource, representation, true);
            newChunkExtractor.release();
            return newChunkExtractor.getChunkIndex();
        } catch (Throwable th) {
            newChunkExtractor.release();
            throw th;
        }
    }

    @Nullable
    public static Format loadFormatWithDrmInitData(DataSource dataSource, Period period) {
        int i = 2;
        Representation firstRepresentation = getFirstRepresentation(period, 2);
        if (firstRepresentation == null) {
            i = 1;
            firstRepresentation = getFirstRepresentation(period, 1);
            if (firstRepresentation == null) {
                return null;
            }
        }
        Format format = firstRepresentation.format;
        Format loadSampleFormat = loadSampleFormat(dataSource, i, firstRepresentation);
        if (loadSampleFormat == null) {
            return format;
        }
        return loadSampleFormat.withManifestFormatInfo(format);
    }

    private static void loadInitializationData(ChunkExtractor chunkExtractor, DataSource dataSource, Representation representation, boolean z) {
        RangedUri rangedUri = (RangedUri) Assertions.checkNotNull(representation.getInitializationUri());
        if (z) {
            RangedUri indexUri = representation.getIndexUri();
            if (indexUri != null) {
                RangedUri attemptMerge = rangedUri.attemptMerge(indexUri, representation.baseUrl);
                if (attemptMerge == null) {
                    loadInitializationData(dataSource, representation, chunkExtractor, rangedUri);
                    rangedUri = indexUri;
                } else {
                    rangedUri = attemptMerge;
                }
            } else {
                return;
            }
        }
        loadInitializationData(dataSource, representation, chunkExtractor, rangedUri);
    }

    public static DashManifest loadManifest(DataSource dataSource, Uri uri) {
        return (DashManifest) ParsingLoadable.load(dataSource, new DashManifestParser(), uri, 4);
    }

    /* JADX INFO: finally extract failed */
    @Nullable
    public static Format loadSampleFormat(DataSource dataSource, int i, Representation representation) {
        if (representation.getInitializationUri() == null) {
            return null;
        }
        ChunkExtractor newChunkExtractor = newChunkExtractor(i, representation.format);
        try {
            loadInitializationData(newChunkExtractor, dataSource, representation, false);
            newChunkExtractor.release();
            return ((Format[]) Assertions.checkStateNotNull(newChunkExtractor.getSampleFormats()))[0];
        } catch (Throwable th) {
            newChunkExtractor.release();
            throw th;
        }
    }

    private static ChunkExtractor newChunkExtractor(int i, Format format) {
        boolean z;
        Extractor extractor;
        String str = format.containerMimeType;
        if (str == null || (!str.startsWith("video/webm") && !str.startsWith("audio/webm"))) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            extractor = new MatroskaExtractor();
        } else {
            extractor = new FragmentedMp4Extractor();
        }
        return new BundledChunkExtractor(extractor, i, format);
    }

    private static void loadInitializationData(DataSource dataSource, Representation representation, ChunkExtractor chunkExtractor, RangedUri rangedUri) {
        new InitializationChunk(dataSource, buildDataSpec(representation, rangedUri, 0), representation.format, 0, null, chunkExtractor).load();
    }
}
