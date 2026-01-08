package com.oplus.tblplayer.monitor;

import android.opengl.GLException;
import com.oplus.tbl.exoplayer2.ExoPlaybackException;
import com.oplus.tbl.exoplayer2.ExoTimeoutException;
import com.oplus.tbl.exoplayer2.ParserException;
import com.oplus.tbl.exoplayer2.audio.AudioSink;
import com.oplus.tbl.exoplayer2.drm.DecryptionException;
import com.oplus.tbl.exoplayer2.drm.KeysExpiredException;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecUtil;
import com.oplus.tbl.exoplayer2.source.BehindLiveWindowException;
import com.oplus.tbl.exoplayer2.source.UnrecognizedInputFormatException;
import com.oplus.tbl.exoplayer2.text.SubtitleDecoderException;
import com.oplus.tbl.exoplayer2.upstream.AssetDataSource;
import com.oplus.tbl.exoplayer2.upstream.ContentDataSource;
import com.oplus.tbl.exoplayer2.upstream.DataSourceException;
import com.oplus.tbl.exoplayer2.upstream.FileDataSource;
import com.oplus.tbl.exoplayer2.upstream.HttpDataSource;
import com.oplus.tbl.exoplayer2.upstream.Loader;
import com.oplus.tbl.exoplayer2.upstream.RawResourceDataSource;
import com.oplus.tbl.exoplayer2.upstream.UdpDataSource;
import com.oplus.tbl.exoplayer2.upstream.cache.Cache;
import com.oplus.tblplayer.ffmpeg.FfmpegDecoderException;
import com.oplus.tblplayer.render.TBLMediaCodecVideoRenderer;
import com.oplus.tblplayer.utils.LogUtil;
import com.oplus.tblplayer.utils.ReflectUtil;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;

/* loaded from: classes10.dex */
public class ErrorCodeProvider implements ErrorCode {
    private static final String BASE_EXOPLAYER_PACKAGE = "com.oplus.tbl.exoplayer2";
    private static final String HLS_PLAYLIST_RESET_EXCEPTION = "com.oplus.tbl.exoplayer2.source.hls.playlist.HlsPlaylistTracker$PlaylistResetException";
    private static final String HLS_PLAYLIST_STUCK_EXCEPTION = "com.oplus.tbl.exoplayer2.source.hls.playlist.HlsPlaylistTracker$PlaylistStuckException";
    private static final String SS_MISSING_FILED_EXCEPTION = "com.oplus.tbl.exoplayer2.source.smoothstreaming.manifest.SsManifestParser$MissingFieldException";
    private static final String TAG = "ErrorCodeProvider";

    private static int getErrorCode(int i, Throwable th) {
        if (th instanceof Cache.CacheException) {
            return 3000;
        }
        if (th instanceof AssetDataSource.AssetDataSourceException) {
            return 4000;
        }
        if (th instanceof FileDataSource.FileDataSourceException) {
            return 6000;
        }
        if (th instanceof HttpDataSource.HttpDataSourceException) {
            if (th instanceof HttpDataSource.InvalidContentTypeException) {
                return 8997;
            }
            if (th instanceof HttpDataSource.InvalidResponseCodeException) {
                int i2 = ((HttpDataSource.InvalidResponseCodeException) th).responseCode;
                if (i2 < 0 || i2 > 900) {
                    return 8996;
                }
                return i2 + 8000;
            }
            int i3 = ((HttpDataSource.HttpDataSourceException) th).type;
            int i4 = ErrorCode.REASON_DS_HTTP_OPEN;
            if (i3 != 1) {
                if (i3 == 2) {
                    i4 = ErrorCode.REASON_DS_HTTP_READ;
                } else if (i3 == 3) {
                    i4 = 10000;
                }
            }
            if (th.getCause() instanceof UnknownHostException) {
                return i4 + 999;
            }
            if (th.getCause() instanceof SocketTimeoutException) {
                return i4 + 998;
            }
            return i4;
        } else if (th instanceof UdpDataSource.UdpDataSourceException) {
            return 11000;
        } else {
            if (th instanceof RawResourceDataSource.RawResourceDataSourceException) {
                return 15000;
            }
            if (th instanceof ContentDataSource.ContentDataSourceException) {
                return 16000;
            }
            if (th instanceof DataSourceException) {
                return ErrorCode.REASON_DS_OUT_OF_RANGE;
            }
            if (th instanceof BehindLiveWindowException) {
                return ErrorCode.REASON_DS_BEHIND_LIVE_WINDOW;
            }
            if (th instanceof ParserException) {
                if (ReflectUtil.checkIsType(SS_MISSING_FILED_EXCEPTION, th)) {
                    return ErrorCode.REASON_SS_MISSING_FIELD;
                }
                if (th instanceof UnrecognizedInputFormatException) {
                    return ErrorCode.REASON_EXTRACTOR_UNSUPPORT;
                }
                return 20000;
            } else if (ReflectUtil.checkIsType(HLS_PLAYLIST_RESET_EXCEPTION, th)) {
                return ErrorCode.REASON_HLS_PLAYLIST_RESET;
            } else {
                if (ReflectUtil.checkIsType(HLS_PLAYLIST_STUCK_EXCEPTION, th)) {
                    return 25000;
                }
                if (th instanceof Loader.UnexpectedLoaderException) {
                    return ErrorCode.REASON_UNEXPECTED_LOADER;
                }
                if (th instanceof AudioSink.WriteException) {
                    return ErrorCode.REASON_RD_AUDIO_WRITE;
                }
                if (th instanceof AudioSink.ConfigurationException) {
                    return ErrorCode.REASON_RD_AUDIO_CONFIG;
                }
                if (th instanceof AudioSink.InitializationException) {
                    return ErrorCode.REASON_RD_AUDIO_INIT;
                }
                if (th instanceof MediaCodecRenderer.DecoderInitializationException) {
                    if (i == 1) {
                        return ErrorCode.REASON_RD_AUDIO_MC_INIT;
                    }
                    if (i == 2) {
                        return ErrorCode.REASON_RD_VIDEO_MC_INIT;
                    }
                } else if (th instanceof MediaCodecUtil.DecoderQueryException) {
                    if (i == 1) {
                        return ErrorCode.REASON_RD_AUDIO_MC_QUERY;
                    }
                    if (i == 2) {
                        if (th instanceof TBLMediaCodecVideoRenderer.VideoOverSpecificationException) {
                            return ErrorCode.REASON_RD_VIDEO_OVER_SPEC;
                        }
                        return ErrorCode.REASON_RD_VIDEO_MC_QUERY;
                    }
                } else if (th instanceof GLException) {
                    return ErrorCode.REASON_RD_VIDEO_GL_ERROR;
                } else {
                    if (th instanceof SubtitleDecoderException) {
                        return ErrorCode.REASON_RD_TEXT_SUBTITLE;
                    }
                    if (th instanceof DecryptionException) {
                        return ErrorCode.REASON_DRM_DECRYPTION;
                    }
                    if (th instanceof KeysExpiredException) {
                        return ErrorCode.REASON_DRM_KEYS_EXPIRED;
                    }
                    if (th instanceof ExoTimeoutException) {
                        return ErrorCode.REASON_TIME_OUT;
                    }
                }
                try {
                    int i5 = FfmpegDecoderException.f16182a;
                    if (FfmpegDecoderException.class.isInstance(th)) {
                        return ErrorCode.REASON_RD_VIDEO_FF_DECODER;
                    }
                    return 999999;
                } catch (ClassNotFoundException unused) {
                    LogUtil.w(TAG, "FfmpegDecoderException not found");
                    return 999999;
                }
            }
        }
    }

    public static int parseException(int i, ExoPlaybackException exoPlaybackException) {
        if (exoPlaybackException != null) {
            int i2 = exoPlaybackException.type;
            if (i2 == 0) {
                int errorCode = getErrorCode(7, exoPlaybackException.getCause());
                if (errorCode == 999999) {
                    return 800000;
                }
                return errorCode;
            } else if (i2 == 1) {
                int errorCode2 = getErrorCode(i, exoPlaybackException.getCause());
                if (errorCode2 == 999999) {
                    return toErrorReason(i);
                }
                return errorCode2;
            } else if (i2 == 2) {
                return 999999;
            }
        }
        return 0;
    }

    private static int toErrorReason(int i) {
        if (i == 0) {
            return 100000;
        }
        if (i == 1) {
            return 200000;
        }
        if (i == 2) {
            return ErrorCode.REASON_RD_VIDEO;
        }
        if (i == 3) {
            return ErrorCode.REASON_RD_TEXT;
        }
        if (i == 5) {
            return ErrorCode.REASON_RD_METADATA;
        }
        if (i != 7) {
            return ErrorCode.REASON_RD_OTHERS;
        }
        return ErrorCode.REASON_RD_NONE;
    }
}
