package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.searchpage.a;
import com.oplus.gallery.searchpage.c;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class dkj implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3314a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dkj(Object obj, int i) {
        this.f3314a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f3314a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                c cVar = (c) obj;
                Intrinsics.checkNotNullParameter(cVar, "this$0");
                c.a aVar = cVar.b;
                if (aVar != null) {
                    ((a) aVar).a(true);
                }
                cVar.f15364a = false;
                return;
            default:
                ae6 ae6 = (ae6) obj;
                ae6.getClass();
                dialogInterface.dismiss();
                vid.g(true);
                ae6.o();
                return;
        }
    }
}
