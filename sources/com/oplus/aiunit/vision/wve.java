package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class wve implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11876a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wve(Object obj, int i) {
        this.f11876a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f11876a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                mwe.c cVar = (mwe.c) obj;
                Intrinsics.checkNotNullParameter(cVar, "$positiveClick");
                cVar.b();
                return;
            case 1:
                wrk wrk = (wrk) obj;
                Intrinsics.checkNotNullParameter(wrk, "this$0");
                wrk.a();
                return;
            case 2:
                CloudSettingsActivity.CloudSettingFragment.m.a.invoke$lambda$0((FragmentActivity) obj, dialogInterface, i);
                return;
            default:
                kpj kpj = (kpj) obj;
                Intrinsics.checkNotNullParameter(kpj, "this$0");
                kpj.u = false;
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                    return;
                }
                return;
        }
    }
}
