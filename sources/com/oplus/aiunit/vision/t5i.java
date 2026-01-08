package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.b;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProcessingUIController.kt */
/* loaded from: classes10.dex */
public final class t5i implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f10219a;

    public t5i(b bVar) {
        this.f10219a = bVar;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        han.e(this.f10219a.f14723a.K(), "OperatingVM/Action", new qde(R$id.action_finish_strategy));
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void a() {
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
