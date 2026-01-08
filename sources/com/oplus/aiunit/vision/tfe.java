package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.editingvvm.operating.f;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class tfe implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f10329a;

    public tfe(f fVar) {
        this.f10329a = fVar;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void c() {
        f fVar = this.f10329a;
        fVar.f.clear();
        fVar.T();
        kg8.b("OperatingVM", 5, "recover");
        fVar.J(0);
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void a() {
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void b() {
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void onDismiss() {
    }
}
