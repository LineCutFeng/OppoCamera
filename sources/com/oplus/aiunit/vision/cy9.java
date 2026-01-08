package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.t5a;
import com.oplus.gallery.framework.abilities.cast.CastType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeyDlnaCastDevice.kt */
/* loaded from: classes9.dex */
public final class cy9 implements t5a {

    /* renamed from: a  reason: collision with root package name */
    public final o73 f3043a;

    public cy9(o73 o73) {
        Intrinsics.checkNotNullParameter(o73, "device");
        this.f3043a = o73;
    }

    @Override // com.oplus.aiunit.vision.t5a
    public final boolean a() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.t5a
    public final String b() {
        StringBuilder sb = new StringBuilder();
        o73 o73 = this.f3043a;
        sb.append(o73.f7918a);
        sb.append(o73.b);
        sb.append(CastType.DLNA);
        return sb.toString();
    }

    @Override // com.oplus.aiunit.vision.t5a
    public final CastType c() {
        return CastType.DLNA;
    }

    @Override // com.oplus.aiunit.vision.t5a
    public final String d() {
        return t5a.a.a(this);
    }

    @Override // com.oplus.aiunit.vision.t5a
    public final String getName() {
        String str = this.f3043a.f7918a;
        Intrinsics.checkNotNullExpressionValue(str, "getDeviceName(...)");
        return str;
    }
}
