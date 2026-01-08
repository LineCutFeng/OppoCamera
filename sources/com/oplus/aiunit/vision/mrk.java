package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import java.util.HashMap;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class mrk implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7305a;

    public /* synthetic */ mrk(int i) {
        this.f7305a = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f7305a) {
            case 0:
                return;
            default:
                HashMap hashMap = new HashMap();
                hashMap.put("delete_template", "2");
                kge<Integer> kge = c9h.f2690a;
                c9h.a("2006007028", hashMap);
                return;
        }
    }
}
