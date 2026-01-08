package com.oplus.gallery.videoeditorpage.video.business.exportolive;

import android.content.Context;
import android.graphics.RectF;
import android.os.Build;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.coui.appcompat.statelistutil.COUIStateListUtil;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.e0m;
import com.oplus.aiunit.vision.f4j;
import com.oplus.aiunit.vision.gf3;
import com.oplus.aiunit.vision.h6i;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.ii7;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.l2a;
import com.oplus.aiunit.vision.mkn;
import com.oplus.aiunit.vision.n7h;
import com.oplus.aiunit.vision.o7h;
import com.oplus.aiunit.vision.pi7;
import com.oplus.aiunit.vision.qdn;
import com.oplus.aiunit.vision.rpa;
import com.oplus.aiunit.vision.t65;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.tgn;
import com.oplus.aiunit.vision.uh6;
import com.oplus.aiunit.vision.vh6;
import com.oplus.aiunit.vision.wcj;
import com.oplus.aiunit.vision.wh6;
import com.oplus.aiunit.vision.x3b;
import com.oplus.aiunit.vision.xh6;
import com.oplus.aiunit.vision.xsk;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.videoeditor.utils.VideoResolutionType;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.GalleryVideoThumbnailView;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.b;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: EditorExportOliveUIController.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/exportolive/EditorExportOliveUIController;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorBaseUIController;", "", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EditorExportOliveUIController extends EditorBaseUIController<Object> {
    public boolean A;
    public long B;
    public boolean D;
    public h6i E;
    public pi7 F;
    public mkn G;
    public long H;
    public final o7h O;
    public boolean Q;
    public final ch6 s;
    public final long v;
    public long w;
    public long x;
    public long y;
    public int z;
    public final Lazy t = LazyKt.lazy(new d(this));
    public final Lazy u = LazyKt.lazy(new e(this));
    public boolean C = true;
    public final Lazy P = LazyKt.lazy(f.INSTANCE);
    public final Semaphore R = new Semaphore(0);
    public final Lazy S = LazyKt.lazy(new g(this));
    public final Lazy T = LazyKt.lazy(new k(this));
    public final Lazy U = LazyKt.lazy(new j(this));
    public final vh6 V = new vh6(this, 0);
    public final i W = new i(this);
    public final h X = new h(this);

    /* compiled from: EditorExportOliveUIController.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "PickerHelper.pickerList is null or Empty ";
        }
    }

    /* compiled from: EditorExportOliveUIController.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ EditorExportOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(EditorExportOliveUIController editorExportOliveUIController) {
            super(0);
            this.this$0 = editorExportOliveUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "totalTime=" + this.this$0.v + ", pickerItemInfo=" + this.this$0.O;
        }
    }

    /* compiled from: EditorExportOliveUIController.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<View> {
        final /* synthetic */ EditorExportOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(EditorExportOliveUIController editorExportOliveUIController) {
            super(0);
            this.this$0 = editorExportOliveUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.k.findViewById(R$id.action_bar_back);
        }
    }

    /* compiled from: EditorExportOliveUIController.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<View> {
        final /* synthetic */ EditorExportOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(EditorExportOliveUIController editorExportOliveUIController) {
            super(0);
            this.this$0 = editorExportOliveUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.k.findViewById(R$id.action_bar_done);
        }
    }

    /* compiled from: EditorExportOliveUIController.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<ExecutorService> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorService invoke() {
            return Executors.newFixedThreadPool(1, new ThreadFactoryBuilder().setNameFormat("export_olive-%d").build());
        }
    }

    /* compiled from: EditorExportOliveUIController.kt */
    /* loaded from: classes11.dex */
    public static final class g extends Lambda implements Function0<ExportPlayBackView> {
        final /* synthetic */ EditorExportOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(EditorExportOliveUIController editorExportOliveUIController) {
            super(0);
            this.this$0 = editorExportOliveUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExportPlayBackView invoke() {
            return (ExportPlayBackView) this.this$0.k.findViewById(R$id.preview_export_video);
        }
    }

    /* compiled from: EditorExportOliveUIController.kt */
    /* loaded from: classes11.dex */
    public static final class h implements ii7<f4j> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditorExportOliveUIController f15733a;

        /* compiled from: EditorExportOliveUIController.kt */
        @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.exportolive.EditorExportOliveUIController$mExportListener$1$onExportComplete$1", f = "EditorExportOliveUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes11.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

            public a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    kim.g(R$string.videoeditor_editor_export_fail);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: EditorExportOliveUIController.kt */
        /* loaded from: classes11.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "resultData is null";
            }
        }

        /* compiled from: EditorExportOliveUIController.kt */
        @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.exportolive.EditorExportOliveUIController$mExportListener$1$onExportComplete$4", f = "EditorExportOliveUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes11.dex */
        public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ EditorExportOliveUIController this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(EditorExportOliveUIController editorExportOliveUIController, Continuation<? super c> continuation) {
                super(2, continuation);
                this.this$0 = editorExportOliveUIController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    EditorExportOliveUIController editorExportOliveUIController = this.this$0;
                    if (editorExportOliveUIController.C) {
                        editorExportOliveUIController.s.b0(editorExportOliveUIController.y);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: EditorExportOliveUIController.kt */
        @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.exportolive.EditorExportOliveUIController$mExportListener$1$onProcess$1", f = "EditorExportOliveUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes11.dex */
        public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ float $process;
            int label;
            final /* synthetic */ EditorExportOliveUIController this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(EditorExportOliveUIController editorExportOliveUIController, float f, Continuation<? super d> continuation) {
                super(2, continuation);
                this.this$0 = editorExportOliveUIController;
                this.$process = f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new d(this.this$0, this.$process, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    h6i h6i = this.this$0.E;
                    if (h6i != null) {
                        h6i.o((int) this.$process);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public h(EditorExportOliveUIController editorExportOliveUIController) {
            this.f15733a = editorExportOliveUIController;
        }

        @Override // com.oplus.aiunit.vision.ii7
        public final void a(float f) {
            EditorExportOliveUIController editorExportOliveUIController = this.f15733a;
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(editorExportOliveUIController), null, null, new d(editorExportOliveUIController, f, null), 3, null);
        }

        /* JADX WARNING: Removed duplicated region for block: B:40:0x00c2  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x00c5  */
        /* JADX WARNING: Removed duplicated region for block: B:44:0x00e6  */
        /* JADX WARNING: Removed duplicated region for block: B:50:0x0107  */
        /* JADX WARNING: Removed duplicated region for block: B:53:0x0120  */
        /* JADX WARNING: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
        @Override // com.oplus.aiunit.vision.ii7
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void b(com.oplus.aiunit.vision.eme<com.oplus.aiunit.vision.f4j> r25) {
            /*
            // Method dump skipped, instructions count: 292
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.exportolive.EditorExportOliveUIController.h.b(com.oplus.aiunit.vision.eme):void");
        }
    }

    /* compiled from: EditorExportOliveUIController.kt */
    /* loaded from: classes11.dex */
    public static final class i implements b.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditorExportOliveUIController f15734a;

        public i(EditorExportOliveUIController editorExportOliveUIController) {
            this.f15734a = editorExportOliveUIController;
        }

        @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b.a
        public final void a(int i) {
            EditorExportOliveUIController editorExportOliveUIController = this.f15734a;
            if (i == 1 || (editorExportOliveUIController.z == 1 && i == 2)) {
                if (!editorExportOliveUIController.A) {
                    editorExportOliveUIController.s.n0();
                    editorExportOliveUIController.j0().setShowTrimTime(true);
                }
                editorExportOliveUIController.A = true;
            }
            if (editorExportOliveUIController.A && i == 0) {
                editorExportOliveUIController.A = false;
            }
            editorExportOliveUIController.z = i;
            if (i == 0) {
                editorExportOliveUIController.j0().setShowTrimTime(false);
                if (editorExportOliveUIController.D) {
                    ((ExportPlayBackView) editorExportOliveUIController.S.getValue()).performClick();
                }
                editorExportOliveUIController.D = false;
            }
        }

        @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b.a
        public final void b(int i) {
            EditorExportOliveUIController editorExportOliveUIController = this.f15734a;
            if (editorExportOliveUIController.A) {
                long floor = ((long) Math.floor((((double) i) / editorExportOliveUIController.k0().getPixelPerMicrosecond()) + 0.5d)) / ((long) 1000);
                editorExportOliveUIController.B = floor;
                long coerceIn = RangesKt.coerceIn(floor, 0L, editorExportOliveUIController.v);
                int l0 = editorExportOliveUIController.l0(floor);
                VideoOliveCoverView j0 = editorExportOliveUIController.j0();
                Intrinsics.checkNotNullExpressionValue(j0, "<get-thumbOliveCoverView>(...)");
                long j = editorExportOliveUIController.v;
                int i2 = VideoOliveCoverView.Q;
                j0.a(coerceIn, j, false, l0);
                VideoOliveCoverView j02 = editorExportOliveUIController.j0();
                Context context = editorExportOliveUIController.c;
                Intrinsics.checkNotNullExpressionValue(context, "mContext");
                j02.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                long j2 = editorExportOliveUIController.v;
                if (coerceIn <= j2) {
                    String a2 = qdn.a(coerceIn, context);
                    if (j02.r != j2) {
                        j02.r = j2;
                    }
                    if (!(a2 == null || a2.length() == j02.q.length())) {
                        j02.l = (int) (j02.o.measureText(a2) + ((float) (j02.m * 2)));
                        RectF rectF = j02.u;
                        RectF rectF2 = j02.n;
                        rectF.left = (rectF2.width() / ((float) 2)) + rectF2.left;
                        RectF rectF3 = j02.u;
                        rectF3.right = rectF3.left + ((float) j02.t);
                    }
                    Intrinsics.checkNotNull(a2);
                    j02.q = a2;
                    j02.A = RangesKt.coerceAtLeast(coerceIn, 0L);
                }
                editorExportOliveUIController.n0(coerceIn);
            }
        }
    }

    /* compiled from: EditorExportOliveUIController.kt */
    /* loaded from: classes11.dex */
    public static final class j extends Lambda implements Function0<VideoOliveCoverView> {
        final /* synthetic */ EditorExportOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(EditorExportOliveUIController editorExportOliveUIController) {
            super(0);
            this.this$0 = editorExportOliveUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final VideoOliveCoverView invoke() {
            return (VideoOliveCoverView) this.this$0.k.findViewById(R$id.video_cover_view);
        }
    }

    /* compiled from: EditorExportOliveUIController.kt */
    /* loaded from: classes11.dex */
    public static final class k extends Lambda implements Function0<GalleryVideoThumbnailView> {
        final /* synthetic */ EditorExportOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(EditorExportOliveUIController editorExportOliveUIController) {
            super(0);
            this.this$0 = editorExportOliveUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final GalleryVideoThumbnailView invoke() {
            return (GalleryVideoThumbnailView) this.this$0.k.findViewById(R$id.video_thumb_view);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorExportOliveUIController(Context context, ch6 ch6, uh6 uh6) {
        super(context, null, uh6);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        Intrinsics.checkNotNullParameter(uh6, "state");
        this.s = ch6;
        FrameLayout frameLayout = (FrameLayout) this.k.findViewById(R$id.toolbar_container);
        this.v = ch6.C() / ((long) 1000);
        n7h.f7473a.getClass();
        if (!t65.b(n7h.b())) {
            this.O = (o7h) n7h.b().get(0);
        } else {
            kg8.s("EditorExportOliveUIController", 3, null, a.INSTANCE, 4);
        }
        kg8.c("EditorExportOliveUIController", 3, new b(this));
        ch6.c(new c(this));
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void O() {
        k0().addOnLayoutChangeListener(this.V);
        ((View) this.t.getValue()).setOnClickListener(this);
        ((View) this.u.getValue()).setOnClickListener(this);
        ((ExportPlayBackView) this.S.getValue()).setOnClickListener(this);
        ch6 ch6 = this.s;
        ch6.b0(0);
        n0(0);
        if (Build.VERSION.SDK_INT >= 34 && ch6.t() != null) {
            Context context = this.c;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            this.G = new mkn(context, ch6);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void P() {
        super.P();
        k0().removeOnLayoutChangeListener(this.V);
        ((ExecutorService) this.P.getValue()).shutdownNow();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void f0(boolean z) {
        if (z && this.Q && k0().getScrollState() != 0) {
            long j2 = this.B;
            long j3 = this.y;
            if (j2 != j3) {
                m0(j3);
            }
            this.D = false;
            k0().b();
        }
    }

    public final VideoOliveCoverView j0() {
        return (VideoOliveCoverView) this.U.getValue();
    }

    public final GalleryVideoThumbnailView k0() {
        return (GalleryVideoThumbnailView) this.T.getValue();
    }

    public final int l0(long j2) {
        float f2;
        long j3 = this.v;
        int i2 = (j3 > 0 ? 1 : (j3 == 0 ? 0 : -1));
        long j4 = this.v;
        if (i2 > 0) {
            f2 = ((float) RangesKt.coerceIn(j2, 0L, j3)) / ((float) j4);
        } else {
            f2 = 0.0f;
        }
        return Math.round(f2 * ((float) ((int) Math.floor((k0().getPixelPerMicrosecond() * ((double) (j4 * ((long) 1000)))) + 0.5d))));
    }

    public final void m0(long j2) {
        int l0 = l0(j2);
        j0().a(j2, this.v, true, l0);
        k0().scrollTo(l0, 0);
    }

    public final void n0(long j2) {
        long j3 = (long) 3000;
        long j4 = this.v;
        long j5 = 0;
        long coerceAtLeast = RangesKt.coerceAtLeast(j4 - j3, 0L);
        this.y = j2;
        if (j4 > 3000 && j2 > 1500) {
            j5 = j2 >= j4 - 1500 ? coerceAtLeast : j2 - 1500;
        }
        this.w = j5;
        this.x = Math.min(j5 + j3, j4);
        this.s.b0(this.y);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, android.view.View.OnClickListener
    public final void onClick(View view) {
        Size size;
        Intrinsics.checkNotNullParameter(view, "v");
        if (!hel.b()) {
            int id = view.getId();
            if (id == R$id.action_bar_back) {
                BaseActivity baseActivity = this.m;
                baseActivity.setResult(0);
                baseActivity.finish();
                return;
            }
            int i2 = R$id.preview_export_video;
            ch6 ch6 = this.s;
            if (id == i2) {
                if (k0().getScrollState() == 0) {
                    this.C = false;
                    long j2 = (long) 1000;
                    ch6.m0(this.w * j2, this.x * j2);
                    return;
                }
                this.D = true;
            } else if (id == R$id.action_bar_done) {
                long j3 = this.B;
                long j4 = this.y;
                if (j3 != j4) {
                    m0(j4);
                }
                k0().b();
                this.C = true;
                o7h o7h = this.O;
                if (o7h != null) {
                    h6i h6i = this.E;
                    if (h6i == null) {
                        Context context = this.c;
                        Intrinsics.checkNotNullExpressionValue(context, "mContext");
                        int a2 = e0m.a(context);
                        Context context2 = this.c;
                        Intrinsics.checkNotNullExpressionValue(context2, "mContext");
                        h6i.a aVar = new h6i.a(context2, false);
                        aVar.i(R$string.videoeditor_editor_exporting_olivephoto);
                        aVar.e(false);
                        aVar.l(this.c.getResources().getString(17039360), new x3b(this, 1));
                        h6i k2 = aVar.a();
                        k2.k();
                        k2.i(-1, Integer.valueOf(a2));
                        if (k2.l()) {
                            COUIHorizontalProgressBar cOUIHorizontalProgressBar = k2.f;
                            if (cOUIHorizontalProgressBar != null) {
                                cOUIHorizontalProgressBar.setProgressColor(COUIStateListUtil.createColorStateList(a2, a2));
                            }
                        } else {
                            kg8.e("ProgressDialog", "setProgressColor: progressBar uninit", null);
                        }
                        this.E = k2;
                    } else if (!h6i.f()) {
                        h6i h6i2 = this.E;
                        if (h6i2 != null) {
                            h6i2.o(0);
                        }
                        h6i h6i3 = this.E;
                        if (h6i3 != null) {
                            h6i3.k();
                        }
                    }
                    int c2 = tgn.e.a().c();
                    Size size2 = new Size(o7h.g, o7h.h);
                    Size b2 = l2a.b(VideoResolutionType.R_4K);
                    Intrinsics.checkNotNullParameter(size2, "<this>");
                    Intrinsics.checkNotNullParameter(b2, "targetSize");
                    if (b2.getWidth() <= 0 || b2.getHeight() <= 0 || size2.getWidth() <= 0 || size2.getHeight() <= 0 || (xsk.c(b2) >= xsk.c(size2) && xsk.d(b2) >= xsk.d(size2))) {
                        size = size2;
                    } else {
                        float max = Math.max(((float) xsk.c(size2)) / ((float) xsk.c(b2)), ((float) xsk.d(size2)) / ((float) xsk.d(b2)));
                        size = new Size(tgc.x(((float) size2.getWidth()) / max), tgc.x(((float) size2.getHeight()) / max));
                    }
                    float coerceAtMost = RangesKt.coerceAtMost(ch6.t().getNodeFps(), 60.0f);
                    kg8.c("EditorExportOliveUIController", 3, new wh6(size, size2, coerceAtMost, this));
                    long j5 = (long) 1000;
                    wcj wcj = new wcj(this.w * j5, this.x * j5, coerceAtMost, c2, size, o7h.n, 1L, 960);
                    pi7 pi7 = new pi7(this.s, this.G, wcj, null, this.X);
                    long j6 = this.y;
                    long j7 = j5 * j6;
                    if (j6 == this.v) {
                        j7--;
                    }
                    pi7.k = j7;
                    pi7.l = true;
                    kg8.c("EditorExportOliveUIController", 3, new xh6(wcj, this));
                    ((ExecutorService) this.P.getValue()).submit(new gf3(2, this, pi7));
                }
            }
        }
    }

    /* compiled from: EditorExportOliveUIController.kt */
    /* loaded from: classes11.dex */
    public static final class c implements rpa {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditorExportOliveUIController f15732a;

        public c(EditorExportOliveUIController editorExportOliveUIController) {
            this.f15732a = editorExportOliveUIController;
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void onHardwareError(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "stringInfo");
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void s0(long j) {
            EditorExportOliveUIController editorExportOliveUIController = this.f15732a;
            ch6 ch6 = editorExportOliveUIController.s;
            if (ch6.s() >= editorExportOliveUIController.x - ((long) 100)) {
                ch6.b0(editorExportOliveUIController.y);
            }
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void u1(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "exceptionString");
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void U() {
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void p() {
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void Q0(long j) {
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void L(long j, boolean z) {
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void d1(long j, long j2, boolean z) {
        }
    }
}
