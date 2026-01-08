package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OPOldHiddenCollectionHelper.kt */
/* loaded from: classes8.dex */
public final class trd extends Lambda implements Function0<er4> {
    final /* synthetic */ zrd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public trd(zrd zrd) {
        super(0);
        this.this$0 = zrd;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(zrd zrd, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(zrd, "this$0");
        zrd.b(zrd);
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$1(zrd zrd, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(zrd, "this$0");
        zrd.c(zrd);
    }

    @Override // kotlin.jvm.functions.Function0
    public final er4 invoke() {
        er4.a aVar = new er4.a(this.this$0.f13110a);
        int i = R$string.authorizing_option_allow;
        g4b g4b = new g4b(this.this$0, 1);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
        cOUIAlertDialogBuilder.setPositiveButton(i, (DialogInterface.OnClickListener) g4b);
        cOUIAlertDialogBuilder.setNegativeButton(R$string.authorizing_option_refuse, (DialogInterface.OnClickListener) new h4b(this.this$0, 1));
        cOUIAlertDialogBuilder.setMessage(R$string.authorizing_request_network_cloud_sync);
        aVar.i(R$string.authorizing_request_network_title);
        aVar.e(false);
        return aVar.a();
    }
}
