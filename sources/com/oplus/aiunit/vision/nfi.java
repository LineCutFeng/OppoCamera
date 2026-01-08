package com.oplus.aiunit.vision;

import java.util.function.Supplier;
import org.apache.commons.io.input.ReaderInputStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class nfi implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ReaderInputStream.Builder f7580a;

    public /* synthetic */ nfi(ReaderInputStream.Builder builder) {
        this.f7580a = builder;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f7580a.lambda$setCharsetEncoder$0();
    }
}
