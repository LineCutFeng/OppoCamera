package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.coui.appcompat.preference.COUIRecommendedPreference;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.vx0;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSettingFragment;
import com.oplus.sharealbum.bean.FetchDocResponse;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class bs6 implements vx0.b, COUIRecommendedPreference.OnRecommendedClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f2494a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bs6(Object obj, Object obj2) {
        this.f2494a = obj;
        this.b = obj2;
    }

    @Override // com.coui.appcompat.preference.COUIRecommendedPreference.OnRecommendedClickListener
    public final void onRecommendedClick(View view) {
        FetchDocResponse.ChildrenBean childrenBean = (FetchDocResponse.ChildrenBean) this.f2494a;
        SharedAlbumSettingFragment.SharedAlbumSettingPreferenceFragment sharedAlbumSettingPreferenceFragment = (SharedAlbumSettingFragment.SharedAlbumSettingPreferenceFragment) this.b;
        int i = SharedAlbumSettingFragment.SharedAlbumSettingPreferenceFragment.i;
        Intrinsics.checkNotNullParameter(childrenBean, "$item");
        Intrinsics.checkNotNullParameter(sharedAlbumSettingPreferenceFragment, "this$0");
        tt0.i(null, childrenBean.getContent(), childrenBean.getUrl(), null, null, null, 9);
        Context context = sharedAlbumSettingPreferenceFragment.getContext();
        Bundle bundle = new Bundle();
        String url = childrenBean.getUrl();
        if (url == null) {
            url = "";
        }
        bundle.putString("key_url", url);
        new a7l.a((Object) context, bundle, new pkh("router://base/common_web_activity"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }
}
