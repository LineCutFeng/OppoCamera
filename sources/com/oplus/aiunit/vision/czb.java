package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Supplier;
import org.apache.commons.io.IOUtils;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class czb implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3057a;

    public /* synthetic */ czb(int i) {
        this.f3057a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f3057a) {
            case 0:
                AtomicBoolean atomicBoolean = gzb.f4865a;
                return "parseSensorAreaList X";
            default:
                return IOUtils.getScratchByteArrayWriteOnly();
        }
    }
}
