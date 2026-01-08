package androidx.test.core.view;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import androidx.annotation.RequiresApi;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.test.annotation.ExperimentalTestApi;
import androidx.test.core.internal.os.HandlerExecutor;
import androidx.test.platform.graphics.HardwareRendererCompat;
import com.google.common.util.concurrent.ListenableFuture;
import com.oplus.aiunit.vision.gg8;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: WindowCapture.kt */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0007\u001a&\u0010\u0006\u001a\u00020\u0007*\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0000\u001a.\u0010\n\u001a\u00020\u0007*\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0000¨\u0006\f"}, d2 = {"captureRegionToBitmap", "Lcom/google/common/util/concurrent/ListenableFuture;", "Landroid/graphics/Bitmap;", "Landroid/view/Window;", "boundsInWindow", "Landroid/graphics/Rect;", "generateBitmap", "", "bitmapFuture", "Landroidx/concurrent/futures/ResolvableFuture;", "generateBitmapFromPixelCopy", "destBitmap", "androidx.test.core"}, k = 2, mv = {1, 7, 1}, xi = 48)
@JvmName(name = "WindowCapture")
/* loaded from: classes.dex */
public final class WindowCapture {
    @ExperimentalTestApi
    @RequiresApi(16)
    public static final ListenableFuture<Bitmap> captureRegionToBitmap(Window window, Rect rect) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        ResolvableFuture create = ResolvableFuture.create();
        Intrinsics.checkNotNullExpressionValue(create, "create()");
        HandlerExecutor handlerExecutor = new HandlerExecutor(new Handler(Looper.getMainLooper()));
        if (!HardwareRendererCompat.isDrawingEnabled()) {
            HardwareRendererCompat.setDrawingEnabled(true);
            create.addListener(WindowCapture$captureRegionToBitmap$1.INSTANCE, handlerExecutor);
        }
        handlerExecutor.execute(new Runnable(window, handlerExecutor, rect, create) { // from class: androidx.test.core.view.WindowCapture$captureRegionToBitmap$2
            final /* synthetic */ ResolvableFuture<Bitmap> $bitmapFuture;
            final /* synthetic */ Rect $boundsInWindow;
            final /* synthetic */ HandlerExecutor $mainExecutor;
            final /* synthetic */ Window $this_captureRegionToBitmap;

            {
                this.$this_captureRegionToBitmap = r1;
                this.$mainExecutor = r2;
                this.$boundsInWindow = r3;
                this.$bitmapFuture = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View decorView = this.$this_captureRegionToBitmap.getDecorView();
                Intrinsics.checkNotNullExpressionValue(decorView, "decorView");
                ListenableFuture<Void> forceRedraw = ViewCapture.forceRedraw(decorView);
                final Window window2 = this.$this_captureRegionToBitmap;
                final Rect rect2 = this.$boundsInWindow;
                final ResolvableFuture<Bitmap> resolvableFuture = this.$bitmapFuture;
                forceRedraw.addListener(new Runnable() { // from class: androidx.test.core.view.WindowCapture$captureRegionToBitmap$2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        WindowCapture.generateBitmap(window2, rect2, resolvableFuture);
                    }
                }, this.$mainExecutor);
            }
        });
        return create;
    }

    public static /* synthetic */ ListenableFuture captureRegionToBitmap$default(Window window, Rect rect, int i, Object obj) {
        if ((i & 1) != 0) {
            rect = null;
        }
        return captureRegionToBitmap(window, rect);
    }

    public static final void generateBitmap(Window window, Rect rect, ResolvableFuture<Bitmap> resolvableFuture) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(window, "<this>");
        Intrinsics.checkNotNullParameter(resolvableFuture, "bitmapFuture");
        if (rect != null) {
            i = rect.width();
        } else {
            i = window.getDecorView().getWidth();
        }
        if (rect != null) {
            i2 = rect.height();
        } else {
            i2 = window.getDecorView().getHeight();
        }
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "destBitmap");
        generateBitmapFromPixelCopy(window, rect, createBitmap, resolvableFuture);
    }

    public static /* synthetic */ void generateBitmap$default(Window window, Rect rect, ResolvableFuture resolvableFuture, int i, Object obj) {
        if ((i & 1) != 0) {
            rect = null;
        }
        generateBitmap(window, rect, resolvableFuture);
    }

    public static final void generateBitmapFromPixelCopy(Window window, Rect rect, Bitmap bitmap, ResolvableFuture<Bitmap> resolvableFuture) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        Intrinsics.checkNotNullParameter(bitmap, "destBitmap");
        Intrinsics.checkNotNullParameter(resolvableFuture, "bitmapFuture");
        PixelCopy.request(window, rect, bitmap, new PixelCopy.OnPixelCopyFinishedListener(resolvableFuture, bitmap) { // from class: androidx.test.core.view.WindowCapture$generateBitmapFromPixelCopy$onCopyFinished$1
            final /* synthetic */ ResolvableFuture<Bitmap> $bitmapFuture;
            final /* synthetic */ Bitmap $destBitmap;

            {
                this.$bitmapFuture = r1;
                this.$destBitmap = r2;
            }

            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                if (i == 0) {
                    this.$bitmapFuture.set(this.$destBitmap);
                    return;
                }
                ResolvableFuture<Bitmap> resolvableFuture2 = this.$bitmapFuture;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                resolvableFuture2.setException(new RuntimeException(gg8.b(new Object[]{Integer.valueOf(i)}, 1, "PixelCopy failed: %d", "format(format, *args)")));
            }
        }, new Handler(Looper.getMainLooper()));
    }

    public static /* synthetic */ void generateBitmapFromPixelCopy$default(Window window, Rect rect, Bitmap bitmap, ResolvableFuture resolvableFuture, int i, Object obj) {
        if ((i & 1) != 0) {
            rect = null;
        }
        generateBitmapFromPixelCopy(window, rect, bitmap, resolvableFuture);
    }
}
