package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIUnitInterceptors.kt */
/* loaded from: classes10.dex */
public final class ah extends fr4 {
    public final Context b;
    public final Function1<NotificationAction, Unit> c;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.foundation.ui.notification.NotificationAction, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ah(Context context, Function1<? super NotificationAction, Unit> function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        this.b = context;
        this.c = function1;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        return voe.g(this.b, y11.f.a());
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        String a2 = y11.f.a();
        Context context = this.b;
        String f = voe.f(context, a2);
        return new xf6(null, context.getString(R$string.base_dialog_app_forbidden_title, f), context.getString(R$string.base_dialog_app_forbidden_detail_this_function, f), null, null, false, Integer.valueOf(R$string.base_dialog_app_setting), Integer.valueOf(R$string.base_cancel), null, null, aVar, 7731);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void f(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", y11.f.a(), null));
        this.b.startActivity(intent);
    }
}
