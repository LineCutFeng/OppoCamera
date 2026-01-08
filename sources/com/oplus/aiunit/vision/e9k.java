package com.oplus.aiunit.vision;

import android.content.pm.ResolveInfo;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShareTrackHelper.kt */
/* loaded from: classes9.dex */
public final class e9k {
    public static void a(ResolveInfo resolveInfo, boolean z, boolean z2, int i) {
        boolean z3;
        boolean z4 = false;
        if ((i & 2) != 0) {
            z3 = false;
        } else {
            z3 = z;
        }
        if ((i & 4) == 0) {
            z4 = z2;
        }
        Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
        if (z3) {
            ynm.c(kom.b, "2006018001", "2006018", null, false, new d9k("share_album_limit_exceed", resolveInfo), 12);
        }
        if (z4) {
            ynm.c(kom.b, "2006018001", "2006018", null, false, new d9k("share_album_limit_storage_exceed", resolveInfo), 12);
        }
    }
}
