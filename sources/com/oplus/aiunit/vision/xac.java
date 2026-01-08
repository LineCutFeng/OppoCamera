package com.oplus.aiunit.vision;

import java.util.function.Supplier;
import org.apache.commons.io.function.IOSupplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class xac implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12031a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xac(Object obj, int i) {
        this.f12031a = i;
        this.b = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.f12031a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return lda.b("isOverGeographicalScope, cityCode: ", (String) obj);
            default:
                return ((IOSupplier) obj).lambda$asSupplier$0();
        }
    }
}
