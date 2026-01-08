package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class o56 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isShowSafeBoxAlbum;
    final /* synthetic */ boolean $isSupportSafeBoxAlbum;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o56(boolean z, boolean z2) {
        super(0);
        this.$isSupportSafeBoxAlbum = z;
        this.$isShowSafeBoxAlbum = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateSafeBoxEntryIfChanged, update " + this.$isSupportSafeBoxAlbum + ' ' + this.$isShowSafeBoxAlbum;
    }
}
