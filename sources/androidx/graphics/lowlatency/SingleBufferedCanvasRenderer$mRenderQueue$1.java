package androidx.graphics.lowlatency;

import android.hardware.HardwareBuffer;
import androidx.core.util.Consumer;
import androidx.graphics.CanvasBufferedRenderer;
import androidx.graphics.RenderQueue;
import androidx.graphics.lowlatency.SingleBufferedCanvasRenderer$mRenderQueue$1;
import androidx.hardware.SyncFenceCompat;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleBufferedCanvasRenderer.kt */
@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00030\u0007H\u0016¨\u0006\n"}, d2 = {"androidx/graphics/lowlatency/SingleBufferedCanvasRenderer$mRenderQueue$1", "Landroidx/graphics/RenderQueue$FrameProducer;", "renderFrame", "", "executor", "Ljava/util/concurrent/Executor;", "requestComplete", "Lkotlin/Function2;", "Landroid/hardware/HardwareBuffer;", "Landroidx/hardware/SyncFenceCompat;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SingleBufferedCanvasRenderer$mRenderQueue$1 implements RenderQueue.FrameProducer {
    final /* synthetic */ SingleBufferedCanvasRenderer<T> this$0;

    public SingleBufferedCanvasRenderer$mRenderQueue$1(SingleBufferedCanvasRenderer<T> singleBufferedCanvasRenderer) {
        this.this$0 = singleBufferedCanvasRenderer;
    }

    /* access modifiers changed from: private */
    public static final void renderFrame$lambda$1$lambda$0(Function2 function2, CanvasBufferedRenderer.RenderResult renderResult) {
        Intrinsics.checkNotNullParameter(function2, "$requestComplete");
        function2.invoke(renderResult.getHardwareBuffer(), renderResult.getFence());
    }

    @Override // androidx.graphics.RenderQueue.FrameProducer
    public void renderFrame(Executor executor, Function2<? super HardwareBuffer, ? super SyncFenceCompat, Unit> function2) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(function2, "requestComplete");
        CanvasBufferedRenderer.RenderRequest obtainRenderRequest = this.this$0.mHardwareBufferRenderer.obtainRenderRequest();
        SingleBufferedCanvasRenderer<T> singleBufferedCanvasRenderer = this.this$0;
        if (singleBufferedCanvasRenderer.transformHint != -1) {
            obtainRenderRequest.setBufferTransform(singleBufferedCanvasRenderer.transformHint);
        }
        obtainRenderRequest.preserveContents(true);
        obtainRenderRequest.setColorSpace(singleBufferedCanvasRenderer.getColorSpace());
        obtainRenderRequest.drawAsync(executor, new Consumer() { // from class: com.oplus.aiunit.vision.jrk
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                SingleBufferedCanvasRenderer$mRenderQueue$1.renderFrame$lambda$1$lambda$0(Function2.this, (CanvasBufferedRenderer.RenderResult) obj);
            }
        });
    }
}
