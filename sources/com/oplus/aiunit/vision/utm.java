package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformVM.kt */
/* loaded from: classes10.dex */
public final class utm implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f10979a;
    public final /* synthetic */ Function0<Unit> b;

    public utm(bum bum, cum cum) {
        this.f10979a = bum;
        this.b = cum;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void a() {
        this.b.invoke();
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f10979a.invoke();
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
