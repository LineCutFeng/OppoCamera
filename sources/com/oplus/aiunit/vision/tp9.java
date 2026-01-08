package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.AttachedSurfaceControl;
import android.view.SurfaceControl;
import android.view.View;
import com.oplus.aiunit.vision.fq9;
import com.oplus.aiunit.vision.px6;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HdrImageController.kt */
@SourceDebugExtension({"SMAP\nHdrImageController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrImageController.kt\ncom/oplus/gallery/pictureeditorpage/hdrimage/HdrImageController\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,293:1\n29#2:294\n81#3:295\n*S KotlinDebug\n*F\n+ 1 HdrImageController.kt\ncom/oplus/gallery/pictureeditorpage/hdrimage/HdrImageController\n*L\n92#1:294\n92#1:295\n*E\n"})
/* loaded from: classes10.dex */
public final class tp9 implements PhotoEditorView.g, PhotoEditorView.e {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<gr9> f10453a;
    public SurfaceControl b;
    public AttachedSurfaceControl c;
    public ca5 d;
    public IBrightenSession e;
    public Bitmap f;
    public IHdrMetadataPack g;
    public ux6 h = new ux6(0);
    public pba i;
    public View j;

    /* compiled from: HdrImageController.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;
        final /* synthetic */ tp9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, tp9 tp9) {
            super(0);
            this.$it = z;
            this.this$0 = tp9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateEdrParams] result " + this.$it + " , params : " + this.this$0.h;
        }
    }

    /* compiled from: HdrImageController.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;
        final /* synthetic */ Bitmap $maskImage;
        final /* synthetic */ Bitmap $sharedImage;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bitmap bitmap, Bitmap bitmap2, boolean z) {
            super(0);
            this.$maskImage = bitmap;
            this.$sharedImage = bitmap2;
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMask] maskImage:" + this.$maskImage + ", shareImage:" + this.$sharedImage + " result " + this.$it;
        }
    }

    /* compiled from: HdrImageController.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMask], ignore for mask image is null.";
        }
    }

    /* compiled from: HdrImageController.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMask], ignore for session is null.";
        }
    }

    /* compiled from: HdrImageController.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z) {
            super(0);
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMetadata] result " + this.$it;
        }
    }

    /* compiled from: HdrImageController.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateLocalHdrMetadata], ignore for metadata is null.";
        }
    }

    /* compiled from: HdrImageController.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMetadata], ignore for session is null.";
        }
    }

    public tp9(fq9.i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "hdrImageEntryGetter");
        this.f10453a = iVar;
    }

    public static void e(tp9 tp9, boolean z, boolean z2, int i) {
        up9 a2;
        EdrFlags edrFlags;
        boolean z3 = false;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        gr9 invoke = tp9.f10453a.invoke();
        Unit unit = null;
        if (invoke != null) {
            StringBuilder sb = new StringBuilder("invalidate. enable: ");
            sb.append(invoke.d);
            sb.append(", inWarn: ");
            k3c.a(sb, invoke.e, "HdrImageController", null);
            if (invoke.d && !invoke.e) {
                z3 = true;
            }
            if (!z3) {
                invoke = null;
            }
            if (!(invoke == null || (a2 = invoke.a()) == null)) {
                IBrightenSession iBrightenSession = tp9.e;
                if (iBrightenSession != null) {
                    if (z2) {
                        edrFlags = EdrFlags.ENABLE_HDR_IMAGE_ANIMATED;
                    } else {
                        edrFlags = EdrFlags.ENABLE_HDR_IMAGE;
                    }
                    iBrightenSession.K2(edrFlags);
                }
                SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                Bitmap bitmap = tp9.f;
                Bitmap bitmap2 = a2.f10921a;
                if (!Intrinsics.areEqual(bitmap2, bitmap) || z) {
                    tp9.f = bitmap2;
                    tp9.g(transaction);
                }
                IHdrMetadataPack iHdrMetadataPack = tp9.g;
                IHdrMetadataPack iHdrMetadataPack2 = a2.b;
                if (iHdrMetadataPack2 != iHdrMetadataPack) {
                    tp9.g = iHdrMetadataPack2;
                    tp9.h(transaction);
                }
                tp9.f(transaction);
                unit = Unit.INSTANCE;
            }
        }
        if (unit == null) {
            tp9.d(z2);
        }
    }

    @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.e
    public final void a() {
        e(this, false, false, 3);
    }

    public final void d(boolean z) {
        EdrFlags edrFlags;
        IBrightenSession iBrightenSession = this.e;
        if (iBrightenSession != null) {
            if (z) {
                edrFlags = EdrFlags.DISABLE_HDR_IMAGE_ANIMATED;
            } else {
                edrFlags = EdrFlags.DISABLE_HDR_IMAGE;
            }
            iBrightenSession.K2(edrFlags);
            this.h.b();
            IBrightenSession iBrightenSession2 = this.e;
            if (iBrightenSession2 != null) {
                IBrightenSession.a.a(iBrightenSession2, this.h, null, 6);
            }
        }
    }

    public final void f(SurfaceControl.Transaction transaction) {
        ca5 ca5;
        IBrightenSession iBrightenSession = this.e;
        if (iBrightenSession != null && (ca5 = this.d) != null) {
            int i = 0;
            ux6 ux6 = new ux6(0);
            gr9 invoke = this.f10453a.invoke();
            if (invoke != null) {
                i = invoke.f;
            }
            ux6.b = i;
            Size a2 = ca5.a();
            Intrinsics.checkNotNullParameter(a2, "<set-?>");
            ux6.f11012a = a2;
            ca5.b(ux6.c);
            ca5.d(ux6.d);
            ca5.c(ux6.e);
            if (!Intrinsics.areEqual(this.h, ux6)) {
                this.h = ux6;
                kg8.i("HdrImageController", new a(iBrightenSession.Z3(ux6, transaction, px6.c.f8729a), this), 2);
            }
        }
    }

    public final void g(SurfaceControl.Transaction transaction) {
        Bitmap bitmap;
        IBrightenSession iBrightenSession = this.e;
        if (iBrightenSession == null) {
            kg8.i("HdrImageController", d.INSTANCE, 2);
            return;
        }
        Bitmap bitmap2 = this.f;
        if (bitmap2 != null) {
            bitmap = bitmap2.copy(a42.f(bitmap2), true);
        } else {
            bitmap = null;
        }
        if (bitmap == null) {
            kg8.i("HdrImageController", c.INSTANCE, 2);
            return;
        }
        Bitmap asShared = bitmap.asShared();
        Intrinsics.checkNotNullExpressionValue(asShared, "asShared(...)");
        kg8.i("HdrImageController", new b(bitmap, asShared, iBrightenSession.O7(transaction, asShared, px6.d.f8730a)), 2);
    }

    public final void h(SurfaceControl.Transaction transaction) {
        IBrightenSession iBrightenSession = this.e;
        if (iBrightenSession == null) {
            kg8.i("HdrImageController", g.INSTANCE, 2);
            return;
        }
        IHdrMetadataPack iHdrMetadataPack = this.g;
        if (iHdrMetadataPack == null) {
            kg8.i("HdrImageController", f.INSTANCE, 2);
        } else {
            kg8.i("HdrImageController", new e(iBrightenSession.H3(transaction, iHdrMetadataPack, px6.d.f8730a)), 2);
        }
    }

    @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.g
    public final void c() {
    }

    @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.e
    public final void b(Matrix matrix) {
    }
}
