package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import com.oplus.aiunit.vision.fr4;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UiFlowInterceptors.kt */
/* loaded from: classes8.dex */
public final class dmd extends fr4 {
    public final Context b;
    public final Function1<NotificationAction, Unit> c;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.foundation.ui.notification.NotificationAction, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dmd(Context context, Function1<? super NotificationAction, Unit> function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        this.b = context;
        this.c = function1;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        return owe.e(this.b);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        return new NotificationAction.b(null, null, Integer.valueOf(R$string.authorizing_request_notification_title), Integer.valueOf(R$string.authorizing_request_notification_for_download), false, Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_confirm), Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_cancel), null, aVar, 147);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void f(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Lazy lazy = owe.f8258a;
        Intrinsics.checkNotNullParameter(activity, "activity");
        ActivityCompat.requestPermissions(activity, new String[]{"android.permission.POST_NOTIFICATIONS"}, 3);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void i() {
        this.c.invoke(new NotificationAction.ToastAction(Integer.valueOf(R$string.authorizing_download_notification_blocked), null, null, 6));
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void j(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        aVar.proceed(aVar.getParam());
    }
}
