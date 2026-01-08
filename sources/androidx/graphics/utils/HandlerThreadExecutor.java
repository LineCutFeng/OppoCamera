package androidx.graphics.utils;

import android.os.Handler;
import android.os.HandlerThread;
import com.oplus.aiunit.vision.de3;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HandlerUtils.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u000eJ\u000e\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Landroidx/graphics/utils/HandlerThreadExecutor;", "Ljava/util/concurrent/Executor;", "name", "", "(Ljava/lang/String;)V", "isRunning", "", "()Z", "mHandler", "Landroid/os/Handler;", "mHandlerThread", "Landroid/os/HandlerThread;", "mIsQuit", "execute", "", "runnable", "Ljava/lang/Runnable;", "post", "token", "", "postDelayed", "delayMillis", "", "quit", "removeCallbacks", "removeCallbacksAndMessages", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHandlerUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandlerUtils.kt\nandroidx/graphics/utils/HandlerThreadExecutor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
/* loaded from: classes.dex */
public final class HandlerThreadExecutor implements Executor {
    private final Handler mHandler;
    private final HandlerThread mHandlerThread;
    private boolean mIsQuit;

    public HandlerThreadExecutor(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        HandlerThread a2 = de3.a(str);
        this.mHandlerThread = a2;
        this.mHandler = new Handler(a2.getLooper());
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable != null) {
            this.mHandler.post(runnable);
        }
    }

    public final boolean isRunning() {
        return !this.mIsQuit;
    }

    public final void post(Object obj, Runnable runnable) {
        Intrinsics.checkNotNullParameter(obj, "token");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        HandlerUtilsKt.post(this.mHandler, obj, runnable);
    }

    public final void postDelayed(Runnable runnable, long j) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.mHandler.postDelayed(runnable, j);
    }

    public final void quit() {
        this.mHandlerThread.quit();
        this.mIsQuit = true;
    }

    public final void removeCallbacks(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.mHandler.removeCallbacks(runnable);
    }

    public final void removeCallbacksAndMessages(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "token");
        this.mHandler.removeCallbacksAndMessages(obj);
    }

    public final void post(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.mHandler.post(runnable);
    }
}
