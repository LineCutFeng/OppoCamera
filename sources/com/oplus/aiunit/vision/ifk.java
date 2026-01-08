package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.coui.appcompat.preference.COUIRecommendedPreference;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSettingFragment;
import com.oplus.sharealbum.bean.FetchDocResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ifk implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SharedAlbumSettingFragment.SharedAlbumSettingPreferenceFragment f5475a;

    public /* synthetic */ ifk(SharedAlbumSettingFragment.SharedAlbumSettingPreferenceFragment sharedAlbumSettingPreferenceFragment) {
        this.f5475a = sharedAlbumSettingPreferenceFragment;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        COUIRecommendedPreference cOUIRecommendedPreference;
        List list = (List) obj;
        int i = SharedAlbumSettingFragment.SharedAlbumSettingPreferenceFragment.i;
        SharedAlbumSettingFragment.SharedAlbumSettingPreferenceFragment sharedAlbumSettingPreferenceFragment = this.f5475a;
        Intrinsics.checkNotNullParameter(sharedAlbumSettingPreferenceFragment, "this$0");
        Intrinsics.checkNotNullParameter(list, "data");
        List<FetchDocResponse.ChildrenBean> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (FetchDocResponse.ChildrenBean childrenBean : list2) {
            sharedAlbumSettingPreferenceFragment.getClass();
            arrayList.add(new COUIRecommendedPreference.RecommendedEntity(childrenBean.getContent(), new bs6(childrenBean, sharedAlbumSettingPreferenceFragment)));
        }
        if ((!arrayList.isEmpty()) && (cOUIRecommendedPreference = sharedAlbumSettingPreferenceFragment.g) != null) {
            cOUIRecommendedPreference.setData(arrayList);
        }
    }
}
