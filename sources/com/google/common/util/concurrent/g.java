package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractScheduledService;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbstractScheduledService.ServiceDelegate f1472a;

    public /* synthetic */ g(AbstractScheduledService.ServiceDelegate serviceDelegate) {
        this.f1472a = serviceDelegate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractScheduledService.ServiceDelegate.b(this.f1472a);
    }
}
