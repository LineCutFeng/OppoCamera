package androidx.profileinstaller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.startup.Initializer;
import com.oplus.aiunit.vision.bg8;
import com.oplus.aiunit.vision.d73;
import com.oplus.aiunit.vision.y5i;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements Initializer<Result> {
    private static final int DELAY_MS;

    @RequiresApi(16)
    /* loaded from: classes.dex */
    public static class Choreographer16Impl {
        private Choreographer16Impl() {
        }

        @DoNotInline
        public static void postFrameCallback(Runnable runnable) {
            Choreographer.getInstance().postFrameCallback(new a(runnable));
        }
    }

    @RequiresApi(28)
    /* loaded from: classes.dex */
    public static class Handler28Impl {
        private Handler28Impl() {
        }

        @DoNotInline
        public static Handler createAsync(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    /* loaded from: classes.dex */
    public static class Result {
    }

    public static void writeInBackground(@NonNull Context context) {
        new ThreadPoolExecutor(0, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new d73(context, 1));
    }

    @RequiresApi(16)
    public void delayAfterFirstFrame(@NonNull Context context) {
        Choreographer16Impl.postFrameCallback(new bg8(1, this, context));
    }

    @Override // androidx.startup.Initializer
    @NonNull
    public List<Class<? extends Initializer<?>>> dependencies() {
        return Collections.emptyList();
    }

    /* renamed from: installAfterDelay */
    public void lambda$delayAfterFirstFrame$0(@NonNull Context context) {
        Handler28Impl.createAsync(Looper.getMainLooper()).postDelayed(new y5i(context, 0), (long) (new Random().nextInt(Math.max(1000, 1)) + 5000));
    }

    @Override // androidx.startup.Initializer
    @NonNull
    public Result create(@NonNull Context context) {
        delayAfterFirstFrame(context.getApplicationContext());
        return new Result();
    }
}
