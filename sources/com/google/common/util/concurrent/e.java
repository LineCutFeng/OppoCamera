package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractScheduledService;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbstractScheduledService.ServiceDelegate f1470a;

    public /* synthetic */ e(AbstractScheduledService.ServiceDelegate serviceDelegate) {
        this.f1470a = serviceDelegate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractScheduledService.ServiceDelegate.a(this.f1470a);
    }
}
