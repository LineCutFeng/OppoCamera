package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.picked.PickedAlbumSetAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedAlbumSetAdapter.kt */
/* loaded from: classes8.dex */
public final class k3h extends Lambda implements Function0<q3h> {
    final /* synthetic */ PickedAlbumSetAdapter this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k3h(PickedAlbumSetAdapter pickedAlbumSetAdapter) {
        super(0);
        this.this$0 = pickedAlbumSetAdapter;
    }

    @Override // kotlin.jvm.functions.Function0
    public final q3h invoke() {
        PickedAlbumSetAdapter pickedAlbumSetAdapter = this.this$0;
        return new q3h(pickedAlbumSetAdapter.f13380a, pickedAlbumSetAdapter.b);
    }
}
