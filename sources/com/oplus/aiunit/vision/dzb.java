package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Supplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class dzb implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3485a;

    public /* synthetic */ dzb(int i) {
        this.f3485a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f3485a) {
            case 0:
                AtomicBoolean atomicBoolean = gzb.f4865a;
                return "getAddressInfoByAddress address is null";
            default:
                return "createWatermarkBitmapHold, watermark need one element at least";
        }
    }
}
