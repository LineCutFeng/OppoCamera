package androidx.graphics.surface;

import android.view.SurfaceControl;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.jkl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SurfaceControlV33.kt */
@RequiresApi(34)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Landroidx/graphics/surface/SurfaceControlVerificationHelperV34;", "", "()V", "clearFrameRate", "", "transaction", "Landroid/view/SurfaceControl$Transaction;", "surfaceControl", "Landroid/view/SurfaceControl;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
final class SurfaceControlVerificationHelperV34 {
    public static final SurfaceControlVerificationHelperV34 INSTANCE = new SurfaceControlVerificationHelperV34();

    private SurfaceControlVerificationHelperV34() {
    }

    public final void clearFrameRate(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        jkl.a(transaction, surfaceControl);
    }
}
