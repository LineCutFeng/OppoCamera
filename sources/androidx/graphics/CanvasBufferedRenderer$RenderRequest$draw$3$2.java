package androidx.graphics;

import androidx.core.util.Consumer;
import androidx.graphics.CanvasBufferedRenderer;
import androidx.hardware.SyncFenceCompat;
import kotlin.Metadata;
import kotlin.Result;
import kotlinx.coroutines.CancellableContinuation;

/* compiled from: CanvasBufferedRenderer.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "result", "Landroidx/graphics/CanvasBufferedRenderer$RenderResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CanvasBufferedRenderer$RenderRequest$draw$3$2<T> implements Consumer {
    final /* synthetic */ CancellableContinuation<CanvasBufferedRenderer.RenderResult> $continuation;
    final /* synthetic */ boolean $waitForFence;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super androidx.graphics.CanvasBufferedRenderer$RenderResult> */
    /* JADX WARN: Multi-variable type inference failed */
    public CanvasBufferedRenderer$RenderRequest$draw$3$2(boolean z, CancellableContinuation<? super CanvasBufferedRenderer.RenderResult> cancellableContinuation) {
        this.$waitForFence = z;
        this.$continuation = cancellableContinuation;
    }

    public final void accept(CanvasBufferedRenderer.RenderResult renderResult) {
        SyncFenceCompat fence;
        if (this.$waitForFence && (fence = renderResult.getFence()) != null) {
            fence.awaitForever();
            fence.close();
        }
        this.$continuation.resumeWith(Result.m99constructorimpl(renderResult));
    }
}
