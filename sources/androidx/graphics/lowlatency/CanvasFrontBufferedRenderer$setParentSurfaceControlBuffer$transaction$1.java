package androidx.graphics.lowlatency;

import android.hardware.HardwareBuffer;
import android.view.SurfaceView;
import androidx.exifinterface.media.ExifInterface;
import androidx.graphics.CanvasBufferedRenderer;
import androidx.hardware.SyncFenceCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CanvasFrontBufferedRenderer.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "releaseFence", "Landroidx/hardware/SyncFenceCompat;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CanvasFrontBufferedRenderer$setParentSurfaceControlBuffer$transaction$1 extends Lambda implements Function1<SyncFenceCompat, Unit> {
    final /* synthetic */ HardwareBuffer $buffer;
    final /* synthetic */ CanvasBufferedRenderer $multiBufferedCanvasRenderer;
    final /* synthetic */ CanvasFrontBufferedRenderer<T> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasFrontBufferedRenderer$setParentSurfaceControlBuffer$transaction$1(CanvasFrontBufferedRenderer<T> canvasFrontBufferedRenderer, CanvasBufferedRenderer canvasBufferedRenderer, HardwareBuffer hardwareBuffer) {
        super(1);
        this.this$0 = canvasFrontBufferedRenderer;
        this.$multiBufferedCanvasRenderer = canvasBufferedRenderer;
        this.$buffer = hardwareBuffer;
    }

    /* access modifiers changed from: private */
    public static final int invoke$lambda$0(int i) {
        return Math.max(i - 1, 0);
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$1(CanvasFrontBufferedRenderer canvasFrontBufferedRenderer) {
        Intrinsics.checkNotNullParameter(canvasFrontBufferedRenderer, "this$0");
        CanvasFrontBufferedRenderer.commitInternal$default(canvasFrontBufferedRenderer, null, 1, null);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SyncFenceCompat syncFenceCompat) {
        invoke(syncFenceCompat);
        return Unit.INSTANCE;
    }

    public final void invoke(SyncFenceCompat syncFenceCompat) {
        Intrinsics.checkNotNullParameter(syncFenceCompat, "releaseFence");
        this.this$0.mPendingClear.set(true);
        if (this.this$0.mCommitCount.updateAndGet(new a()) != 0) {
            SurfaceView surfaceView = this.this$0.mSurfaceView;
            if (surfaceView != null) {
                surfaceView.post(new Runnable() { // from class: androidx.graphics.lowlatency.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        CanvasFrontBufferedRenderer$setParentSurfaceControlBuffer$transaction$1.invoke$lambda$1(CanvasFrontBufferedRenderer.this);
                    }
                });
            }
        } else {
            this.this$0.flushPendingFrontBufferRenders();
        }
        this.$multiBufferedCanvasRenderer.releaseBuffer(this.$buffer, syncFenceCompat);
    }
}
