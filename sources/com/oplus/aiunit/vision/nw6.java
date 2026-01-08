package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorVideoBrighten.kt */
@SourceDebugExtension({"SMAP\nEditorVideoBrighten.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorVideoBrighten.kt\ncom/oplus/gallery/videoeditorpage/abilities/brighten/EditorVideoBrighten\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,233:1\n29#2:234\n81#3:235\n*S KotlinDebug\n*F\n+ 1 EditorVideoBrighten.kt\ncom/oplus/gallery/videoeditorpage/abilities/brighten/EditorVideoBrighten\n*L\n146#1:234\n146#1:235\n*E\n"})
/* loaded from: classes11.dex */
public final class nw6 {

    /* renamed from: a  reason: collision with root package name */
    public final SurfaceView f7803a;
    public int b;
    public final d c = new d(this, bq4.g("video_screen_burn_in_warn_duration", 0));
    public final e d;
    public IBrightenSession e;

    /* compiled from: EditorVideoBrighten.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "brightnessVideo surfaceCreated. surfaceControl is null";
        }
    }

    /* compiled from: EditorVideoBrighten.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "brightnessVideo surfaceCreated. session is null";
        }
    }

    /* compiled from: EditorVideoBrighten.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "brightnessVideo surfaceCreated. IHardwareAbility is remove";
        }
    }

    /* compiled from: EditorVideoBrighten.kt */
    /* loaded from: classes11.dex */
    public static final class d extends agj {
        public final /* synthetic */ nw6 f;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(nw6 nw6, long j) {
            super(j);
            this.f = nw6;
        }

        @Override // com.oplus.aiunit.vision.agj
        public final void b() {
            nw6 nw6 = this.f;
            IBrightenSession iBrightenSession = nw6.e;
            if (iBrightenSession != null) {
                iBrightenSession.K2(nw6.c(false));
            }
        }

        @Override // com.oplus.aiunit.vision.agj
        public final boolean c() {
            nw6 nw6 = this.f;
            IBrightenSession iBrightenSession = nw6.e;
            if (iBrightenSession == null) {
                return false;
            }
            iBrightenSession.K2(nw6.c(true));
            return true;
        }
    }

    /* compiled from: EditorVideoBrighten.kt */
    /* loaded from: classes11.dex */
    public static final class e implements SurfaceHolder.Callback {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ nw6 f7804a;

        /* compiled from: EditorVideoBrighten.kt */
        /* loaded from: classes11.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "surfaceCreated";
            }
        }

        /* compiled from: EditorVideoBrighten.kt */
        /* loaded from: classes11.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "surfaceDestroyed";
            }
        }

        public e(nw6 nw6) {
            this.f7804a = nw6;
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
            nw6 nw6 = this.f7804a;
            nw6.b();
            nw6.e("start_brightness");
            kg8.c("EditorVideoBrighten", 3, a.INSTANCE);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
            nw6 nw6 = this.f7804a;
            IBrightenSession iBrightenSession = nw6.e;
            if (iBrightenSession != null) {
                iBrightenSession.K2(nw6.c(false));
                iBrightenSession.close();
            }
            nw6.e = null;
            nw6.d("clear_brightness", false);
            kg8.c("EditorVideoBrighten", 3, b.INSTANCE);
        }
    }

    /* compiled from: EditorVideoBrighten.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $highlightScreen;
        final /* synthetic */ String $reason;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, boolean z) {
            super(0);
            this.$reason = str;
            this.$highlightScreen = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "switchOffScreenBurn reason:" + this.$reason + ",highlightScreen:" + this.$highlightScreen;
        }
    }

    /* compiled from: EditorVideoBrighten.kt */
    /* loaded from: classes11.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ String $reason;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(0);
            this.$reason = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "switchOnScreenBurn reason:" + this.$reason;
        }
    }

    public nw6(SurfaceView surfaceView, int i) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        this.f7803a = surfaceView;
        this.b = i;
        e eVar = new e(this);
        this.d = eVar;
        SurfaceHolder holder = surfaceView.getHolder();
        if (holder != null) {
            holder.addCallback(eVar);
        }
    }

    public static void a(IBrightenSession iBrightenSession, nw6 nw6, SurfaceControl surfaceControl) {
        Intrinsics.checkNotNullParameter(iBrightenSession, "$session");
        Intrinsics.checkNotNullParameter(nw6, "this$0");
        Intrinsics.checkNotNullParameter(surfaceControl, "$sfControl");
        iBrightenSession.K2(nw6.c(true));
        if (h01.c()) {
            iBrightenSession.E0().setExtendedRangeBrightness(surfaceControl, 1.0f, 4.9261084f);
        }
        iBrightenSession.Z();
        nw6.e = iBrightenSession;
    }

    /* JADX INFO: finally extract failed */
    public final void b() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Unit unit;
        Unit unit2;
        Unit unit3;
        if (this.e == null) {
            SurfaceView surfaceView = this.f7803a;
            Context applicationContext = surfaceView.getContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            Context applicationContext2 = applicationContext.getApplicationContext();
            if (applicationContext2 instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext2;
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
                try {
                    com.oplus.gallery.framework.abilities.hardware.f v5 = pba.v5();
                    if (v5 != null) {
                        xe2 a2 = v5.a(IScreen.BrightenScene.VIDEO_EDITOR_PAGE_ENTER);
                        SurfaceControl b2 = wx6.b(surfaceView);
                        if (b2 != null) {
                            a2.Y6(b2, new v4a(this, b2) { // from class: com.oplus.aiunit.vision.mw6
                                public final /* synthetic */ nw6 b;
                                public final /* synthetic */ SurfaceControl c;

                                {
                                    this.b = r2;
                                    this.c = r3;
                                }

                                @Override // com.oplus.aiunit.vision.v4a
                                public final void a(boolean z) {
                                    nw6.a(IBrightenSession.this, this.b, this.c);
                                }
                            });
                            unit3 = Unit.INSTANCE;
                        } else {
                            unit3 = null;
                        }
                        if (unit3 == null) {
                            kg8.s("EditorVideoBrighten", 3, null, a.INSTANCE, 4);
                        }
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        kg8.s("EditorVideoBrighten", 3, null, b.INSTANCE, 4);
                    }
                    Unit unit4 = Unit.INSTANCE;
                    AutoCloseableKt.closeFinally(pba, null);
                    unit2 = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AutoCloseableKt.closeFinally(pba, th);
                        throw th2;
                    }
                }
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                kg8.s("EditorVideoBrighten", 3, null, c.INSTANCE, 4);
            }
        }
    }

    public final EdrFlags c(boolean z) {
        boolean z2;
        boolean z3;
        int i = this.b;
        boolean z4 = true;
        if ((i & 4) == 4) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            if ((i & 2) == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                if ((i & 32) != 32) {
                    z4 = false;
                }
                if (!z4) {
                    return EdrFlags.DEFAULT_RENDERING_TYPE;
                }
            }
            if (z) {
                return EdrFlags.ENABLE_HDR_VISION_EDR_ANIMATED;
            }
            return EdrFlags.DISABLE_HDR_VISION_EDR_ANIMATED;
        } else if (z) {
            return EdrFlags.ENABLE_DOLBY_EDR_ANIMATED;
        } else {
            return EdrFlags.DISABLE_DOLBY_EDR_ANIMATED;
        }
    }

    public final void d(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "reason");
        kg8.c("EditorVideoBrighten", 3, new f(str, z));
        d dVar = this.c;
        if (z) {
            dVar.a();
        }
        dVar.d();
    }

    public final void e(String str) {
        Intrinsics.checkNotNullParameter(str, "reason");
        kg8.c("EditorVideoBrighten", 3, new g(str));
        this.c.e();
    }
}
