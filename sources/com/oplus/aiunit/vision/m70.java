package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.AiLightingSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiLightingSection.kt */
/* loaded from: classes10.dex */
public final class m70 implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AiLightingSection f7067a;

    public m70(AiLightingSection aiLightingSection) {
        this.f7067a = aiLightingSection;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        doj doj = AiLightingSection.B;
        AiLightingSection aiLightingSection = this.f7067a;
        aiLightingSection.B0(true, false, true);
        aiLightingSection.y0();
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
