package com.oplus.gallery.videoeditorpage.video.controler;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.lpa;
import com.oplus.aiunit.vision.lw6;
import com.oplus.aiunit.vision.obe;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.rye;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import com.oplus.gallery.videoeditorpage.widget.ResolutionTitleLayout;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: VideoEditorUIScheme.kt */
@SourceDebugExtension({"SMAP\nVideoEditorUIScheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditorUIScheme.kt\ncom/oplus/gallery/videoeditorpage/video/controler/VideoEditorUIScheme\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,358:1\n1#2:359\n*E\n"})
/* loaded from: classes11.dex */
public final class VideoEditorUIScheme implements lpa {

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f15862a;
    public final BaseActivity b;
    public final Lazy g;
    public final rye h;
    public final Lazy n;
    public final int o;
    public final int p;
    public final int q;
    public final lw6 r;
    public final l s;
    public final Lazy c = LazyKt.lazy(new b(this));
    public final Lazy d = LazyKt.lazy(new j(this));
    public final Lazy e = LazyKt.lazy(new h(this));
    public final Lazy f = LazyKt.lazy(new f(this));
    public final Lazy i = LazyKt.lazy(new e(this));
    public final Lazy j = LazyKt.lazy(new c(this));
    public final Lazy k = LazyKt.lazy(new k(this));
    public final Lazy l = LazyKt.lazy(new m(this));
    public final Lazy m = LazyKt.lazy(new g(this));

    /* compiled from: VideoEditorUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<RelativeLayout> {
        final /* synthetic */ VideoEditorUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(VideoEditorUIScheme videoEditorUIScheme) {
            super(0);
            this.this$0 = videoEditorUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            return (RelativeLayout) this.this$0.f15862a.findViewById(R$id.action_bar);
        }
    }

    /* compiled from: VideoEditorUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<View> {
        final /* synthetic */ VideoEditorUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(VideoEditorUIScheme videoEditorUIScheme) {
            super(0);
            this.this$0 = videoEditorUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.f15862a.findViewById(R$id.bottom_safe);
        }
    }

    /* compiled from: VideoEditorUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<pd6> {
        final /* synthetic */ VideoEditorUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(VideoEditorUIScheme videoEditorUIScheme) {
            super(0);
            this.this$0 = videoEditorUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final pd6 invoke() {
            return new pd6(this.this$0.b.k(), false);
        }
    }

    /* compiled from: VideoEditorUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<RelativeLayout> {
        final /* synthetic */ VideoEditorUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(VideoEditorUIScheme videoEditorUIScheme) {
            super(0);
            this.this$0 = videoEditorUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            return (RelativeLayout) this.this$0.f15862a.findViewById(R$id.menu_container);
        }
    }

    /* compiled from: VideoEditorUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<Integer> {
        final /* synthetic */ VideoEditorUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(VideoEditorUIScheme videoEditorUIScheme) {
            super(0);
            this.this$0 = videoEditorUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.b.getResources().getDimensionPixelSize(R$dimen.videoeditor_min_preview_height_show_play_control));
        }
    }

    /* compiled from: VideoEditorUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class g extends Lambda implements Function0<ViewGroup> {
        final /* synthetic */ VideoEditorUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(VideoEditorUIScheme videoEditorUIScheme) {
            super(0);
            this.this$0 = videoEditorUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewGroup invoke() {
            return (ViewGroup) this.this$0.f15862a.findViewById(R$id.overlap_container);
        }
    }

    /* compiled from: VideoEditorUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class h extends Lambda implements Function0<RelativeLayout> {
        final /* synthetic */ VideoEditorUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(VideoEditorUIScheme videoEditorUIScheme) {
            super(0);
            this.this$0 = videoEditorUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            return (RelativeLayout) this.this$0.f15862a.findViewById(R$id.ll_preview_icon_layout);
        }
    }

    /* compiled from: VideoEditorUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class i extends Lambda implements Function0<RelativeLayout> {
        final /* synthetic */ VideoEditorUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(VideoEditorUIScheme videoEditorUIScheme) {
            super(0);
            this.this$0 = videoEditorUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            return (RelativeLayout) this.this$0.f15862a.findViewById(R$id.engine_preview_layout);
        }
    }

    /* compiled from: VideoEditorUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class j extends Lambda implements Function0<ResolutionTitleLayout> {
        final /* synthetic */ VideoEditorUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(VideoEditorUIScheme videoEditorUIScheme) {
            super(0);
            this.this$0 = videoEditorUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ResolutionTitleLayout invoke() {
            return (ResolutionTitleLayout) ((RelativeLayout) this.this$0.c.getValue()).findViewById(R$id.ll_action_bar_adjust);
        }
    }

    /* compiled from: VideoEditorUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class k extends Lambda implements Function0<ViewGroup> {
        final /* synthetic */ VideoEditorUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(VideoEditorUIScheme videoEditorUIScheme) {
            super(0);
            this.this$0 = videoEditorUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewGroup invoke() {
            return (ViewGroup) this.this$0.f15862a.findViewById(R$id.sub_menu_container);
        }
    }

    /* compiled from: VideoEditorUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class l implements obe {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ VideoEditorUIScheme f15865a;

        public l(VideoEditorUIScheme videoEditorUIScheme) {
            this.f15865a = videoEditorUIScheme;
        }

        @Override // com.oplus.aiunit.vision.obe
        public final void Y0(WindowInsetsCompat windowInsetsCompat) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            this.f15865a.a();
        }
    }

    /* compiled from: VideoEditorUIScheme.kt */
    /* loaded from: classes11.dex */
    public static final class m extends Lambda implements Function0<TrackLayout> {
        final /* synthetic */ VideoEditorUIScheme this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(VideoEditorUIScheme videoEditorUIScheme) {
            super(0);
            this.this$0 = videoEditorUIScheme;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TrackLayout invoke() {
            return (TrackLayout) this.this$0.f15862a.findViewById(R$id.editor_track_layout);
        }
    }

    public VideoEditorUIScheme(ViewGroup viewGroup, BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.f15862a = viewGroup;
        this.b = baseActivity;
        Lazy lazy = LazyKt.lazy(new i(this));
        this.g = lazy;
        Lazy lazy2 = LazyKt.lazy(new d(this));
        this.n = lazy2;
        this.o = baseActivity.getResources().getDimensionPixelSize(R$dimen.videoeditor_main_horizontal_margin_table);
        this.p = baseActivity.getResources().getDimensionPixelSize(R$dimen.videoeditor_main_horizontal_margin_normal);
        this.q = baseActivity.getResources().getDimensionPixelSize(R$dimen.videoeditor_action_bar_button_text_margin_end);
        lw6 lw6 = new lw6();
        this.r = lw6;
        l lVar = new l(this);
        this.s = lVar;
        ViewStub viewStub = (ViewStub) viewGroup.findViewById(R$id.video_editor_container_view_stub);
        if (viewStub != null) {
            viewStub.setLayoutResource(C(baseActivity.k()));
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
        baseActivity.H(lVar);
        baseActivity.getLifecycle().addObserver(new LifecycleEventObserver(this) { // from class: com.oplus.gallery.videoeditorpage.video.controler.VideoEditorUIScheme.1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ VideoEditorUIScheme f15863a;

            /* compiled from: VideoEditorUIScheme.kt */
            /* renamed from: com.oplus.gallery.videoeditorpage.video.controler.VideoEditorUIScheme$1$a */
            /* loaded from: classes11.dex */
            public /* synthetic */ class a {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f15864a;

                static {
                    int[] iArr = new int[Lifecycle.Event.values().length];
                    try {
                        iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    f15864a = iArr;
                }
            }

            {
                this.f15863a = r1;
            }

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "source");
                Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
                if (a.f15864a[event.ordinal()] == 1) {
                    VideoEditorUIScheme videoEditorUIScheme = this.f15863a;
                    rye rye = videoEditorUIScheme.h;
                    if (rye != null) {
                        Object value = videoEditorUIScheme.g.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        View view = (View) value;
                        Intrinsics.checkNotNullParameter(view, "<this>");
                        Intrinsics.checkNotNullParameter(rye, "listener");
                        view.removeOnLayoutChangeListener(rye);
                    }
                    videoEditorUIScheme.b.K(videoEditorUIScheme.s);
                }
            }
        });
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        View view = (View) value;
        a aVar = new Function2<Integer, Integer, Unit>(this) { // from class: com.oplus.gallery.videoeditorpage.video.controler.VideoEditorUIScheme.a
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
                invoke(num.intValue(), num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i2, int i3) {
                VideoEditorUIScheme videoEditorUIScheme = (VideoEditorUIScheme) this.receiver;
                ((RelativeLayout) videoEditorUIScheme.e.getValue()).setVisibility(i3 < ((Number) videoEditorUIScheme.f.getValue()).intValue() ? 4 : 0);
            }
        };
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "listener");
        rye rye = new rye(aVar, 2);
        view.addOnLayoutChangeListener(rye);
        this.h = rye;
    }

    public static boolean b(pd6 pd6) {
        if (pd6.f8441a.e.f14056a.intValue() != 1) {
            WindowSizeForm.a aVar = WindowSizeForm.Companion;
            AppUiResponder.b bVar = pd6.f8441a;
            aVar.getClass();
            if (WindowSizeForm.a.a(bVar) == WindowSizeForm.TABLET_LANDSCAPE) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.videoeditor_main_landscape;
        }
        return R$layout.videoeditor_main_layout;
    }

    public final void a() {
        RelativeLayout.LayoutParams layoutParams;
        Lazy lazy = this.c;
        ViewGroup.LayoutParams layoutParams2 = ((RelativeLayout) lazy.getValue()).getLayoutParams();
        RelativeLayout.LayoutParams layoutParams3 = null;
        if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
            layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        BaseActivity baseActivity = this.b;
        if (layoutParams != null) {
            layoutParams.topMargin = baseActivity.getResources().getDimensionPixelSize(R$dimen.dp_31);
            ((RelativeLayout) lazy.getValue()).requestLayout();
        }
        Lazy lazy2 = this.j;
        ViewGroup.LayoutParams layoutParams4 = ((View) lazy2.getValue()).getLayoutParams();
        if (layoutParams4 instanceof RelativeLayout.LayoutParams) {
            layoutParams3 = (RelativeLayout.LayoutParams) layoutParams4;
        }
        if (layoutParams3 != null) {
            boolean z = true;
            int i1 = baseActivity.i1(true);
            int i2 = 0;
            if (baseActivity.isInMultiWindowMode() || baseActivity.isInPictureInPictureMode()) {
                z = false;
            }
            if (!z && baseActivity.W()) {
                Resources resources = baseActivity.getResources();
                int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                if (identifier > 0) {
                    i2 = resources.getDimensionPixelSize(identifier);
                }
                i1 = RangesKt.coerceAtLeast(i2, i1);
            }
            layoutParams3.height = i1;
            ((View) lazy2.getValue()).requestLayout();
        }
    }

    @Override // com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i2, pd6 pd6) {
        int i3;
        RelativeLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        a();
        ViewGroup.LayoutParams layoutParams2 = ((ResolutionTitleLayout) this.d.getValue()).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
        if (b(pd6)) {
            layoutParams3.removeRule(17);
            layoutParams3.addRule(16, R$id.action_bar_done);
            layoutParams3.setMarginEnd(this.q);
        } else {
            layoutParams3.addRule(17, R$id.action_bar_back);
            layoutParams3.addRule(16, R$id.action_bar_done);
            layoutParams3.setMarginEnd(0);
        }
        if (b(pd6)) {
            i3 = this.o;
        } else {
            i3 = this.p;
        }
        RelativeLayout relativeLayout = (RelativeLayout) this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "<get-actionContainer>(...)");
        ViewGroup.LayoutParams layoutParams4 = relativeLayout.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams5 = null;
        if (layoutParams4 instanceof RelativeLayout.LayoutParams) {
            layoutParams = (RelativeLayout.LayoutParams) layoutParams4;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.setMarginStart(i3);
            layoutParams.setMarginEnd(i3);
            relativeLayout.requestLayout();
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(relativeLayout2, "<get-playController>(...)");
        ViewGroup.LayoutParams layoutParams6 = relativeLayout2.getLayoutParams();
        if (layoutParams6 instanceof RelativeLayout.LayoutParams) {
            layoutParams5 = (RelativeLayout.LayoutParams) layoutParams6;
        }
        if (layoutParams5 != null) {
            layoutParams5.setMarginStart(i3);
            layoutParams5.setMarginEnd(i3);
            relativeLayout2.requestLayout();
        }
    }

    @Override // com.oplus.aiunit.vision.h9a
    public final ViewGroup e() {
        return this.f15862a;
    }

    @Override // com.oplus.aiunit.vision.lpa
    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
    }

    @Override // com.oplus.aiunit.vision.h9a
    public final List<Integer> r() {
        return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.main_control_view), Integer.valueOf(R$id.action_bar), Integer.valueOf(R$id.engine_preview_layout), Integer.valueOf(R$id.operation_layout), Integer.valueOf(R$id.ll_preview_icon_layout), Integer.valueOf(R$id.menu_container), Integer.valueOf(R$id.sub_menu_container), Integer.valueOf(R$id.overlap_container), Integer.valueOf(R$id.editor_track_layout), Integer.valueOf(R$id.play_seekbar), Integer.valueOf(R$id.save_layout)});
    }

    @Override // com.oplus.aiunit.vision.lpa
    public final void u(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        Lazy lazy = this.n;
        pd6 pd6 = (pd6) lazy.getValue();
        pd6.getClass();
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        pd6.f8441a = bVar;
        pd6 pd62 = (pd6) lazy.getValue();
        lw6 lw6 = this.r;
        lw6.getClass();
        Intrinsics.checkNotNullParameter(pd62, "config");
        lw6.a(pd62);
    }
}
