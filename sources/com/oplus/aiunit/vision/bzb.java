package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Supplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class bzb implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2596a;

    public /* synthetic */ bzb(int i) {
        this.f2596a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f2596a) {
            case 0:
                AtomicBoolean atomicBoolean = gzb.f4865a;
                return "parseSensorAreaList";
            default:
                return "createWatermarkMakeupText, X";
        }
    }
}
