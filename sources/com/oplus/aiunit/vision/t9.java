package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIDereflectFuncGuard.kt */
/* loaded from: classes8.dex */
public final class t9 extends lc {
    public final Size b;
    public final boolean c;

    public t9(Size size, boolean z) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.b = size;
        this.c = z;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean a() {
        boolean e = bq4.e("feature_is_support_ai_dereflection", false, 6);
        u4c.a("[checkFunctionAvailable] aiDereflection support: ", e, "AIDereflectFuncGuard", 3);
        if (!e) {
            return false;
        }
        int f = bq4.f("ai_repair_de_reflection_detect_state", 0);
        mq.b("[checkFunctionAvailable] aiDereflection detect state: ", f, "AIDereflectFuncGuard", 3);
        if (f != 12) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean c() {
        if ((bq4.e("is_region_cn", false, 6) || bq4.e("is_authorize_access_ai_de_reflection", false, 4)) && lc.g() && bq4.e("is_agree_ai_unit_privacy", false, 6) && vid.d()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean d(PhotoViewModel photoViewModel) {
        Intrinsics.checkNotNullParameter(photoViewModel, "photoVM");
        if (this.c) {
            Size size = this.b;
            if (xsk.d(size) >= 256 && xsk.c(size) <= 10800) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean e() {
        lc.i("ai_repair_de_reflection_detect_state");
        int f = bq4.f("ai_repair_de_reflection_detect_state", 0);
        mq.b("[checkUserActionRequired] aiDereflection detect after updateConfig. state: ", f, "AIDereflectFuncGuard", 3);
        if (f == 6) {
            return true;
        }
        return false;
    }
}
