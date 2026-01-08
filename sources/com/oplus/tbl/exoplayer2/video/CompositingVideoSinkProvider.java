package com.oplus.tbl.exoplayer2.video;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.opengl.EGLExt;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.collect.ImmutableList;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.kkk;
import com.oplus.aiunit.vision.mu0;
import com.oplus.aiunit.vision.no4;
import com.oplus.tbl.exoplayer2.C;
import com.oplus.tbl.exoplayer2.ColorInfo;
import com.oplus.tbl.exoplayer2.DebugViewProvider;
import com.oplus.tbl.exoplayer2.Effect;
import com.oplus.tbl.exoplayer2.ExoPlaybackException;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.FrameInfo;
import com.oplus.tbl.exoplayer2.PreviewingVideoGraph;
import com.oplus.tbl.exoplayer2.SurfaceInfo;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.VideoFrameProcessor;
import com.oplus.tbl.exoplayer2.VideoGraph;
import com.oplus.tbl.exoplayer2.effect.Crop;
import com.oplus.tbl.exoplayer2.effect.DefaultVideoFrameProcessor;
import com.oplus.tbl.exoplayer2.effect.PreviewingSingleInputVideoGraph;
import com.oplus.tbl.exoplayer2.effect.ScaleAndRotateTransformation;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.Clock;
import com.oplus.tbl.exoplayer2.util.GlUtil;
import com.oplus.tbl.exoplayer2.util.HandlerWrapper;
import com.oplus.tbl.exoplayer2.util.Log;
import com.oplus.tbl.exoplayer2.util.MimeTypes;
import com.oplus.tbl.exoplayer2.util.Size;
import com.oplus.tbl.exoplayer2.util.TimestampIterator;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tbl.exoplayer2.util.Util;
import com.oplus.tbl.exoplayer2.util.VideoSize;
import com.oplus.tbl.exoplayer2.video.CompositingVideoSinkProvider;
import com.oplus.tbl.exoplayer2.video.VideoFrameRenderControl;
import com.oplus.tbl.exoplayer2.video.VideoSink;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
@UnstableApi
/* loaded from: classes5.dex */
public final class CompositingVideoSinkProvider implements VideoSinkProvider, VideoGraph.Listener, VideoFrameRenderControl.FrameRenderer {
    private static final long CONSTANT_SECONDS_IN_NANOS;
    private static final Executor NO_OP_EXECUTOR = new no4();
    private static final int STATE_CREATED;
    private static final int STATE_INITIALIZED;
    private static final int STATE_RELEASED;
    private static final String TAG;
    private static final long TOLERANCE_OFFSET_US;
    private Clock clock;
    private final Context context;
    @Nullable
    private Pair<Surface, Size> currentSurfaceAndSize;
    private HandlerWrapper handler;
    private VideoSink.Listener listener;
    private Executor listenerExecutor;
    private boolean mDisabledOriginalColorInfo;
    private long mExpectedEndBufferPresentationTimeUs;
    private boolean mIsReachEndPresentationTimeUs;
    private Format outputFormat;
    private int pendingFlushCount;
    private final PreviewingVideoGraph.Factory previewingVideoGraphFactory;
    private int state;
    private List<Effect> videoEffects;
    private VideoFrameMetadataListener videoFrameMetadataListener;
    private VideoFrameReleaseControl videoFrameReleaseControl;
    private VideoFrameRenderControl videoFrameRenderControl;
    private PreviewingVideoGraph videoGraph;
    private VideoSinkImpl videoSinkImpl;

    /* loaded from: classes5.dex */
    public static final class Builder {
        private boolean built;
        private final Context context;
        private boolean forceDisableDisplayP3;
        private PreviewingVideoGraph.Factory previewingVideoGraphFactory;
        private VideoFrameProcessor.Factory videoFrameProcessorFactory;

        public Builder(Context context) {
            this.context = context;
        }

        public CompositingVideoSinkProvider build() {
            Assertions.checkState(!this.built);
            if (this.previewingVideoGraphFactory == null) {
                if (this.videoFrameProcessorFactory == null) {
                    this.videoFrameProcessorFactory = new ReflectiveDefaultVideoFrameProcessorFactory();
                }
                this.previewingVideoGraphFactory = new ReflectivePreviewingSingleInputVideoGraphFactory(this.videoFrameProcessorFactory);
            }
            CompositingVideoSinkProvider compositingVideoSinkProvider = new CompositingVideoSinkProvider(this);
            this.built = true;
            return compositingVideoSinkProvider;
        }

        public Builder setForceDisablDisplayP3(boolean z) {
            this.forceDisableDisplayP3 = z;
            return this;
        }

        public Builder setPreviewingVideoGraphFactory(PreviewingVideoGraph.Factory factory) {
            this.previewingVideoGraphFactory = factory;
            return this;
        }

        public Builder setVideoFrameProcessorFactory(VideoFrameProcessor.Factory factory) {
            this.videoFrameProcessorFactory = factory;
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public static final class ReflectiveDefaultVideoFrameProcessorFactory implements VideoFrameProcessor.Factory {
        private static final Supplier<VideoFrameProcessor.Factory> VIDEO_FRAME_PROCESSOR_FACTORY_SUPPLIER = Suppliers.memoize(new c());

        private ReflectiveDefaultVideoFrameProcessorFactory() {
        }

        public static /* synthetic */ VideoFrameProcessor.Factory lambda$static$0() {
            try {
                return (VideoFrameProcessor.Factory) Assertions.checkNotNull(DefaultVideoFrameProcessor.Factory.Builder.class.getMethod("build", new Class[0]).invoke(DefaultVideoFrameProcessor.Factory.Builder.class.getConstructor(new Class[0]).newInstance(new Object[0]), new Object[0]));
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.VideoFrameProcessor.Factory
        public VideoFrameProcessor create(Context context, DebugViewProvider debugViewProvider, ColorInfo colorInfo, boolean z, Executor executor, VideoFrameProcessor.Listener listener) {
            return VIDEO_FRAME_PROCESSOR_FACTORY_SUPPLIER.get().create(context, debugViewProvider, colorInfo, z, executor, listener);
        }
    }

    /* loaded from: classes5.dex */
    public static final class ReflectivePreviewingSingleInputVideoGraphFactory implements PreviewingVideoGraph.Factory {
        private final VideoFrameProcessor.Factory videoFrameProcessorFactory;

        public ReflectivePreviewingSingleInputVideoGraphFactory(VideoFrameProcessor.Factory factory) {
            this.videoFrameProcessorFactory = factory;
        }

        @Override // com.oplus.tbl.exoplayer2.PreviewingVideoGraph.Factory
        public PreviewingVideoGraph create(Context context, ColorInfo colorInfo, ColorInfo colorInfo2, DebugViewProvider debugViewProvider, VideoGraph.Listener listener, Executor executor, List<Effect> list, long j) {
            try {
                return ((PreviewingVideoGraph.Factory) PreviewingSingleInputVideoGraph.Factory.class.getConstructor(VideoFrameProcessor.Factory.class).newInstance(this.videoFrameProcessorFactory)).create(context, colorInfo, colorInfo2, debugViewProvider, listener, executor, list, j);
            } catch (Exception e) {
                throw VideoFrameProcessingException.from(e);
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class VideoSinkImpl implements VideoSink {
        private final CompositingVideoSinkProvider compositingVideoSinkProvider;
        private final Context context;
        @Nullable
        private Effect cropEffect;
        private boolean hasRegisteredFirstInputStream;
        @Nullable
        private Format inputFormat;
        private long inputStreamOffsetUs;
        private int inputType;
        private long pendingInputStreamBufferPresentationTimeUs;
        private boolean pendingInputStreamOffsetChange;
        @Nullable
        private Effect rotationEffect;
        private final VideoFrameProcessor videoFrameProcessor;
        private final int videoFrameProcessorMaxPendingFrameCount;
        private final ArrayList<Effect> videoEffects = new ArrayList<>();
        private long finalBufferPresentationTimeUs = -9223372036854775807L;
        private long lastBufferPresentationTimeUs = -9223372036854775807L;

        /* loaded from: classes5.dex */
        public static final class CropTransformationAccessor {
            private CropTransformationAccessor() {
            }

            public static Effect createCropEffect(float f, float f2, float f3, float f4) {
                try {
                    Class cls = Float.TYPE;
                    return (Effect) Assertions.checkNotNull(Crop.class.getConstructor(cls, cls, cls, cls).newInstance(Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)));
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
            }
        }

        /* loaded from: classes5.dex */
        public static final class ScaleAndRotateAccessor {
            private static Method buildScaleAndRotateTransformationMethod;
            private static Constructor<?> scaleAndRotateTransformationBuilderConstructor;
            private static Method setRotationMethod;

            private ScaleAndRotateAccessor() {
            }

            public static Effect createRotationEffect(float f) {
                try {
                    prepare();
                    Object newInstance = scaleAndRotateTransformationBuilderConstructor.newInstance(new Object[0]);
                    setRotationMethod.invoke(newInstance, Float.valueOf(f));
                    return (Effect) Assertions.checkNotNull(buildScaleAndRotateTransformationMethod.invoke(newInstance, new Object[0]));
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
            }

            private static void prepare() {
                if (scaleAndRotateTransformationBuilderConstructor == null || setRotationMethod == null || buildScaleAndRotateTransformationMethod == null) {
                    scaleAndRotateTransformationBuilderConstructor = ScaleAndRotateTransformation.Builder.class.getConstructor(new Class[0]);
                    setRotationMethod = ScaleAndRotateTransformation.Builder.class.getMethod("setRotationDegrees", Float.TYPE);
                    buildScaleAndRotateTransformationMethod = ScaleAndRotateTransformation.Builder.class.getMethod("build", new Class[0]);
                }
            }
        }

        public VideoSinkImpl(Context context, CompositingVideoSinkProvider compositingVideoSinkProvider, PreviewingVideoGraph previewingVideoGraph) {
            this.context = context;
            this.compositingVideoSinkProvider = compositingVideoSinkProvider;
            this.videoFrameProcessorMaxPendingFrameCount = Util.getMaxPendingFramesCountForMediaCodecDecoders(context);
            this.videoFrameProcessor = previewingVideoGraph.getProcessor(previewingVideoGraph.registerInput());
        }

        @Nullable
        private Effect maybeApplyCropEffect(int i, Format format) {
            boolean z;
            int i2;
            int i3;
            int i4 = format.width;
            boolean z2 = false;
            if (i4 == -1 || i4 == 0) {
                z = false;
            } else {
                z = true;
            }
            Assertions.checkArgument(z);
            int i5 = format.height;
            if (!(i5 == -1 || i5 == 0)) {
                z2 = true;
            }
            Assertions.checkArgument(z2);
            if (i != 1 || (i2 = format.displayWidth) == -1 || i2 == 0 || (i3 = format.displayHeight) == -1 || i3 == 0) {
                return null;
            }
            int i6 = format.width;
            float f = ((float) (i6 - i2)) / 2.0f;
            int i7 = format.height;
            float f2 = ((float) (i7 - i3)) / 2.0f;
            return CropTransformationAccessor.createCropEffect(((f / ((float) i6)) * 2.0f) - 1.0f, (((((float) i2) + f) / ((float) i6)) * 2.0f) - 1.0f, ((f2 / ((float) i7)) * 2.0f) - 1.0f, (((((float) i3) + f2) / ((float) i7)) * 2.0f) - 1.0f);
        }

        @SuppressLint({"WrongConstant"})
        private void maybeRegisterInputStream() {
            if (this.inputFormat != null) {
                ArrayList arrayList = new ArrayList();
                Effect effect = this.rotationEffect;
                if (effect != null) {
                    arrayList.add(effect);
                }
                Effect effect2 = this.cropEffect;
                if (effect2 != null) {
                    arrayList.add(effect2);
                }
                arrayList.addAll(this.videoEffects);
                Format format = (Format) Assertions.checkNotNull(this.inputFormat);
                this.videoFrameProcessor.registerInputStream(this.inputType, arrayList, new FrameInfo.Builder(CompositingVideoSinkProvider.getAdjustedInputColorInfo(format.colorInfo), format.width, format.height).setPixelWidthHeightRatio(format.pixelWidthHeightRatio).build());
            }
        }

        @Override // com.oplus.tbl.exoplayer2.video.VideoSink
        public void flush() {
            this.videoFrameProcessor.flush();
            this.hasRegisteredFirstInputStream = false;
            this.finalBufferPresentationTimeUs = -9223372036854775807L;
            this.lastBufferPresentationTimeUs = -9223372036854775807L;
            this.compositingVideoSinkProvider.flush();
        }

        @Override // com.oplus.tbl.exoplayer2.video.VideoSink
        public Surface getInputSurface() {
            return this.videoFrameProcessor.getInputSurface();
        }

        @Override // com.oplus.tbl.exoplayer2.video.VideoSink
        public boolean isEnded() {
            long j = this.finalBufferPresentationTimeUs;
            if (j == -9223372036854775807L || !this.compositingVideoSinkProvider.hasReleasedFrame(j)) {
                return false;
            }
            return true;
        }

        @Override // com.oplus.tbl.exoplayer2.video.VideoSink
        public boolean isFrameDropAllowedOnInput() {
            return Util.isFrameDropAllowedOnSurfaceInput(this.context);
        }

        @Override // com.oplus.tbl.exoplayer2.video.VideoSink
        public boolean isReady() {
            return this.compositingVideoSinkProvider.isReady();
        }

        @Override // com.oplus.tbl.exoplayer2.video.VideoSink
        public boolean queueBitmap(Bitmap bitmap, TimestampIterator timestampIterator) {
            return ((VideoFrameProcessor) Assertions.checkStateNotNull(this.videoFrameProcessor)).queueInputBitmap(bitmap, timestampIterator);
        }

        @Override // com.oplus.tbl.exoplayer2.video.VideoSink
        public long registerInputFrame(long j, boolean z) {
            boolean z2;
            if (this.videoFrameProcessorMaxPendingFrameCount != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Assertions.checkState(z2);
            long j2 = this.pendingInputStreamBufferPresentationTimeUs;
            if (j2 != -9223372036854775807L) {
                if (!this.compositingVideoSinkProvider.hasReleasedFrame(j2)) {
                    return -9223372036854775807L;
                }
                maybeRegisterInputStream();
                this.pendingInputStreamBufferPresentationTimeUs = -9223372036854775807L;
            }
            if (this.videoFrameProcessor.getPendingInputFrameCount() >= this.videoFrameProcessorMaxPendingFrameCount || !this.videoFrameProcessor.registerInputFrame()) {
                return -9223372036854775807L;
            }
            long j3 = this.inputStreamOffsetUs;
            long j4 = j + j3;
            if (this.pendingInputStreamOffsetChange) {
                this.compositingVideoSinkProvider.onStreamOffsetChange(j4, j3);
                this.pendingInputStreamOffsetChange = false;
            }
            this.lastBufferPresentationTimeUs = j4;
            if (z) {
                this.finalBufferPresentationTimeUs = j4;
            }
            return j4 * 1000;
        }

        @Override // com.oplus.tbl.exoplayer2.video.VideoSink
        public void registerInputStream(int i, Format format) {
            int i2;
            Format format2;
            boolean z = true;
            if (i == 1 || i == 2) {
                if (i != 1 || Util.SDK_INT >= 21 || (i2 = format.rotationDegrees) == -1 || i2 == 0) {
                    this.rotationEffect = null;
                } else if (this.rotationEffect == null || (format2 = this.inputFormat) == null || format2.rotationDegrees != i2) {
                    this.rotationEffect = ScaleAndRotateAccessor.createRotationEffect((float) i2);
                }
                this.cropEffect = maybeApplyCropEffect(i, format);
                this.inputType = i;
                this.inputFormat = format;
                if (!this.hasRegisteredFirstInputStream) {
                    maybeRegisterInputStream();
                    this.hasRegisteredFirstInputStream = true;
                    this.pendingInputStreamBufferPresentationTimeUs = -9223372036854775807L;
                    return;
                }
                if (this.lastBufferPresentationTimeUs == -9223372036854775807L) {
                    z = false;
                }
                Assertions.checkState(z);
                this.pendingInputStreamBufferPresentationTimeUs = this.lastBufferPresentationTimeUs;
                return;
            }
            throw new UnsupportedOperationException(bic.a("Unsupported input type ", i));
        }

        @Override // com.oplus.tbl.exoplayer2.video.VideoSink
        public void render(long j, long j2) {
            try {
                this.compositingVideoSinkProvider.render(j, j2);
            } catch (ExoPlaybackException e) {
                Format format = this.inputFormat;
                if (format == null) {
                    format = new Format.Builder().build();
                }
                throw new VideoSink.VideoSinkException(e, format);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.video.VideoSink
        public void setListener(VideoSink.Listener listener, Executor executor) {
            this.compositingVideoSinkProvider.setListener(listener, executor);
        }

        public void setPendingVideoEffects(List<Effect> list) {
            this.videoEffects.clear();
            this.videoEffects.addAll(list);
        }

        @Override // com.oplus.tbl.exoplayer2.video.VideoSink
        public void setPlaybackSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float f) {
            this.compositingVideoSinkProvider.setPlaybackSpeed(f);
        }

        public void setStreamOffsetUs(long j) {
            boolean z;
            if (this.inputStreamOffsetUs != j) {
                z = true;
            } else {
                z = false;
            }
            this.pendingInputStreamOffsetChange = z;
            this.inputStreamOffsetUs = j;
        }

        public void setVideoEffects(List<Effect> list) {
            setPendingVideoEffects(list);
            maybeRegisterInputStream();
        }
    }

    private static ColorInfo convertOutputColorInfo(ColorInfo colorInfo, boolean z) {
        String eGLExtensionSupported = GlUtil.getEGLExtensionSupported();
        if (TextUtils.isEmpty(eGLExtensionSupported)) {
            return colorInfo;
        }
        boolean contains = eGLExtensionSupported.contains("EGL_EXT_gl_colorspace_bt2020_hlg");
        boolean contains2 = eGLExtensionSupported.contains(EGLExt.EGL_EXT_GL_COLORSPACE_BT2020_PQ);
        boolean contains3 = eGLExtensionSupported.contains("EXT_gl_colorspace_display_p3_passthrough");
        boolean contains4 = eGLExtensionSupported.contains("EGL_EXT_gl_colorspace_display_p3");
        Log.d(TAG, String.format("EGL extension supported: BT2020 HLG [%b], BT2020 PQ [%b], Display P3 passthrough [%b], Display P3 [%b]", Boolean.valueOf(contains), Boolean.valueOf(contains2), Boolean.valueOf(contains3), Boolean.valueOf(contains4)));
        int i = colorInfo.colorTransfer;
        if (i == 7) {
            if (contains && !z) {
                return colorInfo;
            }
            Log.w(TAG, "The device does not support HLG output and fallback to SDR output.");
            return ColorInfo.SDR_BT709_LIMITED;
        } else if (i != 6) {
            int i2 = colorInfo.colorSpace;
            if (i2 == 2 && i == 2) {
                Log.w(TAG, "The device does not support BT601 sRGB output and transfer to SDR output.");
                return colorInfo.buildUpon().setColorTransfer(3).build();
            } else if (i2 != 10) {
                return colorInfo;
            } else {
                if (contains3 && contains4 && !z) {
                    return colorInfo.buildUpon().setColorTransfer(3).build();
                }
                Log.w(TAG, "The device does not support P3 or force SDR output, fallback to SDR output.");
                return ColorInfo.SDR_BT709_LIMITED;
            }
        } else if (contains2 && !z) {
            return colorInfo;
        } else {
            Log.w(TAG, "The device does not support PQ output and fallback to SDR output.");
            return ColorInfo.SDR_BT709_LIMITED;
        }
    }

    public void flush() {
        this.pendingFlushCount++;
        ((VideoFrameRenderControl) Assertions.checkStateNotNull(this.videoFrameRenderControl)).flush();
        ((HandlerWrapper) Assertions.checkStateNotNull(this.handler)).post(new kkk(this, 7));
    }

    public void flushInternal() {
        int i = this.pendingFlushCount - 1;
        this.pendingFlushCount = i;
        if (i <= 0) {
            if (i >= 0) {
                ((VideoFrameRenderControl) Assertions.checkStateNotNull(this.videoFrameRenderControl)).flush();
                return;
            }
            throw new IllegalStateException(String.valueOf(this.pendingFlushCount));
        }
    }

    public static ColorInfo getAdjustedInputColorInfo(@Nullable ColorInfo colorInfo) {
        if (colorInfo == null || !colorInfo.isDataSpaceValid()) {
            return ColorInfo.SDR_BT709_LIMITED;
        }
        return colorInfo;
    }

    public boolean hasReleasedFrame(long j) {
        if (this.pendingFlushCount != 0 || !((VideoFrameRenderControl) Assertions.checkStateNotNull(this.videoFrameRenderControl)).hasReleasedFrame(j)) {
            return false;
        }
        return true;
    }

    private boolean isOriginalPresentationTimeUs(long j, float f) {
        long j2 = (long) (1000000.0f / f);
        long j3 = j / j2;
        long j4 = j3 * j2;
        long j5 = (j3 + 1) * j2;
        if (j <= j4 + 5000 || j >= j5 - 5000) {
            return true;
        }
        return false;
    }

    public boolean isReady() {
        if (this.pendingFlushCount != 0 || !((VideoFrameRenderControl) Assertions.checkStateNotNull(this.videoFrameRenderControl)).isReady()) {
            return false;
        }
        return true;
    }

    public /* synthetic */ void lambda$dropFrame$4(VideoSink.Listener listener) {
        listener.onFrameDropped((VideoSink) Assertions.checkStateNotNull(this.videoSinkImpl));
    }

    public /* synthetic */ void lambda$onError$1(VideoFrameProcessingException videoFrameProcessingException, VideoSink.Listener listener) {
        Log.e(TAG, "VideoFrameProcessingException error: " + videoFrameProcessingException.getMessage());
        VideoSinkImpl videoSinkImpl = this.videoSinkImpl;
        if (videoSinkImpl != null && videoSinkImpl.inputFormat != null) {
            listener.onError(this.videoSinkImpl, new VideoSink.VideoSinkException(videoFrameProcessingException, this.videoSinkImpl.inputFormat));
        }
    }

    private void maybeSetOutputSurfaceInfo(@Nullable Surface surface, int i, int i2) {
        SurfaceInfo surfaceInfo;
        if (this.videoGraph != null) {
            if (surface != null) {
                surfaceInfo = new SurfaceInfo(surface, i, i2);
            } else {
                surfaceInfo = null;
            }
            this.videoGraph.setOutputSurfaceInfo(surfaceInfo);
            ((VideoFrameReleaseControl) Assertions.checkNotNull(this.videoFrameReleaseControl)).setOutputSurface(surface);
        }
    }

    public void onStreamOffsetChange(long j, long j2) {
        ((VideoFrameRenderControl) Assertions.checkStateNotNull(this.videoFrameRenderControl)).onStreamOffsetChange(j, j2);
    }

    public void setListener(VideoSink.Listener listener, Executor executor) {
        if (Objects.equals(listener, this.listener)) {
            Assertions.checkState(Objects.equals(executor, this.listenerExecutor));
            return;
        }
        this.listener = listener;
        this.listenerExecutor = executor;
    }

    public void setPlaybackSpeed(float f) {
        ((VideoFrameRenderControl) Assertions.checkStateNotNull(this.videoFrameRenderControl)).setPlaybackSpeed(f);
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoSinkProvider
    public void clearOutputSurfaceInfo() {
        Size size = Size.UNKNOWN;
        maybeSetOutputSurfaceInfo(null, size.getWidth(), size.getHeight());
        this.currentSurfaceAndSize = null;
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoFrameRenderControl.FrameRenderer
    public void dropFrame() {
        this.listenerExecutor.execute(new mu0(5, this, this.listener));
        ((PreviewingVideoGraph) Assertions.checkStateNotNull(this.videoGraph)).renderOutputFrame(-2);
    }

    @Nullable
    public Surface getOutputSurface() {
        Pair<Surface, Size> pair = this.currentSurfaceAndSize;
        if (pair != null) {
            return (Surface) pair.first;
        }
        return null;
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoSinkProvider
    public VideoSink getSink() {
        return (VideoSink) Assertions.checkStateNotNull(this.videoSinkImpl);
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoSinkProvider
    @Nullable
    public VideoFrameReleaseControl getVideoFrameReleaseControl() {
        return this.videoFrameReleaseControl;
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoSinkProvider
    public void initialize(Format format) {
        boolean z;
        boolean z2 = false;
        if (this.state == 0) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkState(z);
        Assertions.checkStateNotNull(this.videoEffects);
        if (!(this.videoFrameRenderControl == null || this.videoFrameReleaseControl == null)) {
            z2 = true;
        }
        Assertions.checkState(z2);
        this.handler = this.clock.createHandler((Looper) Assertions.checkStateNotNull(Looper.myLooper()), null);
        ColorInfo adjustedInputColorInfo = getAdjustedInputColorInfo(format.colorInfo);
        ColorInfo convertOutputColorInfo = convertOutputColorInfo(adjustedInputColorInfo, this.mDisabledOriginalColorInfo);
        try {
            PreviewingVideoGraph.Factory factory = this.previewingVideoGraphFactory;
            Context context = this.context;
            DebugViewProvider debugViewProvider = DebugViewProvider.NONE;
            HandlerWrapper handlerWrapper = this.handler;
            Objects.requireNonNull(handlerWrapper);
            this.videoGraph = factory.create(context, adjustedInputColorInfo, convertOutputColorInfo, debugViewProvider, this, new Executor() { // from class: com.oplus.aiunit.vision.oo4
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    HandlerWrapper.this.post(runnable);
                }
            }, ImmutableList.of(), 0);
            Pair<Surface, Size> pair = this.currentSurfaceAndSize;
            if (pair != null) {
                Size size = (Size) pair.second;
                maybeSetOutputSurfaceInfo((Surface) pair.first, size.getWidth(), size.getHeight());
            }
            VideoSinkImpl videoSinkImpl = new VideoSinkImpl(this.context, this, this.videoGraph);
            this.videoSinkImpl = videoSinkImpl;
            videoSinkImpl.setVideoEffects((List) Assertions.checkNotNull(this.videoEffects));
            this.state = 1;
        } catch (VideoFrameProcessingException e) {
            throw new VideoSink.VideoSinkException(e, format);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoSinkProvider
    public boolean isInitialized() {
        if (this.state == 1) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoSinkProvider
    public boolean isReachedEndPosition() {
        if (!hasReleasedFrame(this.mExpectedEndBufferPresentationTimeUs - 5000) || !this.mIsReachEndPresentationTimeUs) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.tbl.exoplayer2.VideoGraph.Listener
    public void onEnded(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // com.oplus.tbl.exoplayer2.VideoGraph.Listener
    public void onError(VideoFrameProcessingException videoFrameProcessingException) {
        this.listenerExecutor.execute(new Runnable(videoFrameProcessingException, this.listener) { // from class: com.oplus.aiunit.vision.mo4
            public final /* synthetic */ VideoFrameProcessingException b;
            public final /* synthetic */ VideoSink.Listener c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CompositingVideoSinkProvider.this.lambda$onError$1(this.b, this.c);
            }
        });
    }

    @Override // com.oplus.tbl.exoplayer2.VideoGraph.Listener
    public void onOutputFrameAvailableForRendering(long j) {
        if (this.pendingFlushCount <= 0) {
            ((VideoFrameRenderControl) Assertions.checkStateNotNull(this.videoFrameRenderControl)).onOutputFrameAvailableForRendering(j);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.VideoGraph.Listener
    public void onOutputSizeChanged(int i, int i2) {
        ((VideoFrameRenderControl) Assertions.checkStateNotNull(this.videoFrameRenderControl)).onOutputSizeChanged(i, i2);
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoFrameRenderControl.FrameRenderer
    public void onVideoSizeChanged(VideoSize videoSize) {
        this.outputFormat = new Format.Builder().setWidth(videoSize.width).setHeight(videoSize.height).setSampleMimeType(MimeTypes.VIDEO_RAW).build();
        this.listenerExecutor.execute(new Runnable((VideoSinkImpl) Assertions.checkStateNotNull(this.videoSinkImpl), videoSize) { // from class: com.oplus.tbl.exoplayer2.video.a
            public final /* synthetic */ CompositingVideoSinkProvider.VideoSinkImpl b;
            public final /* synthetic */ VideoSize c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                VideoSink.Listener.this.onVideoSizeChanged(this.b, this.c);
            }
        });
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoSinkProvider
    public void release() {
        if (this.state != 2) {
            HandlerWrapper handlerWrapper = this.handler;
            if (handlerWrapper != null) {
                handlerWrapper.removeCallbacksAndMessages(null);
            }
            PreviewingVideoGraph previewingVideoGraph = this.videoGraph;
            if (previewingVideoGraph != null) {
                previewingVideoGraph.release();
            }
            this.currentSurfaceAndSize = null;
            this.state = 2;
            this.mExpectedEndBufferPresentationTimeUs = -9223372036854775807L;
            this.mIsReachEndPresentationTimeUs = false;
            this.mDisabledOriginalColorInfo = false;
        }
    }

    public void render(long j, long j2) {
        if (this.pendingFlushCount == 0 && this.currentSurfaceAndSize != null) {
            ((VideoFrameRenderControl) Assertions.checkStateNotNull(this.videoFrameRenderControl)).render(j, j2);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoFrameRenderControl.FrameRenderer
    public void renderFrame(long j, long j2, long j3, boolean z) {
        boolean z2;
        if (!this.mIsReachEndPresentationTimeUs) {
            if (z && this.listenerExecutor != NO_OP_EXECUTOR) {
                this.listenerExecutor.execute(new Runnable((VideoSinkImpl) Assertions.checkStateNotNull(this.videoSinkImpl)) { // from class: com.oplus.tbl.exoplayer2.video.b
                    public final /* synthetic */ CompositingVideoSinkProvider.VideoSinkImpl b;

                    {
                        this.b = r2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoSink.Listener.this.onFirstFrameRendered(this.b);
                    }
                });
            }
            if (this.videoFrameMetadataListener != null) {
                Format format = this.outputFormat;
                if (format == null) {
                    format = new Format.Builder().build();
                }
                this.videoFrameMetadataListener.onVideoFrameAboutToBeRendered(j2 - j3, this.clock.nanoTime(), format, null);
            }
            ((PreviewingVideoGraph) Assertions.checkStateNotNull(this.videoGraph)).renderOutputFrame(j);
            long j4 = this.mExpectedEndBufferPresentationTimeUs;
            if (j4 != -9223372036854775807L && hasReleasedFrame(j4 - 5000)) {
                if (C.usToMs(j2) == C.usToMs(this.mExpectedEndBufferPresentationTimeUs) || isOriginalPresentationTimeUs(j2, ((Format) Assertions.checkStateNotNull(((VideoSinkImpl) Assertions.checkStateNotNull(this.videoSinkImpl)).inputFormat)).frameRate)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.mIsReachEndPresentationTimeUs = z2;
                if (z2) {
                    Log.d(TAG, "real end frame rendered is " + j2);
                }
            }
        }
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoSinkProvider
    public void setClock(Clock clock) {
        Assertions.checkState(!isInitialized());
        this.clock = clock;
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoSinkProvider
    public void setExpectedEndPresentationTimeUs(long j) {
        this.mExpectedEndBufferPresentationTimeUs = j;
        if (j == -9223372036854775807L) {
            this.mIsReachEndPresentationTimeUs = false;
            Log.d(TAG, "reset flag of end position");
        }
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoSinkProvider
    public void setOutputColorInfo(boolean z, int i) {
        this.mDisabledOriginalColorInfo = z;
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoSinkProvider
    public void setOutputSurfaceInfo(Surface surface, Size size) {
        Pair<Surface, Size> pair = this.currentSurfaceAndSize;
        if (pair == null || !((Surface) pair.first).equals(surface) || !((Size) this.currentSurfaceAndSize.second).equals(size)) {
            this.currentSurfaceAndSize = Pair.create(surface, size);
            maybeSetOutputSurfaceInfo(surface, size.getWidth(), size.getHeight());
        }
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoSinkProvider
    public void setPendingVideoEffects(List<Effect> list) {
        this.videoEffects = list;
        if (isInitialized()) {
            ((VideoSinkImpl) Assertions.checkStateNotNull(this.videoSinkImpl)).setPendingVideoEffects(list);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoSinkProvider
    public void setStreamOffsetUs(long j) {
        ((VideoSinkImpl) Assertions.checkStateNotNull(this.videoSinkImpl)).setStreamOffsetUs(j);
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoSinkProvider
    public void setVideoEffects(List<Effect> list) {
        this.videoEffects = list;
        if (isInitialized()) {
            ((VideoSinkImpl) Assertions.checkStateNotNull(this.videoSinkImpl)).setVideoEffects(list);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoSinkProvider
    public void setVideoFrameMetadataListener(VideoFrameMetadataListener videoFrameMetadataListener) {
        this.videoFrameMetadataListener = videoFrameMetadataListener;
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoSinkProvider
    public void setVideoFrameReleaseControl(VideoFrameReleaseControl videoFrameReleaseControl) {
        Assertions.checkState(!isInitialized());
        this.videoFrameReleaseControl = videoFrameReleaseControl;
        this.videoFrameRenderControl = new VideoFrameRenderControl(this, videoFrameReleaseControl);
    }

    private CompositingVideoSinkProvider(Builder builder) {
        this.context = builder.context;
        this.previewingVideoGraphFactory = (PreviewingVideoGraph.Factory) Assertions.checkStateNotNull(builder.previewingVideoGraphFactory);
        this.clock = Clock.DEFAULT;
        this.listener = VideoSink.Listener.NO_OP;
        this.listenerExecutor = NO_OP_EXECUTOR;
        this.state = 0;
        this.mIsReachEndPresentationTimeUs = false;
        this.mExpectedEndBufferPresentationTimeUs = -9223372036854775807L;
        this.mDisabledOriginalColorInfo = false;
    }

    public static /* synthetic */ void lambda$static$0(Runnable runnable) {
    }
}
