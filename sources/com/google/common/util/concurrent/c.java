package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractIdleService;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbstractIdleService.DelegateService f1468a;

    public /* synthetic */ c(AbstractIdleService.DelegateService delegateService) {
        this.f1468a = delegateService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractIdleService.DelegateService.a(this.f1468a);
    }
}
