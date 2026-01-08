package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: ShortcutAlbumSet.kt */
/* loaded from: classes8.dex */
public final class ujk extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $changeSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ujk(Ref.IntRef intRef) {
        super(0);
        this.$changeSize = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "saveData changeSize=" + this.$changeSize.element;
    }
}
