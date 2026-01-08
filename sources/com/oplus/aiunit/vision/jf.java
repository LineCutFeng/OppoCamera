package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.collection.ArrayMapKt;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.tbluniformeditor.plugins.aieditpicture.Constant;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIRepairVM.kt */
/* loaded from: classes10.dex */
public final class jf extends ald {
    public boolean i;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jf(String str, Bitmap bitmap) {
        super(ArrayMapKt.arrayMapOf(TuplesKt.to(Constants.GLOBAL_KEY_EXECUTE_COMMAND, str), TuplesKt.to("ai_repair_realme_record_id", String.valueOf(System.currentTimeMillis())), TuplesKt.to("key_input_bitmap", bitmap)), AvEffect.k.b);
        Intrinsics.checkNotNullParameter(str, "command");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        AvEffect.k.f14112a.getClass();
        this.i = Intrinsics.areEqual(str, Constant.CMD_DEGLARE);
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean i() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void l(yde yde) {
        boolean z;
        Intrinsics.checkNotNullParameter(yde, "operatingRecord");
        if (yde instanceof jf) {
            if (((jf) yde).i || this.i) {
                z = true;
            } else {
                z = false;
            }
            this.i = z;
        }
        this.g.addAll(0, yde.m());
    }
}
