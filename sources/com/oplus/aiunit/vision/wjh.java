package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortraitBlurSupportInterceptor.kt */
/* loaded from: classes10.dex */
public final class wjh implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hca.a<Bundle, Unit> f11723a;

    public wjh(zfi zfi) {
        this.f11723a = zfi;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void a() {
        hca.a<Bundle, Unit> aVar = this.f11723a;
        aVar.b(aVar.getParam());
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void c() {
        hca.a<Bundle, Unit> aVar = this.f11723a;
        aVar.b(aVar.getParam());
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        hca.a<Bundle, Unit> aVar = this.f11723a;
        aVar.b(aVar.getParam());
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void b() {
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void onDismiss() {
    }
}
