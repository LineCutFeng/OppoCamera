package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIGraffitiSection.kt */
/* loaded from: classes10.dex */
public final class cd implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AIGraffitiSection f2728a;

    public cd(AIGraffitiSection aIGraffitiSection) {
        this.f2728a = aIGraffitiSection;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        doj doj = AIGraffitiSection.e0;
        AIGraffitiSection aIGraffitiSection = this.f2728a;
        aIGraffitiSection.getClass();
        han.e(aIGraffitiSection.j, "OperatingVM/Action", new qde(R$id.action_finish_strategy));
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
