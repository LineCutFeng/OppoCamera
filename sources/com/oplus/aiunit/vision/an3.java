package com.oplus.aiunit.vision;

import android.view.View;
import com.heytap.cloudkit.libpay.upgrade.ui.CloudMorePayPanelFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class an3 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1997a;
    public final /* synthetic */ Object b;

    public /* synthetic */ an3(Object obj, int i) {
        this.f1997a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f1997a;
        Object obj = this.b;
        switch (i) {
            case 0:
                int i2 = CloudMorePayPanelFragment.s;
                ((CloudMorePayPanelFragment) obj).dismiss();
                return;
            default:
                Function0 function0 = (Function0) obj;
                Intrinsics.checkNotNullParameter(function0, "$clickAction");
                if (!e8k.g()) {
                    function0.invoke();
                    return;
                }
                return;
        }
    }
}
