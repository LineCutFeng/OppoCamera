package com.oplus.aiunit.vision;

import androidx.collection.ArrayMapKt;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.tbluniformeditor.plugins.airepair.Constant;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIRepairVM.kt */
/* loaded from: classes10.dex */
public final class kf extends ald {
    public boolean i;
    public boolean j;
    public boolean k;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kf(String str) {
        super(ArrayMapKt.arrayMapOf(TuplesKt.to(Constants.GLOBAL_KEY_EXECUTE_COMMAND, str), TuplesKt.to("ai_repair_record_id", String.valueOf(System.currentTimeMillis()))), AvEffect.j.b);
        Intrinsics.checkNotNullParameter(str, "command");
        AvEffect.j.f14110a.getClass();
        this.i = Intrinsics.areEqual(str, Constant.CMD_DEBLUR);
        this.j = Intrinsics.areEqual(str, Constant.CMD_DEREFRESH);
        this.k = Intrinsics.areEqual(str, Constant.CMD_SHARPEN);
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean i() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void l(yde yde) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(yde, "operatingRecord");
        if (yde instanceof kf) {
            kf kfVar = (kf) yde;
            boolean z3 = true;
            if (kfVar.i || this.i) {
                z = true;
            } else {
                z = false;
            }
            this.i = z;
            if (kfVar.j || this.j) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.j = z2;
            if (!kfVar.k && !this.k) {
                z3 = false;
            }
            this.k = z3;
        }
        this.g.addAll(0, yde.m());
    }
}
