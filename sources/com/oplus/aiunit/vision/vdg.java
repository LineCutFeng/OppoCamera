package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final class vdg extends Lambda implements Function0<String> {
    final /* synthetic */ String $entrance;
    final /* synthetic */ long $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vdg(long j, String str) {
        super(0);
        this.$this_apply = j;
        this.$entrance = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[tryInvalidateMenu] end, cost=" + this.$this_apply + ". entrance=" + this.$entrance;
    }
}
