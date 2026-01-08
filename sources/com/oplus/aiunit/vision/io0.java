package com.oplus.aiunit.vision;

import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlgoSource.kt */
/* loaded from: classes9.dex */
public final class io0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f5571a;
    public final IPluginFuncDelegate b;
    public final y3a c;
    public final yn0 d;

    public io0(String str, IPluginFuncDelegate iPluginFuncDelegate, y3a y3a, yn0 yn0) {
        Intrinsics.checkNotNullParameter(str, "effectName");
        Intrinsics.checkNotNullParameter(iPluginFuncDelegate, "algoInstance");
        Intrinsics.checkNotNullParameter(y3a, "info");
        Intrinsics.checkNotNullParameter(yn0, "algoArgumentAccessor");
        this.f5571a = str;
        this.b = iPluginFuncDelegate;
        this.c = y3a;
        this.d = yn0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof io0)) {
            return false;
        }
        io0 io0 = (io0) obj;
        if (Intrinsics.areEqual(this.f5571a, io0.f5571a) && Intrinsics.areEqual(this.b, io0.b) && Intrinsics.areEqual(this.c, io0.c) && Intrinsics.areEqual(this.d, io0.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        return this.d.hashCode() + ((hashCode2 + ((hashCode + (this.f5571a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AlgoSource(effectName=" + this.f5571a + ", algoInstance=" + this.b + ", info=" + this.c + ", algoArgumentAccessor=" + this.d + ')';
    }
}
