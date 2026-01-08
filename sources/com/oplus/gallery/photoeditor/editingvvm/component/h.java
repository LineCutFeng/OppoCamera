package com.oplus.gallery.photoeditor.editingvvm.component;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.zfi;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.editingvvm.component.a;
import kotlin.Unit;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class h implements a.AbstractC0922a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f14797a;
    public final /* synthetic */ hca.a<Bundle, Unit> b;

    public h(g gVar, zfi zfi) {
        this.f14797a = gVar;
        this.b = zfi;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.component.a.AbstractC0922a
    public final void a(int i) {
        g gVar = this.f14797a;
        if (!gVar.d) {
            gVar.c.invoke(new NotificationAction.g(null, null, true, i, null, null, null, 115));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.component.a.AbstractC0922a
    public final void c() {
        g gVar = this.f14797a;
        if (!gVar.d) {
            gVar.b(this.b, false, false);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.component.a.AbstractC0922a
    public final void e() {
        g gVar = this.f14797a;
        if (!gVar.d) {
            gVar.b(this.b, false, true);
        }
    }
}
