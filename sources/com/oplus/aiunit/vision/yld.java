package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.foundation.ui.notification.a;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairSection;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class yld implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12602a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yld(Object obj, int i) {
        this.f12602a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.f12602a;
        Object obj = this.b;
        switch (i) {
            case 0:
                a aVar = (a) obj;
                Intrinsics.checkNotNullParameter(aVar, "this$0");
                aVar.b = null;
                return;
            default:
                AIRepairSection aIRepairSection = (AIRepairSection) obj;
                doj doj = AIRepairSection.y;
                Intrinsics.checkNotNullParameter(aIRepairSection, "this$0");
                han.e(aIRepairSection.j, "AIRepairVM/introductionClick", Unit.INSTANCE);
                return;
        }
    }
}
