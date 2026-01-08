package com.oplus.gallery.business_lib.util.draganddrop;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.oj5;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.model.data.local.set.c;
import com.oplus.gallery.business_lib.util.draganddrop.DropPresenter;
import com.oplus.gallery.business_lib.util.draganddrop.listener.DropEventProxy;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DropAlbumManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/util/draganddrop/DropAlbumManager;", "Lcom/oplus/gallery/business_lib/util/draganddrop/BaseDropManager;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class DropAlbumManager extends BaseDropManager {
    public static final String h = oj5.h.e();
    public final Fragment f;
    public final a g = new a(this);

    /* compiled from: DropAlbumManager.kt */
    /* loaded from: classes8.dex */
    public static final class a implements com.oplus.gallery.business_lib.util.draganddrop.listener.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ DropAlbumManager f13716a;
        public final /* synthetic */ AlbumViewData b;

        public a(DropAlbumManager dropAlbumManager, AlbumViewData albumViewData) {
            this.f13716a = dropAlbumManager;
            this.b = albumViewData;
        }

        @Override // com.oplus.gallery.business_lib.util.draganddrop.listener.a
        public final void a(DropEventProxy.DropSupportType dropSupportType, ArrayList<Pair<String, Uri>> arrayList) {
            String str;
            fue fue;
            Boolean bool;
            fue fue2;
            String str2;
            Object obj;
            String str3;
            Bundle supportedAbilities;
            String id;
            wmc h;
            String id2;
            Intrinsics.checkNotNullParameter(dropSupportType, "supportType");
            Intrinsics.checkNotNullParameter(arrayList, "clipDataList");
            DropAlbumManager dropAlbumManager = this.f13716a;
            if (!BaseDropManager.c(dropAlbumManager.f)) {
                DropEventProxy.DropSupportType dropSupportType2 = DropEventProxy.DropSupportType.CODE_ALL_NOT_SUPPORT;
                a aVar = dropAlbumManager.g;
                if (dropSupportType == dropSupportType2) {
                    FragmentActivity activity = dropAlbumManager.f.getActivity();
                    if (activity != null && aVar != null) {
                        aVar.invoke((a) activity, (FragmentActivity) DropPresenter.DropCode.CODE_ALL_FAIL, (DropPresenter.DropCode) dropSupportType, (DropEventProxy.DropSupportType) new ArrayList());
                        return;
                    }
                    return;
                }
                String str4 = null;
                AlbumViewData albumViewData = this.b;
                if (albumViewData != null) {
                    str = albumViewData.getModelType();
                } else {
                    str = null;
                }
                boolean areEqual = Intrinsics.areEqual(str, "/Local/FavoritesAlbum");
                if (albumViewData == null || (id2 = albumViewData.getId()) == null) {
                    fue = null;
                } else {
                    fue = fue.b(id2);
                }
                if (fue == null || (h = j45.h(fue)) == null) {
                    bool = null;
                } else {
                    bool = Boolean.valueOf(h.V());
                }
                if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                    if (albumViewData == null || (id = albumViewData.getId()) == null) {
                        fue2 = null;
                    } else {
                        fue2 = fue.b(id);
                    }
                    if (Intrinsics.areEqual(t1l.T0, fue2)) {
                        str4 = oj5.i.e();
                    } else if (Intrinsics.areEqual(t1l.G1, fue2)) {
                        str4 = c.H.e();
                    } else {
                        if (albumViewData == null || (supportedAbilities = albumViewData.getSupportedAbilities()) == null) {
                            obj = null;
                        } else {
                            obj = supportedAbilities.get("bucketPath");
                        }
                        if (obj instanceof String) {
                            str3 = (String) obj;
                        } else {
                            str3 = null;
                        }
                        if (str3 == null) {
                            kg8.e("DropAlbumManager", "getDropTargetPath-relativePath null", null);
                        } else {
                            str4 = OplusEnvironment.g() + str3;
                        }
                    }
                    if (str4 == null) {
                        str2 = DropAlbumManager.h;
                    } else {
                        str2 = str4;
                    }
                    fn0.i("2");
                    dropAlbumManager.b(dropSupportType, arrayList, str2, areEqual, false, dropAlbumManager.g);
                    return;
                }
                fn0.i("1");
                dropAlbumManager.e(dropSupportType, arrayList, areEqual, aVar);
            }
        }
    }

    static {
        oj5 oj5 = oj5.e;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DropAlbumManager(BaseFragment baseFragment) {
        super(baseFragment);
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        this.f = baseFragment;
        baseFragment.getLifecycle().addObserver(this);
    }

    public final void f(View view, AlbumViewData albumViewData) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!BaseDropManager.c(this.f)) {
            view.setOnDragListener(new DropEventProxy(new a(this, albumViewData)));
        }
    }
}
