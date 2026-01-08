package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.picked.viewmodel.PickedAlbumSetViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class d4h extends Lambda implements Function0<String> {
    final /* synthetic */ PickedAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d4h(PickedAlbumSetViewModel pickedAlbumSetViewModel) {
        super(0);
        this.this$0 = pickedAlbumSetViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "setupDefaultData: size=" + this.this$0.k.size();
    }
}
