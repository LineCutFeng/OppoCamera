package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.aiunit.vision.mwe;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class yj8 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12575a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yj8(Object obj, int i) {
        this.f12575a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f12575a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                vwh vwh = (vwh) obj;
                Intrinsics.checkNotNullParameter(vwh, "$action");
                dialogInterface.dismiss();
                vwh.j.a();
                return;
            case 1:
                mwe.a aVar = (mwe.a) obj;
                int i3 = mwe.f7357a;
                if (aVar != null) {
                    aVar.a();
                    return;
                }
                return;
            case 2:
                w5j w5j = (w5j) obj;
                Intrinsics.checkNotNullParameter(w5j, "this$0");
                b3a<w5j> b3a = w5j.g;
                if (b3a != null) {
                    b3a.a(w5j);
                    return;
                }
                return;
            default:
                ((fd6) obj).p.n(null);
                return;
        }
    }
}
