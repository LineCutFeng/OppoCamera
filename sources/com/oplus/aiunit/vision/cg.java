package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIRepairVM.kt */
/* loaded from: classes10.dex */
public final class cg implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ vf f2781a;

    public cg(vf vfVar) {
        this.f2781a = vfVar;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        vf.p(this.f2781a);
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
