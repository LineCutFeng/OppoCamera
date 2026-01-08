package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.foundation.ui.R$string;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppDisabledDialog.kt */
/* loaded from: classes9.dex */
public final class r21 {
    @JvmStatic
    public static final void a(Context context, String str) {
        Activity activity;
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "packageName");
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null) {
            unit = null;
        } else if (activity.isFinishing() || activity.isDestroyed()) {
            kg8.e("AppDisabledDialog", "showDialog, activity finished, return", null);
            return;
        } else {
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.o("AppDisabledDialog", "showDialog, context isn't an activity, return", null);
            return;
        }
        kg8.e("AppDisabledDialog", "showDialog", null);
        String f = voe.f(context, str);
        p21 p21 = new DialogInterface.OnClickListener(str, context) { // from class: com.oplus.aiunit.vision.p21

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f8317a;
            public final /* synthetic */ Context b;

            {
                this.f8317a = r1;
                this.b = r2;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                String str2 = this.f8317a;
                Intrinsics.checkNotNullParameter(str2, "$packageName");
                Context context2 = this.b;
                Intrinsics.checkNotNullParameter(context2, "$context");
                Intent intent = new Intent();
                intent.addFlags(268435456);
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", str2, null));
                context2.startActivity(intent);
                dialogInterface.dismiss();
            }
        };
        q21 q21 = new q21(0);
        er4.a aVar = new er4.a(context);
        String string = context.getString(R$string.base_dialog_app_forbidden_detail_this_function, f);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
        cOUIAlertDialogBuilder.setMessage((CharSequence) string);
        cOUIAlertDialogBuilder.setPositiveButton((CharSequence) context.getString(R$string.base_dialog_app_setting), (DialogInterface.OnClickListener) p21);
        cOUIAlertDialogBuilder.setNegativeButton((CharSequence) context.getString(R$string.base_cancel), (DialogInterface.OnClickListener) q21);
        aVar.e(false);
        aVar.j(context.getString(R$string.base_dialog_app_forbidden_title, f));
        aVar.a().k();
    }
}
