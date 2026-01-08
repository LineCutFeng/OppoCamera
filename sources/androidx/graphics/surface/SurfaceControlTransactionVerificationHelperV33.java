package androidx.graphics.surface;

import android.view.SurfaceControl;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SurfaceControlV33.kt */
@RequiresApi(33)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Landroidx/graphics/surface/SurfaceControlTransactionVerificationHelperV33;", "", "()V", "setDataSpace", "", "transaction", "Landroid/view/SurfaceControl$Transaction;", "surfaceControl", "Landroid/view/SurfaceControl;", "dataspace", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
final class SurfaceControlTransactionVerificationHelperV33 {
    public static final SurfaceControlTransactionVerificationHelperV33 INSTANCE = new SurfaceControlTransactionVerificationHelperV33();

    private SurfaceControlTransactionVerificationHelperV33() {
    }

    public final void setDataSpace(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, int i) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        transaction.setDataSpace(surfaceControl, i);
    }
}
