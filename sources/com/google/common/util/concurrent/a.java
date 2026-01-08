package com.google.common.util.concurrent;

import com.google.common.base.Supplier;
import com.google.common.util.concurrent.AbstractExecutionThreadService;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class a implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbstractExecutionThreadService.AnonymousClass1 f1466a;

    public /* synthetic */ a(AbstractExecutionThreadService.AnonymousClass1 r1) {
        this.f1466a = r1;
    }

    @Override // com.google.common.base.Supplier
    public final Object get() {
        return AbstractExecutionThreadService.AnonymousClass1.b(this.f1466a);
    }
}
