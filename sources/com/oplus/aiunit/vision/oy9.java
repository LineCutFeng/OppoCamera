package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.t5a;
import com.oplus.gallery.framework.abilities.cast.CastType;
import com.oplus.linker.api.DisplayDevice;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeyOafCastDevice.kt */
/* loaded from: classes9.dex */
public final class oy9 implements t5a {

    /* renamed from: a  reason: collision with root package name */
    public DisplayDevice f8273a;

    public oy9(DisplayDevice displayDevice) {
        Intrinsics.checkNotNullParameter(displayDevice, "device");
        this.f8273a = displayDevice;
    }

    @Override // com.oplus.aiunit.vision.t5a
    public final boolean a() {
        return this.f8273a.isLastConnected();
    }

    @Override // com.oplus.aiunit.vision.t5a
    public final String b() {
        return this.f8273a.getName() + this.f8273a.getmDeviceId() + CastType.HEY_CAST_OAF;
    }

    @Override // com.oplus.aiunit.vision.t5a
    public final CastType c() {
        return CastType.HEY_CAST_OAF;
    }

    @Override // com.oplus.aiunit.vision.t5a
    public final String d() {
        return t5a.a.a(this);
    }

    @Override // com.oplus.aiunit.vision.t5a
    public final String getName() {
        String name = this.f8273a.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }
}
