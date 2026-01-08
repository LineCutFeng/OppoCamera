package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageQualityEnhanceSection.kt */
/* loaded from: classes10.dex */
public final class xva implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f12286a;

    public xva(vva vva) {
        this.f12286a = vva;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f12286a.invoke();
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
