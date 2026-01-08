package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.explorepage.ExplorerTabFragment;
import com.oplus.gallery.explorepage.ExplorerViewModel;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExplorerTabFragment.kt */
/* loaded from: classes8.dex */
public final class dg7 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ ExplorerTabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dg7(ExplorerTabFragment explorerTabFragment) {
        super(1);
        this.this$0 = explorerTabFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        AlbumViewData albumViewData;
        ExplorerViewModel explorerViewModel = this.this$0.f0;
        if (explorerViewModel != null && (albumViewData = (AlbumViewData) ArraysKt.getOrNull(explorerViewModel.k, i)) != null) {
            this.this$0.g2("2006002");
            fn0.d("recommend_page", albumViewData.getId(), albumViewData.getTitle(), "memory_album");
            fn0.c(null, null, albumViewData.getTitle(), null, null, null, null, null, String.valueOf(albumViewData.getTotalCount()), 763);
            pkh pkh = new pkh("router://main/memories_detail_fragment");
            int[] iArr = BaseFragment.B;
            Bundle bundle = new Bundle();
            bundle.putString("ALBUM_NAVIGATION_TRACK_PAGE_ID", "memory_album");
            bundle.putParcelable("albumViewData.key", albumViewData);
            BaseFragment.D2(this.this$0, null, 0, pkh, null, null, bundle, iArr, 27);
        }
    }
}
