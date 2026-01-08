package com.oplus.gallery.photoeditor.editingvvm.component;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.aiunit.vision.sja;
import com.oplus.aiunit.vision.zfi;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class j implements hca<Bundle, Unit> {

    /* renamed from: a  reason: collision with root package name */
    public final sja f14799a;
    public final a b;
    public final Function1<NotificationAction, Unit> c;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.foundation.ui.notification.NotificationAction, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public j(sja sja, a aVar, Function1<? super NotificationAction, Unit> function1) {
        Intrinsics.checkNotNullParameter(sja, "remoteModelLoader");
        Intrinsics.checkNotNullParameter(aVar, "downloadObserver");
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        this.f14799a = sja;
        this.b = aVar;
        this.c = function1;
    }

    @Override // com.oplus.aiunit.vision.hca
    public final Unit a(zfi zfi) {
        Intrinsics.checkNotNullParameter(zfi, "chain");
        b(true, false);
        this.b.e(new i(this, zfi));
        return Unit.INSTANCE;
    }

    public final void b(boolean z, boolean z2) {
        NotificationAction.f fVar = new NotificationAction.f(Integer.valueOf(R$string.picture3d_ai_filter_dialog_install_title), false, z, 0, 0, null, null, null, false, 4078);
        Function1<NotificationAction, Unit> function1 = this.c;
        function1.invoke(fVar);
        if (!z && !z2) {
            function1.invoke(new NotificationAction.ToastAction(Integer.valueOf(R$string.picture3d_ai_filter_toast_install_fail), null, null, 6));
        }
    }

    @Override // com.oplus.aiunit.vision.hca
    public final void destroy() {
    }
}
