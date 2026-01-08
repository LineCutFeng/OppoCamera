package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Size;
import android.view.SurfaceControl;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewTreeObserver;
import com.oplus.aiunit.vision.vn6;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.ui.widget.ClipBoundTransitionView;
import com.oplus.gallery.foundation.util.multiprocess.TransBitmapBinder;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.preview.section.CropPosition;
import com.oplus.gallery.pictureeditorpage.frame.data.EditCacheType;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: HdrImageEditScene.kt */
@SourceDebugExtension({"SMAP\nHdrImageEditScene.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrImageEditScene.kt\ncom/oplus/gallery/pictureeditorpage/scene/HdrImageEditScene\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,593:1\n1#2:594\n*E\n"})
/* loaded from: classes10.dex */
public final class fq9 extends zr9 implements gia, ViewTreeObserver.OnWindowFocusChangeListener, BaseActivity.b {
    public final View g;
    public final cy8 h;
    public final PhotoEditorView i;
    public final BaseActivity j;
    public final vn6.g k;
    public boolean l = true;
    public final com.oplus.gallery.foundation.uikit.broadcast.bus.a m = new com.oplus.gallery.foundation.uikit.broadcast.bus.a(new nq9(this), new String[]{"homekey", "recentapps"});
    public final z3c n = new z3c(this, 1);
    public final Lazy o = LazyKt.lazy(kq9.INSTANCE);
    public final Lazy p = LazyKt.lazy(new jq9(this));
    public final dq9 q = new dq9(this);
    public final oq9 r = new oq9(this, bq4.g("image_screen_burn_in_warn_duration", 0));
    public final ca5 s;
    public xq9 t;
    public tp9 u;
    public boolean v;
    public final Lazy w;

    /* compiled from: HdrImageEditScene.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4241a;

        static {
            int[] iArr = new int[CropPosition.values().length];
            try {
                iArr[CropPosition.BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CropPosition.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CropPosition.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CropPosition.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f4241a = iArr;
        }
    }

    /* compiled from: HdrImageEditScene.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[editCancel] skip update gray image of transition , cause grayImage is null";
        }
    }

    /* compiled from: HdrImageEditScene.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[editCancel] skip update gray image of transition , cause hdrImageEntry is null";
        }
    }

    /* compiled from: HdrImageEditScene.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[editCancel] skip update gray image of transition , cause hdrImageEditorTransition is null";
        }
    }

    /* compiled from: HdrImageEditScene.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[handleEditComplete], ignore for edrParamsGetter is null.";
        }
    }

    /* compiled from: HdrImageEditScene.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[editComplete] skip update gray image of transition , cause grayImage is null";
        }
    }

    /* compiled from: HdrImageEditScene.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[editComplete] skip update gray image of transition , cause hdrImageEntry is null";
        }
    }

    /* compiled from: HdrImageEditScene.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[editComplete] skip update gray image of transition , cause hdrImageEditorTransition is null";
        }
    }

    /* compiled from: HdrImageEditScene.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<gr9> {
        final /* synthetic */ fq9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(fq9 fq9) {
            super(0);
            this.this$0 = fq9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final gr9 invoke() {
            return this.this$0.s();
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public fq9(android.view.View r3, com.oplus.aiunit.vision.cy8 r4, com.oplus.aiunit.vision.vn6 r5, com.oplus.gallery.photoeditor.base.PhotoEditorView r6, com.oplus.gallery.basebiz.uikit.activity.BaseActivity r7) {
        /*
            r2 = this;
            com.oplus.aiunit.vision.vn6$g r0 = r5.b
            java.lang.String r1 = "getTextureDrum(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.String r1 = "glRootView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            java.lang.String r1 = "gestureAnimator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            java.lang.String r1 = "adapter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            java.lang.String r1 = "photoEditorView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            java.lang.String r1 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            java.lang.String r1 = "textureDrum"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            com.oplus.aiunit.vision.eq9 r1 = new com.oplus.aiunit.vision.eq9
            r1.<init>(r0)
            r2.<init>(r1)
            r2.g = r3
            r2.h = r4
            r2.i = r6
            r2.j = r7
            r2.k = r0
            r6 = 1
            r2.l = r6
            com.oplus.gallery.foundation.uikit.broadcast.bus.a r7 = new com.oplus.gallery.foundation.uikit.broadcast.bus.a
            java.lang.String r0 = "homekey"
            java.lang.String r1 = "recentapps"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            com.oplus.aiunit.vision.nq9 r1 = new com.oplus.aiunit.vision.nq9
            r1.<init>(r2)
            r7.<init>(r1, r0)
            r2.m = r7
            com.oplus.aiunit.vision.z3c r7 = new com.oplus.aiunit.vision.z3c
            r7.<init>(r2, r6)
            r2.n = r7
            com.oplus.aiunit.vision.kq9 r6 = com.oplus.aiunit.vision.kq9.INSTANCE
            kotlin.Lazy r6 = kotlin.LazyKt.lazy(r6)
            r2.o = r6
            com.oplus.aiunit.vision.jq9 r6 = new com.oplus.aiunit.vision.jq9
            r6.<init>(r2)
            kotlin.Lazy r6 = kotlin.LazyKt.lazy(r6)
            r2.p = r6
            com.oplus.aiunit.vision.dq9 r6 = new com.oplus.aiunit.vision.dq9
            r6.<init>(r2)
            r2.q = r6
            r6 = 0
            java.lang.String r0 = "image_screen_burn_in_warn_duration"
            long r6 = com.oplus.aiunit.vision.bq4.g(r0, r6)
            com.oplus.aiunit.vision.oq9 r0 = new com.oplus.aiunit.vision.oq9
            r0.<init>(r2, r6)
            r2.r = r0
            com.oplus.aiunit.vision.ca5 r6 = new com.oplus.aiunit.vision.ca5
            com.oplus.aiunit.vision.hq9 r7 = new com.oplus.aiunit.vision.hq9
            r7.<init>(r3)
            com.oplus.aiunit.vision.iq9 r0 = new com.oplus.aiunit.vision.iq9
            r0.<init>(r3)
            r6.<init>(r7, r0, r4)
            r2.s = r6
            com.oplus.aiunit.vision.mq9 r3 = new com.oplus.aiunit.vision.mq9
            r3.<init>(r5, r2)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r3)
            r2.w = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fq9.<init>(android.view.View, com.oplus.aiunit.vision.cy8, com.oplus.aiunit.vision.vn6, com.oplus.gallery.photoeditor.base.PhotoEditorView, com.oplus.gallery.basebiz.uikit.activity.BaseActivity):void");
    }

    @Override // com.oplus.aiunit.vision.ys1, com.oplus.aiunit.vision.fia
    public final void a() {
        h16 h16;
        gr9 gr9;
        xq9 xq9 = this.t;
        if (xq9 == null) {
            kg8.H("HdrImageEditScene", 3, d.INSTANCE);
            return;
        }
        EditCacheType editCacheType = EditCacheType.HDR_IMAGE;
        HashMap<EditCacheType, h16> hashMap = this.k.c;
        if (hashMap == null) {
            h16 = null;
        } else {
            h16 = hashMap.get(editCacheType);
        }
        if (h16 instanceof gr9) {
            gr9 = (gr9) h16;
        } else {
            gr9 = null;
        }
        if (gr9 == null) {
            kg8.H("HdrImageEditScene", 3, c.INSTANCE);
            return;
        }
        up9 a2 = gr9.a();
        if (a2 == null) {
            kg8.H("HdrImageEditScene", 3, b.INSTANCE);
            return;
        }
        kg8.i("HdrImageEditorTransition", new yq9(xq9), 2);
        xq9.g = true;
        xq9.f(a2.f10921a);
        IHdrMetadataPack iHdrMetadataPack = a2.b;
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, TtmlNode.TAG_METADATA);
        IBrightenSession iBrightenSession = xq9.i;
        if (iBrightenSession == null) {
            kg8.u("HdrImageEditorTransition", null, cr9.INSTANCE, 2);
        } else {
            IBrightenSession.a.c(iBrightenSession, iHdrMetadataPack, null, 5);
        }
    }

    @Override // com.oplus.aiunit.vision.gia
    public final void b() {
        kg8.b("HdrImageEditScene", 3, "[onEnterTransitionFinish]" + this.t);
        xq9 xq9 = this.t;
        if (xq9 != null) {
            xq9.b();
        }
    }

    @Override // com.oplus.aiunit.vision.gia
    public final void c() {
        kg8.b("HdrImageEditScene", 3, "[onExitTransitionFinish]" + this.t);
        xq9 xq9 = this.t;
        if (xq9 != null) {
            kg8.i("HdrImageEditorTransition", rq9.INSTANCE, 2);
            IBrightenSession iBrightenSession = xq9.i;
            if (iBrightenSession != null) {
                iBrightenSession.reset();
            }
            IBrightenSession iBrightenSession2 = xq9.i;
            if (iBrightenSession2 != null) {
                iBrightenSession2.close();
            }
            xq9.i = null;
        }
    }

    @Override // com.oplus.aiunit.vision.ys1, com.oplus.aiunit.vision.fia
    public final <T extends zd6> void d(Class<T> cls) {
        boolean z;
        Intrinsics.checkNotNullParameter(cls, "fromState");
        boolean z2 = true;
        if (Intrinsics.areEqual(cls, kb6.class)) {
            z = true;
        } else {
            z = Intrinsics.areEqual(cls, fq6.class);
        }
        if (!z) {
            z2 = Intrinsics.areEqual(cls, di6.class);
        }
        if (z2) {
            gr9 s = s();
            if (s != null) {
                u(s);
                return;
            }
            return;
        }
        EditCacheType editCacheType = EditCacheType.HDR_IMAGE;
        vn6.g gVar = this.k;
        HashMap<EditCacheType, h16> hashMap = gVar.d;
        if (hashMap != null && hashMap.containsKey(editCacheType)) {
            gVar.d.put(editCacheType, null);
        }
    }

    @Override // com.oplus.aiunit.vision.zr9, com.oplus.aiunit.vision.ys1, com.oplus.aiunit.vision.fia
    public final void destroy() {
        kg8.b("HdrImageEditScene", 3, "destroy.");
        r();
        tp9 tp9 = this.u;
        if (tp9 != null) {
            PhotoEditorView photoEditorView = this.i;
            photoEditorView.b0.remove(tp9);
            photoEditorView.x = null;
        }
        super.destroy();
    }

    @Override // com.oplus.aiunit.vision.ys1, com.oplus.aiunit.vision.fia
    public final void e() {
        gr9 gr9;
        xq9 xq9 = this.t;
        if (xq9 == null) {
            kg8.H("HdrImageEditScene", 3, h.INSTANCE);
            return;
        }
        h16 c2 = this.k.c(EditCacheType.HDR_IMAGE);
        if (c2 instanceof gr9) {
            gr9 = (gr9) c2;
        } else {
            gr9 = null;
        }
        if (gr9 == null) {
            kg8.H("HdrImageEditScene", 3, g.INSTANCE);
            return;
        }
        up9 a2 = gr9.a();
        if (a2 == null) {
            kg8.H("HdrImageEditScene", 3, f.INSTANCE);
            return;
        }
        if (this.l) {
            kg8.i("HdrImageEditorTransition", new yq9(xq9), 2);
            xq9.g = true;
        } else {
            xq9.b();
        }
        xq9.f(a2.f10921a);
        IHdrMetadataPack iHdrMetadataPack = a2.b;
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, TtmlNode.TAG_METADATA);
        IBrightenSession iBrightenSession = xq9.i;
        if (iBrightenSession == null) {
            kg8.u("HdrImageEditorTransition", null, cr9.INSTANCE, 2);
        } else {
            IBrightenSession.a.c(iBrightenSession, iHdrMetadataPack, null, 5);
        }
        ca5 ca5 = this.s;
        if (ca5 == null) {
            kg8.c("HdrImageEditScene", 3, e.INSTANCE);
            return;
        }
        ux6 ux6 = new ux6(0);
        ux6.b = gr9.f;
        Size a3 = ca5.a();
        Intrinsics.checkNotNullParameter(a3, "<set-?>");
        ux6.f11012a = a3;
        ca5.b(ux6.c);
        ca5.d(ux6.d);
        ca5.c(ux6.e);
        cy8 cy8 = this.h;
        mc3 c3 = xq9.c();
        Rect rect = new Rect(0, 0, (int) cy8.b(), (int) cy8.a());
        c3.getClass();
        Intrinsics.checkNotNullParameter(rect, "rect");
        c3.d.set(rect);
        xq9.e(ux6);
    }

    @Override // com.oplus.aiunit.vision.gia
    public final void f(ClipBoundTransitionView clipBoundTransitionView, Size size) {
        Intrinsics.checkNotNullParameter(clipBoundTransitionView, "transitionView");
        Intrinsics.checkNotNullParameter(size, "size");
        kg8.b("HdrImageEditScene", 3, "createTransition. " + clipBoundTransitionView.getClass().getSimpleName() + ", " + size + ", " + this.b + ", " + this.e);
        gr9 s = s();
        if (s != null) {
            if (!s.d) {
                s = null;
            }
            if (s != null && s.a() != null) {
                Rect rect = new Rect();
                clipBoundTransitionView.getDestinationBound(rect);
                this.t = new xq9(clipBoundTransitionView, new gq9(this), size, rect, this.e);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ys1, com.oplus.aiunit.vision.fia
    public final void g(Bundle bundle) {
        h16 h16;
        gr9 gr9;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        EditCacheType editCacheType = EditCacheType.HDR_IMAGE;
        HashMap<EditCacheType, h16> hashMap = this.k.c;
        if (hashMap == null) {
            h16 = null;
        } else {
            h16 = hashMap.get(editCacheType);
        }
        if (h16 instanceof gr9) {
            gr9 = (gr9) h16;
        } else {
            gr9 = null;
        }
        if (gr9 == null) {
            kg8.l("HdrImageEditScene", 3, "[putResultExtras] skip , cause hdrImageEntry is null", null);
            return;
        }
        qlc qlc = this.d;
        if (qlc == null) {
            kg8.l("HdrImageEditScene", 3, "[putResultExtras] skip , cause mediaItem is null", null);
            return;
        }
        up9 a2 = gr9.a();
        if (a2 == null) {
            kg8.l("HdrImageEditScene", 3, "[putResultExtras] skip , cause hdrDrawable is null", null);
            return;
        }
        int z = qlc.z();
        TransBitmapBinder transBitmapBinder = new TransBitmapBinder(a2.f10921a);
        bundle.putInt(GalleryOpenProvider.COLUMN_MEDIA_ID, z);
        bundle.putBinder("brighten_gray_image", transBitmapBinder);
        bundle.putParcelable("brighten_metadata", a2.b);
    }

    @Override // com.oplus.aiunit.vision.ys1, com.oplus.aiunit.vision.fia
    public final <T extends zd6> void h(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cancelState");
        Intrinsics.checkNotNullParameter(cls, "cancelState");
        gr9 s = s();
        if (s != null) {
            u(s);
        }
    }

    @Override // com.oplus.aiunit.vision.ys1, com.oplus.aiunit.vision.fia
    public final boolean isActive() {
        if (s() != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.gia
    public final mc3 j() {
        kg8.b("HdrImageEditScene", 3, "getViewPosture. " + this.t);
        xq9 xq9 = this.t;
        if (xq9 != null) {
            return xq9.c();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.ys1, com.oplus.aiunit.vision.fia
    public final boolean k() {
        gr9 s = s();
        if (s != null) {
            return s.d;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.zr9
    public final void l() {
        if (this.u != null || this.c == null) {
            kg8.l("HdrImageEditScene", 3, "[initLocalHdrController]skip init controller , hdrImageController : " + this.u + ", initialHdrEntry : " + this.c, null);
            return;
        }
        super.l();
        tp9 tp9 = new tp9(new i(this));
        this.u = tp9;
        PhotoEditorView photoEditorView = this.i;
        photoEditorView.b0.add(tp9);
        photoEditorView.x = this.u;
    }

    @Override // com.oplus.aiunit.vision.zr9
    public final void n() {
        if (this.u != null) {
            kg8.b("HdrImageEditScene", 3, "registerObserver");
            BaseActivity baseActivity = null;
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new lq9(this, null), 2, null);
            View view = this.g;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnWindowFocusChangeListener(this);
            }
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.m.a(context);
            Context context2 = view.getContext();
            if (context2 instanceof BaseActivity) {
                baseActivity = (BaseActivity) context2;
            }
            if (baseActivity != null) {
                baseActivity.L(this);
            }
            bq4.j("local_hdr_switch", this.n);
        }
    }

    @Override // com.oplus.aiunit.vision.zr9
    public final void o() {
        boolean z;
        if (this.u != null) {
            kg8.b("HdrImageEditScene", 3, "unregisterObserver");
            BaseActivity baseActivity = null;
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new pq9(this, null), 2, null);
            View view = this.g;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null) {
                if (!view.isAttachedToWindow() || !viewTreeObserver.isAlive()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    viewTreeObserver = null;
                }
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnWindowFocusChangeListener(this);
                }
            }
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.m.b(context);
            Context context2 = view.getContext();
            if (context2 instanceof BaseActivity) {
                baseActivity = (BaseActivity) context2;
            }
            if (baseActivity != null) {
                baseActivity.c0(this);
            }
            bq4.k("local_hdr_switch", this.n);
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        al2.b(ddo.a("onWindowFocusChanged ", z, ", "), this.v, "HdrImageEditScene", 3);
        if (z) {
            kg8.w("HdrImageEditScene", 3, "Renderer, onWindowFocusChanged should enable edr for recent apps or menu key pressed.");
            if (this.v) {
                this.v = false;
                p(true);
                xq9 xq9 = this.t;
                if (xq9 != null) {
                    xq9.b();
                }
            }
        }
    }

    public final void p(boolean z) {
        SurfaceView surfaceView;
        SurfaceControl b2;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        com.oplus.gallery.framework.abilities.hardware.f v5;
        gr9 s = s();
        if (s != null) {
            s.e = false;
        }
        tp9 tp9 = this.u;
        if (tp9 != null) {
            View view = this.g;
            Intrinsics.checkNotNullParameter(view, "view");
            cy8 cy8 = this.h;
            Intrinsics.checkNotNullParameter(cy8, IndexProtocol.CONFIG_DISPLAY);
            SurfaceControl surfaceControl = tp9.b;
            if (surfaceControl == null || !Intrinsics.areEqual(surfaceControl, wx6.b(view))) {
                tp9.j = view;
                if (view instanceof SurfaceView) {
                    surfaceView = (SurfaceView) view;
                } else {
                    surfaceView = null;
                }
                if (surfaceView == null || (b2 = wx6.b(surfaceView)) == null) {
                    kg8.u("HdrImageController", null, np9.INSTANCE, 2);
                } else {
                    tp9.b = b2;
                    SurfaceView surfaceView2 = (SurfaceView) view;
                    tp9.c = surfaceView2.getRootSurfaceControl();
                    Context context = surfaceView2.getContext();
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
                    tp9.i = (pba) autoCloseable;
                    kg8.i("HdrImageController", new op9(tp9), 2);
                    tp9.d = new ca5(new Function1<Rect, Unit>(view) { // from class: com.oplus.aiunit.vision.pp9
                        /* Return type fixed from 'java.lang.Object' to match base method */
                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Rect rect) {
                            invoke(rect);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Rect rect) {
                            ((View) this.receiver).getLocalVisibleRect(rect);
                        }
                    }, new Function1<int[], Unit>(tp9) { // from class: com.oplus.aiunit.vision.qp9
                        /* Return type fixed from 'java.lang.Object' to match base method */
                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(int[] iArr) {
                            invoke(iArr);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(int[] iArr) {
                            Intrinsics.checkNotNullParameter(iArr, "p0");
                            ((tp9) this.receiver).getClass();
                            for (IndexedValue<Integer> indexedValue : ArraysKt.withIndex(iArr)) {
                                iArr[indexedValue.getIndex()] = 0;
                            }
                        }
                    }, cy8);
                    kg8.e("HdrImageController", "[createBrightenSession] surfaceControl:" + tp9.b + ' ', null);
                    SurfaceControl surfaceControl2 = tp9.b;
                    if (surfaceControl2 == null) {
                        kg8.K("HdrImageController", "[createBrightenSession] failed for surfaceControl is null.", null);
                    } else {
                        pba pba = tp9.i;
                        if (!(pba == null || (v5 = pba.v5()) == null)) {
                            xe2 a2 = v5.a(IScreen.BrightenScene.PICTURE_EDITOR_PAGE_HDR);
                            a2.Y6(surfaceControl2, new v4a(tp9) { // from class: com.oplus.aiunit.vision.kp9
                                public final /* synthetic */ tp9 b;

                                {
                                    this.b = r2;
                                }

                                @Override // com.oplus.aiunit.vision.v4a
                                public final void a(boolean z2) {
                                    IBrightenSession iBrightenSession = IBrightenSession.this;
                                    Intrinsics.checkNotNullParameter(iBrightenSession, "$this_apply");
                                    tp9 tp92 = this.b;
                                    Intrinsics.checkNotNullParameter(tp92, "this$0");
                                    kg8.e("HdrImageController", "[createBrightenSession] open session " + iBrightenSession + " successfully.", null);
                                    tp92.e = iBrightenSession;
                                    SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                                    tp92.g(transaction);
                                    tp92.h(transaction);
                                    tp92.f(transaction);
                                }
                            });
                        }
                    }
                    tp9.e(tp9, false, z, 1);
                }
            } else {
                kg8.i("HdrImageController", mp9.INSTANCE, 2);
            }
        }
        xq9 xq9 = this.t;
        if (xq9 != null) {
            xq9.a();
        }
        this.r.e();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity.b
    public final void q(BaseActivity.InteractionType interactionType) {
        Intrinsics.checkNotNullParameter(interactionType, "type");
        if (interactionType == BaseActivity.InteractionType.TOUCH) {
            this.g.postDelayed(new zy2(this, 4), 198);
        }
    }

    public final void r() {
        this.r.d();
        tp9 tp9 = this.u;
        if (tp9 != null) {
            if (tp9.b == null) {
                kg8.i("HdrImageController", rp9.INSTANCE, 2);
            } else {
                kg8.i("HdrImageController", new sp9(tp9), 2);
                tp9.d(false);
                kg8.i("HdrImageController", lp9.INSTANCE, 2);
                IBrightenSession iBrightenSession = tp9.e;
                if (iBrightenSession != null) {
                    iBrightenSession.reset();
                }
                IBrightenSession iBrightenSession2 = tp9.e;
                if (iBrightenSession2 != null) {
                    iBrightenSession2.close();
                }
                tp9.e = null;
                tp9.b = null;
                tp9.f = null;
                tp9.g = null;
                tp9.d = null;
            }
        }
        xq9 xq9 = this.t;
        if (xq9 != null) {
            kg8.i("HdrImageEditorTransition", rq9.INSTANCE, 2);
            IBrightenSession iBrightenSession3 = xq9.i;
            if (iBrightenSession3 != null) {
                iBrightenSession3.reset();
            }
            IBrightenSession iBrightenSession4 = xq9.i;
            if (iBrightenSession4 != null) {
                iBrightenSession4.close();
            }
            xq9.i = null;
            mc3 c2 = xq9.c();
            c2.getClass();
            qq9 qq9 = xq9.h;
            Intrinsics.checkNotNullParameter(qq9, "listener");
            if (!c2.b.remove(qq9)) {
                kg8.o("ClipBoundViewPosture", "Failed when remove listener.", null);
            }
        }
    }

    public final gr9 s() {
        h16 h16;
        gr9 gr9;
        boolean z = this.i.H;
        EditCacheType editCacheType = EditCacheType.HDR_IMAGE;
        vn6.g gVar = this.k;
        if (z) {
            HashMap<EditCacheType, h16> hashMap = gVar.c;
            if (hashMap == null) {
                h16 = null;
            } else {
                h16 = hashMap.get(editCacheType);
            }
        } else {
            h16 = gVar.c(editCacheType);
        }
        if (h16 instanceof gr9) {
            gr9 = (gr9) h16;
        } else {
            gr9 = null;
        }
        if (gr9 == null) {
            return null;
        }
        if (!this.b) {
            gr9.d = false;
        }
        return gr9;
    }

    @Override // com.oplus.aiunit.vision.ys1, com.oplus.aiunit.vision.fia
    public final void start() {
        kg8.b("HdrImageEditScene", 3, "start. " + this.u);
        if (this.u == null) {
            l();
            Unit unit = Unit.INSTANCE;
        }
        p(false);
    }

    @Override // com.oplus.aiunit.vision.ys1, com.oplus.aiunit.vision.fia
    public final void stop() {
        this.v = true;
        r();
    }

    public final boolean t() {
        isn isn;
        WatermarkPattern watermarkPattern;
        boolean z;
        jsn jsn;
        t90 t90;
        jsn jsn2;
        nwn nwn;
        vn6.g gVar = this.k;
        sua sua = gVar.f11340a;
        isn isn2 = null;
        if (sua instanceof isn) {
            isn = (isn) sua;
        } else {
            isn = null;
        }
        if (isn == null || (jsn2 = isn.e) == null || (nwn = jsn2.b) == null) {
            watermarkPattern = null;
        } else {
            watermarkPattern = nwn.f7819a;
        }
        if (ssn.b(watermarkPattern)) {
            return true;
        }
        sua sua2 = gVar.f11340a;
        if (sua2 instanceof isn) {
            isn2 = (isn) sua2;
        }
        if (isn2 == null || (jsn = isn2.e) == null || (t90 = jsn.j) == null || !t90.d()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        return false;
    }

    public final void u(gr9 gr9) {
        al2.b(new StringBuilder("[swapToFullDrawable], "), this.b, "HdrImageEditScene", 3);
        gr9.c = false;
        gr9.d = this.b;
    }
}
