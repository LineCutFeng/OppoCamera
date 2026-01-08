package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: MainTabAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class l4c extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ MainTabAlbumSetFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l4c(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
        super(1);
        this.this$0 = mainTabAlbumSetFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        MainTabAlbumSetFragment mainTabAlbumSetFragment = this.this$0;
        MultiTypeListAdapter<uln, BaseViewHolder<uln>> multiTypeListAdapter = mainTabAlbumSetFragment.n0;
        boolean z = false;
        if (multiTypeListAdapter != null && multiTypeListAdapter.f == 1) {
            z = true;
        }
        if (z) {
            MainTabAlbumSetFragment.B3(mainTabAlbumSetFragment);
        }
    }
}
