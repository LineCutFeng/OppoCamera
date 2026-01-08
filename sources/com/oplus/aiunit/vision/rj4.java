package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Supplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class rj4 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9502a;

    public /* synthetic */ rj4(int i) {
        this.f9502a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f9502a) {
            case 0:
                return new LinkedHashMap();
            default:
                AtomicBoolean atomicBoolean = gzb.f4865a;
                return "getAddressInfoByAddress sInitSensorArea is false";
        }
    }
}
