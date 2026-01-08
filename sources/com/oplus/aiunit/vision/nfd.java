package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MyAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class nfd extends Lambda implements Function0<String> {
    public static final nfd INSTANCE = new nfd();

    public nfd() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onItemClick, this album cannot be selected";
    }
}
