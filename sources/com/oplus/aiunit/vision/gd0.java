package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCacheSyncChecker.kt */
/* loaded from: classes9.dex */
public final class gd0 extends Lambda implements Function0<String> {
    public static final gd0 INSTANCE = new gd0();

    public gd0() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "calculateOneVirtualAlbumCountOnUpdateByAlwaysTrashed: mediaItem is not favorite";
    }
}
