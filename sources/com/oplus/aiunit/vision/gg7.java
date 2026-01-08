package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.webkit.ProxyConfig;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.explorepage.ExplorerTabFragment;
import com.oplus.gallery.explorepage.ExplorerViewModel;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExplorerTabFragment.kt */
/* loaded from: classes8.dex */
public final class gg7 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ ExplorerTabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gg7(ExplorerTabFragment explorerTabFragment) {
        super(1);
        this.this$0 = explorerTabFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.mwe$a] */
    public final void invoke(int i) {
        tf7 tf7;
        MutableLiveData<CharSequence> mutableLiveData;
        tf7 tf72;
        MutableLiveData<CharSequence> mutableLiveData2;
        tf7 tf73;
        MutableLiveData<CharSequence> mutableLiveData3;
        tf7 tf74;
        MutableLiveData<CharSequence> mutableLiveData4;
        tf7 tf75;
        MutableLiveData<CharSequence> mutableLiveData5;
        tf7 tf76;
        MutableLiveData<CharSequence> mutableLiveData6;
        bja bja;
        bc3.a();
        th = 0;
        if (i != 0) {
            boolean z = true;
            if (i == 1) {
                ExplorerTabFragment explorerTabFragment = this.this$0;
                int i2 = ExplorerTabFragment.q0;
                explorerTabFragment.g2("2006002");
                ExplorerViewModel explorerViewModel = explorerTabFragment.f0;
                fn0.d("recommend_page", "", (explorerViewModel == null || (tf76 = explorerViewModel.r) == null || (mutableLiveData6 = tf76.b) == null) ? th : mutableLiveData6.toString(), "local_album");
                ExplorerViewModel explorerViewModel2 = explorerTabFragment.f0;
                String obj = (explorerViewModel2 == null || (tf75 = explorerViewModel2.r) == null || (mutableLiveData5 = tf75.b) == null) ? th : mutableLiveData5.toString();
                ExplorerViewModel explorerViewModel3 = explorerTabFragment.f0;
                fn0.c(null, null, obj, (explorerViewModel3 == null || (tf74 = explorerViewModel3.r) == null || (mutableLiveData4 = tf74.c) == null) ? th : mutableLiveData4.toString(), null, null, null, null, null, 1011);
                BaseFragment.D2(explorerTabFragment, null, 0, new pkh("router://main/location_fragment"), null, null, null, BaseFragment.B, 59);
                kg8.e("ExplorerTabFragment", "locationAlbum: on click: ", th);
            } else if (i == 2) {
                ExplorerTabFragment explorerTabFragment2 = this.this$0;
                int i3 = ExplorerTabFragment.q0;
                explorerTabFragment2.getClass();
                if (!bq4.e("feature_is_support_map_page", false, 6)) {
                    kg8.P("ExplorerTabFragment", th, jg7.INSTANCE, 2);
                    return;
                }
                FragmentActivity activity = explorerTabFragment2.getActivity();
                if (activity == null) {
                    return;
                }
                if (!NetworkMonitor.d) {
                    kim.c(R$string.main_network_not_contected_msg);
                    return;
                }
                fue e = t1l.g1.e(ProxyConfig.MATCH_ALL_SCHEMES);
                Intrinsics.checkNotNull(e);
                MediaObject g = j45.g(e);
                Intrinsics.checkNotNull(g, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.location.set.MapLocationAlbum");
                g7c g7c = (g7c) g;
                g7c.q();
                g7c.D0(m65.y(explorerTabFragment2.f3()));
                Bundle bundle = new Bundle();
                bundle.putString("media-path", g7c.b.toString());
                bundle.putString("map_page_title", explorerTabFragment2.getString(R$string.main_map));
                FragmentActivity activity2 = explorerTabFragment2.getActivity();
                if (activity2 != null) {
                    Intrinsics.checkNotNull(activity2);
                    Context applicationContext = activity2.getApplicationContext();
                    GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
                    bja = (bja) (galleryApplication != null ? galleryApplication.a(bja.class) : th);
                } else {
                    bja = th;
                }
                if (bja != null) {
                    try {
                        if (!Intrinsics.areEqual(bja.A1("authorize_gallery_map"), Boolean.TRUE)) {
                            mwe.e(activity, new ig7(activity, bundle), th);
                            return;
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } finally {
                            AutoCloseableKt.closeFinally(bja, th);
                        }
                    }
                }
                if (!vid.d()) {
                    FragmentActivity activity3 = explorerTabFragment2.getActivity();
                    if (!(activity3 != null && activity3.isFinishing())) {
                        FragmentActivity activity4 = explorerTabFragment2.getActivity();
                        if (activity4 == null || !activity4.isDestroyed()) {
                            z = false;
                        }
                        if (!z) {
                            er4.a aVar = new er4.a(activity);
                            aVar.f8573a.setPositiveButton(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_option_allow, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(activity, bundle) { // from class: com.oplus.aiunit.vision.vf7

                                /* renamed from: a  reason: collision with root package name */
                                public final /* synthetic */ Context f11233a;
                                public final /* synthetic */ Bundle b;

                                {
                                    this.f11233a = r1;
                                    this.b = r2;
                                }

                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i4) {
                                    Bundle bundle2 = this.b;
                                    int i5 = ExplorerTabFragment.q0;
                                    Context context = this.f11233a;
                                    Intrinsics.checkNotNullParameter(context, "$context");
                                    Intrinsics.checkNotNullParameter(bundle2, "$data");
                                    CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
                                    vid.e(context);
                                    if (!bi8.r()) {
                                        new a7l.a((Object) context, bundle2, new pkh("router://map/map_activity"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
                                    }
                                }
                            });
                            aVar.f8573a.setNegativeButton(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_option_refuse, (DialogInterface.OnClickListener) new wf7());
                            aVar.f8573a.setMessage((CharSequence) explorerTabFragment2.getString(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_gallery_map));
                            aVar.i(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_title);
                            aVar.e(false);
                            aVar.a().k();
                        }
                    }
                } else if (!bi8.r()) {
                    kg8.b("ExplorerTabFragment", 3, "startLocationActivity:, path " + e + ", bundle path " + g7c.b);
                    fn0.e(0);
                    new a7l.a((Object) activity, bundle, new pkh("router://map/map_activity"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
                }
            }
        } else {
            ExplorerTabFragment explorerTabFragment3 = this.this$0;
            int i4 = ExplorerTabFragment.q0;
            explorerTabFragment3.g2("2006002");
            ExplorerViewModel explorerViewModel4 = explorerTabFragment3.f0;
            fn0.d("recommend_page", "", (explorerViewModel4 == null || (tf73 = explorerViewModel4.q) == null || (mutableLiveData3 = tf73.b) == null) ? th : mutableLiveData3.toString(), "face_album");
            ExplorerViewModel explorerViewModel5 = explorerTabFragment3.f0;
            String obj2 = (explorerViewModel5 == null || (tf72 = explorerViewModel5.q) == null || (mutableLiveData2 = tf72.b) == null) ? th : mutableLiveData2.toString();
            ExplorerViewModel explorerViewModel6 = explorerTabFragment3.f0;
            fn0.c(null, null, obj2, (explorerViewModel6 == null || (tf7 = explorerViewModel6.q) == null || (mutableLiveData = tf7.c) == null) ? th : mutableLiveData.toString(), null, null, null, null, null, 1011);
            BaseFragment.D2(explorerTabFragment3, null, 0, new pkh("router://main/person_fragment"), null, null, null, BaseFragment.B, 59);
            kg8.e("ExplorerTabFragment", "personAlbum: on click: ", th);
        }
    }
}
