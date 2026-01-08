package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCacheOperationTask.kt */
/* loaded from: classes9.dex */
public final class yc0 extends Lambda implements Function0<String> {
    public static final yc0 INSTANCE = new yc0();

    public yc0() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "queryExistedAlbums: not found row!";
    }
}
