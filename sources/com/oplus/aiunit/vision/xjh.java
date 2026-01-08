package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortraitBlurSupportInterceptor.kt */
/* loaded from: classes10.dex */
public final class xjh implements hca<Bundle, Unit> {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<NotificationAction, Unit> f12149a;
    public final boolean b;
    public final Context c;

    public xjh(Application application, Function1 function1, boolean z) {
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        Intrinsics.checkNotNullParameter(application, "context");
        this.f12149a = function1;
        this.b = z;
        this.c = application;
    }

    @Override // com.oplus.aiunit.vision.hca
    public final Unit a(zfi zfi) {
        Intrinsics.checkNotNullParameter(zfi, "chain");
        if (this.b) {
            int i = R$string.picture3d_editor_text_portrait_blur_cannot_adjust_effect_title;
            Context context = this.c;
            this.f12149a.invoke(new NotificationAction.b(context.getString(i), context.getString(R$string.picture3d_editor_text_portrait_blur_cannot_adjust_effect_message), Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_ok), null, new wjh(zfi), EventType.SCENE_MODE_GAME));
        } else {
            zfi.proceed(zfi.c);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.hca
    public final void destroy() {
    }
}
