package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumDynamicFragment;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumDynamicViewModel;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumDynamicFragment.kt */
/* loaded from: classes10.dex */
public final class fck extends Lambda implements Function1<Pair<? extends String, ? extends Integer>, Unit> {
    final /* synthetic */ SharedAlbumDynamicViewModel $viewModel;
    final /* synthetic */ SharedAlbumDynamicFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fck(SharedAlbumDynamicViewModel sharedAlbumDynamicViewModel, SharedAlbumDynamicFragment sharedAlbumDynamicFragment) {
        super(1);
        this.$viewModel = sharedAlbumDynamicViewModel;
        this.this$0 = sharedAlbumDynamicFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends String, ? extends Integer> pair) {
        invoke((Pair<String, Integer>) pair);
        return Unit.INSTANCE;
    }

    public final void invoke(Pair<String, Integer> pair) {
        String str;
        String first = pair.getFirst();
        int intValue = pair.getSecond().intValue();
        sum.a("onAcceptInvite, code = ", intValue, "SharedAlbumDynamicFragment", null);
        if (intValue != 100000) {
            SharedAlbumDynamicViewModel sharedAlbumDynamicViewModel = this.$viewModel;
            Context requireContext = this.this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            sharedAlbumDynamicViewModel.getClass();
            kim.h(SharedAlbumDynamicViewModel.L(intValue, requireContext));
            this.$viewModel.getClass();
            str = SharedAlbumDynamicViewModel.M(intValue);
            this.$viewModel.getClass();
            if (SharedAlbumDynamicViewModel.N(intValue)) {
                this.this$0.U2();
            }
        } else {
            this.this$0.U2();
            this.this$0.a3().C();
            this.this$0.a3().D();
            str = "success";
        }
        Intrinsics.checkNotNullParameter("news_page", "pageId");
        Intrinsics.checkNotNullParameter(first, "invitationId");
        Intrinsics.checkNotNullParameter(str, "operResult");
        ynm.c(kom.b, "2006021008", "2006021", null, false, new ohk("news_page", first, 1, str), 12);
    }
}
