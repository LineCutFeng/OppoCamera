package androidx.graphics;

import android.graphics.HardwareRenderer;
import android.graphics.RenderNode;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.RequiresApi;
import androidx.graphics.SurfaceTextureRenderer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SurfaceTextureRenderer.kt */
@RequiresApi(29)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\u0010\rJ\u0006\u0010\u0016\u001a\u00020\fJ\u0006\u0010\u0017\u001a\u00020\fR\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Landroidx/graphics/SurfaceTextureRenderer;", "", "renderNode", "Landroid/graphics/RenderNode;", "width", "", "height", "handler", "Landroid/os/Handler;", "frameAvailable", "Lkotlin/Function1;", "Landroid/graphics/SurfaceTexture;", "", "(Landroid/graphics/RenderNode;IILandroid/os/Handler;Lkotlin/jvm/functions/Function1;)V", "mHardwareRenderer", "Landroid/graphics/HardwareRenderer;", "mIsReleased", "", "mSurfaceTexture", "Landroidx/graphics/SurfaceTextureRenderer$RenderSurfaceTexture;", "mTextureSurface", "Landroid/view/Surface;", "release", "renderFrame", "Companion", "RenderSurfaceTexture", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSurfaceTextureRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SurfaceTextureRenderer.kt\nandroidx/graphics/SurfaceTextureRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n1#2:120\n*E\n"})
/* loaded from: classes.dex */
public final class SurfaceTextureRenderer {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "SurfaceTextureRenderer";
    private final Function1<SurfaceTexture, Unit> frameAvailable;
    private final Handler handler;
    private final HardwareRenderer mHardwareRenderer;
    private boolean mIsReleased;
    private final RenderSurfaceTexture mSurfaceTexture;
    private final Surface mTextureSurface;
    private final RenderNode renderNode;

    /* compiled from: SurfaceTextureRenderer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Landroidx/graphics/SurfaceTextureRenderer$Companion;", "", "()V", "TAG", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: SurfaceTextureRenderer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/graphics/SurfaceTextureRenderer$RenderSurfaceTexture;", "Landroid/graphics/SurfaceTexture;", "singleBufferMode", "", "(Z)V", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class RenderSurfaceTexture extends SurfaceTexture {
        public RenderSurfaceTexture(boolean z) {
            super(z);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.SurfaceTexture, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public SurfaceTextureRenderer(RenderNode renderNode, int i, int i2, Handler handler, Function1<? super SurfaceTexture, Unit> function1) {
        Intrinsics.checkNotNullParameter(renderNode, "renderNode");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(function1, "frameAvailable");
        this.renderNode = renderNode;
        this.handler = handler;
        this.frameAvailable = function1;
        RenderSurfaceTexture renderSurfaceTexture = new RenderSurfaceTexture(false);
        renderSurfaceTexture.setDefaultBufferSize(i, i2);
        renderSurfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.oplus.aiunit.vision.mkl
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
                SurfaceTextureRenderer.a(SurfaceTextureRenderer.this, surfaceTexture);
            }
        }, handler);
        this.mSurfaceTexture = renderSurfaceTexture;
        Surface surface = new Surface(renderSurfaceTexture);
        this.mTextureSurface = surface;
        HardwareRenderer hardwareRenderer = new HardwareRenderer();
        hardwareRenderer.setSurface(surface);
        hardwareRenderer.setContentRoot(renderNode);
        hardwareRenderer.start();
        this.mHardwareRenderer = hardwareRenderer;
    }

    /* access modifiers changed from: private */
    public static final void mSurfaceTexture$lambda$1$lambda$0(SurfaceTextureRenderer surfaceTextureRenderer, SurfaceTexture surfaceTexture) {
        Intrinsics.checkNotNullParameter(surfaceTextureRenderer, "this$0");
        Function1<SurfaceTexture, Unit> function1 = surfaceTextureRenderer.frameAvailable;
        Intrinsics.checkNotNullExpressionValue(surfaceTexture, "surfaceTexture");
        function1.invoke(surfaceTexture);
    }

    public final void release() {
        if (!this.mIsReleased) {
            this.mHardwareRenderer.stop();
            this.mHardwareRenderer.destroy();
            this.mTextureSurface.release();
            if (!this.mSurfaceTexture.isReleased()) {
                this.mSurfaceTexture.release();
            }
            this.mIsReleased = true;
            return;
        }
        Log.w(TAG, "Attempt to release a SurfaceTextureRenderer that has already been released");
    }

    public final void renderFrame() {
        if (!this.mIsReleased) {
            this.mHardwareRenderer.createRenderRequest().setWaitForPresent(false).syncAndDraw();
        } else {
            Log.w(TAG, "Attempt to renderFrame when SurfaceTextureRenderer has already been released");
        }
    }
}
