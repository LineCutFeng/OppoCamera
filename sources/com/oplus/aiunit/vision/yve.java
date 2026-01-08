package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.aiunit.vision.mwe;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class yve implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12732a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yve(Object obj, int i) {
        this.f12732a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f12732a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                mwe.a aVar = (mwe.a) obj;
                if (aVar != null) {
                    aVar.a();
                    return;
                }
                return;
            default:
                Toolkit.h.invoke$lambda$2$lambda$1((Toolkit) obj, dialogInterface, i);
                return;
        }
    }
}
