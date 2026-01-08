package com.oplus.tblplayer.ffmpeg;

import android.net.Uri;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.common.collect.ImmutableList;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.pt7;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import com.oplus.tbl.exoplayer2.ColorInfo;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.extractor.Extractor;
import com.oplus.tbl.exoplayer2.extractor.ExtractorInput;
import com.oplus.tbl.exoplayer2.extractor.ExtractorOutput;
import com.oplus.tbl.exoplayer2.extractor.ExtractorsFactory;
import com.oplus.tbl.exoplayer2.extractor.PositionHolder;
import com.oplus.tbl.exoplayer2.extractor.SeekMap;
import com.oplus.tbl.exoplayer2.extractor.SeekPoint;
import com.oplus.tbl.exoplayer2.extractor.TrackOutput;
import com.oplus.tbl.exoplayer2.util.MimeTypes;
import com.oplus.tbl.exoplayer2.util.NalUnitUtil;
import com.oplus.tbl.exoplayer2.util.ParsableByteArray;
import com.oplus.tblplayer.Constants;
import com.oplus.tblplayer.utils.FormatUtil;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class FfmpegExtractor implements Extractor {
    private static final long AUDIO_MAX_PTS_GAP = 13000000;
    private static final int AUDIO_PTS_ERR = 1;
    private static final long AUDIO_PTS_MAX_UP_JUMP_COUNT = 4;
    private static final int MAX_AUDIO_WAV_DURATION = 30000;
    private static final long MAX_PTS_GAP = 8000000;
    private static final int MIN_AUDIO_BITRATE = 10000;
    private static final int PTS_OK = 0;
    private static final long SEARCH_LENGTH = 131072;
    private static final int STATE_READING_FRAME_DATA = 2;
    private static final int STATE_READING_HEADER = 1;
    public static final String TAG = "FfmpegExtractor";
    private static final int VIDEO_PTS_DOWN_JUMP = 3;
    private static final int VIDEO_PTS_MAX_UP_JUMP_TIMES = 100;
    private static final int VIDEO_PTS_UP_JUMP = 2;
    private long audioPtsUpJumpCount;
    private long durationUs;
    private ExtractorOutput extractorOutput;
    private FfmpegParserJni ffmpegParserJni;
    private final int flags;
    private long lastAudioTimeUs;
    private long lastVideoFrameDuration;
    private long lastVideoTimeUs;
    private boolean mEnableSubtitleFlags;
    private MatroskaSubtitle mMatroskaSubtitle;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private boolean needRecalculateDuration;
    private boolean needReselectExtractor;
    private boolean pendingExtractorSeek;
    private FfmpegSeekMap seekMap;
    private int state;
    private final SparseArray<Track> tracks;
    private boolean upstreamKeyframeRequired;
    private final ParsableByteArray vorbisNumPageSamples;
    public static final ExtractorsFactory FACTORY = new pt7();
    private static int videoUpJumpTimes = 0;

    /* loaded from: classes10.dex */
    public static class FfmpegSeekMap implements SeekMap {
        private long durationUs;
        private FfmpegParserJni ffmpegParserJni;
        private long position = 0;

        public FfmpegSeekMap(long j, FfmpegParserJni ffmpegParserJni) {
            this.durationUs = j;
            this.ffmpegParserJni = ffmpegParserJni;
        }

        @Override // com.oplus.tbl.exoplayer2.extractor.SeekMap
        public long getDurationUs() {
            return this.durationUs;
        }

        @Override // com.oplus.tbl.exoplayer2.extractor.SeekMap
        @NonNull
        public SeekMap.SeekPoints getSeekPoints(long j) {
            SeekMap.SeekPoints seekPoints = this.ffmpegParserJni.getSeekPoints(j);
            if (seekPoints == null) {
                return new SeekMap.SeekPoints(new SeekPoint(j, this.position));
            }
            return seekPoints;
        }

        @Override // com.oplus.tbl.exoplayer2.extractor.SeekMap
        public boolean isSeekable() {
            return this.ffmpegParserJni.isSeekable();
        }

        public void setCurrentPosition(long j) {
            this.position = j;
        }
    }

    public FfmpegExtractor() {
        this(0, false);
    }

    private void createBcapMetaDataTrack(int i, String str) {
        ExtractorOutput extractorOutput = this.extractorOutput;
        if (extractorOutput != null && this.tracks != null) {
            TrackOutput track = extractorOutput.track(i, 5);
            this.tracks.put(i, new Track(i, 5, str, track));
            track.format(new Format.Builder().setId(i).setSampleMimeType(str).build());
        }
    }

    private static boolean isBcapMetaDataTrack(String str) {
        if (str == null || !str.toLowerCase().contains("mett")) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Extractor[] lambda$static$0() {
        return new Extractor[]{new FfmpegExtractor()};
    }

    private int maybeReadTrackInfoForBcap(String str, int i) {
        Uri uri;
        String mimeTypeWithMediaExtractor;
        if ((this.flags & 1) == 0 || (uri = this.ffmpegParserJni.getUri()) == null || uri.equals(Uri.EMPTY)) {
            return 0;
        }
        if (str.equals(Constants.BCP_VIDEO_CONTAINER_MIME)) {
            for (int i2 = 0; i2 < i; i2++) {
                if (this.ffmpegParserJni.getTrackType(i2) == -1 && !this.ffmpegParserJni.isCoverTrack(i2) && isBcapMetaDataTrack(this.ffmpegParserJni.getTrackCodecTag(i2)) && (mimeTypeWithMediaExtractor = FormatUtil.getMimeTypeWithMediaExtractor(uri, i2)) != null) {
                    if (mimeTypeWithMediaExtractor.contains(Constants.APPLICATION_BCP1) || mimeTypeWithMediaExtractor.contains(Constants.APPLICATION_BCP2)) {
                        createBcapMetaDataTrack(i2, mimeTypeWithMediaExtractor);
                        return 2;
                    } else if (mimeTypeWithMediaExtractor.contains(Constants.APPLICATION_BINAURAL)) {
                        return 1;
                    }
                }
            }
            String mimeTypeWithMediaRetriever = FormatUtil.getMimeTypeWithMediaRetriever(uri);
            if (mimeTypeWithMediaRetriever != null && mimeTypeWithMediaRetriever.contains("binaural")) {
                return 1;
            }
        }
        return 0;
    }

    private int processErrPts(long j, long j2, Track track) {
        int i;
        if (this.tracks.size() > 2) {
            return 0;
        }
        if (track.getType() == 1) {
            long j3 = this.lastAudioTimeUs;
            if (j3 != -9223372036854775807L) {
                if (j <= j3) {
                    StringBuilder a2 = gq.a("Ffmpeg extractor will drop rollback audio frame. current: ", j, ", last: ");
                    a2.append(this.lastAudioTimeUs);
                    FfmpegUtil.d("FfmpegExtractor", a2.toString());
                    this.audioPtsUpJumpCount = 0;
                    return 1;
                } else if (j >= j3 + AUDIO_MAX_PTS_GAP && this.audioPtsUpJumpCount <= 4) {
                    StringBuilder a3 = gq.a("Ffmpeg extractor will drop pts up jump audio frame. current: ", j, ", last: ");
                    a3.append(this.lastAudioTimeUs);
                    FfmpegUtil.d("FfmpegExtractor", a3.toString());
                    this.audioPtsUpJumpCount++;
                    return 1;
                }
            }
            this.audioPtsUpJumpCount = 0;
            this.lastAudioTimeUs = j;
            return 0;
        } else if (track.getType() != 2) {
            return 0;
        } else {
            long j4 = this.lastVideoTimeUs;
            if (j4 == -9223372036854775807L || j4 <= 0 || j <= 0) {
                i = 0;
            } else if (j > j4 + 8000000 && this.lastVideoFrameDuration < 8000000) {
                StringBuilder a4 = gq.a("Ffmpeg extractor will fix incorrect video up jump frame. current: ", j, ", last: ");
                a4.append(this.lastVideoTimeUs);
                FfmpegUtil.e("FfmpegExtractor", a4.toString());
                videoUpJumpTimes++;
                this.lastVideoFrameDuration = j2;
                return 2;
            } else if (j < j4 - 8000000) {
                StringBuilder a5 = gq.a("Ffmpeg extractor will fix incorrect video down jump frame. current: ", j, ", last: ");
                a5.append(this.lastVideoTimeUs);
                FfmpegUtil.e("FfmpegExtractor", a5.toString());
                this.lastVideoFrameDuration = j2;
                return 3;
            } else {
                i = 0;
                videoUpJumpTimes = 0;
            }
            this.lastVideoTimeUs = j;
            this.lastVideoFrameDuration = j2;
            return i;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00bd, code lost:
        if (r22.ffmpegParserJni.getContainerMime().toLowerCase().contains("webm") != false) goto L_0x00bf;
     */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00e2 A[Catch: ArrayIndexOutOfBoundsException | IllegalStateException -> 0x0113, TryCatch #3 {ArrayIndexOutOfBoundsException | IllegalStateException -> 0x0113, blocks: (B:38:0x00cd, B:42:0x00dc, B:44:0x00e2, B:46:0x00e8, B:48:0x00f2, B:49:0x00fd, B:51:0x0102), top: B:69:0x00cd }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00e8 A[Catch: ArrayIndexOutOfBoundsException | IllegalStateException -> 0x0113, TryCatch #3 {ArrayIndexOutOfBoundsException | IllegalStateException -> 0x0113, blocks: (B:38:0x00cd, B:42:0x00dc, B:44:0x00e2, B:46:0x00e8, B:48:0x00f2, B:49:0x00fd, B:51:0x0102), top: B:69:0x00cd }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0100  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean readSampleData(byte[] r23) {
        /*
        // Method dump skipped, instructions count: 310
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tblplayer.ffmpeg.FfmpegExtractor.readSampleData(byte[]):boolean");
    }

    private boolean readStreamInfo() {
        String str;
        String str2;
        int i;
        int i2;
        String str3;
        String str4;
        int i3;
        String str5;
        String str6;
        String str7;
        int trackType;
        boolean z;
        int i4;
        int i5;
        int i6;
        String str8;
        ImmutableList immutableList;
        boolean z2;
        boolean z3;
        ColorInfo colorInfo;
        String str9;
        String str10;
        Format format;
        String str11;
        int i7;
        HashMap<String, String> fileMetadata;
        String dolbyVisionCodecs;
        String containerMime = this.ffmpegParserJni.getContainerMime();
        int trackCount = this.ffmpegParserJni.getTrackCount();
        long duration = this.ffmpegParserJni.getDuration();
        this.durationUs = duration;
        if (duration < -9223372036854775807L) {
            this.durationUs = -9223372036854775807L;
        }
        int maybeReadTrackInfoForBcap = maybeReadTrackInfoForBcap(containerMime, trackCount);
        boolean z4 = this.needReselectExtractor;
        String str12 = "APV1";
        String str13 = Constants.VIDEO_NONE;
        String str14 = "major_brand";
        boolean z5 = true;
        if (!z4) {
            int i8 = 0;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = false;
            boolean z10 = false;
            boolean z11 = false;
            while (i8 < trackCount) {
                String trackMime = this.ffmpegParserJni.getTrackMime(i8);
                if ((trackMime == null || !trackMime.contains(str13) || (this.ffmpegParserJni.getTrackCodecTag(i8) != null && this.ffmpegParserJni.getTrackCodecTag(i8).toUpperCase().contains(str12))) && !this.ffmpegParserJni.isCoverTrack(i8)) {
                    if (this.ffmpegParserJni.getTrackCodecTag(i8) != null) {
                        str11 = str12;
                        if (this.ffmpegParserJni.getTrackCodecTag(i8).toUpperCase().contains("AC-4")) {
                            FfmpegUtil.d("FfmpegExtractor", "Ffmpeg extractor readStreamInfo: AC-4 codec_tag");
                            this.needReselectExtractor = z5;
                            return false;
                        }
                    } else {
                        str11 = str12;
                    }
                    int trackType2 = this.ffmpegParserJni.getTrackType(i8);
                    if (trackType2 == -1 && this.ffmpegParserJni.getTrackMime(i8) != null) {
                        if (this.ffmpegParserJni.getTrackMime(i8).contains("unknown/bin-data")) {
                            i7 = 2;
                            z6 = true;
                            if (!(trackType2 != i7 || this.ffmpegParserJni.getTrackCodecTag(i8) == null)) {
                                fileMetadata = this.ffmpegParserJni.getFileMetadata();
                                if (fileMetadata != null && fileMetadata.containsKey(str14) && "qt  ".equals(fileMetadata.get(str14))) {
                                    z10 = true;
                                }
                                dolbyVisionCodecs = this.ffmpegParserJni.getDolbyVisionCodecs(i8);
                                if (dolbyVisionCodecs != null && !dolbyVisionCodecs.contains(Constants.DOLBY_VISION_CODECS_PROFILE_12)) {
                                    z11 = true;
                                }
                            }
                        } else {
                            z5 = true;
                        }
                    }
                    if (trackType2 == z5) {
                        String trackMime2 = this.ffmpegParserJni.getTrackMime(i8);
                        if (trackMime2 != null) {
                            long trackBitrate = this.ffmpegParserJni.getTrackBitrate(i8);
                            if (!trackMime2.contains("audio/mp4a-latm") || trackBitrate <= 0 || trackBitrate >= SDKConfig.CWR_TIME) {
                                z7 = true;
                            } else {
                                z7 = true;
                                z9 = true;
                            }
                        }
                        i7 = 2;
                    } else {
                        i7 = 2;
                        if (trackType2 == 2) {
                            z8 = true;
                        }
                    }
                    if (trackType2 != i7) {
                        fileMetadata = this.ffmpegParserJni.getFileMetadata();
                        if (fileMetadata != null) {
                            z10 = true;
                        }
                        dolbyVisionCodecs = this.ffmpegParserJni.getDolbyVisionCodecs(i8);
                        if (dolbyVisionCodecs != null) {
                            z11 = true;
                        }
                    }
                } else {
                    str11 = str12;
                }
                i8++;
                z5 = true;
                containerMime = containerMime;
                str12 = str11;
            }
            str2 = containerMime;
            str = str12;
            if (!z6 || z7) {
                i = 0;
                if (z9 && !z8) {
                    this.needRecalculateDuration = true;
                }
                if (maybeReadTrackInfoForBcap == 2) {
                    this.needReselectExtractor = true;
                    return false;
                } else if (z10 && z11) {
                    this.needReselectExtractor = true;
                    return false;
                }
            } else {
                this.needReselectExtractor = true;
                return false;
            }
        } else {
            str2 = containerMime;
            str = str12;
            i = 0;
        }
        int i9 = i;
        while (i < trackCount) {
            String trackMime3 = this.ffmpegParserJni.getTrackMime(i);
            if (trackMime3 == null || !trackMime3.contains(str13)) {
                str7 = str;
            } else {
                if (this.ffmpegParserJni.getTrackCodecTag(i) != null) {
                    str7 = str;
                    if (this.ffmpegParserJni.getTrackCodecTag(i).toUpperCase().contains(str7)) {
                        trackMime3 = MimeTypes.VIDEO_APV;
                    }
                } else {
                    str7 = str;
                }
                i2 = maybeReadTrackInfoForBcap;
                str5 = str13;
                str4 = str14;
                str3 = str7;
                str6 = str2;
                i3 = trackCount;
                i++;
                i9 = 0;
                str13 = str5;
                trackCount = i3;
                maybeReadTrackInfoForBcap = i2;
                str2 = str6;
                str14 = str4;
                str = str3;
            }
            if (!this.ffmpegParserJni.isCoverTrack(i) && (((trackType = this.ffmpegParserJni.getTrackType(i)) == 1 || trackType == 2 || (this.mEnableSubtitleFlags && trackType == 3)) && (trackType != 1 || this.ffmpegParserJni.getTrackCodecTag(i) == null || !this.ffmpegParserJni.getTrackCodecTag(i).toUpperCase().contains("APAC")))) {
                if (trackType != 2 || this.ffmpegParserJni.getTrackCodecTag(i) == null) {
                    z = false;
                    i9 = 0;
                } else {
                    if (this.ffmpegParserJni.getTrackCodecTag(i).toUpperCase().contains("XVID") || this.ffmpegParserJni.getTrackCodecTag(i).toUpperCase().contains("DIVX") || this.ffmpegParserJni.getTrackCodecTag(i).toUpperCase().contains("DX50")) {
                        FfmpegUtil.d("FfmpegExtractor", "Ffmpeg extractor : video codec need sw decoder.");
                        i9 = 1;
                    }
                    HashMap<String, String> fileMetadata2 = this.ffmpegParserJni.getFileMetadata();
                    if (fileMetadata2 == null || !fileMetadata2.containsKey(str14) || !"XAVC".equals(fileMetadata2.get(str14)) || !this.ffmpegParserJni.getTrackCodecTag(i).toUpperCase().contains("AVC1")) {
                        z = false;
                    } else {
                        FfmpegUtil.d("FfmpegExtractor", "Ffmpeg extractor :AVC1 video brand is unsupported.");
                        z = true;
                    }
                }
                TrackOutput track = this.extractorOutput.track(i, trackType);
                Track track2 = new Track(i, trackType, trackMime3, track);
                FfmpegUtil.i("FfmpegExtractor", track2.toString());
                this.tracks.put(i, track2);
                str5 = str13;
                str4 = str14;
                long trackDuration = this.ffmpegParserJni.getTrackDuration(i);
                if (trackDuration != Long.MIN_VALUE) {
                    i4 = i9;
                    i5 = trackCount;
                    this.durationUs = Math.max(this.durationUs, trackDuration);
                } else {
                    i4 = i9;
                    i5 = trackCount;
                }
                StringBuilder sb = new StringBuilder("trackType: ");
                sb.append(trackType);
                str3 = str7;
                sb.append(", trackDuration: ");
                sb.append(trackDuration);
                sb.append("us, duration: ");
                sb.append(this.durationUs);
                sb.append("us");
                FfmpegUtil.i("FfmpegExtractor", sb.toString());
                track2.parseMediaCodecSpecificData(this.ffmpegParserJni.getTrackExtraData(i));
                track2.setTrackCodecParametersData(this.ffmpegParserJni.getTrackCodecParametersData(i));
                long trackBitrate2 = this.ffmpegParserJni.getTrackBitrate(i);
                i3 = i5;
                int i10 = (int) trackBitrate2;
                Format build = new Format.Builder().setId(i).setLabel("FfmpegExtractor").setContainerMimeType(str2).setSampleMimeType(trackMime3).setAverageBitrate(i10).setInitializationData(track2.initializationData).setSelectionFlags(this.ffmpegParserJni.isDefaultTrack(i) ? 1 : 0).build();
                if (trackType == 1) {
                    int trackChannels = this.ffmpegParserJni.getTrackChannels(i);
                    int trackSampleRate = this.ffmpegParserJni.getTrackSampleRate(i);
                    String trackLanguage = this.ffmpegParserJni.getTrackLanguage(i);
                    if (maybeReadTrackInfoForBcap == 1) {
                        str10 = "FfmpegExtractor,binaural";
                    } else {
                        str10 = "FfmpegExtractor";
                    }
                    if (trackMime3.contains(FfmpegUtil.PCM_24BIT)) {
                        format = build.buildUpon().setLabel(str10).setSampleMimeType("audio/raw").setChannelCount(trackChannels).setSampleRate(trackSampleRate).setPcmEncoding(536870912).setInitializationData(null).setLanguage(trackLanguage).build();
                    } else if (trackMime3.contains(FfmpegUtil.PCM_32BIT)) {
                        format = build.buildUpon().setLabel(str10).setSampleMimeType("audio/raw").setChannelCount(trackChannels).setSampleRate(trackSampleRate).setPcmEncoding(805306368).setInitializationData(null).setLanguage(trackLanguage).build();
                    } else {
                        format = build.buildUpon().setLabel(str10).setChannelCount(trackChannels).setSampleRate(trackSampleRate).setLanguage(trackLanguage).build();
                    }
                    track.format(format);
                    i2 = maybeReadTrackInfoForBcap;
                    str6 = str2;
                } else {
                    if (trackType == 2) {
                        int trackVideoWidth = this.ffmpegParserJni.getTrackVideoWidth(i);
                        int trackVideoHeight = this.ffmpegParserJni.getTrackVideoHeight(i);
                        float trackVideoFrameRate = this.ffmpegParserJni.getTrackVideoFrameRate(i);
                        int trackVideoRotation = this.ffmpegParserJni.getTrackVideoRotation(i);
                        i2 = maybeReadTrackInfoForBcap;
                        float pixelWidthHeightRatio = this.ffmpegParserJni.getPixelWidthHeightRatio(i);
                        str8 = str2;
                        ColorInfo trackVideoColorInfo = this.ffmpegParserJni.getTrackVideoColorInfo(i);
                        String dolbyVisionCodecs2 = this.ffmpegParserJni.getDolbyVisionCodecs(i);
                        i6 = i;
                        if (trackMime3 == null || !trackMime3.equals("video/avc")) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (!z2 || dolbyVisionCodecs2 == null || (!dolbyVisionCodecs2.contains("dvhe") && !dolbyVisionCodecs2.contains("hev1"))) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (z3 || dolbyVisionCodecs2 == null || dolbyVisionCodecs2.contains(Constants.DOLBY_VISION_CODECS_PROFILE_12)) {
                            str9 = "FfmpegExtractor";
                            colorInfo = trackVideoColorInfo;
                        } else {
                            build = build.buildUpon().setSampleMimeType("video/dolby-vision").setCodecs(dolbyVisionCodecs2).build();
                            if (dolbyVisionCodecs2.contains(Constants.DOLBY_VISION_CODECS_PROFILE_20)) {
                                str9 = "FfmpegExtractor,UnsupportedDolbyProfile";
                            } else {
                                str9 = "FfmpegExtractor";
                            }
                            colorInfo = null;
                        }
                        FfmpegUtil.dfmt("FfmpegExtractor", "video [resolution: %d x %d, frameRate: %f, bitrate: %d, rotationDegrees: %d, pixelWidthAspectRatio: %f, colorInfo: %s]", Integer.valueOf(trackVideoWidth), Integer.valueOf(trackVideoHeight), Float.valueOf(trackVideoFrameRate), Long.valueOf(trackBitrate2), Integer.valueOf(trackVideoRotation), Float.valueOf(pixelWidthHeightRatio), colorInfo);
                        if (!this.ffmpegParserJni.isVideoPixelFormatHwSupported()) {
                            str9 = eq.a(str9, ",VideoPixelFormatHwNotSupported");
                        }
                        if (i4 != 0) {
                            str9 = eq.a(str9, ",specialVideoCodec");
                        }
                        if (z) {
                            str9 = eq.a(str9, ",UnsupportedAvc1Brand");
                        }
                        track.format(build.buildUpon().setWidth(trackVideoWidth).setHeight(trackVideoHeight).setLabel(str9).setFrameRate(trackVideoFrameRate).setRotationDegrees(trackVideoRotation).setPixelWidthHeightRatio(pixelWidthHeightRatio).setColorInfo(colorInfo).build());
                    } else {
                        i2 = maybeReadTrackInfoForBcap;
                        i6 = i;
                        str8 = str2;
                        if (this.mEnableSubtitleFlags && trackType == 3) {
                            FfmpegUtil.i("FfmpegExtractor", "trackType: " + trackType + ", sampleMimeType: " + trackMime3);
                            i = i6;
                            String trackLanguage2 = this.ffmpegParserJni.getTrackLanguage(i);
                            String trackLabel = this.ffmpegParserJni.getTrackLabel(i);
                            byte[] convertListToByteArray = FfmpegUtil.convertListToByteArray(track2.initializationData);
                            if (trackMime3 == null || !trackMime3.toLowerCase().contains("ssa")) {
                                immutableList = ImmutableList.of(convertListToByteArray);
                            } else {
                                immutableList = ImmutableList.of(MatroskaSubtitle.getSsaDialogueFormat(), convertListToByteArray);
                            }
                            str6 = str8;
                            track.format(build.buildUpon().setId(i).setContainerMimeType(str6).setSampleMimeType(trackMime3).setAverageBitrate(i10).setInitializationData(immutableList).setLanguage(trackLanguage2).setLabel(trackLabel).build());
                        }
                    }
                    str6 = str8;
                    i = i6;
                }
                i++;
                i9 = 0;
                str13 = str5;
                trackCount = i3;
                maybeReadTrackInfoForBcap = i2;
                str2 = str6;
                str14 = str4;
                str = str3;
            }
            i2 = maybeReadTrackInfoForBcap;
            str5 = str13;
            str4 = str14;
            str3 = str7;
            str6 = str2;
            i3 = trackCount;
            i++;
            i9 = 0;
            str13 = str5;
            trackCount = i3;
            maybeReadTrackInfoForBcap = i2;
            str2 = str6;
            str14 = str4;
            str = str3;
        }
        this.extractorOutput.endTracks();
        if (!this.needRecalculateDuration) {
            FfmpegSeekMap ffmpegSeekMap = new FfmpegSeekMap(this.durationUs, this.ffmpegParserJni);
            this.seekMap = ffmpegSeekMap;
            this.extractorOutput.seekMap(ffmpegSeekMap);
        }
        this.state = 2;
        return true;
    }

    private int writeConvertAnnexBSampleData(Track track, ParsableByteArray parsableByteArray) {
        TrackOutput trackOutput = track.getTrackOutput();
        byte[] data = this.nalLength.getData();
        data[0] = 0;
        data[1] = 0;
        data[2] = 0;
        int i = track.nalUnitLengthFieldLength;
        int i2 = 4 - i;
        int i3 = 0;
        while (parsableByteArray.bytesLeft() > 0) {
            parsableByteArray.readBytes(this.nalLength.getData(), i2, i);
            this.nalLength.setPosition(0);
            int readUnsignedIntToInt = this.nalLength.readUnsignedIntToInt();
            if (readUnsignedIntToInt <= parsableByteArray.bytesLeft()) {
                this.nalStartCode.setPosition(0);
                trackOutput.sampleData(this.nalStartCode, 4);
                trackOutput.sampleData(parsableByteArray, readUnsignedIntToInt);
                i3 = i3 + 4 + readUnsignedIntToInt;
            } else {
                throw new ArrayIndexOutOfBoundsException("Write bytes length too large.");
            }
        }
        return i3;
    }

    private int writeSampleData(Track track, ParsableByteArray parsableByteArray) {
        if (FfmpegUtil.shouldRequireConvert2AnnexB(track)) {
            return writeConvertAnnexBSampleData(track, parsableByteArray);
        }
        int limit = parsableByteArray.limit();
        TrackOutput trackOutput = track.getTrackOutput();
        trackOutput.sampleData(parsableByteArray, limit);
        if (!FfmpegUtil.isVorbisTrack(track)) {
            return limit;
        }
        this.vorbisNumPageSamples.setPosition(0);
        trackOutput.sampleData(this.vorbisNumPageSamples, 4);
        return limit + 4;
    }

    private void writeSampleMetadata(Track track, long j, int i, int i2) {
        track.getTrackOutput().sampleMetadata(j, i, i2, 0, null);
    }

    @Override // com.oplus.tbl.exoplayer2.extractor.Extractor
    public void init(@NonNull ExtractorOutput extractorOutput) {
        this.ffmpegParserJni.init();
        this.extractorOutput = extractorOutput;
        this.state = 1;
    }

    public void maybeThrowReadError() {
        FfmpegParserJni ffmpegParserJni = this.ffmpegParserJni;
        if (ffmpegParserJni != null) {
            try {
                ffmpegParserJni.maybeThrowReadError();
            } catch (IOException e) {
                throw e;
            } catch (Throwable th) {
                throw new RuntimeException(th);
            }
        }
    }

    @Override // com.oplus.tbl.exoplayer2.extractor.Extractor
    public int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        FfmpegUtil.d("FfmpegExtractor", "******* Loadable thread read: input.getPosition = " + extractorInput.getPosition() + ", seekPosition = " + positionHolder.position);
        this.ffmpegParserJni.setLoadablePosition(extractorInput.getPosition());
        this.ffmpegParserJni.advance(extractorInput);
        updateSeekMapPosition();
        maybeThrowReadError();
        byte[] frameBuffer = this.ffmpegParserJni.getFrameBuffer();
        if (frameBuffer != null) {
            if (this.state == 1 && !readStreamInfo()) {
                FfmpegUtil.e("FfmpegExtractor", "Ffmpeg extractor get AC4 or bcap or apv track , currently not supported, will try exo extractor");
                return 2;
            } else if (!readSampleData(frameBuffer) || !this.pendingExtractorSeek) {
                return 0;
            } else {
                positionHolder.position = this.ffmpegParserJni.getCurrentReadPosition();
                this.pendingExtractorSeek = false;
                return 1;
            }
        } else if (this.state == 1) {
            throw new IOException("Invalid data found when processing input.");
        } else if (!this.needRecalculateDuration) {
            return -1;
        } else {
            FfmpegSeekMap ffmpegSeekMap = new FfmpegSeekMap(this.ffmpegParserJni.getFrameTimeUs(), this.ffmpegParserJni);
            this.seekMap = ffmpegSeekMap;
            this.extractorOutput.seekMap(ffmpegSeekMap);
            return -1;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.extractor.Extractor
    public void release() {
        FfmpegUtil.d("FfmpegExtractor", "release");
        this.ffmpegParserJni.release();
    }

    @Override // com.oplus.tbl.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        StringBuilder a2 = gq.a("seek: position = ", j, ", timeUs = ");
        a2.append(j2);
        FfmpegUtil.d("FfmpegExtractor", a2.toString());
        FfmpegParserJni ffmpegParserJni = this.ffmpegParserJni;
        if (ffmpegParserJni != null) {
            ffmpegParserJni.seekTo(-1, j2);
            this.pendingExtractorSeek = true;
            this.upstreamKeyframeRequired = true;
            this.lastVideoTimeUs = -9223372036854775807L;
            this.lastAudioTimeUs = -9223372036854775807L;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.extractor.Extractor
    public boolean sniff(ExtractorInput extractorInput) {
        long length = extractorInput.getLength();
        if (length == -1 || length > 131072) {
            length = 131072;
        }
        int i = (int) length;
        int nativeProbePaddingSize = FfmpegParserJni.nativeProbePaddingSize() + i;
        byte[] bArr = new byte[nativeProbePaddingSize];
        Arrays.fill(bArr, i, nativeProbePaddingSize, (byte) 0);
        extractorInput.peekFully(bArr, 0, i);
        return this.ffmpegParserJni.sniff(bArr);
    }

    public void updateSeekMapPosition() {
        long j;
        FfmpegParserJni ffmpegParserJni = this.ffmpegParserJni;
        if (ffmpegParserJni != null && this.seekMap != null && this.state != 1) {
            if (ffmpegParserJni.isEnd()) {
                j = 0;
            } else {
                j = this.ffmpegParserJni.getCurrentReadPosition();
            }
            this.seekMap.setCurrentPosition(j);
        }
    }

    public FfmpegExtractor(int i, boolean z) {
        this.audioPtsUpJumpCount = 0;
        this.needRecalculateDuration = false;
        this.durationUs = -9223372036854775807L;
        this.lastVideoTimeUs = -9223372036854775807L;
        this.lastVideoFrameDuration = -9223372036854775807L;
        this.lastAudioTimeUs = -9223372036854775807L;
        this.flags = i;
        this.needReselectExtractor = false;
        this.state = 1;
        this.tracks = new SparseArray<>();
        this.ffmpegParserJni = new FfmpegParserJni();
        this.vorbisNumPageSamples = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalLength = new ParsableByteArray(4);
        this.mMatroskaSubtitle = new MatroskaSubtitle();
        this.mEnableSubtitleFlags = z;
    }
}
