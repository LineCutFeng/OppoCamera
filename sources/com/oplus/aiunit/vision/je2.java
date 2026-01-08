package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Size;
import android.view.SurfaceControl;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.basebiz.transition.TransitionAnimStrategy;
import com.oplus.gallery.basebiz.transition.widget.PhotoClipBoundTransitionView;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.f;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
@SourceDebugExtension({"SMAP\nBrightenPreviewTransitionCompatLHDR.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrightenPreviewTransitionCompatLHDR.kt\ncom/oplus/gallery/photo_page/ui/transition/BrightenPreviewTransitionCompatLHDR\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,673:1\n29#2:674\n81#3:675\n*S KotlinDebug\n*F\n+ 1 BrightenPreviewTransitionCompatLHDR.kt\ncom/oplus/gallery/photo_page/ui/transition/BrightenPreviewTransitionCompatLHDR\n*L\n656#1:674\n656#1:675\n*E\n"})
/* loaded from: classes9.dex */
public final class je2 {

    /* renamed from: a  reason: collision with root package name */
    public final View f5858a;
    public final PhotoViewModel b;
    public final LifecycleOwner c;
    public rba g;
    public IBrightenSession h;
    public xgc j;
    public final Lazy d = LazyKt.lazy(new we2(this));
    public Size e = new Size(0, 0);
    public Size f = new Size(0, 0);
    public final Lazy i = LazyKt.lazy(ke2.INSTANCE);
    public final ge2 k = new ge2(this);
    public final Lazy l = LazyKt.lazy(oe2.INSTANCE);
    public final Lazy m = LazyKt.lazy(pe2.INSTANCE);

    /* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    /* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5859a;

        static {
            int[] iArr = new int[PhotoPageTransitionManager.ExitTransitionFromType.values().length];
            try {
                iArr[PhotoPageTransitionManager.ExitTransitionFromType.TYPE_BACK_KEY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPageTransitionManager.ExitTransitionFromType.TYPE_PULL_DONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f5859a = iArr;
        }
    }

    /* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f5860a;

        public c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f5860a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f5860a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f5860a;
        }

        public final int hashCode() {
            return this.f5860a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f5860a.invoke(obj);
        }
    }

    static {
        new a();
    }

    public je2(PhotoClipBoundTransitionView photoClipBoundTransitionView, PhotoViewModel photoViewModel, PhotoContainerSection photoContainerSection) {
        Intrinsics.checkNotNullParameter(photoClipBoundTransitionView, "transitionView");
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(photoContainerSection, "lifecycleOwner");
        this.f5858a = photoClipBoundTransitionView;
        this.b = photoViewModel;
        this.c = photoContainerSection;
        if (photoViewModel.C().n() || ((Boolean) photoViewModel.C().q.getValue()).booleanValue()) {
            photoViewModel.S().C.observe(photoContainerSection, new c(new te2(this)));
            photoViewModel.S().t.observe(photoContainerSection, new c(new ue2(this)));
            return;
        }
        kg8.E("BrightenPreviewTransitionCompatLHDR", "isHdrFeatureSupported not");
    }

    public static final void a(je2 je2) {
        IScreen.BrightenScene brightenScene;
        IScreen.BrightenScene brightenScene2;
        IBrightenSession iBrightenSession = je2.h;
        if (iBrightenSession != null) {
            brightenScene = iBrightenSession.i();
        } else {
            brightenScene = null;
        }
        IScreen.BrightenScene brightenScene3 = IScreen.BrightenScene.PHOTO_PAGE_PREVIEW_EXIT;
        if (brightenScene == brightenScene3) {
            mc3 e = je2.e();
            e.getClass();
            ge2 ge2 = je2.k;
            Intrinsics.checkNotNullParameter(ge2, "listener");
            if (!e.b.remove(ge2)) {
                kg8.o("ClipBoundViewPosture", "Failed when remove listener.", null);
            }
            IBrightenSession iBrightenSession2 = je2.h;
            if (iBrightenSession2 != null) {
                brightenScene2 = iBrightenSession2.i();
            } else {
                brightenScene2 = null;
            }
            if (brightenScene2 == brightenScene3) {
                IBrightenSession iBrightenSession3 = je2.h;
                if (iBrightenSession3 != null) {
                    iBrightenSession3.close();
                }
                je2.h = null;
            }
            xgc xgc = je2.j;
            if (xgc != null) {
                xgc.m();
            }
            je2.j = null;
            kg8.b("BrightenPreviewTransitionCompatLHDR", 3, "<notifyPreviewExitThumbnailTransitionFinish> end");
        }
    }

    public static final void b(je2 je2, EdrFlags edrFlags) {
        IBrightenSession c2;
        View view;
        SurfaceControl b2;
        je2.h();
        kg8.c("BrightenPreviewTransitionCompatLHDR", 3, new re2(je2));
        if (je2.h == null && (c2 = c(IScreen.BrightenScene.PHOTO_PAGE_PREVIEW_EXIT)) != null && (b2 = wx6.b((view = je2.f5858a))) != null) {
            ((xe2) c2).d = view.getRootSurfaceControl();
            c2.Y6(b2, new v4a(c2, edrFlags) { // from class: com.oplus.aiunit.vision.ie2
                public final /* synthetic */ IBrightenSession b;
                public final /* synthetic */ EdrFlags c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // com.oplus.aiunit.vision.v4a
                public final void a(boolean z) {
                    je2 je22 = je2.this;
                    Intrinsics.checkNotNullParameter(je22, "this$0");
                    IBrightenSession iBrightenSession = this.b;
                    Intrinsics.checkNotNullParameter(iBrightenSession, "$session");
                    EdrFlags edrFlags2 = this.c;
                    Intrinsics.checkNotNullParameter(edrFlags2, "$edrFlags");
                    if (!z) {
                        kg8.l("BrightenPreviewTransitionCompatLHDR", 3, "<sessionOpenWhenExitTransitionStart> open failed", null);
                        return;
                    }
                    je22.h = iBrightenSession;
                    Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(je22.b), tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new se2(je22, edrFlags2, null), 2, null);
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession] */
    public static IBrightenSession c(IScreen.BrightenScene brightenScene) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        xe2 xe2;
        Context context = zt4.f13129a;
        th = 0;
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
            autoCloseable = galleryApplication.a(pba.class);
        } else {
            autoCloseable = th;
        }
        pba pba = (pba) autoCloseable;
        if (pba == null) {
            kg8.b("BrightenPreviewTransitionCompatLHDR", 3, "<getHardwareAbility> is null");
            pba = th;
        }
        if (pba != null) {
            try {
                f v5 = pba.v5();
                if (v5 != null) {
                    xe2 = v5.a(brightenScene);
                } else {
                    xe2 = th;
                }
                if (xe2 != null) {
                    return xe2;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(pba, th);
                }
            }
        }
        kg8.b("BrightenPreviewTransitionCompatLHDR", 3, "createBrightenSession is null, scene = " + brightenScene);
        return th;
    }

    public final ux6 d() {
        return (ux6) this.i.getValue();
    }

    public final mc3 e() {
        return (mc3) this.d.getValue();
    }

    public final void f() {
        boolean z;
        xgc xgc = this.j;
        if (xgc == null) {
            xgc = xgc.c();
        }
        this.j = xgc;
        Size size = this.e;
        boolean z2 = true;
        if (size.getWidth() == 0 || size.getHeight() == 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            kg8.l("BrightenPreviewTransitionCompatLHDR", 3, "<initialContentScaleMatrix> Preview drawable size is not valid so return", null);
            return;
        }
        Size size2 = this.f;
        if (size2.getWidth() == 0 || size2.getHeight() == 0) {
            z2 = false;
        }
        if (!z2) {
            kg8.l("BrightenPreviewTransitionCompatLHDR", 3, "<initialContentScaleMatrix> Original drawable size is not valid so return", null);
            return;
        }
        xgc xgc2 = this.j;
        if (xgc2 != null) {
            xgc2.n0();
            xgc2.s(((float) this.e.getWidth()) / ((float) this.f.getWidth()), ((float) this.e.getHeight()) / ((float) this.f.getHeight()));
        }
    }

    public final boolean g() {
        View view = this.f5858a;
        if (!(view instanceof PhotoClipBoundTransitionView) || ((PhotoClipBoundTransitionView) view).getAnimStrategy() != TransitionAnimStrategy.RENDER) {
            return false;
        }
        return true;
    }

    public final void h() {
        IScreen.BrightenScene brightenScene;
        IScreen.BrightenScene brightenScene2 = IScreen.BrightenScene.PHOTO_PAGE_PREVIEW_ENTER;
        IBrightenSession iBrightenSession = this.h;
        if (iBrightenSession != null) {
            brightenScene = iBrightenSession.i();
        } else {
            brightenScene = null;
        }
        if (brightenScene == brightenScene2) {
            IBrightenSession iBrightenSession2 = this.h;
            if (iBrightenSession2 != null) {
                iBrightenSession2.close();
            }
            this.h = null;
        }
        kg8.b("BrightenPreviewTransitionCompatLHDR", 3, "notifyPreviewEnterTransitionFinish Preview enter transition finish.");
    }

    public final void i(Size size) {
        this.f = size;
        ux6 d = d();
        Size size2 = new Size(size.getWidth(), size.getHeight());
        d.getClass();
        Intrinsics.checkNotNullParameter(size2, "<set-?>");
        d.f11012a = size2;
        f();
    }
}
