package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainTabFragment;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumMainTabFragment.kt */
/* loaded from: classes10.dex */
public final class rdk extends Lambda implements Function1<SharedAlbumResponse, Unit> {
    final /* synthetic */ SharedAlbumMainTabFragment this$0;

    /* compiled from: SharedAlbumMainTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<ArrayList<String>, Unit> {
        final /* synthetic */ SharedAlbumResponse $it;
        final /* synthetic */ SharedAlbumMainTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedAlbumMainTabFragment sharedAlbumMainTabFragment, SharedAlbumResponse sharedAlbumResponse) {
            super(1);
            this.this$0 = sharedAlbumMainTabFragment;
            this.$it = sharedAlbumResponse;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ArrayList<String> arrayList) {
            invoke(arrayList);
            return Unit.INSTANCE;
        }

        public final void invoke(ArrayList<String> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "list");
            yck.a(this.this$0, this.$it, arrayList);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rdk(SharedAlbumMainTabFragment sharedAlbumMainTabFragment) {
        super(1);
        this.this$0 = sharedAlbumMainTabFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SharedAlbumResponse sharedAlbumResponse) {
        invoke(sharedAlbumResponse);
        return Unit.INSTANCE;
    }

    public final void invoke(SharedAlbumResponse sharedAlbumResponse) {
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, "it");
        SharedAlbumMainTabFragment sharedAlbumMainTabFragment = this.this$0;
        int i = SharedAlbumMainTabFragment.l0;
        SharedAlbumMainViewModel sharedAlbumMainViewModel = (SharedAlbumMainViewModel) sharedAlbumMainTabFragment.i0.getValue();
        sharedAlbumMainViewModel.getClass();
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, "data");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new wdk(sharedAlbumMainViewModel, sharedAlbumResponse, null), 2, null);
        FragmentActivity activity = this.this$0.getActivity();
        if (activity != null) {
            yck.d(activity, 0, new a(this.this$0, sharedAlbumResponse));
        }
    }
}
