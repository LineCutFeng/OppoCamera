package com.oplus.aiunit.vision;

import java.util.function.Supplier;
import org.apache.commons.io.IOUtils;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class l5c implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6625a;

    public /* synthetic */ l5c(int i) {
        this.f6625a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f6625a) {
            case 0:
                return "createWatermarkMakeupText";
            default:
                return IOUtils.d();
        }
    }
}
