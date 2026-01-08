package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuFavoriteActionRule.kt */
/* loaded from: classes8.dex */
public final class yrf {

    /* renamed from: a  reason: collision with root package name */
    public final HashSet<String> f12682a = new HashSet<>();
    public final HashMap<String, Boolean> b = new HashMap<>();

    public final boolean a(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Boolean bool = this.b.get(qlc.w());
        if (bool == null) {
            return qlc.U();
        }
        return bool.booleanValue();
    }
}
