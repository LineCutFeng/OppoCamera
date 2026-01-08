package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Bundle;
import com.oplus.aiunit.vision.naj;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorNotificationActions.kt */
/* loaded from: classes10.dex */
public final class maj implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ naj.b f7098a;
    public final /* synthetic */ Bundle b;

    public maj(afe afe, Bundle bundle) {
        this.f7098a = afe;
        this.b = bundle;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void a() {
        this.b.getBoolean("key_is_remember_choice_checked");
        this.f7098a.a();
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void c() {
        this.f7098a.b(this.b.getBoolean("key_is_remember_choice_checked"));
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f7098a.c(this.b.getBoolean("key_is_remember_choice_checked"));
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void b() {
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void onDismiss() {
    }
}
