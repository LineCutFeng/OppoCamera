package androidx.test.core.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.PixelCopy;
import android.view.SurfaceView;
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

/* compiled from: ViewCapture.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0007\u001a\u0012\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u0003H\u0007\u001a\u001a\u0010\u0006\u001a\u00020\u0007*\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0002\u001a\"\u0010\n\u001a\u00020\u0007*\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0000\u001a*\u0010\f\u001a\u00020\u0007*\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0002\u001a\"\u0010\u000f\u001a\u00020\u0007*\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0002\u001a\u000e\u0010\u0011\u001a\u0004\u0018\u00010\u0012*\u00020\u0003H\u0002¨\u0006\u0013"}, d2 = {"captureToBitmap", "Lcom/google/common/util/concurrent/ListenableFuture;", "Landroid/graphics/Bitmap;", "Landroid/view/View;", "forceRedraw", "Ljava/lang/Void;", "generateBitmap", "", "bitmapFuture", "Landroidx/concurrent/futures/ResolvableFuture;", "generateBitmapFromDraw", "destBitmap", "generateBitmapFromPixelCopy", "window", "Landroid/view/Window;", "generateBitmapFromSurfaceViewPixelCopy", "Landroid/view/SurfaceView;", "getActivity", "Landroid/app/Activity;", "androidx.test.core"}, k = 2, mv = {1, 7, 1}, xi = 48)
@JvmName(name = "ViewCapture")
/* loaded from: classes.dex */
public final class ViewCapture {
    @ExperimentalTestApi
    @RequiresApi(16)
    public static final ListenableFuture<Bitmap> captureToBitmap(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ResolvableFuture create = ResolvableFuture.create();
        Intrinsics.checkNotNullExpressionValue(create, "create()");
        HandlerExecutor handlerExecutor = new HandlerExecutor(new Handler(Looper.getMainLooper()));
        if (!HardwareRendererCompat.isDrawingEnabled()) {
            HardwareRendererCompat.setDrawingEnabled(true);
            create.addListener(ViewCapture$captureToBitmap$1.INSTANCE, handlerExecutor);
        }
        handlerExecutor.execute(new Runnable(view, handlerExecutor, create) { // from class: androidx.test.core.view.ViewCapture$captureToBitmap$2
            final /* synthetic */ ResolvableFuture<Bitmap> $bitmapFuture;
            final /* synthetic */ HandlerExecutor $mainExecutor;
            final /* synthetic */ View $this_captureToBitmap;

            {
                this.$this_captureToBitmap = r1;
                this.$mainExecutor = r2;
                this.$bitmapFuture = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ListenableFuture<Void> forceRedraw = ViewCapture.forceRedraw(this.$this_captureToBitmap);
                final View view2 = this.$this_captureToBitmap;
                final ResolvableFuture<Bitmap> resolvableFuture = this.$bitmapFuture;
                forceRedraw.addListener(new Runnable() { // from class: androidx.test.core.view.ViewCapture$captureToBitmap$2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewCapture.access$generateBitmap(view2, resolvableFuture);
                    }
                }, this.$mainExecutor);
            }
        });
        return create;
    }

    @ExperimentalTestApi
    @RequiresApi(16)
    public static final ListenableFuture<Void> forceRedraw(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ResolvableFuture create = ResolvableFuture.create();
        Intrinsics.checkNotNullExpressionValue(create, "create()");
        if (view.isHardwareAccelerated()) {
            view.getViewTreeObserver().registerFrameCommitCallback(new Runnable(create) { // from class: androidx.test.core.view.ViewCapture$forceRedraw$1
                final /* synthetic */ ResolvableFuture<Void> $future;

                {
                    this.$future = r1;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.$future.set(null);
                }
            });
        } else {
            view.getViewTreeObserver().addOnDrawListener(new ViewCapture$forceRedraw$2(create, view));
        }
        view.invalidate();
        return create;
    }

    /* access modifiers changed from: private */
    public static final void generateBitmap(View view, ResolvableFuture<Bitmap> resolvableFuture) {
        Window window;
        if (!resolvableFuture.isCancelled()) {
            Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            if (view instanceof SurfaceView) {
                Intrinsics.checkNotNullExpressionValue(createBitmap, "destBitmap");
                generateBitmapFromSurfaceViewPixelCopy((SurfaceView) view, createBitmap, resolvableFuture);
                return;
            }
            Activity activity = getActivity(view);
            if (activity != null) {
                window = activity.getWindow();
            } else {
                window = null;
            }
            if (window != null) {
                Intrinsics.checkNotNullExpressionValue(createBitmap, "destBitmap");
                generateBitmapFromPixelCopy(view, window, createBitmap, resolvableFuture);
                return;
            }
            Log.i("View.captureToImage", "Could not find window for view. Falling back to View#draw instead of PixelCopy");
            Intrinsics.checkNotNullExpressionValue(createBitmap, "destBitmap");
            generateBitmapFromDraw(view, createBitmap, resolvableFuture);
        }
    }

    public static final void generateBitmapFromDraw(View view, Bitmap bitmap, ResolvableFuture<Bitmap> resolvableFuture) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(bitmap, "destBitmap");
        Intrinsics.checkNotNullParameter(resolvableFuture, "bitmapFuture");
        bitmap.setDensity(view.getResources().getDisplayMetrics().densityDpi);
        view.computeScroll();
        Canvas canvas = new Canvas(bitmap);
        canvas.translate((float) (-view.getScrollX()), (float) (-view.getScrollY()));
        view.draw(canvas);
        resolvableFuture.set(bitmap);
    }

    private static final void generateBitmapFromPixelCopy(View view, Window window, Bitmap bitmap, ResolvableFuture<Bitmap> resolvableFuture) {
        int[] iArr = {0, 0};
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        WindowCapture.generateBitmapFromPixelCopy(window, new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2), bitmap, resolvableFuture);
    }

    private static final void generateBitmapFromSurfaceViewPixelCopy(SurfaceView surfaceView, Bitmap bitmap, ResolvableFuture<Bitmap> resolvableFuture) {
        PixelCopy.request(surfaceView, (Rect) null, bitmap, new PixelCopy.OnPixelCopyFinishedListener(resolvableFuture, bitmap) { // from class: androidx.test.core.view.ViewCapture$generateBitmapFromSurfaceViewPixelCopy$onCopyFinished$1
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
        }, surfaceView.getHandler());
    }

    private static final Activity getActivity(View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return getActivity$getActivity(context);
    }

    private static final Activity getActivity$getActivity(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "this.baseContext");
        return getActivity$getActivity(baseContext);
    }
}
