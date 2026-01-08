package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.picked.PickedAlbumSetType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class u3h extends Lambda implements Function0<String> {
    final /* synthetic */ PickedAlbumSetType $albumSetType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u3h(PickedAlbumSetType pickedAlbumSetType) {
        super(0);
        this.$albumSetType = pickedAlbumSetType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "buildBindingDataIfNeed, cover item is not ready, skip, albumSetType = " + this.$albumSetType;
    }
}
