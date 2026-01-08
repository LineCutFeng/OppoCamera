package com.oplus.gallery.photo_page.ui.section.brighten;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.Size;
import android.view.AttachedSurfaceControl;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.c31;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.d41;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.e8f;
import com.oplus.aiunit.vision.f8f;
import com.oplus.aiunit.vision.g8f;
import com.oplus.aiunit.vision.h8f;
import com.oplus.aiunit.vision.i8f;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.j8f;
import com.oplus.aiunit.vision.jj5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kkk;
import com.oplus.aiunit.vision.kkl;
import com.oplus.aiunit.vision.lpg;
import com.oplus.aiunit.vision.n8f;
import com.oplus.aiunit.vision.o8f;
import com.oplus.aiunit.vision.oha;
import com.oplus.aiunit.vision.p8f;
import com.oplus.aiunit.vision.pba;
import com.oplus.aiunit.vision.pha;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.q8f;
import com.oplus.aiunit.vision.qch;
import com.oplus.aiunit.vision.qda;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.r8f;
import com.oplus.aiunit.vision.rba;
import com.oplus.aiunit.vision.skh;
import com.oplus.aiunit.vision.t0d;
import com.oplus.aiunit.vision.tha;
import com.oplus.aiunit.vision.ux6;
import com.oplus.aiunit.vision.v4a;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.w8k;
import com.oplus.aiunit.vision.wrf;
import com.oplus.aiunit.vision.wx6;
import com.oplus.aiunit.vision.xe2;
import com.oplus.aiunit.vision.xgc;
import com.oplus.aiunit.vision.xv5;
import com.oplus.aiunit.vision.zv5;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSectionMode;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photopager.d;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/brighten/PhotoBrightenSectionCompatLHDR;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", "Lcom/oplus/gallery/photopager/d$d;", "Lcom/oplus/gallery/framework/abilities/hardware/screen/hdr/a;", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", com.baidu.mapauto.auth.net.a.b, "b", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoBrightenSectionCompatLHDR.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoBrightenSectionCompatLHDR.kt\ncom/oplus/gallery/photo_page/ui/section/brighten/PhotoBrightenSectionCompatLHDR\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 6 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1481:1\n127#2:1482\n1#3:1483\n29#4:1484\n81#5:1485\n84#6:1486\n*S KotlinDebug\n*F\n+ 1 PhotoBrightenSectionCompatLHDR.kt\ncom/oplus/gallery/photo_page/ui/section/brighten/PhotoBrightenSectionCompatLHDR\n*L\n110#1:1482\n489#1:1484\n489#1:1485\n676#1:1486\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoBrightenSectionCompatLHDR extends AbstractPhotoSection implements d.AbstractC0976d, com.oplus.gallery.framework.abilities.hardware.screen.hdr.a, ViewTreeObserver.OnScrollChangedListener {
    public static final COUIOutEaseInterpolator H = new COUIOutEaseInterpolator();
    public a A;
    public Rect B;
    public View d;
    public pba e;
    public SurfaceControl f;
    public IBrightenSession g;
    public b k;
    public b l;
    public boolean m;
    public int n;
    public BrightenCompareComponent o;
    public CTAHelper.b u;
    public final Lazy h = LazyKt.lazy(g.INSTANCE);
    public final Lazy i = LazyKt.lazy(new s(this));
    public IBrightenSession.ChannelState j = IBrightenSession.ChannelState.INITIAL;
    public qch p = D().U().h.getValue();
    public final Lazy q = LazyKt.lazy(u.INSTANCE);
    public boolean r = true;
    public final h s = new h(this);
    public final Lazy t = LazyKt.lazy(new g0(this));
    public Boolean v = Boolean.FALSE;
    public final kkk w = new kkk(this, 1);
    public final Lazy x = LazyKt.lazy(new f(this));
    public final Lazy y = LazyKt.lazy(t.INSTANCE);
    public PhotoPagerSectionMode z = PhotoPagerSectionMode.SINGLE;
    public final w C = new w(this);
    public final f0 D = new f0(this);
    public final Lazy E = LazyKt.lazy(new e(this));
    public final Lazy F = LazyKt.lazy(new d(this));
    public final e8f G = new e8f(this);

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        @JvmStatic
        public static void a(PhotoPagerSection.f fVar, xgc xgc) {
            Intrinsics.checkNotNullParameter(fVar, "<this>");
            if (xgc == null) {
                xgc = xgc.c();
            }
            xgc.reset();
            xgc.X(fVar.e, fVar.f);
            xgc.s(fVar.c, fVar.d);
            xgc.n(fVar.g);
            Intrinsics.checkNotNullExpressionValue(xgc, "apply(...)");
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class b implements rba {

        /* renamed from: a  reason: collision with root package name */
        public final int f14327a;
        public final Bitmap b;
        public final IHdrMetadataPack c;

        public b(int i, Bitmap bitmap, IHdrMetadataPack iHdrMetadataPack) {
            Intrinsics.checkNotNullParameter(bitmap, "grayImage");
            Intrinsics.checkNotNullParameter(iHdrMetadataPack, TtmlNode.TAG_METADATA);
            this.f14327a = i;
            this.b = bitmap;
            this.c = iHdrMetadataPack;
        }

        @Override // com.oplus.aiunit.vision.rba
        public final Bitmap f() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.rba
        public final IHdrMetadataPack getMetadata() {
            return this.c;
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class b0 extends Lambda implements Function0<String> {
        final /* synthetic */ String $reason;
        final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(String str, PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
            super(0);
            this.$reason = str;
            this.this$0 = photoBrightenSectionCompatLHDR;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[openHdrImageSessionIfNecessary] reason=" + this.$reason + " Session " + this.this$0.g + " already existed";
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14328a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[DisableBrightenScene.values().length];
            try {
                iArr[DisableBrightenScene.PERMISSION_DIALOG_SHOWING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DisableBrightenScene.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14328a = iArr;
            int[] iArr2 = new int[IBrightenSession.ChannelState.values().length];
            try {
                iArr2[IBrightenSession.ChannelState.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[IBrightenSession.ChannelState.THUMBNAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[IBrightenSession.ChannelState.INVALIDATING.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            b = iArr2;
            int[] iArr3 = new int[PhotoPagerSectionMode.values().length];
            try {
                iArr3[PhotoPagerSectionMode.SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[PhotoPagerSectionMode.MULTIPLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            c = iArr3;
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class c0 extends Lambda implements Function0<String> {
        final /* synthetic */ String $reason;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c0(String str) {
            super(0);
            this.$reason = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("[openHdrImageSessionIfNecessary] reason="), this.$reason, " Skip open session");
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Flow<? extends jj5>> {
        final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

        /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function2<jj5, jj5, Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(2);
            }

            public final Boolean invoke(jj5 jj5, jj5 jj52) {
                boolean z;
                PhotoItemViewData photoItemViewData;
                PhotoItemViewData photoItemViewData2;
                PhotoItemViewData photoItemViewData3;
                PhotoItemViewData photoItemViewData4;
                String str = null;
                if (Intrinsics.areEqual((jj52 == null || (photoItemViewData4 = jj52.b) == null) ? null : Integer.valueOf(photoItemViewData4.b), (jj52 == null || (photoItemViewData3 = jj52.f5920a) == null) ? null : Integer.valueOf(photoItemViewData3.b))) {
                    String str2 = (jj52 == null || (photoItemViewData2 = jj52.b) == null) ? null : photoItemViewData2.c;
                    if (!(jj52 == null || (photoItemViewData = jj52.f5920a) == null)) {
                        str = photoItemViewData.c;
                    }
                    if (Intrinsics.areEqual(str2, str)) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
            super(0);
            this.this$0 = photoBrightenSectionCompatLHDR;
        }

        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends jj5> invoke() {
            return FlowKt.distinctUntilChanged(e7j.c(PhotoBrightenSectionCompatLHDR.c0(this.this$0).H()), a.INSTANCE);
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class d0 extends Lambda implements Function0<String> {
        final /* synthetic */ String $reason;
        final /* synthetic */ IBrightenSession $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d0(String str, IBrightenSession iBrightenSession) {
            super(0);
            this.$reason = str;
            this.$this_apply = iBrightenSession;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<openHdrImageSessionIfNecessary>. reason=" + this.$reason + " Session " + this.$this_apply + " open successful. has add FocusSlotTransformUpdated!";
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Flow<? extends jj5>> {
        final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

        /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function2<jj5, jj5, Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(2);
            }

            public final Boolean invoke(jj5 jj5, jj5 jj52) {
                boolean z;
                PhotoItemViewData photoItemViewData;
                PhotoItemViewData photoItemViewData2;
                PhotoItemViewData photoItemViewData3;
                PhotoItemViewData photoItemViewData4;
                PhotoItemViewData.ContentQuality contentQuality = null;
                if (Intrinsics.areEqual((jj52 == null || (photoItemViewData4 = jj52.b) == null) ? null : Integer.valueOf(photoItemViewData4.b), (jj52 == null || (photoItemViewData3 = jj52.f5920a) == null) ? null : Integer.valueOf(photoItemViewData3.b))) {
                    PhotoItemViewData.ContentQuality a2 = (jj52 == null || (photoItemViewData2 = jj52.b) == null) ? null : photoItemViewData2.a();
                    if (!(jj52 == null || (photoItemViewData = jj52.f5920a) == null)) {
                        contentQuality = photoItemViewData.a();
                    }
                    if (a2 == contentQuality) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
            super(0);
            this.this$0 = photoBrightenSectionCompatLHDR;
        }

        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends jj5> invoke() {
            return FlowKt.distinctUntilChanged(PhotoBrightenSectionCompatLHDR.c0(this.this$0).H().f, a.INSTANCE);
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class e0 implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14329a;

        public e0(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14329a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14329a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14329a;
        }

        public final int hashCode() {
            return this.f14329a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14329a.invoke(obj);
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Integer> {
        final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
            super(0);
            this.this$0 = photoBrightenSectionCompatLHDR;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            com.oplus.gallery.framework.abilities.hardware.f v5;
            Integer j;
            pba pba = this.this$0.e;
            return Integer.valueOf(((pba == null || (v5 = pba.v5()) == null || (j = v5.j(IScreen.EdrScene.IMAGE_EDR_ENTER)) == null) ? 0 : j.intValue()) / 10);
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<ux6> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ux6 invoke() {
            return new ux6(0);
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class g0 extends Lambda implements Function0<a> {
        final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

        /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
        /* loaded from: classes9.dex */
        public static final class a implements View.OnAttachStateChangeListener {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ PhotoBrightenSectionCompatLHDR f14331a;

            public a(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
                this.f14331a = photoBrightenSectionCompatLHDR;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "v");
                PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = this.f14331a;
                view.post(new c31(photoBrightenSectionCompatLHDR, 4));
                view.getViewTreeObserver().addOnScrollChangedListener(photoBrightenSectionCompatLHDR);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "v");
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = this.f14331a;
                viewTreeObserver.removeOnScrollChangedListener(photoBrightenSectionCompatLHDR);
                COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
                photoBrightenSectionCompatLHDR.s0();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g0(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
            super(0);
            this.this$0 = photoBrightenSectionCompatLHDR;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function1<PhotoPagerSection.f, Unit> {
        final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
            super(1);
            this.this$0 = photoBrightenSectionCompatLHDR;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PhotoPagerSection.f fVar) {
            invoke(fVar);
            return Unit.INSTANCE;
        }

        public final void invoke(PhotoPagerSection.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "slotTransformPose");
            a aVar = this.this$0.A;
            if (aVar != null) {
                Intrinsics.checkNotNullParameter(fVar, "slotTransformPose");
                if (aVar.i) {
                    aVar.j = true;
                    ux6 c = aVar.c();
                    Size size = new Size(fVar.l, fVar.m);
                    c.getClass();
                    Intrinsics.checkNotNullParameter(size, "<set-?>");
                    c.f11012a = size;
                    COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
                    a.a(fVar, aVar.c().e);
                    aVar.e();
                }
            }
            ux6 f0 = this.this$0.f0();
            Size size2 = new Size(fVar.l, fVar.m);
            f0.getClass();
            Intrinsics.checkNotNullParameter(size2, "<set-?>");
            f0.f11012a = size2;
            COUIOutEaseInterpolator cOUIOutEaseInterpolator2 = PhotoBrightenSectionCompatLHDR.H;
            a.a(fVar, this.this$0.f0().e);
            this.this$0.u0();
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ com.oplus.gallery.photopager.d $focusSlot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(com.oplus.gallery.photopager.d dVar) {
            super(0);
            this.$focusSlot = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getFocusSlotDrawable] currentRenderingStatus: " + this.$focusSlot.l + ", contentSource is null.";
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ com.oplus.gallery.photopager.d $focusSlot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(com.oplus.gallery.photopager.d dVar) {
            super(0);
            this.$focusSlot = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getFocusSlotDrawable] currentRenderingStatus: " + this.$focusSlot.l + ", thumbnail is null.";
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<Integer> $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Ref.ObjectRef<Integer> objectRef) {
            super(0);
            this.$result = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<getFocusSlotDrawableRotation> use targetHdrImageArgument rotation=" + this.$result.element;
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<Unit> {
        final /* synthetic */ String $from;
        final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR, String str) {
            super(0);
            this.this$0 = photoBrightenSectionCompatLHDR;
            this.$from = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = this.this$0;
            String str = this.$from;
            COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
            photoBrightenSectionCompatLHDR.getClass();
            qi8.b("PhotoBrightenSectionCompatLHDR-updateHdrImageContent", new f(photoBrightenSectionCompatLHDR, false, str));
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<Unit> {
        final /* synthetic */ String $from;

        /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ String $from;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(0);
                this.$from = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<initBrightenParams> from=<from> openHdrImageSession failed! from:" + this.$from;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str) {
            super(0);
            this.$from = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.s("PhotoBrightenSectionCompatLHDR", 3, null, new a(this.$from), 4);
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ String $from;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str) {
            super(0);
            this.$from = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return q15.a(new StringBuilder("<initBrightenParams> from=<from> successfully get surfaceControl instance. from:"), this.$from, ' ');
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ String $from;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(String str) {
            super(0);
            this.$from = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<initBrightenParams> from=<from> failed, surfaceControl is null. from:" + this.$from;
        }
    }

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n+ 2 PhotoBrightenSectionCompatLHDR.kt\ncom/oplus/gallery/photo_page/ui/section/brighten/PhotoBrightenSectionCompatLHDR\n*L\n1#1,432:1\n677#2,2:433\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class p implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f14332a;
        public final /* synthetic */ PhotoBrightenSectionCompatLHDR b;

        public p(View view, PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
            this.f14332a = view;
            this.b = photoBrightenSectionCompatLHDR;
        }

        @Override // java.lang.Runnable
        public final void run() {
            COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
            this.b.k0("default");
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
            super(0);
            this.this$0 = photoBrightenSectionCompatLHDR;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[initBrightenParamsIfValid] retry on preDraw , surfaceControl = " + this.this$0.f;
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ String $from;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(String str) {
            super(0);
            this.$from = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("[initBrightenParamsIfValid] from="), this.$from, " skip init brighten params , cause rootView is null");
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class s extends Lambda implements Function0<Boolean> {
        final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
            super(0);
            this.this$0 = photoBrightenSectionCompatLHDR;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            PhotoInputArgumentsViewModel.c value = PhotoBrightenSectionCompatLHDR.c0(this.this$0).J().n.getValue();
            return Boolean.valueOf(Intrinsics.areEqual(value != null ? value.C : null, "camera"));
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class t extends Lambda implements Function0<Boolean> {
        public static final t INSTANCE = new t();

        public t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_support_image_edr_rate", false, 4));
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class u extends Lambda implements Function0<Boolean> {
        public static final u INSTANCE = new u();

        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_disable_local_hdr_layer", false, 6));
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class v extends Lambda implements Function1<zv5<View, Drawable>, Unit> {
        final /* synthetic */ boolean $animated;
        final /* synthetic */ boolean $enabled;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(boolean z, boolean z2) {
            super(1);
            this.$enabled = z;
            this.$animated = z2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(zv5<View, Drawable> zv5) {
            invoke(zv5);
            return Unit.INSTANCE;
        }

        public final void invoke(zv5<View, Drawable> zv5) {
            Intrinsics.checkNotNullParameter(zv5, "it");
            pha pha = zv5 instanceof pha ? (pha) zv5 : null;
            if (pha != null) {
                pha.o(this.$enabled, this.$animated);
            }
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class x extends Lambda implements Function1<zv5<View, Drawable>, Unit> {
        final /* synthetic */ String $reason;
        final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR, String str) {
            super(1);
            this.this$0 = photoBrightenSectionCompatLHDR;
            this.$reason = str;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(zv5<View, Drawable> zv5) {
            invoke(zv5);
            return Unit.INSTANCE;
        }

        public final void invoke(zv5<View, Drawable> zv5) {
            Intrinsics.checkNotNullParameter(zv5, "renderer");
            if (!((PhotoFragment) this.this$0.f13946a.w1()).i2()) {
                qda qda = zv5 instanceof qda ? (qda) zv5 : null;
                if (qda != null) {
                    qda.s(this.$reason);
                }
            }
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class y extends Lambda implements Function1<zv5<View, Drawable>, Unit> {
        public static final y INSTANCE = new y();

        public y() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(zv5<View, Drawable> zv5) {
            invoke(zv5);
            return Unit.INSTANCE;
        }

        public final void invoke(zv5<View, Drawable> zv5) {
            Intrinsics.checkNotNullParameter(zv5, "it");
            oha oha = zv5 instanceof oha ? (oha) zv5 : null;
            if (oha != null) {
                oha.c(true);
            }
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class z extends Lambda implements Function0<String> {
        final /* synthetic */ d.c $newRenderingStatus;
        final /* synthetic */ d.c $oldRenderingStatus;
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z(int i, d.c cVar, d.c cVar2) {
            super(0);
            this.$position = i;
            this.$oldRenderingStatus = cVar;
            this.$newRenderingStatus = cVar2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<onRenderingStatusChanged>. position=" + this.$position + ", oldStatus=" + this.$oldRenderingStatus + ", newStatus=" + this.$newRenderingStatus;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoBrightenSectionCompatLHDR(cla<PhotoFragment, PhotoViewModel> cla) {
        super(cla);
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
    }

    public static final void a0(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
        boolean z2;
        com.oplus.gallery.framework.abilities.hardware.f v5;
        boolean z3;
        PhotoItemViewData f2 = e7j.f(photoBrightenSectionCompatLHDR.D().H());
        if (((Boolean) photoBrightenSectionCompatLHDR.q.getValue()).booleanValue()) {
            boolean z4 = true;
            if (f2 == null || !f2.j()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                if (f2 == null || !t0d.g(ExtraMap.getString$default(f2.k, "codecType", null, 2, null))) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    qch value = photoBrightenSectionCompatLHDR.D().U().h.getValue();
                    if (value == null || !value.l) {
                        z4 = false;
                    }
                    if (!z4) {
                        return;
                    }
                }
            }
            kg8.c("PhotoBrightenSectionCompatLHDR", 3, h8f.INSTANCE);
            pba pba = photoBrightenSectionCompatLHDR.e;
            if (pba != null && (v5 = pba.v5()) != null) {
                v5.m(photoBrightenSectionCompatLHDR.f, IBrightenSession.SessionEvent.DISABLE_HDR_IMAGE_SURFACE);
            }
        }
    }

    public static final boolean b0(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR, int i2, int i3) {
        int g2 = e7j.g(photoBrightenSectionCompatLHDR.D().H());
        if (g2 < 0) {
            kg8.w("PhotoBrightenSectionCompatLHDR", 3, "focusSlotInRange, current slotId is " + g2);
            return false;
        } else if (i2 > g2 || g2 >= i2 + i3) {
            return false;
        } else {
            return true;
        }
    }

    public static final /* synthetic */ PhotoViewModel c0(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
        return photoBrightenSectionCompatLHDR.D();
    }

    public static final void d0(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR, int i2, int i3) {
        pba pba;
        com.oplus.gallery.framework.abilities.hardware.f v5;
        photoBrightenSectionCompatLHDR.getClass();
        if (i2 != i3 && i2 != -1) {
            kg8.s("PhotoBrightenSectionCompatLHDR", 3, null, new i8f(i2, i3), 4);
            SurfaceControl surfaceControl = photoBrightenSectionCompatLHDR.f;
            if (!(surfaceControl == null || (pba = photoBrightenSectionCompatLHDR.e) == null || (v5 = pba.v5()) == null)) {
                v5.m(surfaceControl, IBrightenSession.SessionEvent.PHOTO_FOCUS_CHANGED);
            }
            photoBrightenSectionCompatLHDR.e0("handleFocusChange", true);
            Unit unit = Unit.INSTANCE;
            kg8.s("PhotoBrightenSectionCompatLHDR", 3, null, j8f.INSTANCE, 4);
        }
    }

    public static void p0(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR, boolean z2) {
        PhotoPagerSection i0;
        if ((photoBrightenSectionCompatLHDR.z == PhotoPagerSectionMode.MULTIPLE || z2) && (i0 = photoBrightenSectionCompatLHDR.i0()) != null) {
            i0.g0(new n8f(z2));
        }
    }

    public static /* synthetic */ void r0(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR, String str, int i2) {
        p8f p8f;
        if ((i2 & 1) != 0) {
            str = "default";
        }
        q8f q8f = null;
        if ((i2 & 2) != 0) {
            p8f = p8f.INSTANCE;
        } else {
            p8f = null;
        }
        if ((i2 & 4) != 0) {
            q8f = q8f.INSTANCE;
        }
        photoBrightenSectionCompatLHDR.q0(str, p8f, q8f);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void E(AppUiResponder.b bVar) {
        View view;
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
        BrightenCompareComponent brightenCompareComponent = this.o;
        if (brightenCompareComponent != null) {
            Intrinsics.checkNotNullParameter(bVar, "config");
            if (bVar.f14055a.b() && (view = brightenCompareComponent.c) != null) {
                view.post(new kkl(brightenCompareComponent, 4));
            }
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void I() {
        View view;
        com.oplus.gallery.framework.abilities.hardware.f v5;
        PhotoPagerSection i0 = i0();
        if (i0 != null) {
            i0.D0(this.C);
        }
        PhotoPagerSection i02 = i0();
        if (i02 != null) {
            f0 f0Var = this.D;
            Intrinsics.checkNotNullParameter(f0Var, "listener");
            synchronized (i02.g) {
                i02.g.remove(f0Var);
            }
        }
        PhotoPagerSection i03 = i0();
        if (i03 != null) {
            i03.y0(this);
        }
        if (this.z == PhotoPagerSectionMode.SINGLE) {
            pba pba = this.e;
            if (!(pba == null || (v5 = pba.v5()) == null)) {
                v5.m(this.f, IBrightenSession.SessionEvent.RELEASE);
            }
        } else {
            kg8.w("PhotoBrightenSectionCompatLHDR", 3, "onDestroy, current brighten section mode is Multiple, should not call release.");
        }
        s0();
        View view2 = this.d;
        if (view2 != null) {
            view2.removeOnAttachStateChangeListener((g0.a) this.t.getValue());
        }
        pba pba2 = this.e;
        if (pba2 != null) {
            pba2.close();
        }
        this.e = null;
        BrightenCompareComponent brightenCompareComponent = this.o;
        if (!(brightenCompareComponent == null || (view = brightenCompareComponent.c) == null)) {
            view.removeCallbacks(brightenCompareComponent.k);
        }
        CTAHelper.b bVar = this.u;
        if (bVar != null) {
            Handler handler = CTAHelper.f13463a;
            CTAHelper.p(bVar);
        }
        e0("default", false);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void M() {
        Unit unit;
        com.oplus.gallery.framework.abilities.hardware.f v5;
        kg8.b("PhotoBrightenSectionCompatLHDR", 3, "[onPause] section instance " + hashCode());
        if (l0() && !skh.c()) {
            pba pba = this.e;
            if (pba == null || (v5 = pba.v5()) == null) {
                unit = null;
            } else {
                v5.m(this.f, IBrightenSession.SessionEvent.DISABLE_HDR_IMAGE);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                kg8.l("PhotoBrightenSectionCompatLHDR", 3, "Current screen instance is null when screen off, failed to disable local hdr.", null);
            }
        }
        t0();
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void N(String str) {
        Intrinsics.checkNotNullParameter(str, "reason");
        Intrinsics.checkNotNullParameter(str, "reason");
        if (D().C().r()) {
            kg8.b("PhotoBrightenSectionCompatLHDR", 5, "rendererReceiver Receive key event reason ".concat(str));
            PhotoPagerSection i0 = i0();
            if (i0 != null) {
                i0.g0(new x(this, str));
            }
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void P() {
        PhotoPagerSectionMode photoPagerSectionMode;
        kg8.w("PhotoBrightenSectionCompatLHDR", 3, "[onResume] section instance " + hashCode());
        View view = this.d;
        if (view != null) {
            view.post(new d41(this, 5));
        }
        PhotoPagerSection i0 = i0();
        if (i0 == null || (photoPagerSectionMode = lpg.a(i0)) == null) {
            photoPagerSectionMode = PhotoPagerSectionMode.SINGLE;
        }
        this.z = photoPagerSectionMode;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void Q() {
        ConcurrentHashMap<Integer, CopyOnWriteArrayList<Integer>> concurrentHashMap = lpg.f6868a;
        e8f e8f = this.G;
        Intrinsics.checkNotNullParameter(e8f, "listener");
        lpg.b.addIfAbsent(e8f);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void R() {
        IBrightenSession iBrightenSession = this.g;
        if (iBrightenSession != null) {
            iBrightenSession.reset();
        }
        ConcurrentHashMap<Integer, CopyOnWriteArrayList<Integer>> concurrentHashMap = lpg.f6868a;
        e8f e8f = this.G;
        Intrinsics.checkNotNullParameter(e8f, "listener");
        lpg.b.remove(e8f);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00e3, code lost:
        if (r0.intValue() == 1) goto L_0x00e7;
     */
    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void S(android.view.View r6) {
        /*
        // Method dump skipped, instructions count: 599
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR.S(android.view.View):void");
    }

    public final void e0(String str, boolean z2) {
        kg8.x("PhotoBrightenSectionCompatLHDR", 3, new g8f(str, z2));
        if (z2) {
            f0().b();
            IBrightenSession iBrightenSession = this.g;
            if (iBrightenSession != null) {
                IBrightenSession.a.a(iBrightenSession, f0(), null, 6);
            }
            IBrightenSession iBrightenSession2 = this.g;
            if (iBrightenSession2 != null) {
                iBrightenSession2.reset();
            }
        }
        PhotoPagerSection i0 = i0();
        if (i0 != null) {
            i0.C0(this.s);
        }
        IBrightenSession iBrightenSession3 = this.g;
        if (iBrightenSession3 != null) {
            iBrightenSession3.close();
        }
        this.g = null;
    }

    public final ux6 f0() {
        return (ux6) this.h.getValue();
    }

    public final com.oplus.gallery.photopager.d g0() {
        PhotoPagerSection i0 = i0();
        if (i0 != null) {
            return i0.e0(e7j.g(D().H()));
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r1v16, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r1v17, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r1v21, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r1v22, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r1v27, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r1v28, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public final Integer h0(com.oplus.gallery.photopager.d dVar) {
        Integer num;
        Integer num2;
        T t2;
        T t3;
        Drawable k2;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        T t4 = 0;
        if (dVar.l.a(d.c.b.b)) {
            zv5<View, Drawable> zv5 = dVar.k;
            if (zv5 == null || (k2 = zv5.k()) == null) {
                t3 = 0;
            } else {
                t3 = Integer.valueOf(xv5.b(k2));
            }
            if (t3 == 0) {
                kg8.s("PhotoBrightenSectionCompatLHDR", 3, null, new i(dVar), 4);
            }
            objectRef.element = t3;
        }
        if (objectRef.element == 0 && dVar.l.a(d.c.C0975d.b)) {
            Drawable drawable = dVar.i;
            if (drawable != null) {
                t2 = Integer.valueOf(xv5.b(drawable));
            } else {
                t2 = 0;
            }
            if (t2 == 0) {
                kg8.s("PhotoBrightenSectionCompatLHDR", 3, null, new j(dVar), 4);
            }
            objectRef.element = t2;
        }
        if (objectRef.element == 0 && m0() && ((Boolean) D().C().k.getValue()).booleanValue()) {
            PhotoItemViewData f2 = e7j.f(D().H());
            if (f2 != null) {
                num = Integer.valueOf(f2.d);
            } else {
                num = null;
            }
            wrf value = D().C().p.getValue();
            if (value != null) {
                num2 = Integer.valueOf(value.f11826a);
            } else {
                num2 = null;
            }
            if (Intrinsics.areEqual(num, num2)) {
                wrf value2 = D().C().p.getValue();
                if (value2 != null) {
                    t4 = value2.c;
                }
                objectRef.element = t4;
                kg8.c("PhotoBrightenSectionCompatLHDR", 3, new k(objectRef));
            }
        }
        return (Integer) objectRef.element;
    }

    public final PhotoPagerSection i0() {
        return (PhotoPagerSection) ((PhotoFragment) this.f13946a.w1()).getSections().a(PhotoPagerSection.class);
    }

    public final void j0(String str) {
        Unit unit;
        SurfaceControl b2;
        com.oplus.gallery.framework.abilities.hardware.f v5;
        View view = this.d;
        if (view == null || (b2 = wx6.b(view)) == null) {
            unit = null;
        } else {
            if (!Intrinsics.areEqual(this.f, b2)) {
                s0();
                this.f = b2;
                pba pba = this.e;
                if (!(pba == null || (v5 = pba.v5()) == null)) {
                    v5.p(b2, this);
                }
            }
            q0(str, new l(this, str), new m(str));
            kg8.c("PhotoBrightenSectionCompatLHDR", 5, new n(str));
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.s("PhotoBrightenSectionCompatLHDR", 3, null, new o(str), 4);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0019, code lost:
        if (r3.isValid() == true) goto L_0x001d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k0(java.lang.String r6) {
        /*
            r5 = this;
            android.view.View r0 = r5.d
            r1 = 3
            java.lang.String r2 = "PhotoBrightenSectionCompatLHDR"
            if (r0 != 0) goto L_0x0010
            com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR$r r5 = new com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR$r
            r5.<init>(r6)
            com.oplus.aiunit.vision.kg8.H(r2, r1, r5)
            return
        L_0x0010:
            android.view.SurfaceControl r3 = r5.f
            if (r3 == 0) goto L_0x001c
            boolean r3 = r3.isValid()
            r4 = 1
            if (r3 != r4) goto L_0x001c
            goto L_0x001d
        L_0x001c:
            r4 = 0
        L_0x001d:
            if (r4 != 0) goto L_0x0030
            com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR$q r6 = new com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR$q
            r6.<init>(r5)
            com.oplus.aiunit.vision.kg8.H(r2, r1, r6)
            com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR$p r6 = new com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR$p
            r6.<init>(r0, r5)
            androidx.core.view.OneShotPreDrawListener.add(r0, r6)
            return
        L_0x0030:
            r5.j0(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR.k0(java.lang.String):void");
    }

    public final boolean l0() {
        return D().C().m();
    }

    public final boolean m0() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    public final boolean n0() {
        return ((Boolean) this.y.getValue()).booleanValue();
    }

    public final void o0(boolean z2, boolean z3) {
        PhotoPagerSection i0 = i0();
        if (i0 != null) {
            i0.g0(new v(z2, z3));
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        if (this.g != null) {
            u0();
        }
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.a
    public final void p(IBrightenSession.ChannelState channelState) {
        Intrinsics.checkNotNullParameter(channelState, "state");
        if (!this.r) {
            kg8.w("PhotoBrightenSectionCompatLHDR", 3, "[onChannelStateChanged], current page instance <hashCode> is invalid, need notify to renderer. hashCode:" + hashCode());
            p0(this, this.r);
            return;
        }
        this.j = channelState;
        kg8.b("PhotoBrightenSectionCompatLHDR", 3, "Receive channel state change to " + channelState);
        int i2 = c.b[channelState.ordinal()];
        if (i2 == 1) {
            e0("ACTIVE", false);
            this.m = false;
            this.n = 0;
        } else if (i2 == 2) {
            r0(this, "THUMBNAIL", 6);
        } else if (i2 == 3) {
            r0(this, "INVALIDATING", 6);
        }
    }

    public final void q0(String str, Function0<Unit> function0, Function0<Unit> function02) {
        xe2 xe2;
        com.oplus.gallery.framework.abilities.hardware.f v5;
        AttachedSurfaceControl attachedSurfaceControl;
        boolean z2;
        w8k.a("<openHdrImageSessionIfNecessary> start, reason=", str, "PhotoBrightenSectionCompatLHDR", 3);
        boolean z3 = false;
        if (this.g != null) {
            kg8.l("PhotoBrightenSectionCompatLHDR", 3, "<shouldOpenThumbnailBrightenSession>. Skip, HdrImageSession already opened.", null);
        } else {
            IBrightenSession.ChannelState channelState = this.j;
            IBrightenSession.ChannelState channelState2 = IBrightenSession.ChannelState.PRE_ACTIVE;
            if (channelState == channelState2 || channelState == IBrightenSession.ChannelState.THUMBNAIL || channelState == IBrightenSession.ChannelState.INVALIDATING || channelState == IBrightenSession.ChannelState.ACTIVE || channelState == IBrightenSession.ChannelState.INITIAL) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                kg8.l("PhotoBrightenSectionCompatLHDR", 3, "<shouldOpenThumbnailBrightenSession> ChannelState[" + this.j + "] is illegal.", null);
            } else {
                if (channelState == channelState2 || channelState == IBrightenSession.ChannelState.INITIAL) {
                    kg8.l("PhotoBrightenSectionCompatLHDR", 3, "<shouldOpenThumbnailBrightenSession>. current channel state is " + this.j + ", allow.", null);
                } else if (!l0()) {
                    kg8.l("PhotoBrightenSectionCompatLHDR", 3, "<shouldOpenThumbnailBrightenSession>. Skip, focusSlot is not HdrImageViewData.", null);
                }
                z3 = true;
            }
        }
        if (z3) {
            SurfaceControl surfaceControl = this.f;
            if (surfaceControl != null) {
                pba pba = this.e;
                if (pba == null || (v5 = pba.v5()) == null) {
                    xe2 = null;
                } else {
                    xe2 = v5.a(IScreen.BrightenScene.PHOTO_PAGE_HDR_THUMBNAIL);
                    this.g = xe2;
                    View view = this.d;
                    if (view != null) {
                        attachedSurfaceControl = view.getRootSurfaceControl();
                    } else {
                        attachedSurfaceControl = null;
                    }
                    xe2.d = attachedSurfaceControl;
                    xe2.Y6(surfaceControl, new v4a(function0, str, xe2, function02) { // from class: com.oplus.aiunit.vision.d8f
                        public final /* synthetic */ Function0 b;
                        public final /* synthetic */ String c;
                        public final /* synthetic */ IBrightenSession d;
                        public final /* synthetic */ Function0 e;

                        {
                            this.b = r2;
                            this.c = r3;
                            this.d = r4;
                            this.e = r5;
                        }

                        @Override // com.oplus.aiunit.vision.v4a
                        public final void a(boolean z4) {
                            COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
                            PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = PhotoBrightenSectionCompatLHDR.this;
                            Intrinsics.checkNotNullParameter(photoBrightenSectionCompatLHDR, "this$0");
                            Function0 function03 = this.b;
                            Intrinsics.checkNotNullParameter(function03, "$onOpenSuccess");
                            String str2 = this.c;
                            Intrinsics.checkNotNullParameter(str2, "$reason");
                            IBrightenSession iBrightenSession = this.d;
                            Intrinsics.checkNotNullParameter(iBrightenSession, "$this_apply");
                            Function0 function04 = this.e;
                            Intrinsics.checkNotNullParameter(function04, "$onOpenFail");
                            if (z4) {
                                PhotoPagerSection i0 = photoBrightenSectionCompatLHDR.i0();
                                if (i0 != null) {
                                    i0.t0(photoBrightenSectionCompatLHDR.s);
                                }
                                kg8.c("PhotoBrightenSectionCompatLHDR", 3, new PhotoBrightenSectionCompatLHDR.d0(str2, iBrightenSession));
                                function03.invoke();
                                return;
                            }
                            kg8.G(3, "PhotoBrightenSectionCompatLHDR", "<openHdrImageSessionIfNecessary>. reason=" + str2 + " Session " + iBrightenSession + " open failed.");
                            function04.invoke();
                        }
                    });
                }
                if (xe2 != null) {
                    return;
                }
            }
            kg8.l("PhotoBrightenSectionCompatLHDR", 3, if3.a("<openHdrImageSessionIfNecessary>. reason=", str, " Can't get surface control instance."), null);
            function02.invoke();
            Unit unit = Unit.INSTANCE;
        } else if (this.g != null) {
            kg8.x("PhotoBrightenSectionCompatLHDR", 3, new b0(str, this));
            function0.invoke();
        } else {
            kg8.H("PhotoBrightenSectionCompatLHDR", 3, new c0(str));
            function02.invoke();
        }
    }

    @Override // com.oplus.gallery.photopager.d.AbstractC0976d
    public final void r(int i2, Object obj, d.c cVar, d.c cVar2) {
        pba pba;
        com.oplus.gallery.framework.abilities.hardware.f v5;
        IBrightenSession.ChannelState channelState;
        PhotoPagerSection i0;
        DisableBrightenScene disableBrightenScene;
        Intrinsics.checkNotNullParameter(cVar, "oldRenderingStatus");
        Intrinsics.checkNotNullParameter(cVar2, "newRenderingStatus");
        d.c.b bVar = d.c.b.b;
        if (!cVar.a(bVar) && cVar2.a(bVar)) {
            if (!this.r) {
                p0(this, false);
            } else {
                if (CTAHelper.j()) {
                    disableBrightenScene = DisableBrightenScene.PERMISSION_DIALOG_SHOWING;
                } else {
                    disableBrightenScene = DisableBrightenScene.NONE;
                }
                if (c.f14328a[disableBrightenScene.ordinal()] == 1 && this.u == null) {
                    f8f f8f = new f8f(this);
                    Handler handler = CTAHelper.f13463a;
                    CTAHelper.l(f8f);
                    this.u = f8f;
                }
            }
            if (Intrinsics.areEqual(D().C().h.getValue(), Boolean.TRUE) && (i0 = i0()) != null) {
                i0.j0(i2, y.INSTANCE);
            }
        }
        if (i2 == e7j.g(D().H())) {
            if (!cVar.a(bVar) && cVar2.a(bVar) && (pba = this.e) != null && (v5 = pba.v5()) != null && !l0() && ((channelState = this.j) == IBrightenSession.ChannelState.PRE_ACTIVE || channelState == IBrightenSession.ChannelState.THUMBNAIL || channelState == IBrightenSession.ChannelState.INITIAL)) {
                v5.m(this.f, IBrightenSession.SessionEvent.START_PRESENTED);
                kg8.x("PhotoBrightenSectionCompatLHDR", 3, new o8f(this));
            }
            kg8.c("PhotoBrightenSectionCompatLHDR", 3, new z(i2, cVar, cVar2));
        }
    }

    public final void s0() {
        pba pba;
        com.oplus.gallery.framework.abilities.hardware.f v5;
        SurfaceControl surfaceControl = this.f;
        if (!(surfaceControl == null || (pba = this.e) == null || (v5 = pba.v5()) == null)) {
            v5.s(surfaceControl, this);
        }
        kg8.w("PhotoBrightenSectionCompatLHDR", 3, "resetBrightenParams.");
    }

    public final void t0() {
        boolean z2;
        int i2 = c.c[this.z.ordinal()];
        if (i2 == 1) {
            z2 = true;
        } else if (i2 == 2) {
            z2 = this.b.getCurrentState().isAtLeast(Lifecycle.State.RESUMED);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (this.r != z2) {
            this.r = z2;
            kg8.c("PhotoBrightenSectionCompatLHDR", 3, new r8f(this, z2));
            p0(this, z2);
            if (z2) {
                PhotoPagerSection i0 = i0();
                if (i0 != null) {
                    f0 f0Var = this.D;
                    Intrinsics.checkNotNullParameter(f0Var, "listener");
                    synchronized (i0.g) {
                        if (!i0.g.contains(f0Var)) {
                            i0.g.add(f0Var);
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                    return;
                }
                return;
            }
            PhotoPagerSection i02 = i0();
            if (i02 != null) {
                f0 f0Var2 = this.D;
                Intrinsics.checkNotNullParameter(f0Var2, "listener");
                synchronized (i02.g) {
                    i02.g.remove(f0Var2);
                }
            }
            e0("pageBrightenStateValid", true);
        }
    }

    @SuppressLint({"CheckResult"})
    public final void u0() {
        Unit unit;
        Boolean bool;
        View view;
        if (this.g == null) {
            kg8.l("PhotoBrightenSectionCompatLHDR", 3, "<updateEdrParameters>. hdrImageSession already closed, skip.", null);
            return;
        }
        com.oplus.gallery.photopager.d g02 = g0();
        if (g02 != null) {
            Integer h0 = h0(g02);
            if (h0 != null) {
                f0().b = h0.intValue();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.G(3, "PhotoBrightenSectionCompatLHDR", "[updateEdrParameters], getFocusSlotDrawableRotation null! return");
                return;
            }
            g02.i(f0().c);
            if (f0().b == this.n || !this.m) {
                g02.j(f0().d);
                Rect rect = this.B;
                if (rect != null) {
                    Rect rect2 = new Rect();
                    rect2.setIntersect(f0().d, rect);
                    f0().d.set(rect2);
                }
            } else {
                f0().b();
            }
            IBrightenSession iBrightenSession = this.g;
            if (iBrightenSession != null) {
                bool = Boolean.valueOf(IBrightenSession.a.a(iBrightenSession, f0(), null, 6));
                if (bool.booleanValue() && (view = this.d) != null) {
                    view.invalidate();
                }
            } else {
                bool = null;
            }
            if (bool != null) {
                return;
            }
        }
        kg8.l("PhotoBrightenSectionCompatLHDR", 3, "<updateEdrParameters>. focusPhotoSlot is null.", null);
        Unit unit2 = Unit.INSTANCE;
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class f0 implements PhotoPagerSection.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoBrightenSectionCompatLHDR f14330a;

        public f0(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
            this.f14330a = photoBrightenSectionCompatLHDR;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection.c
        public final void c(int i, int i2) {
            pba pba;
            com.oplus.gallery.framework.abilities.hardware.f v5;
            kg8.w("PhotoBrightenSectionCompatLHDR", 3, "slotBatchInvalidate position=" + i + ", count=" + i2 + FilenameUtils.EXTENSION_SEPARATOR);
            PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = this.f14330a;
            if (PhotoBrightenSectionCompatLHDR.b0(photoBrightenSectionCompatLHDR, i, i2) && photoBrightenSectionCompatLHDR.l0() && (pba = photoBrightenSectionCompatLHDR.e) != null && (v5 = pba.v5()) != null) {
                v5.m(photoBrightenSectionCompatLHDR.f, IBrightenSession.SessionEvent.PHOTO_INVALIDATE);
            }
        }

        @Override // com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection.c
        public final void f(int i, int i2) {
            com.oplus.gallery.framework.abilities.hardware.f v5;
            PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = this.f14330a;
            if (PhotoBrightenSectionCompatLHDR.b0(photoBrightenSectionCompatLHDR, i, i2) && photoBrightenSectionCompatLHDR.D().C().r()) {
                pba pba = photoBrightenSectionCompatLHDR.e;
                if (!(pba == null || (v5 = pba.v5()) == null)) {
                    v5.m(photoBrightenSectionCompatLHDR.f, IBrightenSession.SessionEvent.PHOTO_RECYCLING);
                }
                kg8.b("PhotoBrightenSectionCompatLHDR", 3, "notifyHdrImagePhotoRecycle SessionEvent.PHOTO_RECYCLING");
            }
        }

        @Override // com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection.c
        public final void b() {
        }

        @Override // com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection.c
        public final void e() {
        }

        @Override // com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection.c
        public final void a(int i, int i2) {
        }

        @Override // com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection.c
        public final void d(int i, int i2) {
        }
    }

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class w extends ViewPager.g {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoBrightenSectionCompatLHDR f14333a;

        /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<zv5<View, Drawable>, Unit> {
            final /* synthetic */ int $state;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i) {
                super(1);
                this.$state = i;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(zv5<View, Drawable> zv5) {
                invoke(zv5);
                return Unit.INSTANCE;
            }

            public final void invoke(zv5<View, Drawable> zv5) {
                Intrinsics.checkNotNullParameter(zv5, "renderer");
                tha tha = zv5 instanceof tha ? (tha) zv5 : null;
                if (tha != null) {
                    tha.onPageScrollStateChanged(this.$state);
                }
            }
        }

        /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ int $position;
            final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i, PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
                super(0);
                this.$position = i;
                this.this$0 = photoBrightenSectionCompatLHDR;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onPageSelected], position " + this.$position + ", focus " + e7j.g(PhotoBrightenSectionCompatLHDR.c0(this.this$0).H());
            }
        }

        public w(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
            this.f14333a = photoBrightenSectionCompatLHDR;
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
        public final void a(int i) {
            PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = this.f14333a;
            if (i == 0) {
                PhotoBrightenSectionCompatLHDR.a0(photoBrightenSectionCompatLHDR);
            }
            COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
            PhotoPagerSection i0 = photoBrightenSectionCompatLHDR.i0();
            if (i0 != null) {
                i0.g0(new a(i));
            }
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
        public final void c(int i) {
            PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = this.f14333a;
            kg8.c("PhotoBrightenSectionCompatLHDR", 3, new b(i, photoBrightenSectionCompatLHDR));
            PhotoBrightenSectionCompatLHDR.d0(photoBrightenSectionCompatLHDR, e7j.g(PhotoBrightenSectionCompatLHDR.c0(photoBrightenSectionCompatLHDR).H()), i);
        }

        @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
        public final void b(int i, float f, int i2) {
        }
    }
}
