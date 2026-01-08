package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.aiunit.vision.qc4;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageNotificationViewBinder.kt */
/* loaded from: classes8.dex */
public final class oc4 implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ qc4.b.C0411b f7980a;

    public oc4(qc4.b.C0411b bVar) {
        this.f7980a = bVar;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void a() {
        this.f7980a.f8917a.invoke(Boolean.FALSE);
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void c() {
        this.f7980a.f8917a.invoke(Boolean.TRUE);
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f7980a.f8917a.invoke(Boolean.FALSE);
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void b() {
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void onDismiss() {
    }
}
