package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumSetTabFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionAlbumSetTabFragment.kt */
/* loaded from: classes8.dex */
public final class esj extends Lambda implements Function1<List<? extends thc>, Unit> {
    final /* synthetic */ SelectionAlbumSetTabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public esj(SelectionAlbumSetTabFragment selectionAlbumSetTabFragment) {
        super(1);
        this.this$0 = selectionAlbumSetTabFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends thc> list) {
        invoke((List<thc>) list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<thc> list) {
        uo0 uo0 = this.this$0.Z0;
        if (uo0 != null) {
            Intrinsics.checkNotNull(list);
            uo0.r(list);
        }
    }
}
