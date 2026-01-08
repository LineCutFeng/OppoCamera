package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.foundation.ui.widget.pullrefresh.PullLayout;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumTimelineFragment.kt */
/* loaded from: classes10.dex */
public final class kgk extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ SharedAlbumTimelineFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kgk(SharedAlbumTimelineFragment sharedAlbumTimelineFragment) {
        super(1);
        this.this$0 = sharedAlbumTimelineFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        SharedAlbumTimelineFragment sharedAlbumTimelineFragment = this.this$0;
        Intrinsics.checkNotNull(num);
        int intValue = num.intValue();
        int i = SharedAlbumTimelineFragment.y1;
        sharedAlbumTimelineFragment.getClass();
        String str = null;
        kg8.e("SharedAlbumTimelineFragment", "handleTimelineHttpCode code = " + intValue, null);
        switch (intValue) {
            case -99999:
                PullLayout pullLayout = sharedAlbumTimelineFragment.l1;
                if (pullLayout != null) {
                    pullLayout.b();
                }
                if (sharedAlbumTimelineFragment.V3()) {
                    sharedAlbumTimelineFragment.x1 = SharedAlbumTimelineFragment.PlaceholderViewState.ERROR_NETWORK;
                    sharedAlbumTimelineFragment.H4();
                    return;
                }
                kim.g(R$string.shared_album_network_error);
                return;
            case -99998:
                PullLayout pullLayout2 = sharedAlbumTimelineFragment.l1;
                if (pullLayout2 != null) {
                    pullLayout2.b();
                }
                if (sharedAlbumTimelineFragment.V3()) {
                    sharedAlbumTimelineFragment.x1 = SharedAlbumTimelineFragment.PlaceholderViewState.NO_NETWORK;
                    sharedAlbumTimelineFragment.H4();
                    return;
                }
                kim.g(R$string.shared_album_no_network_load_failed);
                return;
            case 100000:
                PullLayout pullLayout3 = sharedAlbumTimelineFragment.l1;
                if (pullLayout3 != null) {
                    pullLayout3.b();
                }
                sharedAlbumTimelineFragment.x1 = SharedAlbumTimelineFragment.PlaceholderViewState.EMPTY_DATA;
                sharedAlbumTimelineFragment.H4();
                return;
            case 360103:
            case 360104:
                kim.g(R$string.shared_album_has_deleted);
                FragmentActivity activity = sharedAlbumTimelineFragment.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                    return;
                }
                return;
            case 360401:
                int i2 = R$string.shared_album_your_be_removed;
                Object[] objArr = new Object[1];
                SharedAlbumResponse J = sharedAlbumTimelineFragment.Q4().J();
                if (J != null) {
                    str = J.getAlbumName();
                }
                objArr[0] = str;
                kim.h(sharedAlbumTimelineFragment.getString(i2, objArr));
                FragmentActivity activity2 = sharedAlbumTimelineFragment.getActivity();
                if (activity2 != null) {
                    activity2.onBackPressed();
                    return;
                }
                return;
            default:
                PullLayout pullLayout4 = sharedAlbumTimelineFragment.l1;
                if (pullLayout4 != null) {
                    pullLayout4.b();
                    return;
                }
                return;
        }
    }
}
