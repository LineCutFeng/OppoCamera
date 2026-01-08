package androidx.graphics;

import android.annotation.SuppressLint;
import android.graphics.BlendMode;
import android.graphics.ColorSpace;
import android.graphics.HardwareBufferRenderer;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.hardware.HardwareBuffer;
import android.hardware.SyncFence;
import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.core.util.Consumer;
import androidx.core.view.ViewCompat;
import androidx.graphics.CanvasBufferedRenderer;
import androidx.graphics.CanvasBufferedRendererV34;
import androidx.graphics.surface.JniBindings;
import androidx.hardware.BufferPool;
import androidx.hardware.FileDescriptorMonitor;
import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.vision.ky2;
import com.oplus.aiunit.vision.ly2;
import com.oplus.aiunit.vision.my2;
import com.oplus.aiunit.vision.ny2;
import com.oplus.aiunit.vision.oy2;
import com.oplus.aiunit.vision.py2;
import com.oplus.aiunit.vision.qy2;
import com.oplus.aiunit.vision.ry2;
import com.oplus.aiunit.vision.sy2;
import com.oplus.aiunit.vision.ty2;
import com.oplus.aiunit.vision.uy2;
import com.oplus.aiunit.vision.vy2;
import com.oplus.aiunit.vision.xy2;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CanvasBufferedRendererV34.kt */
@RequiresApi(34)
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u0000 82\u00020\u0001:\u000289B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016J*\u0010\u001e\u001a\u00020\u001d2\n\u0010\u001f\u001a\u00060 R\u00020!2\u0006\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0017J\b\u0010'\u001a\u00020\u0019H\u0016J\b\u0010(\u001a\u00020\u0011H\u0002J\u001a\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u0010\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\u000fH\u0016J\u0018\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\rH\u0016J(\u00103\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\r2\u0006\u00106\u001a\u00020\r2\u0006\u00107\u001a\u00020\rH\u0016R\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u0017X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Landroidx/graphics/CanvasBufferedRendererV34;", "Landroidx/graphics/CanvasBufferedRenderer$Impl;", "mWidth", "", "mHeight", "mFormat", "mUsage", "", "maxBuffers", "mFdMonitor", "Landroidx/graphics/SharedFileDescriptorMonitor;", "(IIIJILandroidx/graphics/SharedFileDescriptorMonitor;)V", "mAmbientShadowAlpha", "", "mContentNode", "Landroid/graphics/RenderNode;", "mCurrentBufferProvider", "Landroidx/graphics/CanvasBufferedRendererV34$HardwareBufferProvider;", "mLightRadius", "mLightX", "mLightY", "mLightZ", "mPool", "Landroidx/hardware/BufferPool;", "mPreserveContents", "", "mRootNode", "mSpotShadowAlpha", "close", "", "draw", SearchProtocol.ARG_REQUEST, "Landroidx/graphics/CanvasBufferedRenderer$RenderRequest;", "Landroidx/graphics/CanvasBufferedRenderer;", "executor", "Ljava/util/concurrent/Executor;", Constants.METHOD_CALLBACK, "Landroidx/core/util/Consumer;", "Landroidx/graphics/CanvasBufferedRenderer$RenderResult;", "isClosed", "obtainBufferEntry", "releaseBuffer", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "syncFence", "Landroidx/hardware/SyncFenceCompat;", "setContentRoot", "renderNode", "setLightSourceAlpha", "ambientShadowAlpha", "spotShadowAlpha", "setLightSourceGeometry", "lightX", "lightY", "lightZ", "lightRadius", "Companion", "HardwareBufferProvider", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCanvasBufferedRendererV34.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CanvasBufferedRendererV34.kt\nandroidx/graphics/CanvasBufferedRendererV34\n+ 2 BufferPool.kt\nandroidx/hardware/BufferPool\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,225:1\n46#2,2:226\n1#3:228\n*S KotlinDebug\n*F\n+ 1 CanvasBufferedRendererV34.kt\nandroidx/graphics/CanvasBufferedRendererV34\n*L\n83#1:226,2\n83#1:228\n*E\n"})
/* loaded from: classes.dex */
public final class CanvasBufferedRendererV34 implements CanvasBufferedRenderer.Impl {
    public static final Companion Companion = new Companion(null);
    private static final ReentrantLock monitorLock = new ReentrantLock();
    private static SharedFileDescriptorMonitor sharedFdMonitor;
    private float mAmbientShadowAlpha;
    private RenderNode mContentNode;
    private HardwareBufferProvider mCurrentBufferProvider;
    private final SharedFileDescriptorMonitor mFdMonitor;
    private final int mFormat;
    private final int mHeight;
    private float mLightRadius;
    private float mLightX;
    private float mLightY;
    private float mLightZ;
    private final BufferPool<HardwareBufferProvider> mPool;
    private boolean mPreserveContents;
    private final RenderNode mRootNode;
    private float mSpotShadowAlpha;
    private final long mUsage;
    private final int mWidth;

    /* compiled from: CanvasBufferedRendererV34.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Landroidx/graphics/CanvasBufferedRendererV34$Companion;", "", "()V", "monitorLock", "Ljava/util/concurrent/locks/ReentrantLock;", "sharedFdMonitor", "Landroidx/graphics/SharedFileDescriptorMonitor;", "obtainSharedFdMonitor", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCanvasBufferedRendererV34.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CanvasBufferedRendererV34.kt\nandroidx/graphics/CanvasBufferedRendererV34$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,225:1\n1#2:226\n*E\n"})
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SharedFileDescriptorMonitor obtainSharedFdMonitor() {
            boolean nIsHwuiUsingVulkanRenderer = JniBindings.Companion.nIsHwuiUsingVulkanRenderer();
            if (Build.VERSION.SDK_INT != 34 || !nIsHwuiUsingVulkanRenderer) {
                return null;
            }
            ReentrantLock reentrantLock = CanvasBufferedRendererV34.monitorLock;
            reentrantLock.lock();
            try {
                SharedFileDescriptorMonitor sharedFileDescriptorMonitor = CanvasBufferedRendererV34.sharedFdMonitor;
                if (sharedFileDescriptorMonitor == null || !sharedFileDescriptorMonitor.isMonitoring()) {
                    FileDescriptorMonitor fileDescriptorMonitor = new FileDescriptorMonitor(null, 0, false, 7, null);
                    fileDescriptorMonitor.startMonitoring();
                    SharedFileDescriptorMonitor sharedFileDescriptorMonitor2 = new SharedFileDescriptorMonitor(fileDescriptorMonitor);
                    CanvasBufferedRendererV34.sharedFdMonitor = sharedFileDescriptorMonitor2;
                    sharedFileDescriptorMonitor = sharedFileDescriptorMonitor2;
                }
                return sharedFileDescriptorMonitor;
            } finally {
                reentrantLock.unlock();
            }
        }

        private Companion() {
        }
    }

    /* compiled from: CanvasBufferedRendererV34.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÂ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u00038VX\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Landroidx/graphics/CanvasBufferedRendererV34$HardwareBufferProvider;", "Landroidx/hardware/BufferPool$BufferProvider;", com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER, "Landroid/hardware/HardwareBuffer;", "renderer", "Landroid/graphics/HardwareBufferRenderer;", "(Landroid/hardware/HardwareBuffer;Landroid/graphics/HardwareBufferRenderer;)V", "hardwareBuffer", "getHardwareBuffer", "()Landroid/hardware/HardwareBuffer;", "getRenderer", "()Landroid/graphics/HardwareBufferRenderer;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "release", "", "toString", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class HardwareBufferProvider implements BufferPool.BufferProvider {
        private final HardwareBuffer buffer;
        private final HardwareBufferRenderer renderer;

        public HardwareBufferProvider(HardwareBuffer hardwareBuffer, HardwareBufferRenderer hardwareBufferRenderer) {
            Intrinsics.checkNotNullParameter(hardwareBuffer, com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
            Intrinsics.checkNotNullParameter(hardwareBufferRenderer, "renderer");
            this.buffer = hardwareBuffer;
            this.renderer = hardwareBufferRenderer;
        }

        private final HardwareBuffer component1() {
            return this.buffer;
        }

        public static /* synthetic */ HardwareBufferProvider copy$default(HardwareBufferProvider hardwareBufferProvider, HardwareBuffer hardwareBuffer, HardwareBufferRenderer hardwareBufferRenderer, int i, Object obj) {
            if ((i & 1) != 0) {
                hardwareBuffer = hardwareBufferProvider.buffer;
            }
            if ((i & 2) != 0) {
                hardwareBufferRenderer = hardwareBufferProvider.renderer;
            }
            return hardwareBufferProvider.copy(hardwareBuffer, hardwareBufferRenderer);
        }

        public final HardwareBufferRenderer component2() {
            return this.renderer;
        }

        public final HardwareBufferProvider copy(HardwareBuffer hardwareBuffer, HardwareBufferRenderer hardwareBufferRenderer) {
            Intrinsics.checkNotNullParameter(hardwareBuffer, com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
            Intrinsics.checkNotNullParameter(hardwareBufferRenderer, "renderer");
            return new HardwareBufferProvider(hardwareBuffer, hardwareBufferRenderer);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HardwareBufferProvider)) {
                return false;
            }
            HardwareBufferProvider hardwareBufferProvider = (HardwareBufferProvider) obj;
            if (Intrinsics.areEqual(this.buffer, hardwareBufferProvider.buffer) && Intrinsics.areEqual(this.renderer, hardwareBufferProvider.renderer)) {
                return true;
            }
            return false;
        }

        @Override // androidx.hardware.BufferPool.BufferProvider
        public HardwareBuffer getHardwareBuffer() {
            return this.buffer;
        }

        public final HardwareBufferRenderer getRenderer() {
            return this.renderer;
        }

        public int hashCode() {
            return xy2.a(this.renderer) + (this.buffer.hashCode() * 31);
        }

        @Override // androidx.hardware.BufferPool.BufferProvider
        public void release() {
            ky2.a(this.renderer);
            this.buffer.close();
        }

        public String toString() {
            return "HardwareBufferProvider(buffer=" + this.buffer + ", renderer=" + this.renderer + ')';
        }
    }

    public CanvasBufferedRendererV34(int i, int i2, int i3, long j, int i4, SharedFileDescriptorMonitor sharedFileDescriptorMonitor) {
        this.mWidth = i;
        this.mHeight = i2;
        this.mFormat = i3;
        this.mUsage = j;
        this.mFdMonitor = sharedFileDescriptorMonitor;
        if (sharedFileDescriptorMonitor != null) {
            sharedFileDescriptorMonitor.incrementRef();
        }
        this.mPool = new BufferPool<>(i4);
        RenderNode renderNode = new RenderNode("rootNode");
        renderNode.setPosition(0, 0, i, i2);
        renderNode.setClipToBounds(false);
        this.mRootNode = renderNode;
    }

    /* access modifiers changed from: private */
    public static final void draw$lambda$6(CanvasBufferedRendererV34 canvasBufferedRendererV34, float f, float f2, float f3, float f4, float f5, float f6, RenderNode renderNode, Executor executor, ColorSpace colorSpace, int i, Consumer consumer) {
        Intrinsics.checkNotNullParameter(canvasBufferedRendererV34, "this$0");
        Intrinsics.checkNotNullParameter(renderNode, "$renderNode");
        Intrinsics.checkNotNullParameter(executor, "$executor");
        Intrinsics.checkNotNullParameter(colorSpace, "$colorSpace");
        Intrinsics.checkNotNullParameter(consumer, "$callback");
        if (!canvasBufferedRendererV34.isClosed()) {
            HardwareBufferProvider obtainBufferEntry = canvasBufferedRendererV34.obtainBufferEntry();
            canvasBufferedRendererV34.mCurrentBufferProvider = obtainBufferEntry;
            HardwareBufferRenderer renderer = obtainBufferEntry.getRenderer();
            py2.a(renderer, f, f2);
            qy2.a(renderer, f3, f4, f5, f6);
            ry2.a(renderer, renderNode);
            HardwareBufferRenderer.RenderRequest a2 = sy2.a(renderer);
            ty2.a(a2, colorSpace);
            uy2.a(a2, i);
            vy2.a(a2, executor, new a(consumer, obtainBufferEntry));
        }
    }

    /* access modifiers changed from: private */
    public static final void draw$lambda$6$lambda$5$lambda$4$lambda$3(Consumer consumer, HardwareBufferProvider hardwareBufferProvider, HardwareBufferRenderer.RenderResult renderResult) {
        Intrinsics.checkNotNullParameter(consumer, "$callback");
        Intrinsics.checkNotNullParameter(hardwareBufferProvider, "$this_with");
        HardwareBuffer hardwareBuffer = hardwareBufferProvider.getHardwareBuffer();
        SyncFence a2 = ny2.a(renderResult);
        Intrinsics.checkNotNullExpressionValue(a2, "result.fence");
        consumer.accept(new CanvasBufferedRenderer.RenderResult(hardwareBuffer, new SyncFenceCompat(a2), oy2.a(renderResult)));
    }

    /* JADX INFO: finally extract failed */
    private final HardwareBufferProvider obtainBufferEntry() {
        BufferPool<HardwareBufferProvider> bufferPool = this.mPool;
        ReentrantLock access$getMLock$p = BufferPool.access$getMLock$p(bufferPool);
        access$getMLock$p.lock();
        try {
            BufferPool.BufferProvider access$obtainFromPool = BufferPool.access$obtainFromPool(bufferPool);
            if (access$obtainFromPool == null) {
                HardwareBuffer create = HardwareBuffer.create(this.mWidth, this.mHeight, this.mFormat, 1, this.mUsage);
                Intrinsics.checkNotNullExpressionValue(create, "create(mWidth, mHeight, mFormat, 1, mUsage)");
                my2.a();
                access$obtainFromPool = new HardwareBufferProvider(create, ly2.a(create));
                BufferPool.access$insert(bufferPool, access$obtainFromPool);
            }
            access$getMLock$p.unlock();
            return (HardwareBufferProvider) access$obtainFromPool;
        } catch (Throwable th) {
            access$getMLock$p.unlock();
            throw th;
        }
    }

    @Override // androidx.graphics.CanvasBufferedRenderer.Impl, java.lang.AutoCloseable
    public void close() {
        HardwareBufferRenderer renderer;
        this.mPool.close();
        SharedFileDescriptorMonitor sharedFileDescriptorMonitor = this.mFdMonitor;
        if (sharedFileDescriptorMonitor != null) {
            sharedFileDescriptorMonitor.decrementRef();
        }
        HardwareBufferProvider hardwareBufferProvider = this.mCurrentBufferProvider;
        if (hardwareBufferProvider != null && (renderer = hardwareBufferProvider.getRenderer()) != null) {
            ky2.a(renderer);
        }
    }

    @Override // androidx.graphics.CanvasBufferedRenderer.Impl
    @SuppressLint({"WrongConstant"})
    public void draw(CanvasBufferedRenderer.RenderRequest renderRequest, Executor executor, Consumer<CanvasBufferedRenderer.RenderResult> consumer) {
        boolean z;
        Intrinsics.checkNotNullParameter(renderRequest, SearchProtocol.ARG_REQUEST);
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(consumer, Constants.METHOD_CALLBACK);
        RenderNode renderNode = this.mContentNode;
        if (!this.mRootNode.hasDisplayList() || this.mPreserveContents != renderRequest.getPreserveContents$graphics_core_release()) {
            z = true;
        } else {
            z = false;
        }
        if (z && renderNode != null) {
            RecordingCanvas beginRecording = this.mRootNode.beginRecording();
            Intrinsics.checkNotNullExpressionValue(beginRecording, "mRootNode.beginRecording()");
            beginRecording.save();
            if (!renderRequest.getPreserveContents$graphics_core_release()) {
                beginRecording.drawColor(ViewCompat.MEASURED_STATE_MASK, BlendMode.CLEAR);
            }
            beginRecording.drawRenderNode(renderNode);
            beginRecording.restore();
            this.mRootNode.endRecording();
            this.mPreserveContents = renderRequest.getPreserveContents$graphics_core_release();
        }
        RenderNode renderNode2 = this.mRootNode;
        executor.execute(new Runnable(this.mAmbientShadowAlpha, this.mSpotShadowAlpha, this.mLightX, this.mLightY, this.mLightZ, this.mLightRadius, renderNode2, executor, renderRequest.getColorSpace$graphics_core_release(), renderRequest.getTransform$graphics_core_release(), consumer) { // from class: com.oplus.aiunit.vision.wy2
            public final /* synthetic */ float b;
            public final /* synthetic */ float c;
            public final /* synthetic */ float d;
            public final /* synthetic */ float e;
            public final /* synthetic */ float f;
            public final /* synthetic */ float g;
            public final /* synthetic */ RenderNode h;
            public final /* synthetic */ Executor i;
            public final /* synthetic */ ColorSpace j;
            public final /* synthetic */ int k;
            public final /* synthetic */ Consumer l;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
                this.g = r7;
                this.h = r8;
                this.i = r9;
                this.j = r10;
                this.k = r11;
                this.l = r12;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CanvasBufferedRendererV34.draw$lambda$6(CanvasBufferedRendererV34.this, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
            }
        });
    }

    @Override // androidx.graphics.CanvasBufferedRenderer.Impl
    public boolean isClosed() {
        return this.mPool.isClosed();
    }

    @Override // androidx.graphics.CanvasBufferedRenderer.Impl
    public void releaseBuffer(HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat) {
        Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        this.mPool.release(hardwareBuffer, syncFenceCompat);
    }

    @Override // androidx.graphics.CanvasBufferedRenderer.Impl
    public void setContentRoot(RenderNode renderNode) {
        Intrinsics.checkNotNullParameter(renderNode, "renderNode");
        this.mContentNode = renderNode;
        this.mRootNode.discardDisplayList();
    }

    @Override // androidx.graphics.CanvasBufferedRenderer.Impl
    public void setLightSourceAlpha(float f, float f2) {
        this.mAmbientShadowAlpha = f;
        this.mSpotShadowAlpha = f2;
    }

    @Override // androidx.graphics.CanvasBufferedRenderer.Impl
    public void setLightSourceGeometry(float f, float f2, float f3, float f4) {
        this.mLightX = f;
        this.mLightY = f2;
        this.mLightZ = f3;
        this.mLightRadius = f4;
    }

    public /* synthetic */ CanvasBufferedRendererV34(int i, int i2, int i3, long j, int i4, SharedFileDescriptorMonitor sharedFileDescriptorMonitor, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, j, i4, (i5 & 32) != 0 ? Companion.obtainSharedFdMonitor() : sharedFileDescriptorMonitor);
    }
}
