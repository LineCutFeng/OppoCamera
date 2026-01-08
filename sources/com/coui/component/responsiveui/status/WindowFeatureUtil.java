package com.coui.component.responsiveui.status;

import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.window.layout.FoldingFeature;
import com.coui.component.responsiveui.ResponsiveUILog;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WindowFeatureUtil.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\b\u0010\u0007\u001a\u00020\u0004H\u0007J\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¨\u0006\u0011"}, d2 = {"Lcom/coui/component/responsiveui/status/WindowFeatureUtil;", "", "Landroidx/window/layout/FoldingFeature;", "foldingFeature", "", "isTableTopPosture", "isBookPosture", "isSupportWindowFeature", "Landroidx/activity/ComponentActivity;", "activity", "Ljava/util/function/Consumer;", "Lcom/coui/component/responsiveui/status/WindowFeature;", TrackHelper.KEY_ACTION_NAME, "", "trackWindowFeature", "<init>", "()V", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class WindowFeatureUtil {
    public static final WindowFeatureUtil INSTANCE = new WindowFeatureUtil();

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f1346a;

    static {
        boolean z;
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        if (responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("WindowFeatureUtil", 3)) {
            z = true;
        } else {
            z = false;
        }
        f1346a = z;
    }

    @JvmStatic
    public static final boolean isBookPosture(FoldingFeature foldingFeature) {
        Intrinsics.checkNotNullParameter(foldingFeature, "foldingFeature");
        if (f1346a) {
            Log.d("WindowFeatureUtil", "[isBookPosture] state: " + foldingFeature.getState() + ", orientation: " + foldingFeature.getOrientation());
        }
        if (!Intrinsics.areEqual(foldingFeature.getState(), FoldingFeature.State.HALF_OPENED) || !Intrinsics.areEqual(foldingFeature.getOrientation(), FoldingFeature.Orientation.VERTICAL)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean isSupportWindowFeature() {
        try {
            Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
            Object invoke = cls.getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            if (invoke == null) {
                return false;
            }
            Object invoke2 = cls.getDeclaredMethod("hasFeature", String.class).invoke(invoke, "oplus.software.display.google_extension_layout");
            Intrinsics.checkNotNull(invoke2, "null cannot be cast to non-null type kotlin.Boolean");
            Boolean bool = (Boolean) invoke2;
            if (f1346a) {
                Log.d("WindowFeatureUtil", "[isSupportWindowFeature] " + invoke2);
            }
            return ((Boolean) invoke2).booleanValue();
        } catch (Exception e) {
            Log.e("WindowFeatureUtil", "[isSupportWindowFeature] " + e);
            return false;
        }
    }

    @JvmStatic
    public static final boolean isTableTopPosture(FoldingFeature foldingFeature) {
        Intrinsics.checkNotNullParameter(foldingFeature, "foldingFeature");
        if (f1346a) {
            Log.d("WindowFeatureUtil", "[isTableTopPosture] state: " + foldingFeature.getState() + ", orientation: " + foldingFeature.getOrientation());
        }
        if (!Intrinsics.areEqual(foldingFeature.getState(), FoldingFeature.State.HALF_OPENED) || !Intrinsics.areEqual(foldingFeature.getOrientation(), FoldingFeature.Orientation.HORIZONTAL)) {
            return false;
        }
        return true;
    }

    @RequiresApi(24)
    public final void trackWindowFeature(ComponentActivity componentActivity, Consumer<WindowFeature> consumer) {
        Intrinsics.checkNotNullParameter(componentActivity, "activity");
        Intrinsics.checkNotNullParameter(consumer, TrackHelper.KEY_ACTION_NAME);
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(componentActivity), Dispatchers.getMain(), null, new WindowFeatureUtil$trackWindowFeature$1(componentActivity, consumer, null), 2, null);
    }
}
