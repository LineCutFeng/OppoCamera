package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.fel;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.p8n;
import com.oplus.gallery.foundation.authorizing.ui.NormalStatementBuilder;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.foundation.ui.notification.a;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.support.dialog.R$style;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GalleryNotificationDisplayManager.kt */
/* loaded from: classes8.dex */
public class dk8 extends a {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dk8(Activity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public static void i(Activity activity) {
        if (e01.j().b() != null) {
            new a7l.a((Object) activity, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
        }
    }

    @Override // com.oplus.gallery.foundation.ui.notification.a
    public void b(Activity activity, NotificationAction notificationAction) {
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(notificationAction, "notificationAction");
        if (notificationAction instanceof vwh) {
            vwh vwh = (vwh) notificationAction;
            String string = activity.getString(vwh.m);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            CharSequence a2 = new n2l(R$string.authorizing_check_details_msg_2, new int[]{R$string.authorizing_privacy_policy, R$string.authorizing_privacy_sharing_list}, new n2l.a[]{new wj8(this, activity), new kok(activity, 2)}, 8).a(activity);
            NormalStatementBuilder normalStatementBuilder = new NormalStatementBuilder(activity, R$style.COUIAlertDialog_BottomWarning);
            normalStatementBuilder.a(string);
            normalStatementBuilder.b(a2);
            normalStatementBuilder.mo84setTitle(com.oplus.gallery.foundation.authorizing.R$string.authorizing_agree_use_of_privacy_title).setPositiveButton(com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_agree_and_use, (DialogInterface.OnClickListener) new xj8(0, vwh, activity)).setNegativeButton(com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_disagree, (DialogInterface.OnClickListener) new yj8(vwh, 0)).show();
        } else if (notificationAction instanceof p8n) {
            p8n p8n = (p8n) notificationAction;
            CharSequence a3 = h(activity, p8n.m).a(activity);
            p8n.a aVar = p8n.n;
            if (aVar != null) {
                charSequence = h(activity, aVar).a(activity);
            } else {
                charSequence = null;
            }
            NormalStatementBuilder normalStatementBuilder2 = new NormalStatementBuilder(activity, R$style.COUIAlertDialog_BottomWarning);
            normalStatementBuilder2.a(a3);
            normalStatementBuilder2.b(charSequence);
            normalStatementBuilder2.mo84setTitle(com.oplus.gallery.foundation.authorizing.R$string.authorizing_agree_use_of_privacy_title).setPositiveButton(com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_agree_and_use, (DialogInterface.OnClickListener) new uj8(0, p8n, activity)).setNegativeButton(com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_disagree, (DialogInterface.OnClickListener) new vj8(p8n, 0)).show();
        } else if (notificationAction instanceof qo7) {
            qo7 qo7 = (qo7) notificationAction;
            String string2 = activity.getString(R$string.authorizing_person_album_statement);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            int i = R$string.authorizing_check_details_msg_1;
            int i2 = R$string.authorizing_privacy_policy;
            CharSequence a4 = new fel(activity.getString(i, activity.getString(i2)), new int[]{i2}, new fel.a[]{new mok(activity, 3)}).a(activity);
            NormalStatementBuilder normalStatementBuilder3 = new NormalStatementBuilder(activity, R$style.COUIAlertDialog_BottomWarning);
            normalStatementBuilder3.a(string2);
            normalStatementBuilder3.b(a4);
            normalStatementBuilder3.mo84setTitle(com.oplus.gallery.foundation.authorizing.R$string.authorizing_agree_use_of_privacy_title).setPositiveButton(com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_agree_and_use, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(activity, qo7) { // from class: com.oplus.aiunit.vision.zj8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ qo7 f13022a;
                public final /* synthetic */ Activity b;

                {
                    this.f13022a = r2;
                    this.b = r1;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    qo7 qo72 = this.f13022a;
                    Intrinsics.checkNotNullParameter(qo72, "$action");
                    Activity activity2 = this.b;
                    Intrinsics.checkNotNullParameter(activity2, "$activity");
                    dialogInterface.dismiss();
                    qo72.j.d(activity2);
                }
            }).setNegativeButton(com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_disagree, (DialogInterface.OnClickListener) new ak8(qo7, 0)).show();
        } else {
            super.b(activity, notificationAction);
        }
    }

    public final n2l h(Activity activity, p8n.a aVar) {
        n2l n2l;
        if (aVar instanceof p8n.a.c) {
            return new n2l(aVar.f8386a, (int[]) null, (n2l.a[]) null, 14);
        }
        if (aVar instanceof p8n.a.C0384a) {
            n2l = new n2l(aVar.f8386a, new int[]{R$string.authorizing_privacy_policy}, new n2l.a[]{new n2l.a(activity) { // from class: com.oplus.aiunit.vision.bk8
                public final /* synthetic */ Activity b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.n2l.a
                public final void b() {
                    dk8 dk8 = dk8.this;
                    Intrinsics.checkNotNullParameter(dk8, "this$0");
                    Activity activity2 = this.b;
                    Intrinsics.checkNotNullParameter(activity2, "$activity");
                    dk8.getClass();
                    dk8.i(activity2);
                }
            }}, true);
        } else if (aVar instanceof p8n.a.b) {
            n2l = new n2l(aVar.f8386a, new int[]{com.oplus.gallery.basebiz.R$string.base_user_agreement, R$string.authorizing_privacy_policy}, new n2l.a[]{new qok(activity, 2), new ck8(this, activity)}, true);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return n2l;
    }
}
