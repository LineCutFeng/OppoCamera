package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSettingFragment;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumSettingFragment.kt */
/* loaded from: classes10.dex */
public final class jfk extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ SharedAlbumSettingFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jfk(SharedAlbumSettingFragment sharedAlbumSettingFragment) {
        super(1);
        this.this$0 = sharedAlbumSettingFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        String albumId;
        SharedAlbumSettingFragment sharedAlbumSettingFragment = this.this$0;
        Intrinsics.checkNotNull(num);
        int intValue = num.intValue();
        SharedAlbumSettingFragment.a aVar = sharedAlbumSettingFragment.g0;
        if (intValue == -99999) {
            kim.h(aVar.c);
        } else if (intValue != 100000) {
            kim.g(R$string.shared_album_error_retry);
        } else {
            kim.h(aVar.g);
            SharedAlbumResponse sharedAlbumResponse = sharedAlbumSettingFragment.B3().f15456a;
            if (sharedAlbumResponse != null && (albumId = sharedAlbumResponse.getAlbumId()) != null) {
                SharedAlbumMainViewModel sharedAlbumMainViewModel = (SharedAlbumMainViewModel) sharedAlbumSettingFragment.e0.getValue();
                sharedAlbumMainViewModel.getClass();
                Intrinsics.checkNotNullParameter(albumId, "albumId");
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new xdk(sharedAlbumMainViewModel, albumId, null), 2, null);
                FragmentActivity activity = sharedAlbumSettingFragment.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
            }
        }
    }
}
