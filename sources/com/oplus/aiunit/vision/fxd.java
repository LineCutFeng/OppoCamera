package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.oplus.aiunit.vision.fr4;
import com.oplus.aiunit.vision.hca;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveCoverProXDRInterceptors.kt */
@SourceDebugExtension({"SMAP\nOliveCoverProXDRInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveCoverProXDRInterceptors.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/plugins/checker/OliveCoverProXDRInterceptors$NetworkInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,950:1\n1#2:951\n*E\n"})
/* loaded from: classes10.dex */
public final class fxd extends twd {

    /* compiled from: OliveCoverProXDRInterceptors.kt */
    /* loaded from: classes10.dex */
    public static final class a extends xf6 {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fr4.a aVar) {
            super(null, null, null, Integer.valueOf(R$string.photoeditorpage_text_common_no_network_hint), null, false, Integer.valueOf(R$string.photoeditorpage_text_common_set_bt), Integer.valueOf(R$string.photoeditorpage_text_common_cancel_bt), null, null, aVar, 7791);
            Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fxd(Function1<? super NotificationAction, Unit> function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(function1, "updateUI");
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        NetworkMonitor.e();
        return NetworkMonitor.d;
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final NotificationAction.a e(fr4.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "confirmCallback");
        return new a(aVar);
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void f(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.startActivity(new Intent("android.settings.SETTINGS"));
    }

    @Override // com.oplus.aiunit.vision.fr4
    public final void g(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        aVar.b(aVar.getParam());
    }
}
