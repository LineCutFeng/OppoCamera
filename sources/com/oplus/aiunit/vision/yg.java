package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: AIUnitInterceptors.kt */
/* loaded from: classes10.dex */
public final class yg extends fr4 {
    public final Context b;
    public final String c = "auto_correction_banned_time";
    public final Function1<NotificationAction, Unit> d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yg(Application application, nf1 nf1) {
        super(nf1);
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter("auto_correction_banned_time", "bannedTimeConfigId");
        Intrinsics.checkNotNullParameter(nf1, "postNotificationAction");
        this.b = application;
        this.d = nf1;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        long g = bq4.g(this.c, 0);
        kg8.b("AIUnitBannedByRefusedInterceptor", 3, "[onCheckCondition] function banned time: " + g);
        if (g < System.currentTimeMillis()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        String str;
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        String a2 = uam.a(bq4.g(this.c, 0));
        Intrinsics.checkNotNullExpressionValue(a2, "getAccurateTime(...)");
        boolean e = bq4.e("is_region_cn", false, 6);
        Context context = this.b;
        if (e) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = context.getString(R$string.picture3d_editor_text_banned_use_dialog_content);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            str = gg8.b(new Object[]{a2}, 1, string, "format(...)");
        } else {
            str = context.getString(R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea);
            Intrinsics.checkNotNull(str);
        }
        return new NotificationAction.b(context.getString(R$string.picture3d_editor_text_banned_use_dialog_title), str, null, Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_ok), aVar, 179);
    }
}
