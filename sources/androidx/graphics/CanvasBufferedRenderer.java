package androidx.graphics;

import android.graphics.ColorSpace;
import android.graphics.RenderNode;
import android.hardware.HardwareBuffer;
import android.os.Build;
import androidx.annotation.IntRange;
import androidx.annotation.RequiresApi;
import androidx.core.util.Consumer;
import androidx.graphics.surface.SurfaceControlCompat;
import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.hy2;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: CanvasBufferedRenderer.kt */
@RequiresApi(29)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\b\u0007\u0018\u0000 22\u00020\u0001:\u000512345B9\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\b\u0010\u001d\u001a\u00020\u001eH\u0016J\n\u0010\u001f\u001a\u00060\u0016R\u00020\u0000J\u001c\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$H\u0007J\u000e\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020'J\u0016\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*J&\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020*2\u0006\u0010/\u001a\u00020*2\u0006\u00100\u001a\u00020*R\u0017\u0010\u000b\u001a\u00020\u00038F¢\u0006\f\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012R\u000e\u0010\u0005\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00060\u0016R\u00020\u0000X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0019\u001a\u00020\u00078F¢\u0006\f\u0012\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u001c¨\u00066"}, d2 = {"Landroidx/graphics/CanvasBufferedRenderer;", "Ljava/lang/AutoCloseable;", "width", "", "height", "mFormat", "mUsage", "", "mMaxBuffers", "useImpl", "(IIIJII)V", "bufferFormat", "getBufferFormat$annotations", "()V", "getBufferFormat", "()I", "isClosed", "", "()Z", "mImpl", "Landroidx/graphics/CanvasBufferedRenderer$Impl;", "mRenderRequest", "Landroidx/graphics/CanvasBufferedRenderer$RenderRequest;", "maxBuffers", "getMaxBuffers", "usageFlags", "getUsageFlags$annotations", "getUsageFlags", "()J", "close", "", "obtainRenderRequest", "releaseBuffer", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "fence", "Landroidx/hardware/SyncFenceCompat;", "setContentRoot", "renderNode", "Landroid/graphics/RenderNode;", "setLightSourceAlpha", "ambientShadowAlpha", "", "spotShadowAlpha", "setLightSourceGeometry", "lightX", "lightY", "lightZ", "lightRadius", "Builder", "Companion", "Impl", "RenderRequest", "RenderResult", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CanvasBufferedRenderer implements AutoCloseable {
    public static final Companion Companion = new Companion(null);
    public static final int DEFAULT_IMPL = 0;
    private static final ColorSpace DefaultColorSpace;
    public static final int USE_V29_IMPL_WITH_REDRAW = 1;
    public static final int USE_V29_IMPL_WITH_SINGLE_BUFFER = 2;
    private final int mFormat;
    private final Impl mImpl;
    private final int mMaxBuffers;
    private final RenderRequest mRenderRequest;
    private final long mUsage;

    /* compiled from: CanvasBufferedRenderer.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003J\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\u0011J\u0010\u0010\u0012\u001a\u00020\u00002\b\b\u0001\u0010\u0013\u001a\u00020\u0003J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/graphics/CanvasBufferedRenderer$Builder;", "", "width", "", "height", "(II)V", "mBufferFormat", "mImpl", "mMaxBuffers", "mUsageFlags", "", "build", "Landroidx/graphics/CanvasBufferedRenderer;", "setBufferFormat", "format", "setImpl", "impl", "setImpl$graphics_core_release", "setMaxBuffers", "numBuffers", "setUsageFlags", "usageFlags", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCanvasBufferedRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CanvasBufferedRenderer.kt\nandroidx/graphics/CanvasBufferedRenderer$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,535:1\n1#2:536\n*E\n"})
    /* loaded from: classes.dex */
    public static final class Builder {
        private final int height;
        private int mImpl;
        private final int width;
        private int mBufferFormat = 1;
        private int mMaxBuffers = 3;
        private long mUsageFlags = 2816;

        public Builder(int i, int i2) {
            this.width = i;
            this.height = i2;
            if (i <= 0 || i2 <= 0) {
                throw new IllegalArgumentException(cfi.a("Invalid dimensions provided, width and height must be > 0. width: ", i, " height: ", i2));
            }
        }

        public final CanvasBufferedRenderer build() {
            return new CanvasBufferedRenderer(this.width, this.height, this.mBufferFormat, this.mUsageFlags, this.mMaxBuffers, this.mImpl);
        }

        public final Builder setBufferFormat(int i) {
            this.mBufferFormat = i;
            return this;
        }

        public final Builder setImpl$graphics_core_release(int i) {
            this.mImpl = i;
            return this;
        }

        public final Builder setMaxBuffers(@IntRange(from = 1, to = 64) int i) {
            boolean z;
            if (i > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.mMaxBuffers = i;
                return this;
            }
            throw new IllegalArgumentException("Must have at least 1 buffer".toString());
        }

        public final Builder setUsageFlags(long j) {
            this.mUsageFlags = j | 2816;
            return this;
        }
    }

    /* compiled from: CanvasBufferedRenderer.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Landroidx/graphics/CanvasBufferedRenderer$Companion;", "", "()V", "DEFAULT_IMPL", "", "DefaultColorSpace", "Landroid/graphics/ColorSpace;", "getDefaultColorSpace", "()Landroid/graphics/ColorSpace;", "USE_V29_IMPL_WITH_REDRAW", "USE_V29_IMPL_WITH_SINGLE_BUFFER", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ColorSpace getDefaultColorSpace() {
            return CanvasBufferedRenderer.DefaultColorSpace;
        }

        private Companion() {
        }
    }

    /* compiled from: CanvasBufferedRenderer.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J*\u0010\u0004\u001a\u00020\u00032\n\u0010\u0005\u001a\u00060\u0006R\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&J\b\u0010\r\u001a\u00020\u000eH&J\u001a\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H&J(\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0019H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006 À\u0006\u0001"}, d2 = {"Landroidx/graphics/CanvasBufferedRenderer$Impl;", "Ljava/lang/AutoCloseable;", "close", "", "draw", SearchProtocol.ARG_REQUEST, "Landroidx/graphics/CanvasBufferedRenderer$RenderRequest;", "Landroidx/graphics/CanvasBufferedRenderer;", "executor", "Ljava/util/concurrent/Executor;", Constants.METHOD_CALLBACK, "Landroidx/core/util/Consumer;", "Landroidx/graphics/CanvasBufferedRenderer$RenderResult;", "isClosed", "", "releaseBuffer", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "syncFence", "Landroidx/hardware/SyncFenceCompat;", "setContentRoot", "renderNode", "Landroid/graphics/RenderNode;", "setLightSourceAlpha", "ambientShadowAlpha", "", "spotShadowAlpha", "setLightSourceGeometry", "lightX", "lightY", "lightZ", "lightRadius", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface Impl extends AutoCloseable {
        @Override // java.lang.AutoCloseable
        void close();

        void draw(RenderRequest renderRequest, Executor executor, Consumer<RenderResult> consumer);

        boolean isClosed();

        void releaseBuffer(HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat);

        void setContentRoot(RenderNode renderNode);

        void setLightSourceAlpha(float f, float f2);

        void setLightSourceGeometry(float f, float f2, float f3, float f4);
    }

    /* compiled from: CanvasBufferedRenderer.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0004\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\u001b\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\tH@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u001bJ\u0012\u0010\f\u001a\u00060\u0000R\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\tJ\r\u0010\u001e\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u001fJ\u0014\u0010 \u001a\u00060\u0000R\u00020\u001c2\b\b\u0001\u0010!\u001a\u00020\u000bJ\u0014\u0010\"\u001a\u00060\u0000R\u00020\u001c2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\u0003\u001a\u00020\u00048@X\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\t8@X\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u000b8@X\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0002\u0004\n\u0002\b\u0019¨\u0006#"}, d2 = {"Landroidx/graphics/CanvasBufferedRenderer$RenderRequest;", "", "(Landroidx/graphics/CanvasBufferedRenderer;)V", "colorSpace", "Landroid/graphics/ColorSpace;", "getColorSpace$graphics_core_release", "()Landroid/graphics/ColorSpace;", "mColorSpace", "mPreserveContents", "", "mTransform", "", "preserveContents", "getPreserveContents$graphics_core_release", "()Z", "transform", "getTransform$graphics_core_release", "()I", "draw", "Landroidx/graphics/CanvasBufferedRenderer$RenderResult;", "waitForFence", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "drawAsync", "", "executor", "Ljava/util/concurrent/Executor;", Constants.METHOD_CALLBACK, "Landroidx/core/util/Consumer;", "Landroidx/graphics/CanvasBufferedRenderer;", "preserve", "reset", "reset$graphics_core_release", "setBufferTransform", "bufferTransform", "setColorSpace", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCanvasBufferedRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CanvasBufferedRenderer.kt\nandroidx/graphics/CanvasBufferedRenderer$RenderRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,535:1\n1#2:536\n314#3,11:537\n*S KotlinDebug\n*F\n+ 1 CanvasBufferedRenderer.kt\nandroidx/graphics/CanvasBufferedRenderer$RenderRequest\n*L\n328#1:537,11\n*E\n"})
    /* loaded from: classes.dex */
    public final class RenderRequest {
        private ColorSpace mColorSpace = CanvasBufferedRenderer.Companion.getDefaultColorSpace();
        private boolean mPreserveContents;
        private int mTransform;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public RenderRequest() {
        }

        public static /* synthetic */ Object draw$default(RenderRequest renderRequest, boolean z, Continuation continuation, int i, Object obj) {
            if ((i & 1) != 0) {
                z = true;
            }
            return renderRequest.draw(z, continuation);
        }

        public final Object draw(boolean z, Continuation<? super RenderResult> continuation) {
            if (!CanvasBufferedRenderer.this.isClosed()) {
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
                cancellableContinuationImpl.initCancellability();
                drawAsync(new hy2(), new CanvasBufferedRenderer$RenderRequest$draw$3$2(z, cancellableContinuationImpl));
                Object result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return result;
            }
            throw new IllegalStateException("Attempt to draw after renderer has been closed".toString());
        }

        public final void drawAsync(Executor executor, Consumer<RenderResult> consumer) {
            Intrinsics.checkNotNullParameter(executor, "executor");
            Intrinsics.checkNotNullParameter(consumer, Constants.METHOD_CALLBACK);
            if (!CanvasBufferedRenderer.this.isClosed()) {
                CanvasBufferedRenderer.this.mImpl.draw(this, executor, consumer);
                return;
            }
            throw new IllegalStateException("Attempt to draw after renderer has been closed");
        }

        public final ColorSpace getColorSpace$graphics_core_release() {
            return this.mColorSpace;
        }

        public final boolean getPreserveContents$graphics_core_release() {
            return this.mPreserveContents;
        }

        public final int getTransform$graphics_core_release() {
            return this.mTransform;
        }

        public final RenderRequest preserveContents(boolean z) {
            this.mPreserveContents = z;
            return this;
        }

        public final void reset$graphics_core_release() {
            this.mColorSpace = CanvasBufferedRenderer.Companion.getDefaultColorSpace();
            this.mTransform = 0;
            this.mPreserveContents = false;
        }

        public final RenderRequest setBufferTransform(@SurfaceControlCompat.Companion.BufferTransform int i) {
            boolean z;
            if (i == 0 || i == 4 || i == 3 || i == 7) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.mTransform = i;
                return this;
            }
            throw new IllegalArgumentException(bic.a("Invalid transform provided, must be one of the SurfaceControlCompat.BufferTransform values received: ", i));
        }

        public final RenderRequest setColorSpace(ColorSpace colorSpace) {
            if (colorSpace == null) {
                colorSpace = CanvasBufferedRenderer.Companion.getDefaultColorSpace();
            }
            this.mColorSpace = colorSpace;
            return this;
        }
    }

    /* compiled from: CanvasBufferedRenderer.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\t\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/graphics/CanvasBufferedRenderer$RenderResult;", "", com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER, "Landroid/hardware/HardwareBuffer;", "mFence", "Landroidx/hardware/SyncFenceCompat;", "mStatus", "", "(Landroid/hardware/HardwareBuffer;Landroidx/hardware/SyncFenceCompat;I)V", "fence", "getFence", "()Landroidx/hardware/SyncFenceCompat;", "hardwareBuffer", "getHardwareBuffer", "()Landroid/hardware/HardwareBuffer;", "status", "getStatus", "()I", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class RenderResult {
        public static final Companion Companion = new Companion(null);
        public static final int ERROR_UNKNOWN = 1;
        public static final int SUCCESS = 0;
        private final HardwareBuffer buffer;
        private final SyncFenceCompat mFence;
        private final int mStatus;

        /* compiled from: CanvasBufferedRenderer.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Landroidx/graphics/CanvasBufferedRenderer$RenderResult$Companion;", "", "()V", "ERROR_UNKNOWN", "", "SUCCESS", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        public RenderResult(HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat, int i) {
            Intrinsics.checkNotNullParameter(hardwareBuffer, com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
            this.buffer = hardwareBuffer;
            this.mFence = syncFenceCompat;
            this.mStatus = i;
        }

        public final SyncFenceCompat getFence() {
            return this.mFence;
        }

        public final HardwareBuffer getHardwareBuffer() {
            return this.buffer;
        }

        public final int getStatus() {
            return this.mStatus;
        }
    }

    static {
        ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        Intrinsics.checkNotNullExpressionValue(colorSpace, "get(ColorSpace.Named.SRGB)");
        DefaultColorSpace = colorSpace;
    }

    public CanvasBufferedRenderer(int i, int i2, int i3, long j, int i4, int i5) {
        Impl impl;
        this.mFormat = i3;
        this.mUsage = j;
        this.mMaxBuffers = i4;
        if (Build.VERSION.SDK_INT < 34 || i5 != 0) {
            impl = new CanvasBufferedRendererV29(i, i2, i3, j, i4, i5);
        } else {
            impl = new CanvasBufferedRendererV34(i, i2, i3, j, i4, null, 32, null);
        }
        this.mImpl = impl;
        this.mRenderRequest = new RenderRequest();
    }

    public static /* synthetic */ void releaseBuffer$default(CanvasBufferedRenderer canvasBufferedRenderer, HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat, int i, Object obj) {
        if ((i & 2) != 0) {
            syncFenceCompat = null;
        }
        canvasBufferedRenderer.releaseBuffer(hardwareBuffer, syncFenceCompat);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.mImpl.close();
    }

    public final int getBufferFormat() {
        return this.mFormat;
    }

    public final int getMaxBuffers() {
        return this.mMaxBuffers;
    }

    public final long getUsageFlags() {
        return this.mUsage;
    }

    public final boolean isClosed() {
        return this.mImpl.isClosed();
    }

    public final RenderRequest obtainRenderRequest() {
        this.mRenderRequest.reset$graphics_core_release();
        return this.mRenderRequest;
    }

    @JvmOverloads
    public final void releaseBuffer(HardwareBuffer hardwareBuffer) {
        Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        releaseBuffer$default(this, hardwareBuffer, null, 2, null);
    }

    public final void setContentRoot(RenderNode renderNode) {
        Intrinsics.checkNotNullParameter(renderNode, "renderNode");
        this.mImpl.setContentRoot(renderNode);
    }

    public final void setLightSourceAlpha(float f, float f2) {
        this.mImpl.setLightSourceAlpha(f, f2);
    }

    public final void setLightSourceGeometry(float f, float f2, float f3, float f4) {
        this.mImpl.setLightSourceGeometry(f, f2, f3, f4);
    }

    @JvmOverloads
    public final void releaseBuffer(HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat) {
        Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        this.mImpl.releaseBuffer(hardwareBuffer, syncFenceCompat);
    }

    public /* synthetic */ CanvasBufferedRenderer(int i, int i2, int i3, long j, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, j, i4, (i6 & 32) != 0 ? 0 : i5);
    }

    public static /* synthetic */ void getBufferFormat$annotations() {
    }

    public static /* synthetic */ void getUsageFlags$annotations() {
    }
}
