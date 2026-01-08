package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractIdleService;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbstractIdleService.DelegateService f1469a;

    public /* synthetic */ d(AbstractIdleService.DelegateService delegateService) {
        this.f1469a = delegateService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractIdleService.DelegateService.b(this.f1469a);
    }
}
