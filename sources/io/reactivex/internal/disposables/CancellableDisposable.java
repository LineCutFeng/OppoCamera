package io.reactivex.internal.disposables;

import com.oplus.aiunit.vision.ey2;
import com.oplus.aiunit.vision.h8j;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.mm5;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class CancellableDisposable extends AtomicReference<ey2> implements mm5 {
    private static final long serialVersionUID = 5718521705281392066L;

    public CancellableDisposable(ey2 ey2) {
        super(ey2);
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
        ey2 andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            try {
                andSet.cancel();
            } catch (Exception e) {
                hel.i(e);
                h8j.a(e);
            }
        }
    }

    public boolean isDisposed() {
        if (get() == null) {
            return true;
        }
        return false;
    }
}
