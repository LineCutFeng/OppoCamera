package com.oplus.gallery.videoeditorpage.video.business.exportolive;

import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lpa;
import com.oplus.aiunit.vision.lw6;
import com.oplus.aiunit.vision.obe;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.ydn;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: VideoEditorExportOliveUIScheme.kt */
@SourceDebugExtension({"SMAP\nVideoEditorExportOliveUIScheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditorExportOliveUIScheme.kt\ncom/oplus/gallery/videoeditorpage/video/business/exportolive/VideoEditorExportOliveUIScheme\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,260:1\n1#2:261\n*E\n"})
/* loaded from: classes11.dex */
public final class VideoEditorExportOliveUIScheme implements lpa {

    /* renamed from: a  reason: collision with root package name */
    public final BaseActivity f15736a;
    public final ViewGroup b;
    public final ch6 c;
    public final Lazy f;
    public final j k;
    public final lw6 l;
    public final Lazy m;
    public final Lazy d = LazyKt.lazy(new e(this));
    public final Lazy e = LazyKt.lazy(new i(this));
    public final Lazy g = LazyKt.lazy(new a(this));
    public final Lazy h = LazyKt.lazy(new b(this));
    public final Lazy i = LazyKt.lazy(new d(this));
    public final Lazy j = LazyKt.lazy(new k(this));

    /* compiled from: VideoEditorExportOliveUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<RelativeLayout> {
        final /* synthetic */ VideoEditorExportOliveUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(VideoEditorExportOliveUIScheme videoEditorExportOliveUIScheme) {
            super(0);
            this.this$0 = videoEditorExportOliveUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            return (RelativeLayout) this.this$0.b.findViewById(R$id.action_bar);
        }
    }

    /* compiled from: VideoEditorExportOliveUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<View> {
        final /* synthetic */ VideoEditorExportOliveUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(VideoEditorExportOliveUIScheme videoEditorExportOliveUIScheme) {
            super(0);
            this.this$0 = videoEditorExportOliveUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.b.findViewById(R$id.bottom_safe);
        }
    }

    /* compiled from: VideoEditorExportOliveUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<pd6> {
        final /* synthetic */ VideoEditorExportOliveUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(VideoEditorExportOliveUIScheme videoEditorExportOliveUIScheme) {
            super(0);
            this.this$0 = videoEditorExportOliveUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final pd6 invoke() {
            return new pd6(this.this$0.f15736a.k(), false);
        }
    }

    /* compiled from: VideoEditorExportOliveUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<ExportPlayBackView> {
        final /* synthetic */ VideoEditorExportOliveUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(VideoEditorExportOliveUIScheme videoEditorExportOliveUIScheme) {
            super(0);
            this.this$0 = videoEditorExportOliveUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExportPlayBackView invoke() {
            return (ExportPlayBackView) this.this$0.b.findViewById(R$id.preview_export_video);
        }
    }

    /* compiled from: VideoEditorExportOliveUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<View> {
        final /* synthetic */ VideoEditorExportOliveUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(VideoEditorExportOliveUIScheme videoEditorExportOliveUIScheme) {
            super(0);
            this.this$0 = videoEditorExportOliveUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.b.findViewById(R$id.start_safe_area);
        }
    }

    /* compiled from: VideoEditorExportOliveUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyAppUiConfigChange]";
        }
    }

    /* compiled from: VideoEditorExportOliveUIScheme.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.exportolive.VideoEditorExportOliveUIScheme$onConfigurationChanged$1", f = "VideoEditorExportOliveUIScheme.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ VideoEditorExportOliveUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(VideoEditorExportOliveUIScheme videoEditorExportOliveUIScheme, Continuation<? super g> continuation) {
            super(2, continuation);
            this.this$0 = videoEditorExportOliveUIScheme;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ch6 ch6 = this.this$0.c;
                ch6.a0(2, ch6.B());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: VideoEditorExportOliveUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class h extends Lambda implements Function0<EditorPreviewView> {
        final /* synthetic */ VideoEditorExportOliveUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(VideoEditorExportOliveUIScheme videoEditorExportOliveUIScheme) {
            super(0);
            this.this$0 = videoEditorExportOliveUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final EditorPreviewView invoke() {
            return (EditorPreviewView) this.this$0.b.findViewById(R$id.engine_preview_layout);
        }
    }

    /* compiled from: VideoEditorExportOliveUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class i extends Lambda implements Function0<View> {
        final /* synthetic */ VideoEditorExportOliveUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(VideoEditorExportOliveUIScheme videoEditorExportOliveUIScheme) {
            super(0);
            this.this$0 = videoEditorExportOliveUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.b.findViewById(R$id.end_safe_area);
        }
    }

    /* compiled from: VideoEditorExportOliveUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class j implements obe {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ VideoEditorExportOliveUIScheme f15739a;

        public j(VideoEditorExportOliveUIScheme videoEditorExportOliveUIScheme) {
            this.f15739a = videoEditorExportOliveUIScheme;
        }

        @Override // com.oplus.aiunit.vision.obe
        public final void Y0(WindowInsetsCompat windowInsetsCompat) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            this.f15739a.a();
        }
    }

    /* compiled from: VideoEditorExportOliveUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class k extends Lambda implements Function0<FrameLayout> {
        final /* synthetic */ VideoEditorExportOliveUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(VideoEditorExportOliveUIScheme videoEditorExportOliveUIScheme) {
            super(0);
            this.this$0 = videoEditorExportOliveUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return (FrameLayout) this.this$0.b.findViewById(R$id.toolbar_container);
        }
    }

    public VideoEditorExportOliveUIScheme(BaseActivity baseActivity, ViewGroup viewGroup, ch6 ch6) {
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        this.f15736a = baseActivity;
        this.b = viewGroup;
        this.c = ch6;
        Lazy lazy = LazyKt.lazy(new h(this));
        this.f = lazy;
        j jVar = new j(this);
        this.k = jVar;
        lw6 lw6 = new lw6();
        this.l = lw6;
        Lazy lazy2 = LazyKt.lazy(new c(this));
        this.m = lazy2;
        ViewStub viewStub = (ViewStub) viewGroup.findViewById(R$id.video_editor_container_view_stub);
        if (viewStub != null) {
            Intrinsics.checkNotNullParameter(baseActivity.k(), "config");
            viewStub.setLayoutResource(R$layout.videoeditor_frame_exportolive_layout);
            viewStub.inflate();
        }
        lw6.c(baseActivity);
        lw6.d(this, null);
        pd6 pd6 = (pd6) lazy2.getValue();
        AppUiResponder.b k2 = baseActivity.k();
        pd6.getClass();
        Intrinsics.checkNotNullParameter(k2, "<set-?>");
        pd6.f8441a = k2;
        lw6.a((pd6) lazy2.getValue());
        baseActivity.H(jVar);
        ((EditorPreviewView) lazy.getValue()).getChildAt(0).setBackgroundColor(0);
        baseActivity.getLifecycle().addObserver(new LifecycleEventObserver(this) { // from class: com.oplus.gallery.videoeditorpage.video.business.exportolive.VideoEditorExportOliveUIScheme.1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ VideoEditorExportOliveUIScheme f15737a;

            /* compiled from: VideoEditorExportOliveUIScheme.kt */
            /* renamed from: com.oplus.gallery.videoeditorpage.video.business.exportolive.VideoEditorExportOliveUIScheme$1$a */
            /* loaded from: classes11.dex */
            public /* synthetic */ class a {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f15738a;

                static {
                    int[] iArr = new int[Lifecycle.Event.values().length];
                    try {
                        iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    f15738a = iArr;
                }
            }

            {
                this.f15737a = r1;
            }

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "source");
                Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
                if (a.f15738a[event.ordinal()] == 1) {
                    VideoEditorExportOliveUIScheme videoEditorExportOliveUIScheme = this.f15737a;
                    videoEditorExportOliveUIScheme.f15736a.K(videoEditorExportOliveUIScheme.k);
                }
            }
        });
    }

    @Override // com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return R$layout.videoeditor_frame_exportolive_layout;
    }

    public final void a() {
        RelativeLayout.LayoutParams layoutParams;
        Lazy lazy = this.g;
        ViewGroup.LayoutParams layoutParams2 = ((RelativeLayout) lazy.getValue()).getLayoutParams();
        RelativeLayout.LayoutParams layoutParams3 = null;
        if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
            layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        BaseActivity baseActivity = this.f15736a;
        if (layoutParams != null) {
            layoutParams.topMargin = baseActivity.getResources().getDimensionPixelSize(R$dimen.videoeditor_wallpaper_trim_safe_top_margin);
            ((RelativeLayout) lazy.getValue()).requestLayout();
        }
        Lazy lazy2 = this.h;
        ViewGroup.LayoutParams layoutParams4 = ((View) lazy2.getValue()).getLayoutParams();
        if (layoutParams4 instanceof RelativeLayout.LayoutParams) {
            layoutParams3 = (RelativeLayout.LayoutParams) layoutParams4;
        }
        if (layoutParams3 != null) {
            layoutParams3.height = baseActivity.i1(true);
            ((View) lazy2.getValue()).requestLayout();
        }
    }

    @Override // com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i2, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        a();
        AppUiResponder.b bVar = pd6.f8441a;
        Lazy lazy = this.d;
        View view = (View) lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(view, "<get-leftSafeArea>(...)");
        Lazy lazy2 = this.e;
        View view2 = (View) lazy2.getValue();
        Intrinsics.checkNotNullExpressionValue(view2, "<get-rightSafeArea>(...)");
        BaseActivity baseActivity2 = this.f15736a;
        ydn.b(baseActivity2, view, view2, bVar);
        ((View) lazy.getValue()).requestLayout();
        ((View) lazy2.getValue()).requestLayout();
        AppUiResponder.b bVar2 = pd6.f8441a;
        float j2 = ydn.j(2, bVar2);
        int q = ogj.q(bVar2.f14055a.f14056a.intValue());
        int k2 = ydn.k(R$dimen.dp_186, baseActivity2, bVar2);
        Lazy lazy3 = this.j;
        ViewGroup.LayoutParams layoutParams = ((FrameLayout) lazy3.getValue()).getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = k2;
        int a2 = ogj.a(ydn.i(j2, q));
        FrameLayout frameLayout = (FrameLayout) ((FrameLayout) lazy3.getValue()).findViewById(R$id.export_olive_thumb_layout);
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
            layoutParams3.width = a2;
            layoutParams3.gravity = 1;
            frameLayout.setScaleX(j2);
            frameLayout.setScaleY(j2);
        }
        ((FrameLayout) lazy3.getValue()).requestLayout();
    }

    @Override // com.oplus.aiunit.vision.h9a
    public final ViewGroup e() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.lpa
    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.f15736a), null, null, new g(this, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.h9a
    public final List<Integer> r() {
        return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.action_bar), Integer.valueOf(R$id.engine_preview_layout), Integer.valueOf(R$id.toolbar_container)});
    }

    @Override // com.oplus.aiunit.vision.lpa
    public final void u(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        kg8.c("VideoEditorExportOliveUIScheme", 3, f.INSTANCE);
        pd6 pd6 = (pd6) this.m.getValue();
        pd6.getClass();
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        pd6.f8441a = bVar;
        lw6 lw6 = this.l;
        lw6.getClass();
        Intrinsics.checkNotNullParameter(pd6, "config");
        lw6.a(pd6);
    }
}
