package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$id;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiLightingVM.kt */
/* loaded from: classes10.dex */
public final class p80 implements NotificationAction.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d80 f8377a;

    public p80(d80 d80) {
        this.f8377a = d80;
    }

    @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
    public final void d(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        xpa xpa = this.f8377a.c;
        if (xpa != null) {
            han.e(xpa, "OperatingVM/Action", new qde(R$id.action_finish_strategy));
        }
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
