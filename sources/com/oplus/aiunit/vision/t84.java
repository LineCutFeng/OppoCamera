package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.oplus.aiunit.vision.kpj;
import com.oplus.aiunit.vision.wrk;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class t84 implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10247a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t84(Object obj, int i) {
        this.f10247a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        AlertDialog alertDialog;
        wrk.a aVar;
        int i = this.f10247a;
        Object obj = this.b;
        switch (i) {
            case 0:
                x84 x84 = (x84) obj;
                Intrinsics.checkNotNullParameter(x84, "this$0");
                h6i h6i = x84.f12007a;
                if (h6i != null) {
                    alertDialog = h6i.b;
                } else {
                    alertDialog = null;
                }
                if (Intrinsics.areEqual(alertDialog, dialogInterface)) {
                    x84.f12007a = null;
                    return;
                }
                return;
            case 1:
                wrk wrk = (wrk) obj;
                Intrinsics.checkNotNullParameter(wrk, "this$0");
                if (!wrk.k && (aVar = wrk.f) != null) {
                    aVar.a();
                    return;
                }
                return;
            default:
                kpj kpj = (kpj) obj;
                Intrinsics.checkNotNullParameter(kpj, "this$0");
                if (kpj.u) {
                    kpj.u = false;
                    kpj.a aVar2 = kpj.b;
                    if (aVar2 != null) {
                        aVar2.a(kpj.v, kpj.w, kpj.x, kpj.y);
                    }
                } else {
                    kpj.a aVar3 = kpj.b;
                    if (aVar3 != null) {
                        aVar3.onCancel();
                    }
                }
                k3c.a(new StringBuilder("setOnDismissListener isApplyConfig = "), kpj.u, "SecurityShareSettingDialog", null);
                return;
        }
    }
}
