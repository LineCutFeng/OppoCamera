package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ToastInterceptor.kt */
/* loaded from: classes9.dex */
public abstract class gim extends tp4 {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<NotificationAction, Unit> f4598a;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.foundation.ui.notification.NotificationAction, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public gim(Function1<? super NotificationAction, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.f4598a = function1;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final void c(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        this.f4598a.invoke(e());
    }

    public abstract NotificationAction.ToastAction e();
}
