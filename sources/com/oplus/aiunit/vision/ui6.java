package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorGroupPhotoState.kt */
/* loaded from: classes10.dex */
public final class ui6 extends Lambda implements Function0<String> {
    final /* synthetic */ int $mediaID;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ui6(int i) {
        super(0);
        this.$mediaID = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<queryImageScore> create QueryReq failed! mediaID=" + this.$mediaID;
    }
}
