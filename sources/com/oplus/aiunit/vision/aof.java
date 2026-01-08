package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.webkit.ProxyConfig;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.v7c;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsTimeCardView;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoDetailsCardViewManager.kt */
/* loaded from: classes9.dex */
public final class aof implements PhotoDetailsTimeCardView.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dof f2013a;

    public aof(dof dof) {
        this.f2013a = dof;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.mwe$a, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment] */
    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsTimeCardView.a
    public final void onClick() {
        fue fue;
        float f;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        boolean T7;
        dof dof = this.f2013a;
        Context P = dof.f3366a.P();
        xmf xmf = dof.m;
        th = 0;
        if (xmf != null) {
            fue = xmf.e.b;
            Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
        } else {
            fue = th;
        }
        if ((P instanceof Activity) && fue != null) {
            v7c v7c = dof.r;
            Activity activity = (Activity) P;
            if (!((Boolean) dof.t.getValue()).booleanValue()) {
                f = 13.0f;
            } else {
                f = 12.0f;
            }
            v7c.getClass();
            Intrinsics.checkNotNullParameter(fue, "mediaItemPath");
            if (activity != null) {
                if (!NetworkMonitor.d) {
                    kim.g(R$string.main_network_not_contected_msg);
                    return;
                }
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = th;
                }
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(IMapAbility.class);
                } else {
                    autoCloseable = th;
                }
                IMapAbility iMapAbility = (IMapAbility) autoCloseable;
                boolean z = false;
                if (iMapAbility != null) {
                    try {
                        T7 = iMapAbility.T7();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } finally {
                            AutoCloseableKt.closeFinally(iMapAbility, th);
                        }
                    }
                } else {
                    T7 = false;
                }
                if (!T7) {
                    kg8.H("MapPageJumper", 3, x7c.INSTANCE);
                    return;
                }
                fue e = t1l.g1.e(ProxyConfig.MATCH_ALL_SCHEMES);
                Intrinsics.checkNotNull(e);
                MediaObject g = j45.g(e);
                Intrinsics.checkNotNull(g, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.location.set.MapLocationAlbum");
                g7c g7c = (g7c) g;
                boolean c = hh2.c();
                g7c.getClass();
                g7c.D0(m65.y(c));
                Bundle bundle = new Bundle();
                bundle.putString("media-path", g7c.b.toString());
                bundle.putBoolean("target_map", true);
                bundle.putFloat("map_default_zoom", f);
                String fue2 = fue.toString();
                Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
                if (fue2.length() > 0) {
                    z = true;
                }
                if (z) {
                    bundle.putBoolean("from_image_detail", true);
                    bundle.putString("image_detail_item_path", fue2);
                }
                if (!v7c.a.a(activity)) {
                    mwe.e(activity, new y7c(activity, bundle, th, BaseFragment.B), th);
                } else if (!vid.d()) {
                    v7c.b(activity, bundle, th, BaseFragment.B);
                } else if (!bi8.r()) {
                    kg8.b("MapPageJumper", 3, "dispatchLocationClick  path " + e + ", bundle path " + g7c.b);
                    fn0.e(1);
                    new a7l.a((Object) activity, bundle, new pkh("router://map/map_activity"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
                }
            }
        }
    }
}
