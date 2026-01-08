package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleKt;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.aiunit.vision.a7l;
import com.oplus.gallery.photo_page.R$color;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.details.PanelStructure;
import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsCardViewManager$getUnlockReceiver$1;
import com.oplus.gallery.photo_page.ui.section.details.transition.controller.DetailsTransitionController;
import com.oplus.gallery.photo_page.ui.section.details.widget.PanelDetailsView;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsAlbumSetCardView;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsDocumentCardView;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsImageParamCardView;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsLensCardView;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsTimeCardView;
import com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsVideoParamCardView;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.support.appcompat.R$anim;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Paths;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoDetailsCardViewManager.kt */
@SourceDebugExtension({"SMAP\nPhotoDetailsCardViewManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDetailsCardViewManager.kt\ncom/oplus/gallery/photo_page/ui/section/details/PhotoDetailsCardViewManager\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,752:1\n262#2,2:753\n262#2,2:755\n304#2,2:757\n262#2,2:759\n262#2,2:761\n304#2,2:763\n304#2,2:765\n51#3:767\n1#4:768\n*S KotlinDebug\n*F\n+ 1 PhotoDetailsCardViewManager.kt\ncom/oplus/gallery/photo_page/ui/section/details/PhotoDetailsCardViewManager\n*L\n308#1:753,2\n310#1:755,2\n321#1:757,2\n326#1:759,2\n331#1:761,2\n335#1:763,2\n336#1:765,2\n525#1:767\n*E\n"})
/* loaded from: classes9.dex */
public final class dof implements n8a {

    /* renamed from: a  reason: collision with root package name */
    public final cla<PhotoFragment, PhotoViewModel> f3366a;
    public final pe5 b;
    public PhotoDetailsTimeCardView c;
    public PhotoDetailsLensCardView d;
    public FrameLayout e;
    public PhotoDetailsImageParamCardView f;
    public PhotoDetailsVideoParamCardView g;
    public PhotoDetailsDocumentCardView h;
    public PanelDetailsView i;
    public PanelDetailsView j;
    public PhotoDetailsAlbumSetCardView k;
    public Integer l;
    public xmf m;
    public PhotoDetailsCardViewManager$getUnlockReceiver$1 n;
    public String o;
    public boolean p;
    public DetailsTransitionController.DisplayState q = DetailsTransitionController.DisplayState.COLLAPSE;
    public final v7c r = new v7c();
    public final Lazy s = LazyKt.lazy(a.INSTANCE);
    public final Lazy t = LazyKt.lazy(b.INSTANCE);
    public final boolean u = bq4.e("feature_is_support_local_hdr_only", false, 6);
    public View v;

    /* compiled from: PhotoDetailsCardViewManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(d7c.a());
        }
    }

    /* compiled from: PhotoDetailsCardViewManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 4));
        }
    }

    /* compiled from: PhotoDetailsCardViewManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ String $entrance;
        final /* synthetic */ dof this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(dof dof, String str) {
            super(0);
            this.this$0 = dof;
            this.$entrance = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            if (this.this$0.i()) {
                kg8.b("PhotoDetailsCardViewManager", 3, "recyclerMapViewToPool entrance " + this.$entrance + " baseInfoCardView " + this.this$0.c);
            }
            PhotoDetailsTimeCardView photoDetailsTimeCardView = this.this$0.c;
            if (photoDetailsTimeCardView != null) {
                photoDetailsTimeCardView.i(this.$entrance);
            }
        }
    }

    /* compiled from: PhotoDetailsCardViewManager.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ dof this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(dof dof) {
            super(0);
            this.this$0 = dof;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            if (this.this$0.i()) {
                kg8.b("PhotoDetailsCardViewManager", 3, "refreshMapView baseInfoCardView " + this.this$0.c);
            }
            PhotoDetailsTimeCardView photoDetailsTimeCardView = this.this$0.c;
            if (photoDetailsTimeCardView != null) {
                photoDetailsTimeCardView.j();
            }
        }
    }

    public dof(cla<PhotoFragment, PhotoViewModel> cla, pe5 pe5) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        Intrinsics.checkNotNullParameter(pe5, "mapPagePool");
        this.f3366a = cla;
        this.b = pe5;
    }

    public static final boolean a(dof dof) {
        PhotoInputArgumentsViewModel.c value = dof.f3366a.B0().J().n.getValue();
        if (value == null || !value.B) {
            return false;
        }
        return true;
    }

    public static final void b(dof dof) {
        arf arf;
        boolean z;
        String str;
        xmf xmf = dof.m;
        String str2 = null;
        if (xmf != null) {
            arf = xmf.f;
        } else {
            arf = null;
        }
        if (arf != null) {
            str2 = arf.p;
        }
        boolean z2 = false;
        if (str2 == null || str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            try {
                z2 = Files.exists(Paths.get(str2, new String[0]), new LinkOption[0]);
            } catch (IOException unused) {
            }
        }
        if (z2) {
            if (arf == null || (str = arf.p) == null) {
                str = "";
            }
            Intent intent = new Intent();
            intent.setAction("oplus.intent.action.filemanager.BROWSER_FILE");
            intent.putExtra("CurrentDir", str);
            intent.putExtra("fromDetail", true);
            intent.putExtra("disable_exit_alpha_animation", true);
            cla<PhotoFragment, PhotoViewModel> cla = dof.f3366a;
            Context P = cla.P();
            if (P != null) {
                yt4.d(P, intent);
            }
            cla.B0().S().p0 = true;
            FragmentActivity activity = cla.w1().getActivity();
            if (activity != null) {
                activity.overridePendingTransition(R$anim.coui_open_slide_enter, com.oplus.gallery.basebiz.R$anim.business_lib_open_slide_exit_no_alpha);
            }
        }
    }

    public static final void c(dof dof) {
        if (dof.n == null) {
            dof.n = new PhotoDetailsCardViewManager$getUnlockReceiver$1(dof);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            Context P = dof.f3366a.P();
            if (P != null) {
                nf2 nf2 = nf2.f7573a;
                PhotoDetailsCardViewManager$getUnlockReceiver$1 photoDetailsCardViewManager$getUnlockReceiver$1 = dof.n;
                nf2.getClass();
                nf2.h(P, photoDetailsCardViewManager$getUnlockReceiver$1, intentFilter);
            }
        }
    }

    public static final void d(dof dof) {
        Bundle bundle;
        arf arf;
        xmf xmf = dof.m;
        if (xmf == null || (arf = xmf.f) == null) {
            bundle = null;
        } else {
            bundle = arf.r;
        }
        if (bundle != null) {
            cla<PhotoFragment, PhotoViewModel> cla = dof.f3366a;
            new a7l.a((Object) cla.w1(), bundle, new pkh("router://main/view_gallery_activity"), (Integer) null, (Bundle) null, false, false, (Function1) fof.INSTANCE, 248).a();
            FragmentActivity activity = cla.w1().getActivity();
            if (activity != null) {
                activity.overridePendingTransition(R$anim.coui_open_slide_enter, com.oplus.gallery.basebiz.R$anim.business_lib_open_slide_exit_no_alpha);
            }
        }
    }

    public static void e(PhotoDetailsBaseCardView photoDetailsBaseCardView, Configuration configuration, boolean z) {
        Integer num;
        boolean z2;
        ImageView imageView;
        float f;
        if (photoDetailsBaseCardView != null) {
            num = Integer.valueOf(photoDetailsBaseCardView.getChildCount());
        } else {
            num = null;
        }
        if (num != null) {
            if (photoDetailsBaseCardView.getChildCount() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                int childCount = photoDetailsBaseCardView.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = photoDetailsBaseCardView.getChildAt(i);
                    if (childAt instanceof TextView) {
                        TextView textView = (TextView) childAt;
                        if (configuration.getLayoutDirection() == 1) {
                            if (textView != null) {
                                textView.setTextDirection(2);
                            }
                        } else if (textView != null) {
                            textView.setTextDirection(6);
                        }
                    } else if ((childAt instanceof ImageView) && z && (imageView = (ImageView) childAt) != null) {
                        if (configuration.getLayoutDirection() == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        imageView.setScaleX(f);
                    }
                }
            }
        }
    }

    public final void f(Context context) {
        Configuration configuration;
        Resources resources;
        if (context == null) {
            context = this.f3366a.P();
        }
        if (context == null || (resources = context.getResources()) == null) {
            configuration = null;
        } else {
            configuration = resources.getConfiguration();
        }
        if (configuration != null) {
            e(this.c, configuration, false);
            e(this.d, configuration, true);
            e(this.f, configuration, true);
            e(this.g, configuration, true);
            e(this.h, configuration, true);
            e(this.k, configuration, true);
        }
    }

    public final boolean g(String str, Function0 function0) {
        boolean z;
        int intValue = ((Number) function0.invoke()).intValue();
        int g = e7j.g(this.f3366a.B0().H());
        int i = intValue - g;
        if (Math.abs(i) <= g9c.f4479a) {
            z = true;
        } else {
            z = false;
        }
        if (i()) {
            StringBuilder b2 = xr4.b("checkInOrOutWindow ", str, " currentFocus ", g, ", slot ");
            u61.b(b2, intValue, ", offset ", i, ", , nowInWindow ");
            al2.b(b2, z, "PhotoDetailsCardViewManager", 3);
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.n8a
    public final DetailsTransitionController.DisplayState getDisplayState() {
        return this.q;
    }

    public final void h(String str, Function0 function0) {
        boolean z;
        Intrinsics.checkNotNullParameter(function0, "slotGetter");
        Intrinsics.checkNotNullParameter(str, "entrance");
        boolean g = g(str, function0);
        if (g != this.p) {
            z = true;
        } else {
            z = false;
        }
        if (i()) {
            StringBuilder a2 = yxh.a("checkMapWindow entrance ", str, " slot ");
            a2.append(((Number) function0.invoke()).intValue());
            a2.append(" inwindow ");
            a2.append(g);
            a2.append(", lastInWindow ");
            al2.b(a2, this.p, "PhotoDetailsCardViewManager", 3);
        }
        if (z) {
            this.p = g;
        }
        if (Intrinsics.areEqual(str, "onAttach")) {
            if (!z) {
                return;
            }
            if (g) {
                k();
            } else {
                j("attachOverlayWindow");
            }
        } else if (Intrinsics.areEqual(str, "onDetach")) {
            j("detachOverlayWindow");
        }
    }

    public final boolean i() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    public final void j(String str) {
        Intrinsics.checkNotNullParameter(str, "entrance");
        fw4.b(LifecycleKt.getCoroutineScope(this.f3366a.d()), new c(this, str));
    }

    public final void k() {
        fw4.b(LifecycleKt.getCoroutineScope(this.f3366a.d()), new d(this));
    }

    public final void l() {
        boolean z;
        int i;
        int i2;
        cla<PhotoFragment, PhotoViewModel> cla = this.f3366a;
        Context P = cla.P();
        if (P != null && this.v != null) {
            int intValue = cla.w1().k().k.f14056a.intValue();
            Integer num = this.l;
            if (num == null || num.intValue() != intValue) {
                this.l = Integer.valueOf(intValue);
                if (this.u || COUIDarkModeUtil.isNightMode(P)) {
                    z = true;
                } else {
                    z = false;
                }
                PhotoDetailsTimeCardView photoDetailsTimeCardView = this.c;
                if (photoDetailsTimeCardView != null) {
                    photoDetailsTimeCardView.d(z);
                }
                PhotoDetailsLensCardView photoDetailsLensCardView = this.d;
                if (photoDetailsLensCardView != null) {
                    photoDetailsLensCardView.d(z);
                }
                if (z) {
                    i = ContextCompat.getColor(P, R$color.photopage_details_parameter_card_line_black_night);
                } else {
                    i = ContextCompat.getColor(P, R$color.photopage_details_parameter_card_line_black);
                }
                PanelStructure b2 = zf5.b(cla.w1().k());
                if (z) {
                    if (b2 == PanelStructure.VERTICAL_SLIDE_UP_DOUBLE) {
                        i2 = R$drawable.photopage_bg_exif_iso_tablet_night;
                    } else {
                        i2 = R$drawable.photopage_bg_exif_iso_night;
                    }
                } else if (b2 == PanelStructure.VERTICAL_SLIDE_UP_DOUBLE) {
                    i2 = R$drawable.photo_page_bg_exif_iso_tablet;
                } else {
                    i2 = R$drawable.photopage_bg_exif_iso;
                }
                FrameLayout frameLayout = this.e;
                if (frameLayout != null) {
                    frameLayout.setBackground(ContextCompat.getDrawable(P, i2));
                }
                PanelDetailsView panelDetailsView = this.j;
                if (panelDetailsView != null) {
                    panelDetailsView.setBackgroundColor(i);
                }
                PanelDetailsView panelDetailsView2 = this.i;
                if (panelDetailsView2 != null) {
                    panelDetailsView2.setBackgroundColor(i);
                }
                PhotoDetailsImageParamCardView photoDetailsImageParamCardView = this.f;
                if (photoDetailsImageParamCardView != null) {
                    photoDetailsImageParamCardView.d(z);
                }
                PhotoDetailsVideoParamCardView photoDetailsVideoParamCardView = this.g;
                if (photoDetailsVideoParamCardView != null) {
                    photoDetailsVideoParamCardView.d(z);
                }
                PhotoDetailsAlbumSetCardView photoDetailsAlbumSetCardView = this.k;
                if (photoDetailsAlbumSetCardView != null) {
                    photoDetailsAlbumSetCardView.d(z);
                }
                PhotoDetailsDocumentCardView photoDetailsDocumentCardView = this.h;
                if (photoDetailsDocumentCardView != null) {
                    photoDetailsDocumentCardView.d(z);
                }
            }
        }
    }

    public final void m() {
        PhotoDetailsCardViewManager$getUnlockReceiver$1 photoDetailsCardViewManager$getUnlockReceiver$1;
        Context P = this.f3366a.P();
        if (!(P == null || (photoDetailsCardViewManager$getUnlockReceiver$1 = this.n) == null)) {
            nf2.f7573a.getClass();
            nf2.i(P, photoDetailsCardViewManager$getUnlockReceiver$1);
        }
        this.n = null;
    }
}
