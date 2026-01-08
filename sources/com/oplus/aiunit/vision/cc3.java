package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.channel.client.ClientChannel;
import com.oplus.gallery.foundation.ui.R$string;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class cc3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2720a;
    public final /* synthetic */ Context b;

    public /* synthetic */ cc3(Context context, int i) {
        this.f2720a = i;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2720a;
        Context context = this.b;
        switch (i) {
            case 0:
                ClientChannel.a(context);
                return;
            default:
                Intrinsics.checkNotNullParameter(context, "$context");
                if (yt4.a((Activity) context)) {
                    kg8.H("SyncStateInfoCreator", 3, new SyncStateInfoCreator.m.b.C0817b(context));
                    return;
                }
                er4.a aVar = new er4.a(context);
                int i2 = R$string.common_allow;
                muj muj = new muj(context, 3);
                COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                cOUIAlertDialogBuilder.setPositiveButton(i2, (DialogInterface.OnClickListener) muj);
                cOUIAlertDialogBuilder.setNegativeButton(com.oplus.gallery.basebiz.R$string.common_cancel, (DialogInterface.OnClickListener) null);
                aVar.i(com.oplus.gallery.framework.abilities.ocloudsync.R$string.cloudsync_tip_use_mobile_data);
                aVar.e(false);
                aVar.a().k();
                return;
        }
    }
}
