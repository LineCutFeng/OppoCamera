package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaceModelConfig.kt */
/* loaded from: classes9.dex */
public final class io7 extends y1d {
    public final String j = "has_face_model_update_success";
    public final boolean k = true;

    public io7() {
        super("FaceModelSource");
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final int e() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return zn4.c(context, "face_model_component_so_version", 0);
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final String g() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final boolean k() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final boolean o() {
        if (!pv7.w(new tt7(f().b, "fa_preview.mnn").f()) || !pv7.w(new tt7(f().b, "fc.mnn").f()) || !pv7.w(new tt7(f().b, "fq.mnn").f()) || !pv7.w(new tt7(f().b, "fv.mnn").f())) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final void q(int i) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        zn4.f(context, "face_model_component_so_version", i);
    }
}
