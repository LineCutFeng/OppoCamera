package com.oplus.gallery.concisephotopage.ui.section.pagecontainer;

import android.content.Context;
import android.graphics.Outline;
import android.view.LayoutInflater;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.panel.COUIPanelBarView;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.gdf;
import com.oplus.aiunit.vision.idf;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mdf;
import com.oplus.aiunit.vision.ndf;
import com.oplus.aiunit.vision.odf;
import com.oplus.aiunit.vision.pba;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.concisephotopage.ui.section.pagecontainer.PhotoConciseContainerSection;
import com.oplus.gallery.concisephotopage.widget.behavior.PullDownParentBehavior;
import com.oplus.gallery.framework.abilities.hardware.IDisplay;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoConciseContainerSection.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/concisephotopage/ui/section/pagecontainer/PhotoConciseContainerSection;", "Lcom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection;", com.baidu.mapauto.auth.net.a.b, "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoConciseContainerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoConciseContainerSection.kt\ncom/oplus/gallery/concisephotopage/ui/section/pagecontainer/PhotoConciseContainerSection\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,222:1\n127#2:223\n50#3:224\n29#3:225\n81#4:226\n1#5:227\n*S KotlinDebug\n*F\n+ 1 PhotoConciseContainerSection.kt\ncom/oplus/gallery/concisephotopage/ui/section/pagecontainer/PhotoConciseContainerSection\n*L\n57#1:223\n125#1:224\n125#1:225\n125#1:226\n*E\n"})
/* loaded from: classes8.dex */
public final class PhotoConciseContainerSection extends PhotoContainerSection {
    public CoordinatorLayout b0;
    public View c0;
    public COUIPanelBarView d0;
    public PullDownParentBehavior e0;
    public final VelocityTracker f0;
    public final idf g0 = new idf(this);

    /* compiled from: PhotoConciseContainerSection.kt */
    /* loaded from: classes8.dex */
    public static final class a extends ViewOutlineProvider {

        /* renamed from: a  reason: collision with root package name */
        public final float f13897a;

        public a(float f) {
            this.f13897a = f;
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(outline, "outline");
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f13897a);
        }
    }

    /* compiled from: PhotoConciseContainerSection.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onBackPressed] skip, isBackHandled=true";
        }
    }

    /* compiled from: PhotoConciseContainerSection.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onBackPressed] onBackPressed, not initialized";
        }
    }

    /* compiled from: PhotoConciseContainerSection.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onBackPressed] onBackPressed, has hidden";
        }
    }

    /* compiled from: PhotoConciseContainerSection.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onBackPressed] exec hide";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoConciseContainerSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
        VelocityTracker obtain = VelocityTracker.obtain();
        Intrinsics.checkNotNullExpressionValue(obtain, "obtain(...)");
        this.f0 = obtain;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection, com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final boolean F(boolean z) {
        if (z) {
            kg8.i("PhotoConciseContainerSection", b.INSTANCE, 2);
            return super.F(z);
        }
        PullDownParentBehavior pullDownParentBehavior = this.e0;
        if (pullDownParentBehavior == null || this.b0 == null) {
            kg8.i("PhotoConciseContainerSection", c.INSTANCE, 2);
            return super.F(z);
        } else if (pullDownParentBehavior.c == PullDownParentBehavior.State.HIDDEN) {
            kg8.i("PhotoConciseContainerSection", d.INSTANCE, 2);
            PhotoContainerSection.D0(this, PhotoPageTransitionManager.TransitionType.NONE, null, "down_finish", PhotoPageTransitionManager.ExitTransitionFromType.TYPE_BACK_KEY, 6);
            return true;
        } else {
            kg8.i("PhotoConciseContainerSection", e.INSTANCE, 2);
            PullDownParentBehavior pullDownParentBehavior2 = this.e0;
            CoordinatorLayout coordinatorLayout = null;
            if (pullDownParentBehavior2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pullDownParentBehavior");
                pullDownParentBehavior2 = null;
            }
            CoordinatorLayout coordinatorLayout2 = this.b0;
            if (coordinatorLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clPhotoPageRoot");
            } else {
                coordinatorLayout = coordinatorLayout2;
            }
            pullDownParentBehavior2.getClass();
            Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
            pullDownParentBehavior2.c(coordinatorLayout, false, true, 0.0f);
            return true;
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection, com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void I() {
        super.I();
        this.f0.recycle();
        PhotoPagerSection photoPagerSection = (PhotoPagerSection) ((PhotoFragment) this.f13946a.w1()).getSections().a(PhotoPagerSection.class);
        if (photoPagerSection != null) {
            photoPagerSection.E0(this.g0);
        }
        PullDownParentBehavior pullDownParentBehavior = this.e0;
        if (pullDownParentBehavior != null) {
            pullDownParentBehavior.f13903a = null;
            if (pullDownParentBehavior == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pullDownParentBehavior");
                pullDownParentBehavior = null;
            }
            pullDownParentBehavior.b = null;
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection, com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        Unit unit;
        CoordinatorLayout.LayoutParams layoutParams;
        CoordinatorLayout.Behavior behavior;
        PullDownParentBehavior pullDownParentBehavior;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        float f;
        IDisplay p0;
        Float e2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.S(view);
        View findViewById = view.findViewById(R$id.pager_root);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.b0 = (CoordinatorLayout) findViewById;
        cla<PageArch, PageViewModel> cla = this.f13946a;
        LayoutInflater layoutInflater = ((PhotoFragment) cla.w1()).getLayoutInflater();
        int i = R$layout.concisephoto_section_container_pulldown;
        CoordinatorLayout coordinatorLayout = this.b0;
        if (coordinatorLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clPhotoPageRoot");
            coordinatorLayout = null;
        }
        layoutInflater.inflate(i, coordinatorLayout);
        CoordinatorLayout coordinatorLayout2 = this.b0;
        if (coordinatorLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clPhotoPageRoot");
            coordinatorLayout2 = null;
        }
        View findViewById2 = coordinatorLayout2.findViewById(R$id.nsv_pulldown);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.c0 = findViewById2;
        CoordinatorLayout coordinatorLayout3 = this.b0;
        if (coordinatorLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clPhotoPageRoot");
            coordinatorLayout3 = null;
        }
        View findViewById3 = coordinatorLayout3.findViewById(R$id.drag_bar);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.d0 = (COUIPanelBarView) findViewById3;
        Context context = view.getContext();
        if (context == null) {
            kg8.u("PhotoConciseContainerSection", null, odf.INSTANCE, 2);
        } else {
            Intrinsics.checkNotNull(context);
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(pba.class);
            } else {
                autoCloseable = null;
            }
            try {
                pba pba = (pba) autoCloseable;
                if (pba == null || (p0 = pba.p0()) == null || (e2 = p0.e(context)) == null) {
                    f = 0.0f;
                } else {
                    f = e2.floatValue();
                }
                AutoCloseableKt.closeFinally(autoCloseable, null);
                view.setOutlineProvider(new a(f));
                view.setClipToOutline(true);
                kg8.i("PhotoConciseContainerSection", new ndf(f), 2);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(autoCloseable, th);
                    throw th2;
                }
            }
        }
        PhotoPagerSection photoPagerSection = (PhotoPagerSection) ((PhotoFragment) cla.w1()).getSections().a(PhotoPagerSection.class);
        if (photoPagerSection != null) {
            photoPagerSection.v0(this.g0);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.u("PhotoConciseContainerSection", null, gdf.INSTANCE, 2);
        }
        COUIInEaseInterpolator cOUIInEaseInterpolator = PullDownParentBehavior.f;
        View view2 = this.c0;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nsPullDownLayout");
            view2 = null;
        }
        Intrinsics.checkNotNullParameter(view2, "view");
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        if (layoutParams2 instanceof CoordinatorLayout.LayoutParams) {
            layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            behavior = layoutParams.getBehavior();
        } else {
            behavior = null;
        }
        if (behavior instanceof PullDownParentBehavior) {
            pullDownParentBehavior = (PullDownParentBehavior) behavior;
        } else {
            pullDownParentBehavior = null;
        }
        if (pullDownParentBehavior != null) {
            pullDownParentBehavior.f13903a = new Object() { // from class: com.oplus.aiunit.vision.kdf
                @Override // com.oplus.gallery.concisephotopage.widget.behavior.PullDownParentBehavior.a
                public final void a(float f2, float f3) {
                    int i2 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
                    PhotoConciseContainerSection photoConciseContainerSection = PhotoConciseContainerSection.this;
                    COUIPanelBarView cOUIPanelBarView = null;
                    if (i2 <= 0) {
                        COUIPanelBarView cOUIPanelBarView2 = photoConciseContainerSection.d0;
                        if (cOUIPanelBarView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pbDragBar");
                        } else {
                            cOUIPanelBarView = cOUIPanelBarView2;
                        }
                        cOUIPanelBarView.setIsBeingDragged(false);
                        return;
                    }
                    COUIPanelBarView cOUIPanelBarView3 = photoConciseContainerSection.d0;
                    if (cOUIPanelBarView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pbDragBar");
                        cOUIPanelBarView3 = null;
                    }
                    cOUIPanelBarView3.setIsBeingDragged(true);
                    COUIPanelBarView cOUIPanelBarView4 = photoConciseContainerSection.d0;
                    if (cOUIPanelBarView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pbDragBar");
                    } else {
                        cOUIPanelBarView = cOUIPanelBarView4;
                    }
                    cOUIPanelBarView.setPanelOffset((int) f2);
                }

                public final boolean equals(Object obj) {
                    if (!(obj instanceof PullDownParentBehavior.a) || !(obj instanceof FunctionAdapter)) {
                        return false;
                    }
                    return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }

                @Override // kotlin.jvm.internal.FunctionAdapter
                public final Function<?> getFunctionDelegate() {
                    return new FunctionReferenceImpl(2, PhotoConciseContainerSection.this, PhotoConciseContainerSection.class, "onPullDown", "onPullDown(FF)V", 0);
                }

                public final int hashCode() {
                    return getFunctionDelegate().hashCode();
                }
            };
            pullDownParentBehavior.b = new Object() { // from class: com.oplus.aiunit.vision.ldf
                @Override // com.oplus.gallery.concisephotopage.widget.behavior.PullDownParentBehavior.b
                public final void a(PullDownParentBehavior.State state) {
                    Intrinsics.checkNotNullParameter(state, "p0");
                    PhotoConciseContainerSection photoConciseContainerSection = PhotoConciseContainerSection.this;
                    photoConciseContainerSection.getClass();
                    kg8.i("PhotoConciseContainerSection", new jdf(state), 2);
                    if (state == PullDownParentBehavior.State.HIDDEN) {
                        PhotoContainerSection.D0(photoConciseContainerSection, PhotoPageTransitionManager.TransitionType.NONE, null, "down_finish", PhotoPageTransitionManager.ExitTransitionFromType.TYPE_PULL_DONE, 6);
                    }
                }

                public final boolean equals(Object obj) {
                    if (!(obj instanceof PullDownParentBehavior.b) || !(obj instanceof FunctionAdapter)) {
                        return false;
                    }
                    return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }

                @Override // kotlin.jvm.internal.FunctionAdapter
                public final Function<?> getFunctionDelegate() {
                    return new FunctionReferenceImpl(1, PhotoConciseContainerSection.this, PhotoConciseContainerSection.class, "onPullDownStateChanged", "onPullDownStateChanged(Lcom/oplus/gallery/concisephotopage/widget/behavior/PullDownParentBehavior$State;)V", 0);
                }

                public final int hashCode() {
                    return getFunctionDelegate().hashCode();
                }
            };
            this.e0 = pullDownParentBehavior;
            return;
        }
        kg8.u("PhotoConciseContainerSection", null, new mdf(this), 2);
    }
}
