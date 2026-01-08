package com.oplus.gallery.photo_page.ui.section.brighten;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.MainThread;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.iia;
import com.oplus.aiunit.vision.k8f;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n7f;
import com.oplus.aiunit.vision.o7f;
import com.oplus.aiunit.vision.pba;
import com.oplus.aiunit.vision.px6;
import com.oplus.aiunit.vision.t7f;
import com.oplus.aiunit.vision.u7f;
import com.oplus.aiunit.vision.ux6;
import com.oplus.aiunit.vision.v7f;
import com.oplus.aiunit.vision.wx6;
import com.oplus.aiunit.vision.yia;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoBrightenPreviewRelay.kt */
@SourceDebugExtension({"SMAP\nPhotoBrightenPreviewRelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoBrightenPreviewRelay.kt\ncom/oplus/gallery/photo_page/ui/section/brighten/PhotoBrightenPreviewRelay\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,288:1\n29#2:289\n81#3:290\n84#4:291\n*S KotlinDebug\n*F\n+ 1 PhotoBrightenPreviewRelay.kt\ncom/oplus/gallery/photo_page/ui/section/brighten/PhotoBrightenPreviewRelay\n*L\n146#1:289\n146#1:290\n186#1:291\n*E\n"})
/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final View f14334a;
    public final PhotoViewModel b;
    public final LifecycleOwner c;
    public final yia d;
    public iia e;
    public pba f;
    public IBrightenSession g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final Lazy k = LazyKt.lazy(n7f.INSTANCE);
    public final Lazy l;

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n+ 2 PhotoBrightenPreviewRelay.kt\ncom/oplus/gallery/photo_page/ui/section/brighten/PhotoBrightenPreviewRelay\n*L\n1#1,432:1\n187#2,2:433\n*E\n"})
    /* renamed from: com.oplus.gallery.photo_page.ui.section.brighten.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class RunnableC0837a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f14335a;
        public final /* synthetic */ a b;

        public RunnableC0837a(View view, a aVar) {
            this.f14335a = view;
            this.b = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.d();
        }
    }

    /* compiled from: PhotoBrightenPreviewRelay.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(0);
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<initBrightenParamsIfValid> retry on preDraw , surfaceControl = " + wx6.b(this.this$0.f14334a);
        }
    }

    /* compiled from: PhotoBrightenPreviewRelay.kt */
    /* loaded from: classes9.dex */
    public static final class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14336a;

        public c(t7f t7f) {
            Intrinsics.checkNotNullParameter(t7f, "function");
            this.f14336a = t7f;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14336a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14336a;
        }

        public final int hashCode() {
            return this.f14336a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14336a.invoke(obj);
        }
    }

    public a(View view, PhotoViewModel photoViewModel, LifecycleOwner lifecycleOwner, k8f k8f) {
        GalleryApplication galleryApplication;
        Intrinsics.checkNotNullParameter(view, "rootView");
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(k8f, "focusSlotPositionGetter");
        this.f14334a = view;
        this.b = photoViewModel;
        this.c = lifecycleOwner;
        this.d = k8f;
        Lazy lazy = LazyKt.lazy(new o7f(this));
        this.l = lazy;
        if (!photoViewModel.C().i()) {
            Context applicationContext = photoViewModel.getContext().getApplicationContext();
            AutoCloseable autoCloseable = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            this.f = (pba) (galleryApplication != null ? galleryApplication.a(pba.class) : autoCloseable);
            photoViewModel.S().O.observe(lifecycleOwner, (Observer) lazy.getValue());
            photoViewModel.S().C.observe(lifecycleOwner, new c(new t7f(this)));
            d();
        }
    }

    public static final void a(a aVar) {
        PhotoPageManagementViewModel.PageTransitionState value;
        if (aVar.i && aVar.h && (value = aVar.b.S().C.getValue()) != null && value != PhotoPageManagementViewModel.PageTransitionState.NEW && value != PhotoPageManagementViewModel.PageTransitionState.ENTERING) {
            IBrightenSession iBrightenSession = aVar.g;
            if (iBrightenSession != null) {
                iBrightenSession.close();
            }
            aVar.g = null;
            pba pba = aVar.f;
            if (pba != null) {
                pba.close();
            }
            aVar.f = null;
        }
    }

    public static final void b(a aVar) {
        IBrightenSession iBrightenSession;
        iia iia = aVar.e;
        if (iia != null && (iBrightenSession = aVar.g) != null) {
            Bitmap f = iia.f();
            px6.c cVar = px6.c.f8729a;
            if (!IBrightenSession.a.b(iBrightenSession, f, cVar, 1)) {
                kg8.s("PhotoBrightenPreviewRelay", 3, null, u7f.INSTANCE, 4);
            } else if (!IBrightenSession.a.c(iBrightenSession, iia.getMetadata(), cVar, 1)) {
                kg8.s("PhotoBrightenPreviewRelay", 3, null, v7f.INSTANCE, 4);
            }
        }
    }

    public final ux6 c() {
        return (ux6) this.k.getValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000d, code lost:
        if (r1.isValid() == true) goto L_0x0011;
     */
    @androidx.annotation.MainThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d() {
        /*
            r5 = this;
            android.view.View r0 = r5.f14334a
            android.view.SurfaceControl r1 = com.oplus.aiunit.vision.wx6.b(r0)
            if (r1 == 0) goto L_0x0010
            boolean r2 = r1.isValid()
            r3 = 1
            if (r2 != r3) goto L_0x0010
            goto L_0x0011
        L_0x0010:
            r3 = 0
        L_0x0011:
            r2 = 3
            java.lang.String r4 = "PhotoBrightenPreviewRelay"
            if (r3 != 0) goto L_0x0027
            com.oplus.gallery.photo_page.ui.section.brighten.a$b r1 = new com.oplus.gallery.photo_page.ui.section.brighten.a$b
            r1.<init>(r5)
            com.oplus.aiunit.vision.kg8.H(r4, r2, r1)
            com.oplus.gallery.photo_page.ui.section.brighten.a$a r1 = new com.oplus.gallery.photo_page.ui.section.brighten.a$a
            r1.<init>(r0, r5)
            androidx.core.view.OneShotPreDrawListener.add(r0, r1)
            return
        L_0x0027:
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession r3 = r5.g
            if (r3 == 0) goto L_0x0031
            com.oplus.aiunit.vision.p7f r5 = com.oplus.aiunit.vision.p7f.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r4, r2, r5)
            goto L_0x005c
        L_0x0031:
            com.oplus.aiunit.vision.pba r3 = r5.f
            if (r3 == 0) goto L_0x0052
            com.oplus.gallery.framework.abilities.hardware.f r3 = r3.v5()
            if (r3 == 0) goto L_0x0052
            com.oplus.gallery.framework.abilities.hardware.IScreen$BrightenScene r2 = com.oplus.gallery.framework.abilities.hardware.IScreen.BrightenScene.PHOTO_PAGE_PREVIEW_ENTER
            com.oplus.aiunit.vision.xe2 r2 = r3.a(r2)
            r5.g = r2
            android.view.AttachedSurfaceControl r0 = r0.getRootSurfaceControl()
            r2.d = r0
            com.oplus.aiunit.vision.apk r0 = new com.oplus.aiunit.vision.apk
            r0.<init>(r5)
            r2.Y6(r1, r0)
            goto L_0x005c
        L_0x0052:
            com.oplus.aiunit.vision.s7f r0 = new com.oplus.aiunit.vision.s7f
            r0.<init>(r5)
            r5 = 4
            r1 = 0
            com.oplus.aiunit.vision.kg8.s(r4, r2, r1, r0, r5)
        L_0x005c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.brighten.a.d():void");
    }

    @MainThread
    public final void e() {
        IBrightenSession iBrightenSession;
        if (this.j && (iBrightenSession = this.g) != null) {
            Rect rect = c().d;
            yia yia = this.d;
            yia.a(rect);
            yia.b(c().c);
            if (IBrightenSession.a.a(iBrightenSession, c(), null, 6)) {
                this.f14334a.invalidate();
            }
        }
    }
}
