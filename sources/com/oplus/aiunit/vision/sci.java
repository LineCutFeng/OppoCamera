package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class sci implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9848a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sci(Object obj, int i) {
        this.f9848a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f9848a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return tci.a((tt7) obj2, (Void) obj);
            default:
                s1j s1j = (s1j) obj2;
                Void r2 = (Void) obj;
                z1j z1j = z1j.f12808a;
                Intrinsics.checkNotNullParameter(s1j, "$entity");
                z1j.f12808a.getClass();
                return z1j.a(s1j);
        }
    }
}
