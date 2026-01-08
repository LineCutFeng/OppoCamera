package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.selection.albums.ui.SelectionAlbumSetFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class asj extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $position;
    final /* synthetic */ SelectionAlbumSetFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public asj(SelectionAlbumSetFragment selectionAlbumSetFragment, int i) {
        super(0);
        this.this$0 = selectionAlbumSetFragment;
        this.$position = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        nrj nrj = this.this$0.k0;
        if (nrj != null) {
            nrj.selectItem(this.$position, true);
        }
    }
}
