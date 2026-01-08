package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class z3h extends Lambda implements Function0<String> {
    final /* synthetic */ String $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z3h(String str) {
        super(0);
        this.$type = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadMediaSet] maxReloadCount==0 return, type=" + this.$type;
    }
}
