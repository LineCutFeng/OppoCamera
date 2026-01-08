package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIGraffitiSection.kt */
/* loaded from: classes10.dex */
public final class yc implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AIGraffitiSection f12490a;

    public yc(AIGraffitiSection aIGraffitiSection) {
        this.f12490a = aIGraffitiSection;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void c() {
        doj doj = AIGraffitiSection.e0;
        this.f12490a.C0();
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
