package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveSupportInterceptor.kt */
/* loaded from: classes10.dex */
public final class n3e implements hca<Bundle, Unit> {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<NotificationAction, Unit> f7422a;
    public final boolean b;
    public final Context c;

    public n3e(Application application, Function1 function1, boolean z) {
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        Intrinsics.checkNotNullParameter(application, "context");
        this.f7422a = function1;
        this.b = z;
        this.c = application;
    }

    @Override // com.oplus.aiunit.vision.hca
    public final Unit a(zfi zfi) {
        int i;
        String string;
        Intrinsics.checkNotNullParameter(zfi, "chain");
        if (this.b) {
            boolean e = bq4.e("feature_is_support_save_olive", false, 4);
            Context context = this.c;
            if (!e) {
                String string2 = context.getString(R$string.picture3d_editor_olive_dialog_content_1st_backup);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = context.getString(R$string.picture3d_editor_olive_dialog_content_2nd_backup);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                string = string2 + '\n' + string3;
            } else {
                if (!bi8.C()) {
                    i = R$string.picture3d_editor_olive_disable_dialog_content_remove_filter;
                } else if (bq4.e("feature_is_support_photo_editor_watermark", false, 6)) {
                    if (bq4.e("feature_is_support_ai_composition", false, 6)) {
                        i = R$string.picture3d_editor_olive_disable_dialog_content_new_v2;
                    } else {
                        i = R$string.picture3d_editor_olive_disable_dialog_content_new;
                    }
                } else if (bq4.e("feature_is_support_ai_composition", false, 6)) {
                    i = R$string.picture3d_editor_olive_disable_dialog_content_v2;
                } else {
                    i = R$string.picture3d_editor_olive_disable_dialog_content;
                }
                string = context.getString(i);
                Intrinsics.checkNotNull(string);
            }
            this.f7422a.invoke(new xf6(null, context.getString(R$string.picture3d_editor_olive_dialog_title_backup), string, null, null, false, Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_ok), null, null, null, new m3e(zfi), 8051));
        } else {
            zfi.proceed(zfi.c);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.hca
    public final void destroy() {
    }
}
