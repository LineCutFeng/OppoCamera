package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MultiModalDictVulgarismsConfig.kt */
/* loaded from: classes9.dex */
public final class sbd extends y1d {
    public final String j = "has_multi_modal_dict_vulgarisms_data_update_success";

    public sbd() {
        super("Dict_Vulgarisms");
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final int e() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return r8j.d(context, "pref_component", "multi_modal_dict_vulgarisms_component_version", 0);
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final String g() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final boolean l() {
        return bq4.d("feature_is_support_multimodal", true, false);
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final void q(int i) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        r8j.j(context, "pref_component", "multi_modal_dict_vulgarisms_component_version", i);
    }
}
