package com.oplus.aiunit.vision;

import java.io.IOException;
import java.io.Serializable;
import java.util.function.Supplier;
import org.apache.commons.io.output.BrokenOutputStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class pbc implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8418a;
    public final /* synthetic */ Serializable b;

    public /* synthetic */ pbc(Serializable serializable, int i) {
        this.f8418a = i;
        this.b = serializable;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.f8418a;
        Serializable serializable = this.b;
        switch (i) {
            case 0:
                return lda.b("processImage return! modeName: ", (String) serializable);
            default:
                return BrokenOutputStream.k((IOException) serializable);
        }
    }
}
