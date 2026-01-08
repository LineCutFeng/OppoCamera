package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.AttachedSurfaceControl;
import android.view.SurfaceControl;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.OneShotPreDrawListener;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.ui.widget.ClipBoundTransitionView;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* compiled from: HdrTransitionScene.kt */
@SourceDebugExtension({"SMAP\nHdrTransitionScene.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrTransitionScene.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/scene/HdrTransitionScene\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,405:1\n33#2,3:406\n84#3:409\n120#3,13:411\n1#4:410\n*S KotlinDebug\n*F\n+ 1 HdrTransitionScene.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/scene/HdrTransitionScene\n*L\n62#1:406,3\n106#1:409\n333#1:411,13\n*E\n"})
/* loaded from: classes10.dex */
public final class ot9 implements voa {
    public static final /* synthetic */ KProperty<Object>[] m = {it1.a(ot9.class, "isEnable", "isEnable()Z", 0)};

    /* renamed from: a  reason: collision with root package name */
    public AttachedSurfaceControl f8214a;
    public up9 b;
    public ca5 c;
    public ImageView d;
    public SurfaceControl g;
    public IScreen h;
    public IBrightenSession j;
    public boolean l;
    public ux6 e = new ux6(0);
    public final i f = new i(Boolean.TRUE, this);
    public final Lazy i = LazyKt.lazy(e.INSTANCE);
    public boolean k = true;

    /* compiled from: HdrTransitionScene.kt */
    /* loaded from: classes10.dex */
    public static final class a implements o8a {
        public boolean b;

        /* renamed from: a  reason: collision with root package name */
        public final Rect f8215a = new Rect();
        public int c;
        public int d;
        public final Rect e = new Rect(0, 0, this.c, this.d);

        @Override // com.oplus.aiunit.vision.o8a
        public final float a() {
            return (float) this.d;
        }

        @Override // com.oplus.aiunit.vision.o8a
        public final float b() {
            return (float) this.c;
        }

        @Override // com.oplus.aiunit.vision.o8a
        public final Matrix c() {
            Matrix matrix = new Matrix();
            Rect rect = this.f8215a;
            Rect rect2 = this.e;
            float width = ((float) rect.width()) / ((float) rect2.width());
            float height = ((float) rect.height()) / ((float) rect2.height());
            matrix.translate(((float) rect.left) - (((float) rect2.left) * width), ((float) rect.top) - (((float) rect2.top) * height));
            matrix.scale(width, height, 1.0f);
            return matrix;
        }
    }

    /* compiled from: HdrTransitionScene.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createBrightenSessionIfReady] cacheHdrImageDrawable is not valid.";
        }
    }

    /* compiled from: HdrTransitionScene.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createBrightenSessionIfReady] sfControl is invalid.";
        }
    }

    /* compiled from: HdrTransitionScene.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createBrightenSessionIfReady] failed for surfaceControl is null.";
        }
    }

    /* compiled from: HdrTransitionScene.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<a> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n+ 2 HdrTransitionScene.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/scene/HdrTransitionScene\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,432:1\n107#2,3:433\n110#2,3:438\n29#3:436\n81#4:437\n*S KotlinDebug\n*F\n+ 1 HdrTransitionScene.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/scene/HdrTransitionScene\n*L\n109#1:436\n109#1:437\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f8216a;
        public final /* synthetic */ ot9 b;
        public final /* synthetic */ View c;

        public f(ClipBoundTransitionView clipBoundTransitionView, ot9 ot9, ClipBoundTransitionView clipBoundTransitionView2) {
            this.f8216a = clipBoundTransitionView;
            this.b = ot9;
            this.c = clipBoundTransitionView2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            View view = this.f8216a;
            SurfaceControl b = wx6.b(view);
            ot9 ot9 = this.b;
            ot9.g = b;
            Intrinsics.checkNotNullParameter(view, "<this>");
            ot9.f8214a = view.getRootSurfaceControl();
            Context context = ((ClipBoundTransitionView) this.c).getContext();
            com.oplus.gallery.framework.abilities.hardware.f fVar = null;
            if (context != null) {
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
                pba pba = (pba) autoCloseable;
                if (pba != null) {
                    fVar = pba.v5();
                }
            }
            ot9.h = fVar;
            ot9.f();
            ot9.b();
        }
    }

    /* compiled from: HdrTransitionScene.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ up9 $hdrDrawable;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(up9 up9) {
            super(0);
            this.$hdrDrawable = up9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setDrawable] hdrDrawable is not valid " + this.$hdrDrawable;
        }
    }

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 HdrTransitionScene.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/scene/HdrTransitionScene\n*L\n1#1,73:1\n63#2,3:74\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class i extends ObservableProperty<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ot9 f8218a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(Boolean bool, ot9 ot9) {
            super(bool);
            this.f8218a = ot9;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Boolean bool, Boolean bool2) {
            Intrinsics.checkNotNullParameter(kProperty, "property");
            if (bool.booleanValue() != bool2.booleanValue()) {
                ot9 ot9 = this.f8218a;
                if (ot9.j != null) {
                    up9 up9 = ot9.b;
                    if (up9 != null) {
                        if (!ot9.f.getValue(ot9, ot9.m[0]).booleanValue()) {
                            up9 = null;
                        }
                        if (up9 != null) {
                            qi8.b("HdrTransitionScene.enableHdrEffect", new rt9(ot9, true));
                            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                            qi8.b("HdrTransitionScene.updateHdrDrawable", new tt9(ot9, transaction));
                            qi8.b("HdrTransitionScene.updateEdrParams", new st9(ot9, transaction));
                            return;
                        }
                    }
                    Boolean bool3 = (Boolean) qi8.b("HdrTransitionScene.disableHdrEffect", new qt9(ot9));
                }
            }
        }
    }

    public ot9() {
        Delegates delegates = Delegates.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.voa
    public final void a(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        c().f8215a.set(rect);
        b();
        qi8.b("HdrTransitionScene.updateEdrParams", new st9(this, new SurfaceControl.Transaction()));
    }

    public final void b() {
        xe2 a2;
        up9 up9 = this.b;
        if (up9 != null) {
            if (!vp9.b(up9)) {
                up9 = null;
            }
            if (up9 != null) {
                SurfaceControl surfaceControl = this.g;
                if (surfaceControl == null) {
                    kg8.H("HdrTransitionScene", 3, d.INSTANCE);
                    return;
                } else if (!surfaceControl.isValid()) {
                    kg8.s("HdrTransitionScene", 3, null, c.INSTANCE, 4);
                    return;
                } else if (this.j == null && !this.l) {
                    this.l = true;
                    IScreen iScreen = this.h;
                    if (iScreen != null && (a2 = iScreen.a(IScreen.BrightenScene.PHOTO_EDITOR_PAGE_HDR_TRANSITION)) != null) {
                        a2.Y6(surfaceControl, new v4a(this) { // from class: com.oplus.aiunit.vision.nt9
                            public final /* synthetic */ ot9 b;

                            {
                                this.b = r2;
                            }

                            @Override // com.oplus.aiunit.vision.v4a
                            public final void a(boolean z) {
                                IBrightenSession iBrightenSession = IBrightenSession.this;
                                Intrinsics.checkNotNullParameter(iBrightenSession, "$this_apply");
                                ot9 ot9 = this.b;
                                Intrinsics.checkNotNullParameter(ot9, "this$0");
                                if (z) {
                                    kg8.e("HdrTransitionScene", "[createBrightenSessionIfReady] open session " + iBrightenSession + " successfully.", null);
                                    ot9.getClass();
                                    ot9.f.setValue(ot9, ot9.m[0], Boolean.TRUE);
                                    ot9.j = iBrightenSession;
                                    iBrightenSession.F1(ot9.f8214a);
                                    SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                                    ot9.k = true;
                                    iBrightenSession.K2(EdrFlags.ENABLE_HDR_IMAGE);
                                    qi8.b("HdrTransitionScene.updateHdrDrawable", new tt9(ot9, transaction));
                                    qi8.b("HdrTransitionScene.updateEdrParams", new st9(ot9, transaction));
                                    return;
                                }
                                kg8.o("HdrTransitionScene", "[createBrightenSessionIfReady] open fail.", null);
                                ot9.l = false;
                            }
                        });
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
        }
        kg8.H("HdrTransitionScene", 3, b.INSTANCE);
    }

    public final a c() {
        return (a) this.i.getValue();
    }

    public final void d(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = (ImageView) view;
        ClipBoundTransitionView clipBoundTransitionView = (ClipBoundTransitionView) view;
        OneShotPreDrawListener.add(view, new f(clipBoundTransitionView, this, clipBoundTransitionView));
    }

    public final void e(Drawable drawable) {
        up9 up9;
        boolean z;
        up9 up92 = null;
        if (drawable instanceof up9) {
            up9 = (up9) drawable;
        } else {
            up9 = null;
        }
        if (up9 == null || !vp9.b(up9)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            kg8.i("HdrTransitionScene", new h(up9), 2);
        } else {
            up92 = (up9) drawable;
        }
        this.b = up92;
        this.k = true;
    }

    public final void f() {
        ImageView imageView = this.d;
        if (imageView != null) {
            a c2 = c();
            int intrinsicWidth = imageView.getDrawable().getIntrinsicWidth();
            int intrinsicHeight = imageView.getDrawable().getIntrinsicHeight();
            c2.c = intrinsicWidth;
            c2.d = intrinsicHeight;
            Rect rect = c2.e;
            rect.right = intrinsicWidth;
            rect.bottom = intrinsicHeight;
            c2.b = true;
            this.c = new ca5(new Function1<Rect, Unit>(this) { // from class: com.oplus.aiunit.vision.ot9.j
                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Rect rect2) {
                    invoke(rect2);
                    return Unit.INSTANCE;
                }

                public final void invoke(Rect rect2) {
                    Intrinsics.checkNotNullParameter(rect2, "p0");
                    ot9 ot9 = (ot9) this.receiver;
                    ImageView imageView2 = ot9.d;
                    if (imageView2 != null) {
                        imageView2.getLocalVisibleRect(rect2);
                        Rect rect3 = ot9.c().f8215a;
                        int i2 = rect3.left;
                        int i3 = rect2.left;
                        int i4 = rect3.top;
                        int i5 = rect2.top;
                        rect2.set(i2 + i3, i4 + i5, rect3.right + i3, rect3.bottom + i5);
                    }
                }
            }, new Function1<int[], Unit>(imageView) { // from class: com.oplus.aiunit.vision.ot9.k
                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(int[] iArr) {
                    invoke(iArr);
                    return Unit.INSTANCE;
                }

                public final void invoke(int[] iArr) {
                    ((ImageView) this.receiver).getLocationInWindow(iArr);
                }
            }, c());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0009, code lost:
        if (r0.isAttachedToWindow() == true) goto L_0x000d;
     */
    @Override // com.oplus.aiunit.vision.voa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void release() {
        /*
            r4 = this;
            android.widget.ImageView r0 = r4.d
            if (r0 == 0) goto L_0x000c
            boolean r0 = r0.isAttachedToWindow()
            r1 = 1
            if (r0 != r1) goto L_0x000c
            goto L_0x000d
        L_0x000c:
            r1 = 0
        L_0x000d:
            java.lang.String r0 = "HdrTransitionScene.closeBrightenSession"
            java.lang.String r2 = "HdrTransitionScene.disableHdrEffect"
            if (r1 == 0) goto L_0x003a
            android.widget.ImageView r1 = r4.d
            if (r1 == 0) goto L_0x004d
            boolean r3 = androidx.core.view.ViewCompat.isAttachedToWindow(r1)
            if (r3 != 0) goto L_0x0031
            com.oplus.aiunit.vision.qt9 r1 = new com.oplus.aiunit.vision.qt9
            r1.<init>(r4)
            java.lang.Object r1 = com.oplus.aiunit.vision.qi8.b(r2, r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            com.oplus.aiunit.vision.pt9 r1 = new com.oplus.aiunit.vision.pt9
            r1.<init>(r4)
            com.oplus.aiunit.vision.qi8.b(r0, r1)
            goto L_0x004d
        L_0x0031:
            com.oplus.aiunit.vision.ot9$g r0 = new com.oplus.aiunit.vision.ot9$g
            r0.<init>(r1, r4)
            r1.addOnAttachStateChangeListener(r0)
            goto L_0x004d
        L_0x003a:
            com.oplus.aiunit.vision.qt9 r1 = new com.oplus.aiunit.vision.qt9
            r1.<init>(r4)
            java.lang.Object r1 = com.oplus.aiunit.vision.qi8.b(r2, r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            com.oplus.aiunit.vision.pt9 r1 = new com.oplus.aiunit.vision.pt9
            r1.<init>(r4)
            com.oplus.aiunit.vision.qi8.b(r0, r1)
        L_0x004d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ot9.release():void");
    }

    @Override // com.oplus.aiunit.vision.voa
    public final void setVisibility(int i2) {
        if (i2 == 0) {
            b();
        } else {
            qi8.b("HdrTransitionScene.closeBrightenSession", new pt9(this));
        }
    }

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnDetach$1\n+ 2 HdrTransitionScene.kt\ncom/oplus/gallery/photoeditor/editingvvm/transition/scene/HdrTransitionScene\n*L\n1#1,432:1\n333#2:433\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class g implements View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f8217a;
        public final /* synthetic */ ot9 b;

        public g(ImageView imageView, ot9 ot9) {
            this.f8217a = imageView;
            this.b = ot9;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            this.f8217a.removeOnAttachStateChangeListener(this);
            ot9 ot9 = this.b;
            ot9.getClass();
            Boolean bool = (Boolean) qi8.b("HdrTransitionScene.disableHdrEffect", new qt9(ot9));
            qi8.b("HdrTransitionScene.closeBrightenSession", new pt9(ot9));
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }
    }
}
