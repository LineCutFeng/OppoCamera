package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class r46 extends Lambda implements Function0<String> {
    final /* synthetic */ r56 $setModel;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r46(r56 r56) {
        super(0);
        this.$setModel = r56;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "changeFoldState error, setModel is " + this.$setModel;
    }
}
