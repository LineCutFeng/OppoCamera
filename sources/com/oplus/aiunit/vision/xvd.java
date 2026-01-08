package com.oplus.aiunit.vision;

import java.util.function.Supplier;
import org.apache.commons.io.IOUtils;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class xvd implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12288a;

    public /* synthetic */ xvd(int i) {
        this.f12288a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f12288a) {
            case 0:
                return "proceed , commonAreaConfig is null || isCountryOnly() is false";
            default:
                return IOUtils.byteArray();
        }
    }
}
