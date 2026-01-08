package androidx.graphics.surface;

import androidx.graphics.surface.SurfaceControlCompat;
import com.oplus.aiunit.vision.kkl;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SurfaceControlWrapper.kt */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"androidx/graphics/surface/SurfaceControlWrapper$Transaction$addTransactionCommittedListener$1", "Landroidx/graphics/surface/SurfaceControlCompat$TransactionCommittedListener;", "onTransactionCommitted", "", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SurfaceControlWrapper$Transaction$addTransactionCommittedListener$1 implements SurfaceControlCompat.TransactionCommittedListener {
    final /* synthetic */ Executor $executor;
    final /* synthetic */ SurfaceControlCompat.TransactionCommittedListener $listener;

    public SurfaceControlWrapper$Transaction$addTransactionCommittedListener$1(Executor executor, SurfaceControlCompat.TransactionCommittedListener transactionCommittedListener) {
        this.$executor = executor;
        this.$listener = transactionCommittedListener;
    }

    /* access modifiers changed from: private */
    public static final void onTransactionCommitted$lambda$0(SurfaceControlCompat.TransactionCommittedListener transactionCommittedListener) {
        Intrinsics.checkNotNullParameter(transactionCommittedListener, "$listener");
        transactionCommittedListener.onTransactionCommitted();
    }

    @Override // androidx.graphics.surface.SurfaceControlCompat.TransactionCommittedListener
    public void onTransactionCommitted() {
        this.$executor.execute(new kkl(this.$listener, 0));
    }
}
