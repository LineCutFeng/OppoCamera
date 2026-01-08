package com.oplus.aiunit.vision;

import android.view.SurfaceControl;
import androidx.graphics.surface.SurfaceControlCompat;
import androidx.graphics.surface.SurfaceControlV33;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class hkl implements SurfaceControl.TransactionCommittedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SurfaceControlCompat.TransactionCommittedListener f5124a;

    public /* synthetic */ hkl(SurfaceControlCompat.TransactionCommittedListener transactionCommittedListener) {
        this.f5124a = transactionCommittedListener;
    }

    public final void onTransactionCommitted() {
        SurfaceControlV33.Transaction.addTransactionCommittedListener$lambda$1(this.f5124a);
    }
}
