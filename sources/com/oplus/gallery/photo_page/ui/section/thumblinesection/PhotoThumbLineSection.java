package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.brf;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.cu4;
import com.oplus.aiunit.vision.cy0;
import com.oplus.aiunit.vision.dy0;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.eng;
import com.oplus.aiunit.vision.etk;
import com.oplus.aiunit.vision.exf;
import com.oplus.aiunit.vision.fvm;
import com.oplus.aiunit.vision.h2h;
import com.oplus.aiunit.vision.hzg;
import com.oplus.aiunit.vision.izg;
import com.oplus.aiunit.vision.j4m;
import com.oplus.aiunit.vision.jzg;
import com.oplus.aiunit.vision.k6f;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.klg;
import com.oplus.aiunit.vision.kzg;
import com.oplus.aiunit.vision.lzg;
import com.oplus.aiunit.vision.mzg;
import com.oplus.aiunit.vision.n0h;
import com.oplus.aiunit.vision.nxg;
import com.oplus.aiunit.vision.nzg;
import com.oplus.aiunit.vision.o0h;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.ozg;
import com.oplus.aiunit.vision.pzg;
import com.oplus.aiunit.vision.qch;
import com.oplus.aiunit.vision.qdh;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.r1m;
import com.oplus.aiunit.vision.rdh;
import com.oplus.aiunit.vision.rkg;
import com.oplus.aiunit.vision.sye;
import com.oplus.aiunit.vision.szg;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.tjf;
import com.oplus.aiunit.vision.tv5;
import com.oplus.aiunit.vision.twc;
import com.oplus.aiunit.vision.ubh;
import com.oplus.aiunit.vision.v2h;
import com.oplus.aiunit.vision.xth;
import com.oplus.aiunit.vision.zln;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.j0;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.widget.recyclerview.ThumbLineRecyclerView;
import com.oplus.gallery.photopager.d;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoThumbLineSection.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoThumbLineSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", com.baidu.mapauto.auth.net.a.b, "b", "c", "d", "e", "f", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoThumbLineSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoThumbLineSection.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoThumbLineSection\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 Section.kt\ncom/oplus/gallery/foundation/arch/sectionpage/AbsSection\n+ 5 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 6 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 7 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 8 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1270:1\n127#2:1271\n127#2:1272\n127#2:1273\n127#2:1274\n68#3,4:1275\n40#3:1279\n56#3:1280\n75#3:1281\n162#3,8:1292\n206#4:1282\n206#4:1283\n206#4:1284\n48#5:1285\n53#6:1286\n55#6:1290\n50#7:1287\n55#7:1289\n107#8:1288\n1#9:1291\n*S KotlinDebug\n*F\n+ 1 PhotoThumbLineSection.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoThumbLineSection\n*L\n130#1:1271\n136#1:1272\n143#1:1273\n242#1:1274\n388#1:1275,4\n388#1:1279\n388#1:1280\n388#1:1281\n619#1:1292,8\n493#1:1282\n521#1:1283\n528#1:1284\n528#1:1285\n745#1:1286\n745#1:1290\n745#1:1287\n745#1:1289\n745#1:1288\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoThumbLineSection extends AbstractPhotoSection {
    public qdh d;
    public rdh e;
    public ImageView f;
    public ThumbLineRecyclerView g;
    public ThumbLineLayoutManager h;
    public PhotoCoordinateLayoutInfoManager i;
    public j4m j;
    public j0 k;
    public ThumbLineAdapter l;
    public hzg m;
    public eng n;
    public r1m o;
    public ubh p;
    public xth q;
    public View s;
    public int t;
    public boolean v;
    public Boolean y;
    public Boolean z;
    public final c r = new c();
    public final jzg u = new jzg(this, 0);
    public final Lazy w = LazyKt.lazy(o0h.INSTANCE);
    public final szg x = new szg(this);
    public final Lazy A = LazyKt.lazy(new n0h(this));

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public final class a extends izg {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.aiunit.vision.h4m
        public final void a(int i) {
            if (i == 1) {
                h2h a0 = PhotoThumbLineSection.b0(PhotoThumbLineSection.this).a0();
                a0.j(a0, "slideThumbnail");
            }
        }

        @Override // com.oplus.aiunit.vision.h4m
        public final void b() {
            h2h a0 = PhotoThumbLineSection.b0(PhotoThumbLineSection.this).a0();
            a0.j(a0, "clickThumbnail");
        }
    }

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public static final class b implements ThumbLineLayoutManager.f {

        /* renamed from: a  reason: collision with root package name */
        public final RecyclerView f14500a;

        public b(ThumbLineRecyclerView thumbLineRecyclerView) {
            Intrinsics.checkNotNullParameter(thumbLineRecyclerView, "recyclerView");
            this.f14500a = thumbLineRecyclerView;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager.f
        public final int a() {
            return this.f14500a.getScrollX();
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager.f
        public final View b(float f, float f2) {
            return this.f14500a.findChildViewUnder(f, f2);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager.f
        public final boolean c() {
            return this.f14500a.hasPendingAdapterUpdates();
        }
    }

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public final class c implements PhotoPagerSection.c {

        /* compiled from: PhotoThumbLineSection.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $count;
            final /* synthetic */ int $position;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, int i2) {
                super(0);
                this.$position = i;
                this.$count = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[performSlotBatchInvalidate] position " + this.$position + ", count " + this.$count;
            }
        }

        /* compiled from: PhotoThumbLineSection.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[slotBatchEventFinished]";
            }
        }

        /* compiled from: PhotoThumbLineSection.kt */
        /* renamed from: com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection$c$c  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0855c extends Lambda implements Function0<String> {
            final /* synthetic */ int $count;
            final /* synthetic */ int $position;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0855c(int i, int i2) {
                super(0);
                this.$position = i;
                this.$count = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[slotBatchInserted] position " + this.$position + ", count " + this.$count;
            }
        }

        /* compiled from: PhotoThumbLineSection.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[slotBatchInvalidate] perform slot batch invalidate later , cause thumb line is computing layout";
            }
        }

        /* compiled from: PhotoThumbLineSection.kt */
        /* loaded from: classes9.dex */
        public static final class e extends Lambda implements Function0<String> {
            final /* synthetic */ int $fromPosition;
            final /* synthetic */ int $toPosition;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(int i, int i2) {
                super(0);
                this.$fromPosition = i;
                this.$toPosition = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[slotBatchMoved] from  " + this.$fromPosition + ", to " + this.$toPosition;
            }
        }

        /* compiled from: PhotoThumbLineSection.kt */
        /* loaded from: classes9.dex */
        public static final class f extends Lambda implements Function0<String> {
            final /* synthetic */ int $count;
            final /* synthetic */ int $position;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public f(int i, int i2) {
                super(0);
                this.$position = i;
                this.$count = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "slotBatchRemoved position " + this.$position + ", count " + this.$count;
            }
        }

        /* compiled from: PhotoThumbLineSection.kt */
        /* loaded from: classes9.dex */
        public static final class g extends Lambda implements Function0<String> {
            public static final g INSTANCE = new g();

            public g() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[slotBatchSetChanged]";
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c() {
        }

        @Override // com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection.c
        public final void a(int i, int i2) {
            kg8.i("PhotoThumbLineSection", new C0855c(i, i2), 2);
            PhotoThumbLineSection photoThumbLineSection = PhotoThumbLineSection.this;
            j0 j0Var = photoThumbLineSection.k;
            j0 j0Var2 = null;
            if (j0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbLineWindowLoadingStrategy");
                j0Var = null;
            }
            j0Var.j(i, i2);
            ThumbLineAdapter thumbLineAdapter = photoThumbLineSection.l;
            if (thumbLineAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbLineAdapter");
                thumbLineAdapter = null;
            }
            thumbLineAdapter.notifyItemRangeInserted(i, i2);
            j0 j0Var3 = photoThumbLineSection.k;
            if (j0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbLineWindowLoadingStrategy");
            } else {
                j0Var2 = j0Var3;
            }
            j0Var2.t();
        }

        @Override // com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection.c
        public final void b() {
            kg8.i("PhotoThumbLineSection", b.INSTANCE, 2);
            j0 j0Var = PhotoThumbLineSection.this.k;
            if (j0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbLineWindowLoadingStrategy");
                j0Var = null;
            }
            j0Var.d();
        }

        @Override // com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection.c
        public final void c(int i, int i2) {
            PhotoThumbLineSection photoThumbLineSection = PhotoThumbLineSection.this;
            ThumbLineRecyclerView thumbLineRecyclerView = photoThumbLineSection.g;
            ThumbLineRecyclerView thumbLineRecyclerView2 = null;
            if (thumbLineRecyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
                thumbLineRecyclerView = null;
            }
            if (thumbLineRecyclerView.isComputingLayout()) {
                kg8.P("PhotoThumbLineSection", null, d.INSTANCE, 2);
                ThumbLineRecyclerView thumbLineRecyclerView3 = photoThumbLineSection.g;
                if (thumbLineRecyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
                } else {
                    thumbLineRecyclerView2 = thumbLineRecyclerView3;
                }
                thumbLineRecyclerView2.post(new kzg(this, i, i2));
                return;
            }
            g(i, i2);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection.c
        public final void d(int i, int i2) {
            kg8.i("PhotoThumbLineSection", new e(i, i2), 2);
            PhotoThumbLineSection photoThumbLineSection = PhotoThumbLineSection.this;
            j0 j0Var = photoThumbLineSection.k;
            j0 j0Var2 = null;
            if (j0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbLineWindowLoadingStrategy");
                j0Var = null;
            }
            j0Var.e(i, i2);
            ThumbLineAdapter thumbLineAdapter = photoThumbLineSection.l;
            if (thumbLineAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbLineAdapter");
                thumbLineAdapter = null;
            }
            thumbLineAdapter.notifyItemMoved(i, i2);
            j0 j0Var3 = photoThumbLineSection.k;
            if (j0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbLineWindowLoadingStrategy");
            } else {
                j0Var2 = j0Var3;
            }
            j0Var2.t();
        }

        @Override // com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection.c
        public final void e() {
            kg8.i("PhotoThumbLineSection", g.INSTANCE, 2);
            PhotoThumbLineSection photoThumbLineSection = PhotoThumbLineSection.this;
            j0 j0Var = photoThumbLineSection.k;
            j0 j0Var2 = null;
            if (j0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbLineWindowLoadingStrategy");
                j0Var = null;
            }
            j0Var.c();
            ThumbLineAdapter thumbLineAdapter = photoThumbLineSection.l;
            if (thumbLineAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbLineAdapter");
                thumbLineAdapter = null;
            }
            thumbLineAdapter.notifyDataSetChanged();
            j0 j0Var3 = photoThumbLineSection.k;
            if (j0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbLineWindowLoadingStrategy");
            } else {
                j0Var2 = j0Var3;
            }
            j0Var2.t();
        }

        @Override // com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection.c
        public final void f(int i, int i2) {
            kg8.i("PhotoThumbLineSection", new f(i, i2), 2);
            PhotoThumbLineSection photoThumbLineSection = PhotoThumbLineSection.this;
            j0 j0Var = photoThumbLineSection.k;
            j0 j0Var2 = null;
            if (j0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbLineWindowLoadingStrategy");
                j0Var = null;
            }
            j0Var.k(i, i2);
            ThumbLineAdapter thumbLineAdapter = photoThumbLineSection.l;
            if (thumbLineAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbLineAdapter");
                thumbLineAdapter = null;
            }
            thumbLineAdapter.notifyItemRangeRemoved(i, i2);
            j0 j0Var3 = photoThumbLineSection.k;
            if (j0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbLineWindowLoadingStrategy");
            } else {
                j0Var2 = j0Var3;
            }
            j0Var2.t();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:20:0x004b, code lost:
            if (r5 != false) goto L_0x004d;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void g(int r9, int r10) {
            /*
                r8 = this;
                com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection$c$a r0 = new com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection$c$a
                r0.<init>(r9, r10)
                java.lang.String r1 = "PhotoThumbLineSection"
                r2 = 2
                com.oplus.aiunit.vision.kg8.i(r1, r0, r2)
                com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection r8 = com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection.this
                com.oplus.gallery.photo_page.ui.section.thumblinesection.j0 r0 = r8.k
                r1 = 0
                java.lang.String r2 = "thumbLineWindowLoadingStrategy"
                if (r0 != 0) goto L_0x0019
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                r0 = r1
            L_0x0019:
                r0.f(r9, r10)
                com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager r0 = r8.h
                java.lang.String r3 = "thumbLineLayoutManager"
                if (r0 != 0) goto L_0x0027
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                r0 = r1
            L_0x0027:
                int r0 = r0.findFirstVisibleItemPosition()
                com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager r4 = r8.h
                if (r4 != 0) goto L_0x0033
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                r4 = r1
            L_0x0033:
                int r3 = r4.findLastVisibleItemPosition()
                int r4 = r9 + r10
                r5 = 1
                int r4 = r4 - r5
                r6 = 0
                if (r0 > r9) goto L_0x0042
                if (r9 > r3) goto L_0x0042
                r7 = r5
                goto L_0x0043
            L_0x0042:
                r7 = r6
            L_0x0043:
                if (r7 != 0) goto L_0x004d
                if (r0 > r4) goto L_0x004a
                if (r4 > r3) goto L_0x004a
                goto L_0x004b
            L_0x004a:
                r5 = r6
            L_0x004b:
                if (r5 == 0) goto L_0x005b
            L_0x004d:
                com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter r0 = r8.l
                if (r0 != 0) goto L_0x0058
                java.lang.String r0 = "thumbLineAdapter"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                r0 = r1
            L_0x0058:
                r0.notifyItemRangeChanged(r9, r10)
            L_0x005b:
                com.oplus.gallery.photo_page.ui.section.thumblinesection.j0 r8 = r8.k
                if (r8 != 0) goto L_0x0063
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                goto L_0x0064
            L_0x0063:
                r1 = r8
            L_0x0064:
                r1.t()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection.c.g(int, int):void");
        }
    }

    /* compiled from: PhotoThumbLineSection.kt */
    @SourceDebugExtension({"SMAP\nPhotoThumbLineSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoThumbLineSection.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoThumbLineSection$ThumbLineContractCollaborator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1270:1\n1#2:1271\n*E\n"})
    /* loaded from: classes9.dex */
    public final class d implements b {

        /* compiled from: PhotoThumbLineSection.kt */
        /* loaded from: classes9.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14503a;

            static {
                int[] iArr = new int[PhotoCoordinateLayoutInfoManager.PresentationType.values().length];
                try {
                    iArr[PhotoCoordinateLayoutInfoManager.PresentationType.Thumbnail.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PhotoCoordinateLayoutInfoManager.PresentationType.Preview.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PhotoCoordinateLayoutInfoManager.PresentationType.Detail.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f14503a = iArr;
            }
        }

        /* compiled from: PhotoThumbLineSection.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ int $position;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i) {
                super(0);
                this.$position = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onCenterPositionChange] position=" + this.$position;
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public d() {
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.b
        public final void a(int i) {
            kg8.i("PhotoThumbLineSection", new b(i), 2);
            PhotoThumbLineSection photoThumbLineSection = PhotoThumbLineSection.this;
            j0 j0Var = photoThumbLineSection.k;
            j0 j0Var2 = null;
            if (j0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbLineWindowLoadingStrategy");
                j0Var = null;
            }
            j0Var.b(i);
            PhotoPagerSection g0 = photoThumbLineSection.g0();
            if (g0 != null) {
                PathInterpolator pathInterpolator = PhotoPagerSection.X;
                g0.A0(i, false);
            }
            j0 j0Var3 = photoThumbLineSection.k;
            if (j0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbLineWindowLoadingStrategy");
            } else {
                j0Var2 = j0Var3;
            }
            j0Var2.t();
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.b
        public final boolean b(int i, PhotoCoordinateLayoutInfoManager.PresentationType presentationType) {
            boolean z;
            Intrinsics.checkNotNullParameter(presentationType, "presentationType");
            int i2 = a.f14503a[presentationType.ordinal()];
            boolean z2 = true;
            if (i2 == 1 || i2 == 2) {
                return false;
            }
            if (i2 == 3) {
                qch a0 = PhotoThumbLineSection.a0(PhotoThumbLineSection.this, i);
                if (a0 == null) {
                    return false;
                }
                if (!a0.g) {
                    if (tgc.i(a0.j, 0.0d, 0.001d) || tgc.i(a0.j, 1.0d, 0.001d)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        z2 = false;
                    }
                }
                return z2;
            }
            throw new NoWhenBranchMatchedException();
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.b
        public final PhotoItemViewData c(int i) {
            return PhotoThumbLineSection.this.i0(i);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.b
        public final double d(int i, PhotoCoordinateLayoutInfoManager.PresentationType presentationType) {
            Intrinsics.checkNotNullParameter(presentationType, "presentationType");
            int i2 = a.f14503a[presentationType.ordinal()];
            if (!(i2 == 1 || i2 == 2)) {
                if (i2 == 3) {
                    qch a0 = PhotoThumbLineSection.a0(PhotoThumbLineSection.this, i);
                    if (a0 != null) {
                        return a0.j;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return 0.0d;
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.b
        public final MutableLiveData e() {
            return PhotoThumbLineSection.b0(PhotoThumbLineSection.this).H().g;
        }
    }

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public final class e implements ubh.a {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public e() {
        }

        @Override // com.oplus.aiunit.vision.ubh.a
        public final com.oplus.gallery.photo_page.widget.seekbar.c a() {
            return PhotoThumbLineSection.b0(PhotoThumbLineSection.this).U().s.getValue();
        }

        @Override // com.oplus.aiunit.vision.ubh.a
        public final MutableStateFlow b() {
            return PhotoThumbLineSection.b0(PhotoThumbLineSection.this).H().f;
        }

        @Override // com.oplus.aiunit.vision.ubh.a
        public final MutableLiveData c() {
            return PhotoThumbLineSection.b0(PhotoThumbLineSection.this).U().h;
        }

        @Override // com.oplus.aiunit.vision.ubh.a
        public final qdh d() {
            qdh qdh = PhotoThumbLineSection.this.d;
            if (qdh != null) {
                return qdh;
            }
            Intrinsics.throwUninitializedPropertyAccessException("proxySeekbar");
            return null;
        }

        @Override // com.oplus.aiunit.vision.ubh.a
        public final rdh e() {
            rdh rdh = PhotoThumbLineSection.this.e;
            if (rdh != null) {
                return rdh;
            }
            Intrinsics.throwUninitializedPropertyAccessException("playbackSizeSpecCalculator");
            return null;
        }
    }

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public final class f implements xth.a {

        /* renamed from: a  reason: collision with root package name */
        public final nxg f14505a = new nxg();

        /* compiled from: PhotoThumbLineSection.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $position;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i) {
                super(0);
                this.$position = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return cic.a(new StringBuilder("[overridePreviewMaskViewDataIfNeed] position : "), this.$position, " , viewData is null ,return.");
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public f() {
        }

        @Override // com.oplus.aiunit.vision.xth.a
        public final void a(int i) {
            PhotoThumbLineSection photoThumbLineSection = PhotoThumbLineSection.this;
            PhotoItemViewData i0 = photoThumbLineSection.i0(i);
            if (i0 == null) {
                kg8.u("PhotoThumbLineSection", null, new r(i), 2);
            } else {
                photoThumbLineSection.D().E().q(i0, new etk.b(2));
            }
        }

        @Override // com.oplus.aiunit.vision.xth.a
        public final void b(xth.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "listener");
            PhotoPagerSection g0 = PhotoThumbLineSection.this.g0();
            if (g0 != null) {
                g0.y0(bVar);
            }
        }

        @Override // com.oplus.aiunit.vision.xth.a
        public final void c(int i, xth.q qVar) {
            Intrinsics.checkNotNullParameter(qVar, Constants.METHOD_CALLBACK);
            PhotoThumbLineSection photoThumbLineSection = PhotoThumbLineSection.this;
            PhotoItemViewData i0 = photoThumbLineSection.i0(i);
            if (i0 == null) {
                kg8.u("PhotoThumbLineSection", null, new q(i), 2);
                qVar.invoke((xth.q) null);
                return;
            }
            tjf.t(photoThumbLineSection.D().E(), i0, new etk.b(2), null, new p(qVar), 24);
        }

        @Override // com.oplus.aiunit.vision.xth.a
        public final void d(int i, xth.c cVar) {
            float f;
            Intrinsics.checkNotNullParameter(cVar, "previewSpec");
            PhotoItemViewData i0 = PhotoThumbLineSection.this.i0(i);
            if (i0 == null) {
                kg8.i("PhotoThumbLineSection", new a(i), 2);
            } else if (exf.b(i0)) {
                fvm a2 = com.oplus.gallery.photo_page.viewmodel.pagemanagement.q.a(i0, null);
                cy0 a3 = dy0.a(a2.f4302a, cVar.b);
                this.f14505a.d(a2, a3);
                Function0<Float> function0 = a3.g;
                if (function0 != null) {
                    f = function0.invoke().floatValue();
                } else {
                    f = Float.NaN;
                }
                cVar.f12264a = f;
            }
        }

        @Override // com.oplus.aiunit.vision.xth.a
        public final Drawable e(String str) {
            Intrinsics.checkNotNullParameter(str, "id");
            PhotoInputArgumentsViewModel.f value = PhotoThumbLineSection.b0(PhotoThumbLineSection.this).J().g.getValue();
            if (value != null && Intrinsics.areEqual(value.c, str)) {
                return value.e;
            }
            return null;
        }

        @Override // com.oplus.aiunit.vision.xth.a
        public final d.c f(int i) {
            PhotoPagerSection g0 = PhotoThumbLineSection.this.g0();
            if (g0 != null) {
                return g0.i0(i);
            }
            return d.c.C0974c.b;
        }

        @Override // com.oplus.aiunit.vision.xth.a
        public final void g(xth.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "listener");
            PhotoPagerSection g0 = PhotoThumbLineSection.this.g0();
            if (g0 != null) {
                g0.c0(bVar);
            }
        }

        @Override // com.oplus.aiunit.vision.xth.a
        public final MutableStateFlow h() {
            return PhotoThumbLineSection.b0(PhotoThumbLineSection.this).H().f;
        }

        @Override // com.oplus.aiunit.vision.xth.a
        public final void i(com.oplus.gallery.photo_page.viewmodel.pagemanagement.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "operation");
            PhotoPageManagementViewModel.K(PhotoThumbLineSection.b0(PhotoThumbLineSection.this).S(), aVar, "operator_token_thumb_line_preview_mask");
        }
    }

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class g {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14506a;

        static {
            int[] iArr = new int[PerformanceLevelUtils.PerformanceLevel.values().length];
            try {
                iArr[PerformanceLevelUtils.PerformanceLevel.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PerformanceLevelUtils.PerformanceLevel.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PerformanceLevelUtils.PerformanceLevel.MIDDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14506a = iArr;
        }
    }

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getControlSlotSize] maxVisibleSize < 0";
        }
    }

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ float $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(float f) {
            super(0);
            this.$it = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getControlSlotSize] dataRangeTimes = " + this.$it;
        }
    }

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 PhotoThumbLineSection.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoThumbLineSection\n*L\n1#1,432:1\n72#2:433\n73#2:436\n389#3,2:434\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class j implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoThumbLineSection f14507a;

        public j(PhotoThumbLineSection photoThumbLineSection) {
            this.f14507a = photoThumbLineSection;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            view.removeOnLayoutChangeListener(this);
            PhotoThumbLineSection.k0(this.f14507a, "screen_mode", false, false, 6);
        }
    }

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onAppUiStateChanged] windowWidth has not changed. return";
        }
    }

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onAppUiStateChanged] thumbLineWindowLoadingStrategy is not initialized. return";
        }
    }

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<Unit> {
        final /* synthetic */ View $view;
        final /* synthetic */ PhotoThumbLineSection this$0;

        /* compiled from: PhotoThumbLineSection.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkSupportThumbLineStyle] ignore, thumbLine is instantiated repeatedly , check onViewCreated returns";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(PhotoThumbLineSection photoThumbLineSection, View view) {
            super(0);
            this.this$0 = photoThumbLineSection;
            this.$view = view;
        }

        /* JADX WARNING: Removed duplicated region for block: B:36:0x00e1  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 1222
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection.m.invoke():void");
        }
    }

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onWindowInsetsChanged]";
        }
    }

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public static final class o implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14508a;

        public o(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14508a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14508a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14508a;
        }

        public final int hashCode() {
            return this.f14508a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14508a.invoke(obj);
        }
    }

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public static final class p implements tv5, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14509a;

        public p(xth.q qVar) {
            Intrinsics.checkNotNullParameter(qVar, "function");
            this.f14509a = qVar;
        }

        @Override // com.oplus.aiunit.vision.tv5
        public final /* synthetic */ void a(Drawable drawable) {
            this.f14509a.invoke(drawable);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof tv5) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14509a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14509a;
        }

        public final int hashCode() {
            return this.f14509a.hashCode();
        }
    }

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<String> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[get thumbLineMaxVisibleSize] layoutInfoManager.isInitialized = false.";
        }
    }

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $inDetailsMode;
        final /* synthetic */ boolean $isScaled;
        final /* synthetic */ boolean $isVisible;
        final /* synthetic */ String $reason;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(String str, boolean z, boolean z2, boolean z3) {
            super(0);
            this.$reason = str;
            this.$isVisible = z;
            this.$isScaled = z2;
            this.$inDetailsMode = z3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateThumbLineVisibility] reason: " + this.$reason + ", isVisible: " + this.$isVisible + ", isScaled: " + this.$isScaled + ", inDetailsMode: " + this.$inDetailsMode;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoThumbLineSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
        this.t = ((PhotoViewModel) aoj.B0()).S().f.b.getValue().g;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000b, code lost:
        if (r2.n() == true) goto L_0x000f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.qch a0(com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection r1, int r2) {
        /*
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r2 = r1.i0(r2)
            if (r2 == 0) goto L_0x000e
            boolean r2 = r2.n()
            r0 = 1
            if (r2 != r0) goto L_0x000e
            goto L_0x000f
        L_0x000e:
            r0 = 0
        L_0x000f:
            if (r0 != 0) goto L_0x0013
            r1 = 0
            goto L_0x0025
        L_0x0013:
            java.lang.Object r1 = r1.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r1 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r1
            com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel r1 = r1.U()
            androidx.lifecycle.MutableLiveData<com.oplus.aiunit.vision.qch> r1 = r1.h
            java.lang.Object r1 = r1.getValue()
            com.oplus.aiunit.vision.qch r1 = (com.oplus.aiunit.vision.qch) r1
        L_0x0025:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection.a0(com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection, int):com.oplus.aiunit.vision.qch");
    }

    public static final /* synthetic */ PhotoViewModel b0(PhotoThumbLineSection photoThumbLineSection) {
        return photoThumbLineSection.D();
    }

    public static final void c0(PhotoThumbLineSection photoThumbLineSection) {
        int i2;
        twc second = photoThumbLineSection.D().L().q().getValue().getSecond();
        klg value = ((PhotoViewModel) photoThumbLineSection.f13946a.B0()).S().f.b.getValue();
        if (Intrinsics.areEqual(second, twc.p) || Intrinsics.areEqual(second, twc.o)) {
            i2 = 17170445;
        } else {
            klg klg = klg.k;
            if (Intrinsics.areEqual(value, klg)) {
                i2 = klg.g;
            } else {
                i2 = photoThumbLineSection.t;
            }
        }
        ThumbLineRecyclerView thumbLineRecyclerView = photoThumbLineSection.g;
        if (thumbLineRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
            thumbLineRecyclerView = null;
        }
        thumbLineRecyclerView.setBackgroundColor(thumbLineRecyclerView.getContext().getColor(i2));
    }

    public static final void d0(PhotoThumbLineSection photoThumbLineSection) {
        boolean z;
        boolean z2;
        if (photoThumbLineSection.g != null) {
            Boolean value = photoThumbLineSection.D().L().w.getValue();
            boolean z3 = false;
            if (value == null) {
                z = false;
            } else {
                z = value.booleanValue();
            }
            Boolean value2 = photoThumbLineSection.D().I().l.getValue();
            if (value2 == null) {
                z2 = false;
            } else {
                z2 = value2.booleanValue();
            }
            ThumbLineRecyclerView thumbLineRecyclerView = photoThumbLineSection.g;
            if (thumbLineRecyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
                thumbLineRecyclerView = null;
            }
            if (!z && !z2) {
                z3 = true;
            }
            thumbLineRecyclerView.setUserInputEnabled(z3);
        }
    }

    public static /* synthetic */ void k0(PhotoThumbLineSection photoThumbLineSection, String str, boolean z, boolean z2, int i2) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        photoThumbLineSection.j0(str, z, z2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:87:0x01b4  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01c0  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01c3  */
    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void E(com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder.b r11) {
        /*
        // Method dump skipped, instructions count: 507
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection.E(com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$b):void");
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final boolean F(boolean z) {
        ThumbLineRecyclerView thumbLineRecyclerView = this.g;
        if (thumbLineRecyclerView == null) {
            return false;
        }
        if (thumbLineRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
            thumbLineRecyclerView = null;
        }
        thumbLineRecyclerView.stopScroll();
        return false;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(view, "view");
        D().U().n.observe(this, new o(new pzg(new m(this, view))));
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void T() {
        if (this.v) {
            PhotoPagerSection g0 = g0();
            if (g0 != null) {
                c cVar = this.r;
                Intrinsics.checkNotNullParameter(cVar, "listener");
                synchronized (g0.g) {
                    g0.g.remove(cVar);
                }
            }
            D().H().e.removeObserver(this.u);
            PhotoPagerSection g02 = g0();
            if (g02 != null) {
                szg szg = this.x;
                Intrinsics.checkNotNullParameter(szg, "listener");
                synchronized (g02.h) {
                    g02.h.remove(szg);
                }
            }
            hzg hzg = this.m;
            if (hzg == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoThumbLineCoordinator");
                hzg = null;
            }
            cu4[] cu4Arr = hzg.f6921a;
            for (cu4 cu4 : cu4Arr) {
                cu4.b = null;
            }
            for (cu4 cu42 : cu4Arr) {
                cu42.g();
            }
            hzg.b.clear();
            hzg.d = null;
            ((ThumbLineDebugger) this.w.getValue()).getClass();
            j0 j0Var = this.k;
            if (j0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbLineWindowLoadingStrategy");
                j0Var = null;
            }
            j0.d dVar = j0Var.b;
            dVar.c = null;
            dVar.d = null;
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void V(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        kg8.i("PhotoThumbLineSection", n.INSTANCE, 2);
        e0();
    }

    public final void e0() {
        View view = this.s;
        if (view != null) {
            view.post(new sye(this, 6));
        }
    }

    public final int f0() {
        float f2;
        int h0 = h0();
        int i2 = -1;
        if (h0 < 0) {
            kg8.c("PhotoThumbLineSection", 3, h.INSTANCE);
            return -1;
        }
        Lazy lazy = PerformanceLevelUtils.f14058a;
        PerformanceLevelUtils.PerformanceLevel performanceLevel = (PerformanceLevelUtils.PerformanceLevel) PerformanceLevelUtils.b.getValue();
        if (performanceLevel != null) {
            i2 = g.f14506a[performanceLevel.ordinal()];
        }
        if (i2 == 1 || i2 == 2) {
            f2 = 1.1f;
        } else if (i2 != 3) {
            f2 = 1.5f;
        } else {
            f2 = 1.3f;
        }
        kg8.c("PhotoThumbLineSection", 3, new i(f2));
        return RangesKt.coerceAtLeast((int) (((float) h0) * f2), h0 + 6);
    }

    public final PhotoPagerSection g0() {
        return (PhotoPagerSection) ((PhotoFragment) this.f13946a.w1()).getSections().a(PhotoPagerSection.class);
    }

    public final int h0() {
        int i2;
        Resources resources;
        DisplayMetrics displayMetrics;
        if (this.i == null) {
            kg8.c("PhotoThumbLineSection", 3, q.INSTANCE);
            return -1;
        }
        Context B = B();
        if (B == null || (resources = B.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            i2 = ogj.g;
        } else {
            i2 = displayMetrics.widthPixels;
        }
        float f2 = (float) i2;
        PhotoCoordinateLayoutInfoManager photoCoordinateLayoutInfoManager = this.i;
        if (photoCoordinateLayoutInfoManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutInfoManager");
            photoCoordinateLayoutInfoManager = null;
        }
        return ((int) (f2 / PhotoCoordinateLayoutInfoManager.a(photoCoordinateLayoutInfoManager, PhotoCoordinateLayoutInfoManager.ContentType.Image, null, null, false, 14).f14518a)) + 1;
    }

    public final PhotoItemViewData i0(int i2) {
        v2h i3 = e7j.i(D().H());
        if (i3 != null) {
            return i3.a(i2);
        }
        return null;
    }

    public final void j0(String str, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        PhotoPagerSection g0;
        boolean z5;
        boolean z6 = false;
        ThumbLineRecyclerView thumbLineRecyclerView = null;
        if (z) {
            z3 = false;
        } else {
            Boolean bool = this.y;
            if (bool != null) {
                bool.booleanValue();
                if (!Intrinsics.areEqual(D().I().m.getValue(), Boolean.TRUE)) {
                    bool = null;
                }
                if (bool != null) {
                    z3 = bool.booleanValue();
                    this.z = Boolean.valueOf(z3);
                }
            }
            PhotoPagerSection g02 = g0();
            if (g02 != null) {
                z3 = PhotoPagerSection.m0(g02);
            } else {
                z3 = false;
            }
            this.z = Boolean.valueOf(z3);
        }
        boolean j2 = brf.j(D().I());
        Boolean value = D().S().A.getValue();
        if (value == null) {
            value = Boolean.FALSE;
        }
        boolean booleanValue = value.booleanValue();
        if (z3 || j2 || booleanValue) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (this.g != null) {
            Lazy lazy = this.A;
            boolean e2 = ((k6f) lazy.getValue()).e();
            boolean f2 = ((k6f) lazy.getValue()).f();
            if (e2 || f2) {
                z5 = true;
            } else {
                z5 = false;
            }
            ThumbLineRecyclerView thumbLineRecyclerView2 = this.g;
            if (thumbLineRecyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
                thumbLineRecyclerView2 = null;
            }
            if (zln.i(thumbLineRecyclerView2) != z4 || z5) {
                if (z2 && z4) {
                    k6f.h((k6f) lazy.getValue(), 0.0f, 0.1f, new lzg(this), new mzg(this), null, 0.0f, 48);
                } else if (z2) {
                    k6f.c((k6f) lazy.getValue(), 0.0f, 0.1f, new nzg(this), new ozg(this), null, 16);
                } else if (z4) {
                    ThumbLineRecyclerView thumbLineRecyclerView3 = this.g;
                    if (thumbLineRecyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
                        thumbLineRecyclerView3 = null;
                    }
                    thumbLineRecyclerView3.setAlpha(1.0f);
                    ThumbLineRecyclerView thumbLineRecyclerView4 = this.g;
                    if (thumbLineRecyclerView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
                    } else {
                        thumbLineRecyclerView = thumbLineRecyclerView4;
                    }
                    thumbLineRecyclerView.setVisibility(0);
                } else {
                    ThumbLineRecyclerView thumbLineRecyclerView5 = this.g;
                    if (thumbLineRecyclerView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
                        thumbLineRecyclerView5 = null;
                    }
                    thumbLineRecyclerView5.setAlpha(0.0f);
                    ThumbLineRecyclerView thumbLineRecyclerView6 = this.g;
                    if (thumbLineRecyclerView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
                    } else {
                        thumbLineRecyclerView = thumbLineRecyclerView6;
                    }
                    thumbLineRecyclerView.setVisibility(4);
                }
                z6 = true;
            }
        }
        if (z6 && (g0 = g0()) != null) {
            g0.z0(!z4);
        }
        PhotoPageManagementViewModel S = D().S();
        S.getClass();
        qi8.b("PhotoPageManagementViewModel-fun-updateThumblineVisibility", new rkg(S, z4));
        kg8.c("PhotoThumbLineSection", 3, new r(str, z4, z3, j2));
    }
}
