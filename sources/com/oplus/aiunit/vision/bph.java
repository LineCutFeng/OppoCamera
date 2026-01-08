package com.oplus.aiunit.vision;

import android.view.Display;
import com.oplus.aiunit.vision.t5a;
import com.oplus.gallery.framework.abilities.cast.CastType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PresentationDevice.kt */
/* loaded from: classes9.dex */
public final class bph implements t5a {

    /* renamed from: a  reason: collision with root package name */
    public final Display f2462a;

    public bph(Display display) {
        Intrinsics.checkNotNullParameter(display, "device");
        this.f2462a = display;
    }

    @Override // com.oplus.aiunit.vision.t5a
    public final boolean a() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.t5a
    public final String b() {
        StringBuilder sb = new StringBuilder();
        Display display = this.f2462a;
        sb.append(display.getName());
        sb.append(display.getDisplayId());
        sb.append(CastType.PRESENTATION);
        return sb.toString();
    }

    @Override // com.oplus.aiunit.vision.t5a
    public final CastType c() {
        return CastType.PRESENTATION;
    }

    @Override // com.oplus.aiunit.vision.t5a
    public final String d() {
        return t5a.a.a(this);
    }

    @Override // com.oplus.aiunit.vision.t5a
    public final String getName() {
        String name = this.f2462a.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }
}
