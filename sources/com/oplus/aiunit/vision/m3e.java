package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveSupportInterceptor.kt */
/* loaded from: classes10.dex */
public final class m3e implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hca.a<Bundle, Unit> f7026a;

    public m3e(zfi zfi) {
        this.f7026a = zfi;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void a() {
        hca.a<Bundle, Unit> aVar = this.f7026a;
        aVar.b(aVar.getParam());
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void c() {
        hca.a<Bundle, Unit> aVar = this.f7026a;
        aVar.b(aVar.getParam());
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        hca.a<Bundle, Unit> aVar = this.f7026a;
        aVar.b(aVar.getParam());
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void b() {
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void onDismiss() {
    }
}
