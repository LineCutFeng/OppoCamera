package com.google.common.util.concurrent;

import com.google.common.base.Supplier;
import com.google.common.util.concurrent.AbstractScheduledService;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class f implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbstractScheduledService.ServiceDelegate f1471a;

    public /* synthetic */ f(AbstractScheduledService.ServiceDelegate serviceDelegate) {
        this.f1471a = serviceDelegate;
    }

    @Override // com.google.common.base.Supplier
    public final Object get() {
        return AbstractScheduledService.ServiceDelegate.c(this.f1471a);
    }
}
