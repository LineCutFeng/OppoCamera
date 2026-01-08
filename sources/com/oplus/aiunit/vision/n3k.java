package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.oplus.gallery.settingpage.SettingsPrivacyActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class n3k implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7425a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n3k(Object obj, int i) {
        this.f7425a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Activity activity;
        int i2 = this.f7425a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Context context = (Context) obj;
                int i3 = SettingsPrivacyActivity.SettingsPrivacyFragment.h;
                Intrinsics.checkNotNullParameter(context, "$context");
                if (context instanceof Activity) {
                    activity = (Activity) context;
                } else {
                    activity = null;
                }
                if (activity == null) {
                    return;
                }
                if (!activity.isFinishing() || !activity.isDestroyed()) {
                    dialogInterface.dismiss();
                    return;
                }
                return;
            default:
                Function0 function0 = (Function0) obj;
                vid.h(true);
                if (function0 != null) {
                    function0.invoke();
                }
                dialogInterface.dismiss();
                return;
        }
    }
}
