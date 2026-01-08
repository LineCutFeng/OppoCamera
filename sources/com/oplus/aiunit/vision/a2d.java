package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.editingvvm.component.a;
import com.oplus.gallery.photoeditor.editingvvm.component.f;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class a2d implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f1765a;
    public final /* synthetic */ hca.a<Bundle, Unit> b;

    public a2d(f fVar, zfi zfi) {
        this.f1765a = fVar;
        this.b = zfi;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void a() {
        f fVar = this.f1765a;
        fVar.getClass();
        kg8.b("ModelDownloadAndInstallInterceptor", 3, "[cancelDownload]");
        fVar.g = true;
        z1d z1d = fVar.j;
        if (z1d != null) {
            NetworkMonitor.f(z1d);
        }
        fVar.j = null;
        a aVar = fVar.e;
        aVar.f14789a = null;
        aVar.b = null;
        fVar.d.h();
        hca.a<Bundle, Unit> aVar2 = this.b;
        aVar2.b(aVar2.getParam());
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        f fVar = this.f1765a;
        fVar.g = true;
        a aVar = fVar.e;
        aVar.f14789a = null;
        aVar.b = null;
        hca.a<Bundle, Unit> aVar2 = this.b;
        aVar2.proceed(aVar2.getParam());
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void b() {
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void c() {
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void onDismiss() {
    }
}
