package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.aiunit.vision.mwe;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ak8 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1961a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ak8(Object obj, int i) {
        this.f1961a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f1961a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                qo7 qo7 = (qo7) obj;
                Intrinsics.checkNotNullParameter(qo7, "$action");
                dialogInterface.dismiss();
                qo7.j.a();
                return;
            case 1:
                mwe.c cVar = (mwe.c) obj;
                int i3 = mwe.f7357a;
                Intrinsics.checkNotNullParameter(cVar, "$positiveClick");
                cVar.b();
                return;
            case 2:
                r8n r8n = (r8n) obj;
                Intrinsics.checkNotNullParameter(r8n, "this$0");
                dialogInterface.dismiss();
                d3a<r8n> d3a = r8n.h;
                if (d3a != null) {
                    d3a.a(r8n);
                    return;
                }
                return;
            default:
                Toolkit.h.invoke$lambda$2$lambda$0((Toolkit) obj, dialogInterface, i);
                return;
        }
    }
}
