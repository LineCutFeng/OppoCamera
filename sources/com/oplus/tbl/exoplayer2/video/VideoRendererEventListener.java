package com.oplus.tbl.exoplayer2.video;

import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.aae;
import com.oplus.aiunit.vision.k9e;
import com.oplus.aiunit.vision.nbe;
import com.oplus.aiunit.vision.shn;
import com.oplus.aiunit.vision.thn;
import com.oplus.aiunit.vision.uhn;
import com.oplus.aiunit.vision.vhn;
import com.oplus.aiunit.vision.vri;
import com.oplus.aiunit.vision.xpk;
import com.oplus.aiunit.vision.xr3;
import com.oplus.aiunit.vision.yl8;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.decoder.DecoderCounters;
import com.oplus.tbl.exoplayer2.decoder.DecoderReuseEvaluation;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.AsyncHandlerUtil;
import com.oplus.tbl.exoplayer2.util.Util;

/* loaded from: classes5.dex */
public interface VideoRendererEventListener {

    /* loaded from: classes5.dex */
    public static final class EventDispatcher {
        @Nullable
        private final Handler handler;
        @Nullable
        private final VideoRendererEventListener listener;

        public EventDispatcher(@Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener) {
            Handler handler2;
            if (videoRendererEventListener != null) {
                handler2 = (Handler) Assertions.checkNotNull(handler);
            } else {
                handler2 = null;
            }
            this.handler = handler2;
            this.listener = videoRendererEventListener;
        }

        public /* synthetic */ void lambda$decoderInitialized$1(String str, long j, long j2, boolean z) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onVideoDecoderInitialized(str, j, j2, z);
        }

        public /* synthetic */ void lambda$decoderReleased$7(String str) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onVideoDecoderReleased(str);
        }

        public /* synthetic */ void lambda$disabled$8(DecoderCounters decoderCounters) {
            decoderCounters.ensureUpdated();
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onVideoDisabled(decoderCounters);
        }

        public /* synthetic */ void lambda$droppedFrames$3(int i, long j) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onDroppedFrames(i, j);
        }

        public /* synthetic */ void lambda$enabled$0(DecoderCounters decoderCounters) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onVideoEnabled(decoderCounters);
        }

        public /* synthetic */ void lambda$inputFormatChanged$2(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onVideoInputFormatChanged(format, decoderReuseEvaluation);
        }

        public /* synthetic */ void lambda$onVideoStucked$10(VideoStuckResult videoStuckResult) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onVideoStucked(videoStuckResult);
        }

        public /* synthetic */ void lambda$renderedFirstFrame$6(Surface surface) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onRenderedFirstFrame(surface);
        }

        public /* synthetic */ void lambda$reportVideoFrameProcessingOffset$4(long j, int i) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onVideoFrameProcessingOffset(j, i);
        }

        public /* synthetic */ void lambda$videoCodecError$9(Exception exc) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onVideoCodecError(exc);
        }

        public /* synthetic */ void lambda$videoSizeChanged$5(int i, int i2, int i3, float f) {
            ((VideoRendererEventListener) Util.castNonNull(this.listener)).onVideoSizeChanged(i, i2, i3, f);
        }

        public void decoderInitialized(String str, long j, long j2, boolean z) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new uhn(this, str, j, j2, z));
            }
        }

        public void decoderReleased(String str) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new vri(6, this, str));
            }
        }

        public void disabled(DecoderCounters decoderCounters) {
            decoderCounters.ensureUpdated();
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new xpk(4, this, decoderCounters));
            }
        }

        public void droppedFrames(int i, long j) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new yl8(i, j, this));
            }
        }

        public void enabled(DecoderCounters decoderCounters) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new xr3(4, this, decoderCounters));
            }
        }

        public void inputFormatChanged(Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new thn(this, format, decoderReuseEvaluation));
            }
        }

        public void onVideoStucked(VideoStuckResult videoStuckResult) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new nbe(1, this, videoStuckResult));
            }
        }

        public void renderedFirstFrame(@Nullable Surface surface) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new k9e(3, this, surface));
            }
        }

        public void reportVideoFrameProcessingOffset(long j, int i) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new shn(i, j, this));
            }
        }

        public void videoCodecError(Exception exc) {
            Handler handler = this.handler;
            if (handler != null) {
                handler.post(new aae(5, this, exc));
            }
        }

        public void videoSizeChanged(int i, int i2, int i3, float f) {
            Handler handler = this.handler;
            if (handler != null) {
                AsyncHandlerUtil.sendAsyncMessage(handler, new vhn(this, i, i2, i3, f));
            }
        }
    }

    @Deprecated
    default void onVideoInputFormatChanged(Format format) {
    }

    default void onVideoInputFormatChanged(Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation) {
        onVideoInputFormatChanged(format);
    }

    default void onRenderedFirstFrame(@Nullable Surface surface) {
    }

    default void onVideoCodecError(Exception exc) {
    }

    default void onVideoDecoderReleased(String str) {
    }

    default void onVideoDisabled(DecoderCounters decoderCounters) {
    }

    default void onVideoEnabled(DecoderCounters decoderCounters) {
    }

    default void onVideoStucked(VideoStuckResult videoStuckResult) {
    }

    default void onDroppedFrames(int i, long j) {
    }

    default void onVideoFrameProcessingOffset(long j, int i) {
    }

    default void onVideoDecoderInitialized(String str, long j, long j2, boolean z) {
    }

    default void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
