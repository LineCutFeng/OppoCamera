package com.oplus.gallery.photoeditor.editingvvm.component;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.zfi;
import com.oplus.gallery.photoeditor.editingvvm.component.a;
import kotlin.Unit;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class i implements a.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f14798a;
    public final /* synthetic */ hca.a<Bundle, Unit> b;

    public i(j jVar, zfi zfi) {
        this.f14798a = jVar;
        this.b = zfi;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.component.a.b
    public final void a() {
        j jVar = this.f14798a;
        boolean booleanValue = jVar.f14799a.a(false).getFirst().booleanValue();
        hca.a<Bundle, Unit> aVar = this.b;
        if (booleanValue) {
            jVar.b(false, true);
            aVar.proceed(aVar.getParam());
            return;
        }
        jVar.b(false, false);
        aVar.b(aVar.getParam());
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.component.a.b
    public final void b() {
        this.f14798a.b(false, false);
        hca.a<Bundle, Unit> aVar = this.b;
        aVar.b(aVar.getParam());
    }
}
