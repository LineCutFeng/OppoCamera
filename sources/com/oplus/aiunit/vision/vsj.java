package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionMainAlbumSetTabFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionMainAlbumSetTabFragment.kt */
/* loaded from: classes8.dex */
public final class vsj extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ dtj $this_apply;
    final /* synthetic */ SelectionMainAlbumSetTabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vsj(dtj dtj, SelectionMainAlbumSetTabFragment selectionMainAlbumSetTabFragment) {
        super(1);
        this.$this_apply = dtj;
        this.this$0 = selectionMainAlbumSetTabFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        dtj dtj = this.$this_apply;
        Intrinsics.checkNotNull(num);
        int i = 0;
        boolean z = num.intValue() > 0;
        View view = dtj.b;
        if (view != null) {
            if (!z) {
                i = 8;
            }
            view.setVisibility(i);
        }
        SelectionMainAlbumSetTabFragment selectionMainAlbumSetTabFragment = this.this$0;
        int i2 = SelectionMainAlbumSetTabFragment.I0;
        selectionMainAlbumSetTabFragment.B4();
    }
}
