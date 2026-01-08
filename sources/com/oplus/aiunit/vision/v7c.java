package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.webkit.ProxyConfig;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.uikit.fragment.transition.TriggerViewRectGetter;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MapPageJumper.kt */
@SourceDebugExtension({"SMAP\nMapPageJumper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapPageJumper.kt\ncom/oplus/gallery/business_lib/helper/MapPageJumper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,278:1\n29#2:279\n29#2:281\n81#3:280\n81#3:282\n*S KotlinDebug\n*F\n+ 1 MapPageJumper.kt\ncom/oplus/gallery/business_lib/helper/MapPageJumper\n*L\n98#1:279\n165#1:281\n98#1:280\n165#1:282\n*E\n"})
/* loaded from: classes8.dex */
public final class v7c {

    /* compiled from: MapPageJumper.kt */
    @SourceDebugExtension({"SMAP\nMapPageJumper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapPageJumper.kt\ncom/oplus/gallery/business_lib/helper/MapPageJumper$Companion\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,278:1\n29#2:279\n81#3:280\n*S KotlinDebug\n*F\n+ 1 MapPageJumper.kt\ncom/oplus/gallery/business_lib/helper/MapPageJumper$Companion\n*L\n68#1:279\n68#1:280\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r4v10 */
        public static boolean a(Context context) {
            GalleryApplication galleryApplication;
            Object obj;
            boolean z;
            Intrinsics.checkNotNullParameter(context, "context");
            boolean z2 = false;
            boolean e = bq4.e("is_region_cn", false, 6);
            Context applicationContext = context.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(bja.class);
            } else {
                obj = th;
            }
            bja bja = (bja) obj;
            if (bja != null) {
                try {
                    Boolean A1 = bja.A1("authorize_gallery_map");
                    if (A1 != null) {
                        z2 = A1.booleanValue();
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            if (e) {
                z = z2;
            } else {
                z = true;
            }
            kg8.b("MapPageJumper", 3, x8b.a("checkMapAgreed mapAuthorited ", z2, ", result: ", z));
            return z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Throwable] */
    public static void a(v7c v7c, BaseFragment baseFragment, View view, float f, float f2, int i) {
        float f3;
        FragmentActivity activity;
        IMapAbility iMapAbility;
        boolean T7;
        int[] iArr;
        Bitmap bitmap;
        View view2;
        View rootView;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        if ((i & 16) != 0) {
            f3 = 0.0f;
        } else {
            f3 = f2;
        }
        if (baseFragment != null && (activity = baseFragment.getActivity()) != null) {
            if (!NetworkMonitor.d) {
                kim.g(R$string.main_network_not_contected_msg);
                return;
            }
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            if (context != null) {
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
                iMapAbility = (IMapAbility) autoCloseable;
            } else {
                iMapAbility = th;
            }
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
                kg8.H("MapPageJumper", 3, w7c.INSTANCE);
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
            bundle.putFloat("map_default_zoom", 10.0f);
            int[] iArr2 = new int[2];
            if (!(!baseFragment.i2() || (view2 = baseFragment.getView()) == null || (rootView = view2.getRootView()) == null)) {
                rootView.getLocationOnScreen(iArr2);
            }
            if (view != null) {
                SlotView slotView = (SlotView) view.findViewById(R$id.base_album_set_item);
                TriggerViewRectGetter triggerViewRectGetter = new TriggerViewRectGetter(view, iArr2, f3, false, 8, null);
                float D = s58.D(slotView, f);
                if (slotView != null) {
                    bitmap = zln.e(slotView, 0, 3);
                    bundle = bundle;
                } else {
                    bundle = bundle;
                    bitmap = null;
                }
                s58.L(bundle, triggerViewRectGetter, D, bitmap);
            }
            if (view != null) {
                iArr = thj.n;
            } else {
                iArr = BaseFragment.B;
            }
            if (!a.a(activity)) {
                mwe.e(activity, new y7c(activity, bundle, baseFragment, iArr), null);
            } else if (!vid.d()) {
                b(activity, bundle, baseFragment, iArr);
            } else if (!bi8.r()) {
                kg8.b("MapPageJumper", 3, "dispatchLocationClick, path " + e + ", bundle path " + g7c.b);
                fn0.e(0);
                BaseFragment.D2(baseFragment, null, e65.d(activity), new pkh("router://maptravel/maptravel_fragment"), null, null, bundle, iArr, 25);
            }
        }
    }

    public static void b(Activity activity, Bundle bundle, BaseFragment baseFragment, int[] iArr) {
        er4.a aVar = new er4.a(activity);
        int i = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_option_allow;
        t7c t7c = new DialogInterface.OnClickListener(activity, bundle, baseFragment, iArr) { // from class: com.oplus.aiunit.vision.t7c

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Activity f10237a;
            public final /* synthetic */ BaseFragment b;
            public final /* synthetic */ Bundle c;
            public final /* synthetic */ int[] d;

            {
                this.f10237a = r1;
                this.b = r3;
                this.c = r2;
                this.d = r4;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                boolean z;
                Bundle bundle2 = this.c;
                int[] iArr2 = this.d;
                Activity activity2 = this.f10237a;
                Intrinsics.checkNotNullParameter(activity2, "$activity");
                Intrinsics.checkNotNullParameter(bundle2, "$data");
                Intrinsics.checkNotNullParameter(iArr2, "$anim");
                CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
                vid.e(activity2);
                if (!bi8.r()) {
                    BaseFragment baseFragment2 = this.b;
                    if (baseFragment2 == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        new a7l.a((Object) activity2, bundle2, new pkh("router://map/map_activity"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
                        return;
                    }
                    int d = e65.d(activity2);
                    if (baseFragment2 != null) {
                        TemplateFragment templateFragment = (TemplateFragment) BaseFragment.D2(baseFragment2, null, d, new pkh("router://maptravel/maptravel_fragment"), null, null, bundle2, iArr2, 25);
                    }
                }
            }
        };
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
        cOUIAlertDialogBuilder.setPositiveButton(i, (DialogInterface.OnClickListener) t7c);
        cOUIAlertDialogBuilder.setNegativeButton(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_option_refuse, (DialogInterface.OnClickListener) new u7c());
        cOUIAlertDialogBuilder.setMessage((CharSequence) activity.getString(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_gallery_map));
        aVar.i(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_title);
        boolean z = false;
        aVar.e(false);
        er4 k = aVar.a();
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            z = true;
        }
        if (z) {
            k.k();
        }
    }
}
