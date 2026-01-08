package androidx.test.core.view;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.concurrent.futures.ResolvableFuture;
import kotlin.Metadata;

/* compiled from: ViewCapture.kt */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"androidx/test/core/view/ViewCapture$forceRedraw$2", "Landroid/view/ViewTreeObserver$OnDrawListener;", "handled", "", "getHandled", "()Z", "setHandled", "(Z)V", "onDraw", "", "androidx.test.core"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes.dex */
public final class ViewCapture$forceRedraw$2 implements ViewTreeObserver.OnDrawListener {
    final /* synthetic */ ResolvableFuture<Void> $future;
    final /* synthetic */ View $this_forceRedraw;
    private boolean handled;

    public ViewCapture$forceRedraw$2(ResolvableFuture<Void> resolvableFuture, View view) {
        this.$future = resolvableFuture;
        this.$this_forceRedraw = view;
    }

    public final boolean getHandled() {
        return this.handled;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        if (!this.handled) {
            this.handled = true;
            this.$future.set(null);
            new Handler(Looper.getMainLooper()).post(new Runnable(this.$this_forceRedraw, this) { // from class: androidx.test.core.view.ViewCapture$forceRedraw$2$onDraw$1
                final /* synthetic */ View $this_forceRedraw;
                final /* synthetic */ ViewCapture$forceRedraw$2 this$0;

                {
                    this.$this_forceRedraw = r1;
                    this.this$0 = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.$this_forceRedraw.getViewTreeObserver().removeOnDrawListener(this.this$0);
                }
            });
        }
    }

    public final void setHandled(boolean z) {
        this.handled = z;
    }
}
