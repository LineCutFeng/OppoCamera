package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformConfig.kt */
/* loaded from: classes10.dex */
public final class tpm {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<Float> f10465a;

    public tpm(Function0<Float> function0) {
        Intrinsics.checkNotNullParameter(function0, "hdrSdrRatioFunc");
        this.f10465a = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof tpm) && Intrinsics.areEqual(this.f10465a, ((tpm) obj).f10465a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f10465a.hashCode();
    }

    public final String toString() {
        return "TransformConfig(hdrSdrRatioFunc=" + this.f10465a + ')';
    }

    public tpm() {
        this(rpm.INSTANCE);
    }
}
