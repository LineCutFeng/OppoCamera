package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.aiunit.vision.fd6;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class sik implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9944a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sik(Object obj, int i) {
        this.f9944a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f9944a) {
            case 0:
                tik tik = (tik) this.b;
                Intrinsics.checkNotNullParameter(tik, "this$0");
                nik nik = tik.i;
                if (nik != null) {
                    e01.k().d(CollectionsKt.listOf(nik.b.b));
                    return;
                }
                return;
            default:
                fd6 fd6 = (fd6) this.b;
                fd6.getClass();
                dialogInterface.dismiss();
                if (!NetworkMonitor.d) {
                    fd6.q0(4);
                    return;
                }
                fd6.a aVar = fd6.D;
                if (aVar != null) {
                    ((h90) aVar).e0();
                    return;
                }
                return;
        }
    }
}
