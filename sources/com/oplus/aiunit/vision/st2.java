package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheAlbumSortBRComponent.kt */
/* loaded from: classes9.dex */
public final class st2 extends Lambda implements Function1<hh0, Boolean> {
    public static final st2 INSTANCE = new st2();

    public st2() {
        super(1);
    }

    public final Boolean invoke(hh0 hh0) {
        Intrinsics.checkNotNullParameter(hh0, "it");
        return Boolean.valueOf(hh0.c() == pr4.e());
    }
}
