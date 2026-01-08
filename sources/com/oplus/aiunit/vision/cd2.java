package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IBrightenCallback.kt */
/* loaded from: classes8.dex */
public final class cd2 implements u4a {

    /* renamed from: a  reason: collision with root package name */
    public final u4a f2731a;

    public cd2(zv5<View, Drawable> zv5) {
        u4a u4a;
        Intrinsics.checkNotNullParameter(zv5, "drawableRenderer");
        if (zv5 instanceof u4a) {
            u4a = (u4a) zv5;
        } else {
            u4a = null;
        }
        this.f2731a = u4a;
    }

    @Override // com.oplus.aiunit.vision.oha
    public final void b() {
        u4a u4a = this.f2731a;
        if (u4a != null) {
            u4a.b();
        }
    }

    @Override // com.oplus.aiunit.vision.oha
    public final void c(boolean z) {
        u4a u4a = this.f2731a;
        if (u4a != null) {
            u4a.c(z);
        }
    }

    @Override // com.oplus.aiunit.vision.pha
    public final void g(boolean z) {
        u4a u4a = this.f2731a;
        if (u4a != null) {
            u4a.g(z);
        }
    }

    @Override // com.oplus.aiunit.vision.oha
    public final void h(Rect rect) {
        u4a u4a = this.f2731a;
        if (u4a != null) {
            u4a.h(rect);
        }
    }

    @Override // com.oplus.aiunit.vision.pha
    public final void o(boolean z, boolean z2) {
        u4a u4a = this.f2731a;
        if (u4a != null) {
            u4a.o(z, z2);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.a
    public final void p(IBrightenSession.ChannelState channelState) {
        Intrinsics.checkNotNullParameter(channelState, "state");
        u4a u4a = this.f2731a;
        if (u4a != null) {
            u4a.p(channelState);
        }
    }

    @Override // com.oplus.aiunit.vision.qda
    public final void s(String str) {
        Intrinsics.checkNotNullParameter(str, "reason");
        u4a u4a = this.f2731a;
        if (u4a != null) {
            u4a.s(str);
        }
    }

    @Override // com.oplus.aiunit.vision.pha
    public final void x(boolean z) {
        u4a u4a = this.f2731a;
        if (u4a != null) {
            u4a.x(z);
        }
    }
}
