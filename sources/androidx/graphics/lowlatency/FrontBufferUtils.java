package androidx.graphics.lowlatency;

import android.annotation.SuppressLint;
import androidx.graphics.surface.SurfaceControlCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FrontBufferUtils.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/graphics/lowlatency/FrontBufferUtils;", "", "()V", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class FrontBufferUtils {
    @SuppressLint({"WrongConstant"})
    public static final long BaseFlags;
    public static final Companion Companion = new Companion(null);
    public static final String TAG;
    public static final boolean UseCompatSurfaceControl;

    /* compiled from: FrontBufferUtils.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\nJ\r\u0010\u0010\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0011R\u0010\u0010\u0003\u001a\u00020\u00048\u0000XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Landroidx/graphics/lowlatency/FrontBufferUtils$Companion;", "", "()V", "BaseFlags", "", "TAG", "", "UseCompatSurfaceControl", "", "configureFrontBufferLayerFrameRate", "Landroidx/graphics/surface/SurfaceControlCompat$Transaction;", "frontBufferSurfaceControl", "Landroidx/graphics/surface/SurfaceControlCompat;", "frameRate", "", "transaction", "obtainHardwareBufferUsageFlags", "obtainHardwareBufferUsageFlags$graphics_core_release", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ SurfaceControlCompat.Transaction configureFrontBufferLayerFrameRate$default(Companion companion, SurfaceControlCompat surfaceControlCompat, float f, SurfaceControlCompat.Transaction transaction, int i, Object obj) {
            if ((i & 2) != 0) {
                f = 1000.0f;
            }
            if ((i & 4) != 0) {
                transaction = null;
            }
            return companion.configureFrontBufferLayerFrameRate(surfaceControlCompat, f, transaction);
        }

        public final SurfaceControlCompat.Transaction configureFrontBufferLayerFrameRate(SurfaceControlCompat surfaceControlCompat, float f, SurfaceControlCompat.Transaction transaction) {
            Intrinsics.checkNotNullParameter(surfaceControlCompat, "frontBufferSurfaceControl");
            if (transaction == null) {
                transaction = new SurfaceControlCompat.Transaction();
            }
            transaction.setFrameRate(surfaceControlCompat, f, 0, 0);
            return transaction;
        }

        public final long obtainHardwareBufferUsageFlags$graphics_core_release() {
            return UsageFlagsVerificationHelper.Companion.obtainUsageFlagsV33();
        }

        private Companion() {
        }
    }

    private FrontBufferUtils() {
    }
}
