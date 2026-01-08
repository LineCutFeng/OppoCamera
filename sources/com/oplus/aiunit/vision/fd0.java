package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCacheSyncChecker.kt */
/* loaded from: classes9.dex */
public final class fd0 extends Lambda implements Function0<String> {
    public static final fd0 INSTANCE = new fd0();

    public fd0() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "calculateOneVirtualAlbumCountOnUpdateByAlwaysTrashed: item is trashed,not update count ";
    }
}
