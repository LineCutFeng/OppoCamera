package com.oplus.aiunit.vision;

import android.os.IBinder;
import com.oplus.aiunit.vision.gv1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class fv1 implements IBinder.DeathRecipient {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ gv1 f4290a;

    public /* synthetic */ fv1(gv1 gv1) {
        this.f4290a = gv1;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        gv1.a.invoke$lambda$0(this.f4290a);
    }
}
