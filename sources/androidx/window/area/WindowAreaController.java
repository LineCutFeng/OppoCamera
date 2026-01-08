package androidx.window.area;

import android.app.Activity;
import android.os.Binder;
import androidx.annotation.RestrictTo;
import androidx.window.core.ExperimentalWindowApi;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;

/* compiled from: WindowAreaController.kt */
@ExperimentalWindowApi
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J(\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H&R\u001e\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Landroidx/window/area/WindowAreaController;", "", "windowAreaInfos", "Lkotlinx/coroutines/flow/Flow;", "", "Landroidx/window/area/WindowAreaInfo;", "getWindowAreaInfos", "()Lkotlinx/coroutines/flow/Flow;", "presentContentOnWindowArea", "", "token", "Landroid/os/Binder;", "activity", "Landroid/app/Activity;", "executor", "Ljava/util/concurrent/Executor;", "windowAreaPresentationSessionCallback", "Landroidx/window/area/WindowAreaPresentationSessionCallback;", "transferActivityToWindowArea", "windowAreaSessionCallback", "Landroidx/window/area/WindowAreaSessionCallback;", "Companion", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public interface WindowAreaController {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: WindowAreaController.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0007J\b\u0010\f\u001a\u00020\nH\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Landroidx/window/area/WindowAreaController$Companion;", "", "()V", "TAG", "", "decorator", "Landroidx/window/area/WindowAreaControllerDecorator;", "getOrCreate", "Landroidx/window/area/WindowAreaController;", "overrideDecorator", "", "overridingDecorator", "reset", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String TAG = Reflection.getOrCreateKotlinClass(WindowAreaController.class).getSimpleName();
        private static WindowAreaControllerDecorator decorator = EmptyDecorator.INSTANCE;

        private Companion() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0043, code lost:
            if (r0.hasDeviceMetrics$window_release(r1, r2) != false) goto L_0x0045;
         */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x004a  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0059  */
        @kotlin.jvm.JvmStatic
        @kotlin.jvm.JvmName(name = "getOrCreate")
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final androidx.window.area.WindowAreaController getOrCreate() {
            /*
                r4 = this;
                r4 = 0
                java.lang.Class<androidx.window.area.WindowAreaController$Companion> r0 = androidx.window.area.WindowAreaController.Companion.class
                java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch: all -> 0x0013
                if (r0 == 0) goto L_0x0024
                androidx.window.area.SafeWindowAreaComponentProvider r1 = new androidx.window.area.SafeWindowAreaComponentProvider     // Catch: all -> 0x0013
                r1.<init>(r0)     // Catch: all -> 0x0013
                androidx.window.extensions.area.WindowAreaComponent r4 = r1.getWindowAreaComponent()     // Catch: all -> 0x0013
                goto L_0x0024
            L_0x0013:
                androidx.window.core.BuildConfig r0 = androidx.window.core.BuildConfig.INSTANCE
                androidx.window.core.VerificationMode r0 = r0.getVerificationMode()
                androidx.window.core.VerificationMode r1 = androidx.window.core.VerificationMode.LOG
                if (r0 != r1) goto L_0x0024
                java.lang.String r0 = androidx.window.area.WindowAreaController.Companion.TAG
                java.lang.String r1 = "Failed to load WindowExtensions"
                android.util.Log.d(r0, r1)
            L_0x0024:
                if (r4 == 0) goto L_0x0047
                androidx.window.core.ExtensionsUtil r0 = androidx.window.core.ExtensionsUtil.INSTANCE
                int r0 = r0.getSafeVendorApiLevel()
                r1 = 3
                if (r0 >= r1) goto L_0x0045
                androidx.window.area.utils.DeviceUtils r0 = androidx.window.area.utils.DeviceUtils.INSTANCE
                java.lang.String r1 = android.os.Build.MANUFACTURER
                java.lang.String r2 = "MANUFACTURER"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                java.lang.String r2 = android.os.Build.MODEL
                java.lang.String r3 = "MODEL"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
                boolean r0 = r0.hasDeviceMetrics$window_release(r1, r2)
                if (r0 == 0) goto L_0x0047
            L_0x0045:
                r0 = 1
                goto L_0x0048
            L_0x0047:
                r0 = 0
            L_0x0048:
                if (r0 == 0) goto L_0x0059
                androidx.window.area.WindowAreaControllerImpl r0 = new androidx.window.area.WindowAreaControllerImpl
                kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
                androidx.window.core.ExtensionsUtil r1 = androidx.window.core.ExtensionsUtil.INSTANCE
                int r1 = r1.getSafeVendorApiLevel()
                r0.<init>(r4, r1)
                goto L_0x005e
            L_0x0059:
                androidx.window.area.EmptyWindowAreaControllerImpl r0 = new androidx.window.area.EmptyWindowAreaControllerImpl
                r0.<init>()
            L_0x005e:
                androidx.window.area.WindowAreaControllerDecorator r4 = androidx.window.area.WindowAreaController.Companion.decorator
                androidx.window.area.WindowAreaController r4 = r4.decorate(r0)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.window.area.WindowAreaController.Companion.getOrCreate():androidx.window.area.WindowAreaController");
        }

        @JvmStatic
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public final void overrideDecorator(WindowAreaControllerDecorator windowAreaControllerDecorator) {
            Intrinsics.checkNotNullParameter(windowAreaControllerDecorator, "overridingDecorator");
            decorator = windowAreaControllerDecorator;
        }

        @JvmStatic
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public final void reset() {
            decorator = EmptyDecorator.INSTANCE;
        }
    }

    @JvmStatic
    @JvmName(name = "getOrCreate")
    static WindowAreaController getOrCreate() {
        return Companion.getOrCreate();
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    static void overrideDecorator(WindowAreaControllerDecorator windowAreaControllerDecorator) {
        Companion.overrideDecorator(windowAreaControllerDecorator);
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    static void reset() {
        Companion.reset();
    }

    Flow<List<WindowAreaInfo>> getWindowAreaInfos();

    void presentContentOnWindowArea(Binder binder, Activity activity, Executor executor, WindowAreaPresentationSessionCallback windowAreaPresentationSessionCallback);

    void transferActivityToWindowArea(Binder binder, Activity activity, Executor executor, WindowAreaSessionCallback windowAreaSessionCallback);
}
