package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.oplus.aiunit.vision.e3i;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class f3i implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3951a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f3i(int i, Object obj, Object obj2) {
        this.f3951a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f3951a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                e3i.b.a((p3i) obj2, (Context) obj, view);
                return;
            default:
                Toolkit.resetExtraMenuDialog$lambda$17$lambda$16$lambda$13((COUISwitch) obj2, (Toolkit) obj, view);
                return;
        }
    }
}
