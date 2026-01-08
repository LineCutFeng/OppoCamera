package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class skg extends Lambda implements Function0<String> {
    final /* synthetic */ String $entrance;
    final /* synthetic */ fvm $newPreviewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public skg(String str, fvm fvm) {
        super(0);
        this.$entrance = str;
        this.$newPreviewData = fvm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateTransitionPreviewDataIfNeeded] ready for newPreviewData, entrance=" + this.$entrance + ", transitionPreviewData=" + this.$newPreviewData;
    }
}
