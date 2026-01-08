package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.ArrayMap;
import android.util.Size;
import android.view.SurfaceControl;
import android.view.View;
import androidx.graphics.surface.SurfaceControlCompat;
import com.oplus.aiunit.vision.es9;
import com.oplus.aiunit.vision.seb;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.codec.drawable.HdrImageType;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DualImageHdrMode.kt */
/* loaded from: classes10.dex */
public final class ey5 implements jna {

    /* renamed from: a  reason: collision with root package name */
    public final es9.b f3892a;
    public final WeakReference<View> b;
    public final WeakReference<BaseActivity> c;
    public ux6 d;
    public rba e;
    public final Lazy f;
    public IBrightenSession g;
    public SurfaceControlCompat h;
    public boolean i;
    public boolean j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;

    /* compiled from: DualImageHdrMode.kt */
    @SourceDebugExtension({"SMAP\nDualImageHdrMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DualImageHdrMode.kt\ncom/oplus/gallery/photoeditor/renderer/brighten/DualImageHdrMode$GainEdrParamsGetter\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,478:1\n344#2,3:479\n*S KotlinDebug\n*F\n+ 1 DualImageHdrMode.kt\ncom/oplus/gallery/photoeditor/renderer/brighten/DualImageHdrMode$GainEdrParamsGetter\n*L\n467#1:479,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final eri f3893a;
        public final View b;

        public a(eri eri, View view) {
            Intrinsics.checkNotNullParameter(eri, "renderArgs");
            Intrinsics.checkNotNullParameter(view, "view");
            this.f3893a = eri;
            this.b = view;
        }

        public final Size a() {
            seb.a aVar = seb.d;
            ArrayMap<String, pkd> arrayMap = pkd.c;
            Size size = (Size) this.f3893a.b(aVar.a(pkd.e, "contentSize"));
            if (size == null) {
                return new Size(0, 0);
            }
            return size;
        }

        public final void b(int[] iArr) {
            Intrinsics.checkNotNullParameter(iArr, "outLocation");
            this.b.getLocationInWindow(iArr);
        }

        public final void c(xgc xgc) {
            Intrinsics.checkNotNullParameter(xgc, "matrix");
            float[] fArr = (float[]) this.f3893a.b(seb.d.a(pkd.e, "contentMatrix"));
            if (fArr != null) {
                System.arraycopy(fArr, 0, xgc.b, 0, 16);
            }
        }

        public final void d(Rect rect) {
            Intrinsics.checkNotNullParameter(rect, "rect");
            seb.a aVar = seb.d;
            ArrayMap<String, pkd> arrayMap = pkd.c;
            RectF rectF = (RectF) this.f3893a.b(aVar.a(pkd.e, "fullVisibleRect"));
            if (rectF != null) {
                Rect rect2 = new Rect();
                rectF.roundOut(rect2);
                rect.set(rect2);
            }
        }
    }

    /* compiled from: DualImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ eri $renderArgs;
        final /* synthetic */ ey5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(eri eri, ey5 ey5) {
            super(0);
            this.$renderArgs = eri;
            this.this$0 = ey5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            IHdrMetadataPack metadata;
            eri eri = this.$renderArgs;
            seb.a aVar = seb.d;
            ArrayMap<String, pkd> arrayMap = pkd.c;
            pkd pkd = pkd.e;
            rba rba = (rba) eri.b(aVar.a(pkd, "hdrDrawable"));
            HdrImageType hdrType = (rba == null || (metadata = rba.getMetadata()) == null) ? null : metadata.getHdrType();
            boolean z = true;
            boolean z2 = (((Boolean) this.this$0.l.getValue()).booleanValue() && hdrType == HdrImageType.LHDR) || (((Boolean) this.this$0.m.getValue()).booleanValue() && hdrType == HdrImageType.UHDR);
            if (!((Boolean) this.this$0.k.getValue()).booleanValue() || !z2 || ((Number) this.$renderArgs.m(aVar.a(pkd, "mixRatio"))).floatValue() <= 0.5f) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: DualImageHdrMode.kt */
    @SourceDebugExtension({"SMAP\nDualImageHdrMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DualImageHdrMode.kt\ncom/oplus/gallery/photoeditor/renderer/brighten/DualImageHdrMode$hardwareAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,478:1\n29#2:479\n81#3:480\n*S KotlinDebug\n*F\n+ 1 DualImageHdrMode.kt\ncom/oplus/gallery/photoeditor/renderer/brighten/DualImageHdrMode$hardwareAbility$2\n*L\n99#1:479\n99#1:480\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<pba> {
        final /* synthetic */ ey5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ey5 ey5) {
            super(0);
            this.this$0 = ey5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final pba invoke() {
            BaseActivity baseActivity = this.this$0.c.get();
            AutoCloseable autoCloseable = null;
            if (baseActivity == null) {
                return null;
            }
            Context applicationContext = baseActivity.getApplicationContext();
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(pba.class);
            }
            return (pba) autoCloseable;
        }
    }

    /* compiled from: DualImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.d("local_hdr_switch_read", false, false));
        }
    }

    /* compiled from: DualImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_local_hdr_edit", false, 6));
        }
    }

    /* compiled from: DualImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_uhdr_edit", false, 6));
        }
    }

    public ey5(View view, es9.b bVar) {
        BaseActivity baseActivity;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bVar, "invalidateConfig");
        this.f3892a = bVar;
        this.b = new WeakReference<>(view);
        Context context = view.getContext();
        if (context instanceof BaseActivity) {
            baseActivity = (BaseActivity) context;
        } else {
            baseActivity = null;
        }
        this.c = new WeakReference<>(baseActivity);
        this.d = new ux6(0);
        this.f = LazyKt.lazy(new c(this));
        this.k = LazyKt.lazy(d.INSTANCE);
        this.l = LazyKt.lazy(e.INSTANCE);
        this.m = LazyKt.lazy(f.INSTANCE);
    }

    public static final void g(ey5 ey5, rba rba) {
        boolean areEqual = Intrinsics.areEqual(ey5.e, rba);
        es9.b bVar = ey5.f3892a;
        if (!areEqual || bVar.f3828a) {
            kg8.c("DualImageHdrMode", 3, my5.INSTANCE);
            ey5.e = rba;
            boolean z = bVar.b;
            boolean z2 = bVar.c;
            bVar.f3828a = true;
            bVar.b = z;
            bVar.c = z2;
        }
    }

    public static final void h(eri eri, ey5 ey5) {
        ey5.getClass();
        ux6 ux6 = new ux6(0);
        View view = ey5.b.get();
        if (view != null) {
            a aVar = new a(eri, view);
            Size a2 = aVar.a();
            Intrinsics.checkNotNullParameter(a2, "<set-?>");
            ux6.f11012a = a2;
            aVar.d(ux6.d);
            aVar.b(ux6.c);
            aVar.c(ux6.e);
            if (!Intrinsics.areEqual(ey5.d, ux6)) {
                ey5.d = ux6;
                es9.b bVar = ey5.f3892a;
                boolean z = bVar.f3828a;
                boolean z2 = bVar.c;
                bVar.f3828a = z;
                bVar.b = true;
                bVar.c = z2;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jna
    public final boolean a(eri eri) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        return ((Boolean) qi8.b("DualImageHdrMode.checkHandle", new b(eri, this))).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.tba
    public final void b() {
        es9.b bVar = this.f3892a;
        boolean z = bVar.c;
        bVar.c = false;
        qi8.b("DualImageHdrMode.enableHdrEffect", new jy5(this, z));
    }

    @Override // com.oplus.aiunit.vision.jna
    public final void c(eri eri, SurfaceControlCompat.Transaction transaction, SurfaceControlCompat surfaceControlCompat) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNullParameter(surfaceControlCompat, "surfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        qi8.b("DualImageHdrMode.unrender", new ny5(this, eri, transaction, surfaceControlCompat));
    }

    @Override // com.oplus.aiunit.vision.jna
    public final void d(boolean z) {
        this.j = z;
    }

    @Override // com.oplus.aiunit.vision.tba
    public final void e(eri eri, SurfaceControlCompat.Transaction transaction, SurfaceControlCompat surfaceControlCompat) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNullParameter(surfaceControlCompat, "surfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        qi8.b("DualImageHdrMode.render", new ly5(this, surfaceControlCompat, eri, transaction));
    }

    @Override // com.oplus.aiunit.vision.tba
    public final void f() {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        qi8.b("DualImageHdrMode.disableHdrEffect", new iy5(this, true));
        qi8.b("DualImageHdrMode.updateEdrParams", new oy5(this, transaction));
        kg8.c("DualImageHdrMode", 3, fy5.INSTANCE);
        IBrightenSession iBrightenSession = this.g;
        if (iBrightenSession != null) {
            iBrightenSession.reset();
        }
        IBrightenSession iBrightenSession2 = this.g;
        if (iBrightenSession2 != null) {
            iBrightenSession2.close();
        }
        this.g = null;
    }

    public final String toString() {
        return "DualImageHdrMode";
    }
}
