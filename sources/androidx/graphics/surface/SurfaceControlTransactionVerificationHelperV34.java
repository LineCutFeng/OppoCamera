package androidx.graphics.surface;

import android.view.SurfaceControl;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SurfaceControlV33.kt */
@RequiresApi(34)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¨\u0006\f"}, d2 = {"Landroidx/graphics/surface/SurfaceControlTransactionVerificationHelperV34;", "", "()V", "setExtendedRangeBrightness", "", "transaction", "Landroid/view/SurfaceControl$Transaction;", "surfaceControl", "Landroid/view/SurfaceControl;", "currentBufferRatio", "", "desiredRatio", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
final class SurfaceControlTransactionVerificationHelperV34 {
    public static final SurfaceControlTransactionVerificationHelperV34 INSTANCE = new SurfaceControlTransactionVerificationHelperV34();

    private SurfaceControlTransactionVerificationHelperV34() {
    }

    public final void setExtendedRangeBrightness(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, float f, float f2) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        transaction.setExtendedRangeBrightness(surfaceControl, f, f2);
    }
}
