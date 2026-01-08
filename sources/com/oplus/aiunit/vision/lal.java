package com.oplus.aiunit.vision;

import android.view.View;
import androidx.appcompat.app.AlertDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class lal implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6686a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lal(Object obj, int i) {
        this.f6686a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f6686a;
        Object obj = this.b;
        switch (i) {
            case 0:
                qal qal = (qal) obj;
                Intrinsics.checkNotNullParameter(qal, "this$0");
                qal.y.v();
                qal.dismiss();
                return;
            case 1:
                ohl ohl = (ohl) obj;
                Intrinsics.checkNotNullParameter(ohl, "this$0");
                Function0<Unit> function0 = ohl.f8061a;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            default:
                j3k j3k = (j3k) obj;
                Intrinsics.checkNotNullParameter(j3k, "this$0");
                AlertDialog alertDialog = j3k.d;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                    return;
                }
                return;
        }
    }
}
