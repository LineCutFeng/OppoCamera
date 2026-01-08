package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.z5n;
import com.oplus.gallery.framework.abilities.cast.action.CastSlideTo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CastActionFactory.kt */
/* loaded from: classes9.dex */
public final class n73 {
    @JvmStatic
    public static final z5n a(CastSlideTo castSlideTo, boolean z, boolean z2, int i, boolean z3) {
        Intrinsics.checkNotNullParameter(castSlideTo, "slideTo");
        z5n.a aVar = new z5n.a();
        aVar.b = true;
        aVar.f12856a = z;
        Intrinsics.checkNotNullParameter(castSlideTo, "<set-?>");
        aVar.c = castSlideTo;
        aVar.d = z2;
        aVar.e = i;
        aVar.f = z3;
        return new z5n(aVar);
    }

    public static /* synthetic */ z5n b(CastSlideTo castSlideTo, boolean z, boolean z2, int i, int i2) {
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        return a(castSlideTo, z, z2, i, false);
    }
}
