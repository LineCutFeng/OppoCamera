package com.google.common.util.concurrent;

import com.google.common.base.Supplier;
import com.google.common.util.concurrent.Striped;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class q implements Supplier {
    @Override // com.google.common.base.Supplier
    public final Object get() {
        return new Striped.WeakSafeReadWriteLock();
    }
}
