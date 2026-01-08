package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MainTabAlbumSetViewModel;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: MainTabAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class i4c extends Lambda implements Function1<MainTabAlbumSetViewModel.a, Unit> {
    final /* synthetic */ MainTabAlbumSetFragment this$0;

    /* compiled from: MainTabAlbumSetFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $lastTotalCount;
        final /* synthetic */ int $totalCount;
        final /* synthetic */ MainTabAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Integer num, int i, MainTabAlbumSetFragment mainTabAlbumSetFragment) {
            super(0);
            this.$lastTotalCount = num;
            this.$totalCount = i;
            this.this$0 = mainTabAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("initViewModel.totalCount:");
            sb.append(this.$lastTotalCount);
            sb.append("->");
            sb.append(this.$totalCount);
            sb.append(" first=");
            sb.append(this.this$0.p0);
            sb.append(' ');
            sb.append(this.this$0.n0 != null);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i4c(MainTabAlbumSetFragment mainTabAlbumSetFragment) {
        super(1);
        this.this$0 = mainTabAlbumSetFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(MainTabAlbumSetViewModel.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(MainTabAlbumSetViewModel.a aVar) {
        MultiTypeListAdapter<uln, BaseViewHolder<uln>> multiTypeListAdapter = this.this$0.n0;
        Integer valueOf = multiTypeListAdapter != null ? Integer.valueOf(multiTypeListAdapter.f) : null;
        int i = aVar.f13341a;
        MainTabAlbumSetFragment mainTabAlbumSetFragment = this.this$0;
        kg8.c(mainTabAlbumSetFragment.d0, 3, new a(valueOf, i, mainTabAlbumSetFragment));
        if (this.this$0.p0 || i != 0 || valueOf == null || valueOf.intValue() != 0) {
            if (i == 0 || valueOf == null || valueOf.intValue() != i || this.this$0.p0) {
                MainTabAlbumSetFragment mainTabAlbumSetFragment2 = this.this$0;
                mainTabAlbumSetFragment2.p0 = false;
                MultiTypeListAdapter<uln, BaseViewHolder<uln>> multiTypeListAdapter2 = mainTabAlbumSetFragment2.n0;
                if (multiTypeListAdapter2 != null) {
                    multiTypeListAdapter2.T(i);
                }
                MainTabAlbumSetFragment.B3(this.this$0);
            }
            MultiTypeListAdapter<uln, BaseViewHolder<uln>> multiTypeListAdapter3 = this.this$0.n0;
            if (multiTypeListAdapter3 != null) {
                multiTypeListAdapter3.R(aVar.b, true);
            }
        }
    }
}
