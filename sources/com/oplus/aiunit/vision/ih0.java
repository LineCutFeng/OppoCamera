package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ih0 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5495a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ih0(Object obj, int i) {
        this.f5495a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Object obj;
        int i2 = this.f5495a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                Context context = (Context) obj2;
                if (context != null) {
                    kg8.c("AlbumPasswordSettingsUtil", 3, new ph0(i));
                    Intent intent = new Intent("oplus.intent.action.settings.PRIVACY_PWD_CHOOSE");
                    int i3 = 2;
                    if (i != 0) {
                        if (i == 1) {
                            i3 = 4;
                        } else if (i != 2) {
                            i3 = 0;
                        } else {
                            i3 = 5;
                        }
                    }
                    intent.putExtra("password_type_selected", i3);
                    intent.putExtra("calling_app_pkg", context.getPackageName());
                    intent.putExtra("extra_event_code", 21);
                    intent.setPackage("com.android.settings");
                    try {
                        Result.Companion companion = Result.Companion;
                        context.startActivity(intent);
                        obj = Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r4 = Result.m102exceptionOrNullimpl(obj);
                    if (r4 != null) {
                        kg8.q("AlbumPasswordSettingsUtil", r4, qh0.INSTANCE);
                    }
                }
                dialogInterface.dismiss();
                return;
            case 1:
                NotificationAction.g gVar = (NotificationAction.g) obj2;
                Intrinsics.checkNotNullParameter(gVar, "$action");
                NotificationAction.e eVar = gVar.k;
                if (eVar != null) {
                    eVar.a();
                    return;
                }
                return;
            default:
                tid.a((uid) obj2, dialogInterface, i);
                return;
        }
    }
}
