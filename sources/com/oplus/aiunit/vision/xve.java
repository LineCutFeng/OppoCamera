package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.oplus.aiunit.vision.mwe;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class xve implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12289a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xve(Object obj, int i) {
        this.f12289a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2 = this.f12289a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                mwe.a aVar = (mwe.a) obj;
                if (aVar != null) {
                    aVar.a();
                    return;
                }
                return;
            case 1:
                r8n r8n = (r8n) obj;
                Intrinsics.checkNotNullParameter(r8n, "this$0");
                dialogInterface.dismiss();
                b3a<r8n> b3a = r8n.g;
                if (b3a != null) {
                    b3a.a(r8n);
                    return;
                }
                return;
            case 2:
                z84 z84 = (z84) obj;
                Intrinsics.checkNotNullParameter(z84, "$viewModel");
                z84.getClass();
                kg8.c("CollageExportViewModel", 3, o94.INSTANCE);
                z84.f = true;
                xi7 xi7 = z84.b;
                if (xi7 != null) {
                    xi7.cancel();
                }
                z84.f12881a.O();
                return;
            default:
                kpj kpj = (kpj) obj;
                Intrinsics.checkNotNullParameter(kpj, "this$0");
                kpj.u = true;
                COUICheckBox cOUICheckBox = kpj.q;
                if (cOUICheckBox != null) {
                    z = cOUICheckBox.isChecked();
                } else {
                    z = kpj.v;
                }
                kpj.v = z;
                COUICheckBox cOUICheckBox2 = kpj.r;
                if (cOUICheckBox2 != null) {
                    z2 = cOUICheckBox2.isChecked();
                } else {
                    z2 = kpj.w;
                }
                kpj.w = z2;
                COUICheckBox cOUICheckBox3 = kpj.s;
                if (cOUICheckBox3 != null) {
                    z3 = cOUICheckBox3.isChecked();
                } else {
                    z3 = kpj.x;
                }
                kpj.x = z3;
                COUICheckBox cOUICheckBox4 = kpj.t;
                if (cOUICheckBox4 != null) {
                    z4 = cOUICheckBox4.isChecked();
                } else {
                    z4 = kpj.y;
                }
                kpj.y = z4;
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                    return;
                }
                return;
        }
    }
}
