package com.oplus.aiunit.vision;

import com.google.common.collect.LinkedHashMultiset;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Supplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ri4 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9492a;

    public /* synthetic */ ri4(int i) {
        this.f9492a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f9492a) {
            case 0:
                return LinkedHashMultiset.create();
            case 1:
                AtomicBoolean atomicBoolean = gzb.f4865a;
                return "parseSensorAreaConfigFromAsset X";
            default:
                return "create Regular,/system/fonts/SysSans-En-Regular.ttf typeface successful";
        }
    }
}
