package com.oplus.gallery.albumsetpage.base;

import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseAlbumSetTabFragment.kt */
@Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u001a\u0012\u0016\u0012\u0014\u0018\u00010\u0002R\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0001¨\u0006\u0006"}, d2 = {"com/oplus/gallery/albumsetpage/base/BaseAlbumSetTabFragment$allPictureAlbumSetObserver$1", "Landroidx/lifecycle/Observer;", "Lcom/oplus/gallery/business_lib/viewmodel/base/ListViewModel$a;", "Lcom/oplus/gallery/business_lib/viewmodel/base/ListViewModel;", "Lcom/oplus/aiunit/vision/wmc;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseAlbumSetTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAlbumSetTabFragment.kt\ncom/oplus/gallery/albumsetpage/base/BaseAlbumSetTabFragment$allPictureAlbumSetObserver$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1155:1\n1#2:1156\n*E\n"})
/* loaded from: classes8.dex */
public final class BaseAlbumSetTabFragment$allPictureAlbumSetObserver$1 implements Observer<ListViewModel<wmc, AlbumViewData>.a> {

    /* renamed from: a  reason: collision with root package name */
    public long f13343a;
    public final /* synthetic */ BaseAlbumSetTabFragment b;

    public BaseAlbumSetTabFragment$allPictureAlbumSetObserver$1(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
        this.b = baseAlbumSetTabFragment;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(ListViewModel<wmc, AlbumViewData>.a aVar) {
        LiveData activeInfoLiveData;
        AlbumViewData[] albumViewDataArr;
        AlbumViewData albumViewData;
        LiveData activeInfoLiveData2;
        ListViewModel<wmc, AlbumViewData>.a aVar2 = aVar;
        if (this.f13343a == 0) {
            this.f13343a = System.currentTimeMillis();
        }
        int i = ((System.currentTimeMillis() - this.f13343a) > 1000 ? 1 : ((System.currentTimeMillis() - this.f13343a) == 1000 ? 0 : -1));
        BaseAlbumSetTabFragment baseAlbumSetTabFragment = this.b;
        if (i >= 0) {
            ListViewModel<Data, TViewData> listViewModel = baseAlbumSetTabFragment.k0;
            if (listViewModel != 0 && (activeInfoLiveData = listViewModel.getActiveInfoLiveData()) != null) {
                activeInfoLiveData.removeObserver(this);
            }
        } else if (aVar2 != null && (albumViewDataArr = aVar2.f13734a) != null) {
            int length = albumViewDataArr.length;
            int i2 = 0;
            while (true) {
                albumViewData = null;
                String str = null;
                if (i2 >= length) {
                    break;
                }
                AlbumViewData albumViewData2 = albumViewDataArr[i2];
                if (albumViewData2 != null) {
                    str = albumViewData2.getModelType();
                }
                if (Intrinsics.areEqual(str, "/Local/AllPicture")) {
                    albumViewData = albumViewData2;
                    break;
                }
                i2++;
            }
            if (albumViewData != null) {
                ListViewModel<Data, TViewData> listViewModel2 = baseAlbumSetTabFragment.k0;
                if (!(listViewModel2 == 0 || (activeInfoLiveData2 = listViewModel2.getActiveInfoLiveData()) == null)) {
                    activeInfoLiveData2.removeObserver(this);
                }
                pkh pkh = new pkh("router://main/album_fragment");
                int[] iArr = BaseFragment.B;
                Bundle bundle = new Bundle();
                bundle.putParcelable("albumViewData.key", albumViewData);
                BaseFragment.D2(this.b, null, 0, pkh, null, null, bundle, iArr, 27);
            }
        }
    }
}
