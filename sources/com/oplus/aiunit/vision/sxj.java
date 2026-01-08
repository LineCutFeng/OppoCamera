package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SeniorSelectModelLoadingTemplate.kt */
/* loaded from: classes9.dex */
public abstract class sxj extends hm4 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sxj(Context context, rxj rxj) {
        super(context, rxj, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rxj, "modelConfig");
    }

    @Override // com.oplus.aiunit.vision.b3d
    public final boolean i() {
        if (j() > k()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.b3d
    public final int j() {
        return this.d.c();
    }

    @Override // com.oplus.aiunit.vision.b3d
    public final c5i o() {
        if (!k71.f().b(this.c, t(), this.d.d())) {
            ProcessResultCode processResultCode = ProcessResultCode.FAIL;
            e(new c5i(processResultCode));
            return new c5i(processResultCode);
        }
        g(vn.INSTANCE);
        return new c5i(ProcessResultCode.SUCCESS);
    }

    @Override // com.oplus.aiunit.vision.hm4
    public final tt7 s() {
        return new tt7(this.d.d());
    }

    public abstract String t();
}
