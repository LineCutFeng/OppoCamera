package com.oplus.gallery.business_lib.util.draganddrop;

import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.fn0;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.util.draganddrop.DropPresenter;
import com.oplus.gallery.business_lib.util.draganddrop.listener.DropEventProxy;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DropAlbumSetManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/util/draganddrop/DropAlbumSetManager;", "Lcom/oplus/gallery/business_lib/util/draganddrop/BaseDropManager;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class DropAlbumSetManager extends BaseDropManager {
    public final Fragment f;
    public final b g = new b(this);

    /* compiled from: DropAlbumSetManager.kt */
    /* loaded from: classes8.dex */
    public static final class a implements com.oplus.gallery.business_lib.util.draganddrop.listener.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ DropAlbumSetManager f13717a;

        public a(DropAlbumSetManager dropAlbumSetManager) {
            this.f13717a = dropAlbumSetManager;
        }

        @Override // com.oplus.gallery.business_lib.util.draganddrop.listener.a
        public final void a(DropEventProxy.DropSupportType dropSupportType, ArrayList<Pair<String, Uri>> arrayList) {
            Intrinsics.checkNotNullParameter(dropSupportType, "supportType");
            Intrinsics.checkNotNullParameter(arrayList, "clipDataList");
            DropAlbumSetManager dropAlbumSetManager = this.f13717a;
            if (!BaseDropManager.c(dropAlbumSetManager.f)) {
                DropEventProxy.DropSupportType dropSupportType2 = DropEventProxy.DropSupportType.CODE_ALL_NOT_SUPPORT;
                b bVar = dropAlbumSetManager.g;
                if (dropSupportType == dropSupportType2) {
                    FragmentActivity activity = dropAlbumSetManager.f.getActivity();
                    if (activity != null && bVar != null) {
                        bVar.invoke((b) activity, (FragmentActivity) DropPresenter.DropCode.CODE_ALL_FAIL, (DropPresenter.DropCode) dropSupportType, (DropEventProxy.DropSupportType) new ArrayList());
                        return;
                    }
                    return;
                }
                fn0.i("1");
                dropAlbumSetManager.e(dropSupportType, arrayList, false, bVar);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DropAlbumSetManager(BaseFragment baseFragment) {
        super(baseFragment);
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        this.f = baseFragment;
        baseFragment.getLifecycle().addObserver(this);
    }

    public final void f(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!this.f.isDetached()) {
            view.setOnDragListener(new DropEventProxy(new a(this)));
        }
    }
}
