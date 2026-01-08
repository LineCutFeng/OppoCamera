package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Bundle;
import com.oplus.aiunit.vision.f5b;
import com.oplus.aiunit.vision.fr4;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.settingpage.R$string;
import com.oplus.gallery.standard_lib.file.utils.a;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IntelliFuncSwitchHelper.kt */
/* loaded from: classes10.dex */
public final class g5b extends fr4 {
    public final /* synthetic */ q5b b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g5b(q5b q5b, f5b.c cVar) {
        super(cVar);
        this.b = q5b;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        q5b q5b = this.b;
        q5b.getClass();
        if (!bq4.e("intelligent_editing_recommendation", false, 6) || NetworkMonitor.d() || q5b.a().e.invoke().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        q5b q5b = this.b;
        q5b.d = true;
        long g = bq4.g("intelligent_plugin_size", 47383616);
        Activity activity = q5b.f8814a;
        String string = activity.getString(R$string.setting_intelligent_notification_message, a.A(g, activity));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        kg8.b("IntelliFuncSwitchHelper", 5, "[createConfirmDialogAction] size:" + g);
        return new NotificationAction.b(activity.getString(R$string.setting_intelligent_recognition_mobile_network_dialog_title), string, Integer.valueOf(com.oplus.gallery.foundation.ui.R$string.download_notification_channel_name), Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_cancel), aVar, 147);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void g(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        this.b.d = false;
        aVar.getParam().putBoolean("key_is_skip_confirm", true);
        aVar.getParam().putString("key_cache_plugin_config_id", "intelligent_plugin_size");
        super.g(aVar);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void h() {
        q5b q5b = this.b;
        q5b.d = false;
        q5b.b(false);
    }
}
