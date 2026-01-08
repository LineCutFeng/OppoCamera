package com.oplus.aiunit.vision;

import java.util.function.Supplier;
import org.apache.commons.io.IOUtils;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class sm5 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9988a;

    public /* synthetic */ sm5(int i) {
        this.f9988a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f9988a) {
            case 0:
                return "checkAndObtainDisputingAreaKey,Matched check, sensor area in sensor country";
            case 1:
                return "createWatermarkText, items are empty";
            default:
                return IOUtils.getScratchByteArrayWriteOnly();
        }
    }
}
