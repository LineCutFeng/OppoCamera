package com.oplus.aiunit.vision;

import android.hardware.HardwareBuffer;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HwbPool.kt */
/* loaded from: classes9.dex */
public final class s1a implements oja {

    /* renamed from: a  reason: collision with root package name */
    public final HardwareBuffer f9718a;

    public s1a(HardwareBuffer hardwareBuffer) {
        Intrinsics.checkNotNullParameter(hardwareBuffer, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        this.f9718a = hardwareBuffer;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof s1a) && Intrinsics.areEqual(this.f9718a, ((s1a) obj).f9718a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9718a.hashCode();
    }

    @Override // com.oplus.aiunit.vision.oja
    public final void recycle() {
        this.f9718a.close();
    }

    public final String toString() {
        return "HwbValue(buffer=" + this.f9718a + ')';
    }
}
