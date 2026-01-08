package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseAlbumFragment.kt */
/* loaded from: classes8.dex */
public final class am1 extends Lambda implements Function0<String> {
    public static final am1 INSTANCE = new am1();

    public am1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[refreshCoverIfNeed] album is empty, no need to refresh cover";
    }
}
