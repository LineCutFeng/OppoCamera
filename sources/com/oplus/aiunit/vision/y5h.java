package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.webkit.ProxyConfig;
import com.oplus.gallery.albumsetpage.picked.PickedAlbumSetType;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PickedGroupViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class y5h implements l3h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x5h f12414a;

    /* compiled from: PickedGroupViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12415a;

        static {
            int[] iArr = new int[PickedAlbumSetType.values().length];
            try {
                iArr[PickedAlbumSetType.LABEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PickedAlbumSetType.PERSON_PET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PickedAlbumSetType.TRAVEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PickedAlbumSetType.MEMORIES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f12415a = iArr;
        }
    }

    public y5h(x5h x5h) {
        this.f12414a = x5h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // com.oplus.aiunit.vision.l3h
    public final void a(PickedAlbumSetType pickedAlbumSetType, View view) {
        GalleryApplication galleryApplication;
        Object obj;
        boolean T7;
        Intrinsics.checkNotNullParameter(pickedAlbumSetType, "pickedAlbumSetType");
        x5h x5h = this.f12414a;
        x5h.h.invoke();
        COUIRecyclerView cOUIRecyclerView = x5h.m;
        if (cOUIRecyclerView != null) {
            qmi.c(cOUIRecyclerView);
        }
        int i = a.f12415a[pickedAlbumSetType.ordinal()];
        if (i == 1) {
            x5h.h(x5h, "router://main/label_fragment", view);
        } else if (i == 2) {
            x5h.h(x5h, "router://main/person_pet_album_set_fragment", view);
        } else if (i == 3) {
            Context context = x5h.f4837a;
            Context applicationContext = context.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(IMapAbility.class);
            } else {
                obj = th;
            }
            IMapAbility iMapAbility = (IMapAbility) obj;
            if (iMapAbility != null) {
                try {
                    T7 = iMapAbility.T7();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(iMapAbility, th2);
                    }
                }
            } else {
                T7 = false;
            }
            if (T7) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("target_map", false);
                fue e = t1l.g1.e(ProxyConfig.MATCH_ALL_SCHEMES);
                Intrinsics.checkNotNull(e);
                MediaObject g = j45.g(e);
                Intrinsics.checkNotNull(g, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.location.set.MapLocationAlbum");
                g7c g7c = (g7c) g;
                boolean c = hh2.c();
                g7c.getClass();
                g7c.D0(m65.y(c));
                bundle.putString("media-path", g7c.b.toString());
                bundle.putString("map_page_title", context.getString(R$string.main_map));
                bundle.putFloat("map_default_zoom", 10.0f);
                fn0.e(3);
                x5h.i("router://maptravel/maptravel_fragment", view, bundle);
                return;
            }
            x5h.i("router://main/travel_album_set_tab_fragment", view, new Bundle());
        } else if (i == 4) {
            x5h.h(x5h, "router://main/memories_album_set_fragment", view);
        }
    }
}
