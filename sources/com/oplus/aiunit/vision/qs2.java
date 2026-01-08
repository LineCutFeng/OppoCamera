package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheAlbumBackupRestore.kt */
/* loaded from: classes8.dex */
public final class qs2 extends Lambda implements Function1<hh0, Boolean> {
    final /* synthetic */ Map<Integer, hh0> $oldAlbumMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qs2(Map<Integer, hh0> map) {
        super(1);
        this.$oldAlbumMap = map;
    }

    public final Boolean invoke(hh0 hh0) {
        boolean z;
        Intrinsics.checkNotNullParameter(hh0, "newAlbum");
        hh0 hh02 = this.$oldAlbumMap.get(Integer.valueOf(hh0.c()));
        if (hh02 != null) {
            hh02.h(hh0.b());
            if (hh0.d() > 0) {
                hh02.j(hh0.d());
            }
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
