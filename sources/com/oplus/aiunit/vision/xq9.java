package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Size;
import android.view.AttachedSurfaceControl;
import android.view.SurfaceControl;
import android.view.View;
import androidx.core.view.OneShotPreDrawListener;
import com.oplus.gallery.foundation.ui.widget.ClipBoundTransitionView;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.f;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HdrImageEditorTransition.kt */
@SourceDebugExtension({"SMAP\nHdrImageEditorTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrImageEditorTransition.kt\ncom/oplus/gallery/pictureeditorpage/hdrimage/HdrImageEditorTransition\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,233:1\n84#2:234\n29#3:235\n81#4:236\n1#5:237\n*S KotlinDebug\n*F\n+ 1 HdrImageEditorTransition.kt\ncom/oplus/gallery/pictureeditorpage/hdrimage/HdrImageEditorTransition\n*L\n96#1:234\n64#1:235\n64#1:236\n*E\n"})
/* loaded from: classes10.dex */
public final class xq9 {

    /* renamed from: a  reason: collision with root package name */
    public final View f12226a;
    public final Function0<rba> b;
    public final Size c;
    public final Rect d;
    public ux6 f;
    public IBrightenSession i;
    public final Lazy e = LazyKt.lazy(new fr9(this));
    public boolean g = true;
    public final qq9 h = new qq9(this);

    /* compiled from: HdrImageEditorTransition.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ xq9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(xq9 xq9) {
            super(0);
            this.this$0 = xq9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return c21.b(new StringBuilder("[disableHdr]. isHdrImageEnabled: "), this.this$0.g, " --> false");
        }
    }

    /* compiled from: HdrImageEditorTransition.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setEdrParameters]skip , cause session is null.";
        }
    }

    /* compiled from: HdrImageEditorTransition.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateGrayImage]skip , cause session is null.";
        }
    }

    public xq9(ClipBoundTransitionView clipBoundTransitionView, gq9 gq9, Size size, Rect rect, int i) {
        Intrinsics.checkNotNullParameter(clipBoundTransitionView, "transitionView");
        Intrinsics.checkNotNullParameter(gq9, "hdrImageContent");
        Intrinsics.checkNotNullParameter(size, "originalBitmapSize");
        Intrinsics.checkNotNullParameter(rect, "destinationBound");
        this.f12226a = clipBoundTransitionView;
        this.b = gq9;
        this.c = size;
        this.d = rect;
        ux6 ux6 = new ux6(0);
        Size size2 = new Size(size.getWidth(), size.getHeight());
        Intrinsics.checkNotNullParameter(size2, "<set-?>");
        ux6.f11012a = size2;
        ux6.b = i;
        this.f = ux6;
        OneShotPreDrawListener.add(clipBoundTransitionView, new br9(clipBoundTransitionView, this));
    }

    public final void a() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        f v5;
        if (this.i != null) {
            kg8.i("HdrImageEditorTransition", sq9.INSTANCE, 2);
        } else {
            View view = this.f12226a;
            SurfaceControl b2 = wx6.b(view);
            if (b2 == null) {
                kg8.u("HdrImageEditorTransition", null, wq9.INSTANCE, 2);
            } else {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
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
                pba pba = (pba) autoCloseable;
                if (pba == null) {
                    kg8.i("HdrImageEditorTransition", zq9.INSTANCE, 2);
                    pba = null;
                }
                if (pba == null || (v5 = pba.v5()) == null) {
                    kg8.u("HdrImageEditorTransition", null, vq9.INSTANCE, 2);
                } else {
                    xe2 a2 = v5.a(IScreen.BrightenScene.PHOTO_EDITOR_PAGE_HDR_TRANSITION);
                    AttachedSurfaceControl rootSurfaceControl = view.getRootSurfaceControl();
                    if (rootSurfaceControl == null) {
                        kg8.u("HdrImageEditorTransition", null, tq9.INSTANCE, 2);
                    } else {
                        a2.d = rootSurfaceControl;
                        a2.Y6(b2, new gy5(this, a2, 1));
                    }
                }
            }
        }
        c().c(this.h);
    }

    public final void b() {
        kg8.i("HdrImageEditorTransition", new a(this), 2);
        ux6 ux6 = this.f;
        ux6.b();
        e(ux6);
        this.g = false;
    }

    public final mc3 c() {
        return (mc3) this.e.getValue();
    }

    public final void d(IBrightenSession iBrightenSession) {
        c().a(this.f.d);
        c().b(this.f.c);
        c().d(this.f.e);
        IBrightenSession.a.a(iBrightenSession, this.f, null, 6);
    }

    public final void e(ux6 ux6) {
        Intrinsics.checkNotNullParameter(ux6, "parameters");
        IBrightenSession iBrightenSession = this.i;
        if (iBrightenSession == null) {
            kg8.u("HdrImageEditorTransition", null, b.INSTANCE, 2);
            return;
        }
        this.f = ux6;
        IBrightenSession.a.a(iBrightenSession, ux6, null, 6);
    }

    public final void f(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "grayImage");
        IBrightenSession iBrightenSession = this.i;
        if (iBrightenSession == null) {
            kg8.u("HdrImageEditorTransition", null, c.INSTANCE, 2);
            return;
        }
        Bitmap copy = bitmap.copy(a42.f(bitmap), true);
        Intrinsics.checkNotNull(copy);
        IBrightenSession.a.b(iBrightenSession, copy, null, 5);
    }
}
