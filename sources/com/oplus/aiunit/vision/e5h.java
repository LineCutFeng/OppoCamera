package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PickedDayModel.kt */
/* loaded from: classes9.dex */
public final class e5h extends ux1 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e5h(fue fue, String str, boolean z) {
        super(fue, str, z);
        Intrinsics.checkNotNullParameter(str, "modelType");
        Intrinsics.checkNotNullParameter(fue, "path");
    }

    @Override // com.oplus.aiunit.vision.yv8, com.oplus.gallery.framework.abilities.data.model.a
    public final Bundle getSpecifiedCount() {
        Bundle bundle;
        shc mediaSet = getMediaSet();
        if (mediaSet != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("key_require_picked_day_count", 15);
            bundle = mediaSet.L(bundle2);
        } else {
            bundle = null;
        }
        if (bundle == null) {
            return new Bundle();
        }
        return bundle;
    }
}
