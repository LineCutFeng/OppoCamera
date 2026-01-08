package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIGraffitiVM.kt */
/* loaded from: classes10.dex */
public final class me implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ de f7145a;
    public final /* synthetic */ ie7 b;

    public me(de deVar, ie7 ie7) {
        this.f7145a = deVar;
        this.b = ie7;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        de deVar = this.f7145a;
        deVar.k = true;
        kg8.H("AIGraffitiVM", 3, le.INSTANCE);
        pc pcVar = deVar.j;
        if (pcVar != null) {
            deVar.a(pcVar, false);
        }
        this.b.a(false, true);
        ae.a(0, 0, 0, 0L);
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
