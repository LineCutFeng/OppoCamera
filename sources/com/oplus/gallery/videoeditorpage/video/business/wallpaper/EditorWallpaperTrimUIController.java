package com.oplus.gallery.videoeditorpage.video.business.wallpaper;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.oplus.aiunit.vision.c5j;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.d6a;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.i6i;
import com.oplus.aiunit.vision.j21;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.moa;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.pv7;
import com.oplus.aiunit.vision.qdn;
import com.oplus.aiunit.vision.rnn;
import com.oplus.aiunit.vision.rpa;
import com.oplus.aiunit.vision.snn;
import com.oplus.aiunit.vision.sw6;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.tw6;
import com.oplus.aiunit.vision.us7;
import com.oplus.aiunit.vision.ww6;
import com.oplus.aiunit.vision.x4i;
import com.oplus.aiunit.vision.xcj;
import com.oplus.aiunit.vision.yw6;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.fileaccess.GalleryFileProvider;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.b;
import com.oplus.gallery.videoeditorpage.widget.VideoTrimTouchView;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: EditorWallpaperTrimUIController.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/wallpaper/EditorWallpaperTrimUIController;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorBaseUIController;", "", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EditorWallpaperTrimUIController extends EditorBaseUIController<Object> {
    public static final /* synthetic */ int b0 = 0;
    public final TextView A;
    public final TextView B;
    public long G;
    public boolean H;
    public long O;
    public float P;
    public long Q;
    public long R;
    public float S;
    public GalleryVideoThumbnailView U;
    public VideoTrimTouchView V;
    public boolean W;
    public int X;
    public long Y;
    public i6i a0;
    public final Context s;
    public final ch6 t;
    public final ViewGroup x;
    public final ImageView z;
    public final float u = 1.0f;
    public final Lazy v = LazyKt.lazy(new c(this));
    public final Lazy w = LazyKt.lazy(new d(this));
    public final FrameLayout y = (FrameLayout) this.k.findViewById(R$id.toolbar_container);
    public final tw6 C = new tw6(this);
    public final c5j D = new c5j(this, 1);
    public final i E = new i(this);
    public final h F = new h(this);
    public float T = 1.0f;
    public boolean Z = true;

    /* compiled from: EditorWallpaperTrimUIController.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<View> {
        final /* synthetic */ EditorWallpaperTrimUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(EditorWallpaperTrimUIController editorWallpaperTrimUIController) {
            super(0);
            this.this$0 = editorWallpaperTrimUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            EditorWallpaperTrimUIController editorWallpaperTrimUIController = this.this$0;
            int i = EditorWallpaperTrimUIController.b0;
            return editorWallpaperTrimUIController.k.findViewById(R$id.action_bar_back);
        }
    }

    /* compiled from: EditorWallpaperTrimUIController.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<View> {
        final /* synthetic */ EditorWallpaperTrimUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(EditorWallpaperTrimUIController editorWallpaperTrimUIController) {
            super(0);
            this.this$0 = editorWallpaperTrimUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            EditorWallpaperTrimUIController editorWallpaperTrimUIController = this.this$0;
            int i = EditorWallpaperTrimUIController.b0;
            return editorWallpaperTrimUIController.k.findViewById(R$id.action_bar_done);
        }
    }

    /* compiled from: EditorWallpaperTrimUIController.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onThumbScrollViewLayoutChangeListener onLayoutChange";
        }
    }

    /* compiled from: EditorWallpaperTrimUIController.kt */
    /* loaded from: classes11.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $left;
        final /* synthetic */ int $right;
        final /* synthetic */ EditorWallpaperTrimUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(EditorWallpaperTrimUIController editorWallpaperTrimUIController, int i, int i2) {
            super(0);
            this.this$0 = editorWallpaperTrimUIController;
            this.$right = i;
            this.$left = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[OnLayoutChange] ");
            VideoTrimTouchView videoTrimTouchView = this.this$0.V;
            if (videoTrimTouchView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
                videoTrimTouchView = null;
            }
            sb.append(videoTrimTouchView.getWidth());
            sb.append(", ");
            sb.append(this.$right - this.$left);
            return sb.toString();
        }
    }

    /* compiled from: EditorWallpaperTrimUIController.kt */
    /* loaded from: classes11.dex */
    public static final class h implements b.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditorWallpaperTrimUIController f15847a;

        public h(EditorWallpaperTrimUIController editorWallpaperTrimUIController) {
            this.f15847a = editorWallpaperTrimUIController;
        }

        @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b.a
        public final void a(int i) {
            EditorWallpaperTrimUIController editorWallpaperTrimUIController = this.f15847a;
            if (i == 1 || (editorWallpaperTrimUIController.X == 1 && i == 2)) {
                if (!editorWallpaperTrimUIController.W) {
                    editorWallpaperTrimUIController.t.n0();
                }
                editorWallpaperTrimUIController.W = true;
            }
            if (editorWallpaperTrimUIController.W && i == 0) {
                editorWallpaperTrimUIController.W = false;
                GalleryVideoThumbnailView galleryVideoThumbnailView = editorWallpaperTrimUIController.U;
                VideoTrimTouchView videoTrimTouchView = null;
                if (galleryVideoThumbnailView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
                    galleryVideoThumbnailView = null;
                }
                VideoTrimTouchView videoTrimTouchView2 = editorWallpaperTrimUIController.V;
                if (videoTrimTouchView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
                } else {
                    videoTrimTouchView = videoTrimTouchView2;
                }
                EditorWallpaperTrimUIController.j0(editorWallpaperTrimUIController, galleryVideoThumbnailView.a(videoTrimTouchView.getTrimSpaceMargin()));
                editorWallpaperTrimUIController.P = 0.0f;
                editorWallpaperTrimUIController.s0();
            }
            editorWallpaperTrimUIController.X = i;
        }

        @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b.a
        public final void b(int i) {
            EditorWallpaperTrimUIController editorWallpaperTrimUIController = this.f15847a;
            if (editorWallpaperTrimUIController.W) {
                double d = (double) i;
                GalleryVideoThumbnailView galleryVideoThumbnailView = editorWallpaperTrimUIController.U;
                if (galleryVideoThumbnailView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
                    galleryVideoThumbnailView = null;
                }
                EditorWallpaperTrimUIController.j0(editorWallpaperTrimUIController, ((long) Math.floor((d / galleryVideoThumbnailView.getPixelPerMicrosecond()) + 0.5d)) / ((long) 1000));
            }
        }
    }

    /* compiled from: EditorWallpaperTrimUIController.kt */
    /* loaded from: classes11.dex */
    public static final class i implements VideoTrimTouchView.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditorWallpaperTrimUIController f15848a;

        /* compiled from: EditorWallpaperTrimUIController.kt */
        /* loaded from: classes11.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ float $pos;
            final /* synthetic */ EditorWallpaperTrimUIController this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(float f, EditorWallpaperTrimUIController editorWallpaperTrimUIController) {
                super(0);
                this.$pos = f;
                this.this$0 = editorWallpaperTrimUIController;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onTrimLeft] pos:" + this.$pos + " mGalleryVideoEngine.mVideoDuration:" + this.this$0.G;
            }
        }

        /* compiled from: EditorWallpaperTrimUIController.kt */
        /* loaded from: classes11.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ float $pos;
            final /* synthetic */ EditorWallpaperTrimUIController this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(float f, EditorWallpaperTrimUIController editorWallpaperTrimUIController) {
                super(0);
                this.$pos = f;
                this.this$0 = editorWallpaperTrimUIController;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onTrimRight] pos:" + this.$pos + " mGalleryVideoEngine.mVideoDuration:" + this.this$0.G;
            }
        }

        public i(EditorWallpaperTrimUIController editorWallpaperTrimUIController) {
            this.f15848a = editorWallpaperTrimUIController;
        }

        @Override // com.oplus.gallery.videoeditorpage.widget.VideoTrimTouchView.a
        public final void a(float f) {
            EditorWallpaperTrimUIController editorWallpaperTrimUIController = this.f15848a;
            kg8.c("EditorWallpaperTrimUIController", 3, new a(f, editorWallpaperTrimUIController));
            editorWallpaperTrimUIController.P = f;
            editorWallpaperTrimUIController.t.a0(2, editorWallpaperTrimUIController.l0() * ((long) 1000));
            long m0 = editorWallpaperTrimUIController.m0(editorWallpaperTrimUIController.Y, true) + ((long) (f * ((float) editorWallpaperTrimUIController.m0((long) Math.min((double) editorWallpaperTrimUIController.R, (double) editorWallpaperTrimUIController.G), true))));
            VideoTrimTouchView videoTrimTouchView = editorWallpaperTrimUIController.V;
            if (videoTrimTouchView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
                videoTrimTouchView = null;
            }
            videoTrimTouchView.d(qdn.a(m0, editorWallpaperTrimUIController.s));
            editorWallpaperTrimUIController.u0(0);
        }

        @Override // com.oplus.gallery.videoeditorpage.widget.VideoTrimTouchView.a
        public final void b(float f) {
            EditorWallpaperTrimUIController editorWallpaperTrimUIController = this.f15848a;
            kg8.c("EditorWallpaperTrimUIController", 3, new b(f, editorWallpaperTrimUIController));
            editorWallpaperTrimUIController.P = f;
            editorWallpaperTrimUIController.T = f;
            editorWallpaperTrimUIController.t.a0(2, editorWallpaperTrimUIController.l0() * ((long) 1000));
            EditorWallpaperTrimUIController.k0(editorWallpaperTrimUIController, false);
            editorWallpaperTrimUIController.u0(0);
            editorWallpaperTrimUIController.s0();
        }

        @Override // com.oplus.gallery.videoeditorpage.widget.VideoTrimTouchView.a
        public final void c(float f) {
            EditorWallpaperTrimUIController editorWallpaperTrimUIController = this.f15848a;
            kg8.c("EditorWallpaperTrimUIController", 3, new a(f, editorWallpaperTrimUIController));
            editorWallpaperTrimUIController.P = f;
            editorWallpaperTrimUIController.S = f;
            editorWallpaperTrimUIController.t.a0(2, editorWallpaperTrimUIController.l0() * ((long) 1000));
            EditorWallpaperTrimUIController.k0(editorWallpaperTrimUIController, true);
            editorWallpaperTrimUIController.u0(0);
            editorWallpaperTrimUIController.s0();
        }
    }

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        context.getPackageName();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorWallpaperTrimUIController(Context context, ch6 ch6, sw6 sw6) {
        super(context, null, sw6);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        Intrinsics.checkNotNullParameter(sw6, "state");
        this.s = context;
        this.t = ch6;
        ViewGroup viewGroup = (ViewGroup) this.k.findViewById(R$id.toolbar_playback_container);
        this.x = viewGroup;
        View findViewById = viewGroup.findViewById(R$id.editor_btn_play);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.z = (ImageView) findViewById;
        View findViewById2 = viewGroup.findViewById(R$id.video_current_position);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.A = (TextView) findViewById2;
        View findViewById3 = viewGroup.findViewById(R$id.video_duration);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.B = (TextView) findViewById3;
        viewGroup.findViewById(R$id.editor_btn_play_and_time).setOnClickListener(new us7(this, 2));
        ch6.c(new a(this));
        ch6.b(new b(this));
    }

    public static final void j0(EditorWallpaperTrimUIController editorWallpaperTrimUIController, long j) {
        editorWallpaperTrimUIController.Y = ((Number) tgc.f(Long.valueOf(j), 0L, Long.valueOf(editorWallpaperTrimUIController.G))).longValue();
        editorWallpaperTrimUIController.t.a0(2, editorWallpaperTrimUIController.n0() * ((long) 1000));
        editorWallpaperTrimUIController.u0(0);
        editorWallpaperTrimUIController.H = false;
    }

    public static final void k0(EditorWallpaperTrimUIController editorWallpaperTrimUIController, boolean z) {
        long j;
        if (z) {
            j = editorWallpaperTrimUIController.n0();
        } else {
            j = editorWallpaperTrimUIController.o0();
        }
        VideoTrimTouchView videoTrimTouchView = editorWallpaperTrimUIController.V;
        if (videoTrimTouchView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
            videoTrimTouchView = null;
        }
        videoTrimTouchView.d(qdn.a(qdn.c(j), editorWallpaperTrimUIController.s));
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void O() {
        kg8.c("EditorWallpaperTrimUIController", 3, ww6.INSTANCE);
        ch6 ch6 = this.t;
        long j = (long) 1000;
        this.G = ch6.C() / j;
        ch6.a0(2, m0(0, true) * j);
        Context context = this.s;
        LayoutInflater from = LayoutInflater.from(context);
        int i2 = R$layout.videoeditor_video_editor_custom_trim_bottom_menu_layout;
        FrameLayout frameLayout = this.y;
        View inflate = from.inflate(i2, (ViewGroup) frameLayout, false);
        View findViewById = inflate.findViewById(R$id.video_thumb_view);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.U = (GalleryVideoThumbnailView) findViewById;
        View findViewById2 = inflate.findViewById(R$id.trim_touch_view);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        VideoTrimTouchView videoTrimTouchView = (VideoTrimTouchView) findViewById2;
        this.V = videoTrimTouchView;
        GalleryVideoThumbnailView galleryVideoThumbnailView = null;
        if (videoTrimTouchView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
            videoTrimTouchView = null;
        }
        videoTrimTouchView.setTrimPositionChangeListener(this.E);
        VideoTrimTouchView videoTrimTouchView2 = this.V;
        if (videoTrimTouchView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
            videoTrimTouchView2 = null;
        }
        videoTrimTouchView2.addOnLayoutChangeListener(this.D);
        GalleryVideoThumbnailView galleryVideoThumbnailView2 = this.U;
        if (galleryVideoThumbnailView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
        } else {
            galleryVideoThumbnailView = galleryVideoThumbnailView2;
        }
        galleryVideoThumbnailView.addOnLayoutChangeListener(this.C);
        frameLayout.addView(inflate);
        ((View) this.v.getValue()).setOnClickListener(this);
        ((View) this.w.getValue()).setOnClickListener(this);
        this.A.setText(qdn.b(context, n0() + 0, o0()));
        this.B.setText(qdn.a(qdn.c(m0(this.O - 0, true)), context));
        r0();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void P() {
        super.P();
        VideoTrimTouchView videoTrimTouchView = this.V;
        GalleryVideoThumbnailView galleryVideoThumbnailView = null;
        if (videoTrimTouchView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
            videoTrimTouchView = null;
        }
        videoTrimTouchView.removeOnLayoutChangeListener(this.D);
        GalleryVideoThumbnailView galleryVideoThumbnailView2 = this.U;
        if (galleryVideoThumbnailView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
        } else {
            galleryVideoThumbnailView = galleryVideoThumbnailView2;
        }
        galleryVideoThumbnailView.removeOnLayoutChangeListener(this.C);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i2, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        r0();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void f0(boolean z) {
        super.f0(z);
        ch6 ch6 = this.t;
        if (ch6.J()) {
            ch6.n0();
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void h0(boolean z) {
        super.h0(z);
        r0();
    }

    public final long l0() {
        long m0 = (long) ((this.P * ((float) m0((long) Math.min((double) this.R, (double) this.G), true))) + ((float) m0(this.Y, true)));
        if (m0 < n0()) {
            return n0();
        }
        if (m0 > o0()) {
            return o0();
        }
        return m0;
    }

    public final long m0(long j, boolean z) {
        float f2;
        if (j <= 0) {
            return 0;
        }
        float f3 = this.u;
        if (z) {
            f2 = ((float) j) / f3;
        } else {
            f2 = ((float) j) * f3;
        }
        return (long) f2;
    }

    public final long n0() {
        VideoTrimTouchView videoTrimTouchView = this.V;
        if (videoTrimTouchView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
            videoTrimTouchView = null;
        }
        return m0(videoTrimTouchView.b(this.Y), true);
    }

    public final long o0() {
        VideoTrimTouchView videoTrimTouchView = this.V;
        if (videoTrimTouchView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
            videoTrimTouchView = null;
        }
        return m0(Math.min(videoTrimTouchView.c(this.Y), this.G), true);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        String str;
        d6a p0;
        Intrinsics.checkNotNullParameter(view, "v");
        if (!hel.b()) {
            int id = view.getId();
            int i2 = R$id.action_bar_back;
            boolean z3 = false;
            BaseActivity baseActivity = this.m;
            if (id == i2) {
                baseActivity.setResult(0);
                baseActivity.finish();
            } else if (id == R$id.action_bar_done) {
                if (!(!this.W) || (p0 = p0()) == null) {
                    z = false;
                } else {
                    long j = (long) 1000;
                    p0.x(m0(n0(), false) * j, true);
                    p0.S(m0(o0(), false) * j, true);
                    z = true;
                }
                if (z) {
                    String str2 = snn.f10011a;
                    Intrinsics.checkNotNullExpressionValue(baseActivity, "mActivity");
                    e eVar = new Function0<Unit>(this) { // from class: com.oplus.gallery.videoeditorpage.video.business.wallpaper.EditorWallpaperTrimUIController.e
                        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0020, code lost:
                            if (r1.f() == true) goto L_0x0024;
                         */
                        @Override // kotlin.jvm.functions.Function0
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        public final void invoke() {
                            /*
                                r5 = this;
                                java.lang.Object r5 = r5.receiver
                                com.oplus.gallery.videoeditorpage.video.business.wallpaper.EditorWallpaperTrimUIController r5 = (com.oplus.gallery.videoeditorpage.video.business.wallpaper.EditorWallpaperTrimUIController) r5
                                int r0 = com.oplus.gallery.videoeditorpage.video.business.wallpaper.EditorWallpaperTrimUIController.b0
                                com.oplus.gallery.basebiz.uikit.activity.BaseActivity r0 = r5.m
                                boolean r1 = r0.isFinishing()
                                r2 = 3
                                if (r1 != 0) goto L_0x0058
                                boolean r1 = r0.isDestroyed()
                                if (r1 == 0) goto L_0x0016
                                goto L_0x0058
                            L_0x0016:
                                com.oplus.aiunit.vision.i6i r1 = r5.a0
                                r3 = 0
                                if (r1 == 0) goto L_0x0023
                                boolean r1 = r1.f()
                                r4 = 1
                                if (r1 != r4) goto L_0x0023
                                goto L_0x0024
                            L_0x0023:
                                r4 = r3
                            L_0x0024:
                                if (r4 == 0) goto L_0x0027
                                goto L_0x005f
                            L_0x0027:
                                com.oplus.aiunit.vision.i6i$a r1 = new com.oplus.aiunit.vision.i6i$a
                                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                                r1.<init>(r0)
                                int r4 = com.oplus.gallery.videoeditorpage.R$string.videoeditor_editor_msg_processing
                                r1.i(r4)
                                r1.e(r3)
                                android.content.res.Resources r0 = r0.getResources()
                                r3 = 17039360(0x1040000, float:2.424457E-38)
                                java.lang.String r0 = r0.getString(r3)
                                com.oplus.aiunit.vision.g4b r3 = new com.oplus.aiunit.vision.g4b
                                r3.<init>(r5, r2)
                                com.coui.appcompat.dialog.COUIAlertDialogBuilder r2 = r1.f8573a
                                r2.setPositiveButton(r0, r3)
                                com.oplus.aiunit.vision.i6i r0 = new com.oplus.aiunit.vision.i6i
                                int r2 = r1.e
                                r0.<init>(r1, r2)
                                r0.k()
                                r5.a0 = r0
                                goto L_0x005f
                            L_0x0058:
                                java.lang.String r5 = "EditorWallpaperTrimUIController"
                                com.oplus.aiunit.vision.xw6 r0 = com.oplus.aiunit.vision.xw6.INSTANCE
                                com.oplus.aiunit.vision.kg8.c(r5, r2, r0)
                            L_0x005f:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.wallpaper.EditorWallpaperTrimUIController.e.invoke():void");
                        }
                    };
                    Intrinsics.checkNotNullParameter(baseActivity, "context");
                    ch6 ch6 = this.t;
                    Intrinsics.checkNotNullParameter(ch6, "engine");
                    Intrinsics.checkNotNullParameter(eVar, "showLoading");
                    rnn rnn = rnn.m;
                    if (rnn != null) {
                        tt7 tt7 = new tt7(snn.f10011a);
                        boolean e2 = tt7.e();
                        File file = tt7.b;
                        if (!e2) {
                            tt7.x();
                            new tt7(file, j21.b()).b();
                        } else {
                            tt7 tt72 = new tt7(file, j21.b());
                            if (!tt72.e()) {
                                tt72.b();
                            }
                        }
                        String str3 = rnn.i;
                        if (str3 == null || str3.length() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            StringBuilder sb = new StringBuilder("Wallpaper_");
                            int i3 = (snn.b + 1) & 1;
                            snn.b = i3;
                            str = cic.a(sb, i3, ".mp4");
                        } else {
                            String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str3);
                            if (extensionFromMimeType == null || extensionFromMimeType.length() == 0) {
                                z3 = true;
                            }
                            if (z3) {
                                StringBuilder sb2 = new StringBuilder("Wallpaper_");
                                int i4 = (snn.b + 1) & 1;
                                snn.b = i4;
                                str = cic.a(sb2, i4, ".mp4");
                            } else {
                                StringBuilder sb3 = new StringBuilder("Wallpaper_");
                                int i5 = (snn.b + 1) & 1;
                                snn.b = i5;
                                sb3.append(i5);
                                sb3.append(FilenameUtils.EXTENSION_SEPARATOR);
                                sb3.append(extensionFromMimeType);
                                str = sb3.toString();
                            }
                        }
                        tt7 tt73 = new tt7(file, str);
                        pv7.m(tt73);
                        com.oplus.gallery.standard_lib.file.utils.a.t(tt73.f(), true);
                        if (!snn.a(baseActivity)) {
                            kg8.G(3, "WallpaperHelper", "[saveVideo] storage not enough");
                            return;
                        }
                        snn.c = tt73;
                        eVar.invoke();
                        rnn rnn2 = rnn.m;
                        if (rnn2 != null) {
                            String f2 = tt73.f();
                            Intrinsics.checkNotNullExpressionValue(f2, "getAbsolutePath(...)");
                            ch6.Y(new xcj(f2, rnn2.d, rnn2.e, rnn2.f, System.currentTimeMillis(), rnn2.g, rnn2.h, rnn2.j, rnn2.k, rnn2.l));
                        }
                    }
                }
            }
        }
    }

    public final d6a p0() {
        try {
            return this.t.t().getVideoTrack(0).O3(0);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void q0() {
        long B = this.t.B() / ((long) 1000);
        t0(B);
        u0((long) Math.max((double) (B - n0()), 0.0d));
    }

    public final void r0() {
        this.x.postDelayed(new x4i(this, 11), 50);
    }

    public final void s0() {
        d6a p0 = p0();
        if (p0 != null) {
            p0.k(true);
            p0.x(0, true);
            p0.S(this.G * ((long) 1000), true);
        }
        ch6 ch6 = this.t;
        if (ch6.J()) {
            ch6.n0();
            return;
        }
        StringBuilder sb = new StringBuilder("[play], TrimInPlayTime:");
        sb.append(n0());
        sb.append(", TrimOutPlayTime:");
        sb.append(o0());
        sb.append(",getCurrentTime:");
        long j = (long) 1000;
        sb.append(ch6.B() / j);
        sb.append(",mStartPlayPosition: ");
        sb.append(l0());
        kg8.b("EditorWallpaperTrimUIController", 3, sb.toString());
        if (this.H || ch6.B() / j > o0() - ((long) 100)) {
            VideoTrimTouchView videoTrimTouchView = this.V;
            if (videoTrimTouchView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
                videoTrimTouchView = null;
            }
            this.P = videoTrimTouchView.a();
            this.H = false;
        }
        ch6.m0(l0() * j, o0() * j);
    }

    public final void t0(long j) {
        long m0 = m0((long) Math.min((double) this.R, (double) this.G), true);
        if (m0 > 0) {
            if (j < n0()) {
                j = n0();
            } else if (j > o0()) {
                j = o0();
            }
            this.P = ((float) (j - m0(this.Y, true))) / ((float) m0);
            VideoTrimTouchView videoTrimTouchView = this.V;
            if (videoTrimTouchView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
                videoTrimTouchView = null;
            }
            videoTrimTouchView.i = this.P;
            if (videoTrimTouchView.m) {
                videoTrimTouchView.postInvalidate();
            }
        }
    }

    public final void u0(long j) {
        long n0 = n0() + j;
        long o0 = o0();
        Context context = this.s;
        this.A.setText(qdn.b(context, n0, o0));
        this.B.setText(qdn.a(qdn.c(o0()), context));
    }

    /* compiled from: EditorWallpaperTrimUIController.kt */
    /* loaded from: classes11.dex */
    public static final class b implements moa {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditorWallpaperTrimUIController f15846a;

        public b(EditorWallpaperTrimUIController editorWallpaperTrimUIController) {
            this.f15846a = editorWallpaperTrimUIController;
        }

        @Override // com.oplus.aiunit.vision.moa
        public final void a(int i) {
            boolean z;
            COUIHorizontalProgressBar cOUIHorizontalProgressBar;
            i6i i6i = this.f15846a.a0;
            if (i6i != null) {
                if (i6i.f == null) {
                    AlertDialog alertDialog = i6i.b;
                    if (alertDialog != null) {
                        cOUIHorizontalProgressBar = (COUIHorizontalProgressBar) alertDialog.findViewById(com.support.dialog.R$id.progress);
                    } else {
                        cOUIHorizontalProgressBar = null;
                    }
                    i6i.f = cOUIHorizontalProgressBar;
                }
                COUIHorizontalProgressBar cOUIHorizontalProgressBar2 = i6i.f;
                if (cOUIHorizontalProgressBar2 != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    kg8.e("ProgressDialog", "setProgress: progressBar uninit", null);
                } else if (cOUIHorizontalProgressBar2 != null) {
                    cOUIHorizontalProgressBar2.setProgress(i);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.moa
        public final void b(boolean z) {
            boolean z2;
            boolean z3;
            i6i i6i;
            boolean z4;
            i6i i6i2;
            boolean z5 = true;
            EditorWallpaperTrimUIController editorWallpaperTrimUIController = this.f15846a;
            if (z) {
                i6i i6i3 = editorWallpaperTrimUIController.a0;
                if (i6i3 == null || !i6i3.f()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z4 && (i6i2 = editorWallpaperTrimUIController.a0) != null) {
                    i6i2.b();
                }
                kim.g(R$string.videoeditor_editor_cancel_compile_cancel);
            } else {
                int i = EditorWallpaperTrimUIController.b0;
                editorWallpaperTrimUIController.getClass();
                tt7 tt7 = snn.c;
                if (tt7 != null) {
                    GalleryFileProvider.a aVar = GalleryFileProvider.Companion;
                    BaseActivity baseActivity = editorWallpaperTrimUIController.m;
                    Context applicationContext = baseActivity.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    aVar.getClass();
                    Uri b = GalleryFileProvider.a.b(applicationContext, tt7);
                    i6i i6i4 = editorWallpaperTrimUIController.a0;
                    if (i6i4 == null || !i6i4.f()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 && (i6i = editorWallpaperTrimUIController.a0) != null) {
                        i6i.b();
                    }
                    rnn rnn = rnn.m;
                    if (rnn == null || !rnn.f9557a) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        Intent intent = new Intent();
                        intent.setData(b);
                        intent.setFlags(1);
                        intent.putExtra("key_video_wallpaper", true);
                        baseActivity.setResult(-1, intent);
                        baseActivity.finish();
                    } else {
                        kg8.c("EditorWallpaperTrimUIController", 3, new yw6(b));
                        try {
                            Intent intent2 = new Intent("android.service.wallpaper.CROP_AND_SET_WALLPAPER");
                            intent2.setData(b);
                            intent2.putExtra("key_video_wallpaper", true);
                            Context context = editorWallpaperTrimUIController.s;
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                            Activity activity = (Activity) context;
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter(b, "uri");
                            snn.d = b;
                            activity.grantUriPermission("com.oplus.wallpapers", b, 1);
                            baseActivity.startActivityForResult(intent2, 255);
                        } catch (ActivityNotFoundException e) {
                            kg8.l("EditorWallpaperTrimUIController", 3, "[startWallpaperPageByIntent]", e);
                        }
                    }
                }
            }
            int i2 = EditorWallpaperTrimUIController.b0;
            editorWallpaperTrimUIController.getClass();
            rnn rnn2 = rnn.m;
            if (rnn2 == null || rnn2.k) {
                z5 = false;
            }
            if (z5) {
                editorWallpaperTrimUIController.t.h();
            }
        }

        @Override // com.oplus.aiunit.vision.moa
        public final void c() {
            boolean z;
            i6i i6i;
            EditorWallpaperTrimUIController editorWallpaperTrimUIController = this.f15846a;
            i6i i6i2 = editorWallpaperTrimUIController.a0;
            boolean z2 = true;
            if (i6i2 == null || !i6i2.f()) {
                z = false;
            } else {
                z = true;
            }
            if (z && (i6i = editorWallpaperTrimUIController.a0) != null) {
                i6i.b();
            }
            String str = snn.f10011a;
            BaseActivity baseActivity = editorWallpaperTrimUIController.m;
            Intrinsics.checkNotNullExpressionValue(baseActivity, "access$getMActivity$p$s-1371194489(...)");
            if (!snn.a(baseActivity)) {
                kim.g(R$string.videoeditor_editor_cancel_compile_error);
            }
            rnn rnn = rnn.m;
            if (rnn == null || rnn.k) {
                z2 = false;
            }
            if (z2) {
                editorWallpaperTrimUIController.t.h();
            }
        }

        @Override // com.oplus.aiunit.vision.moa
        public final void e() {
        }

        @Override // com.oplus.aiunit.vision.moa
        public final void d(float f) {
        }
    }

    /* compiled from: EditorWallpaperTrimUIController.kt */
    /* loaded from: classes11.dex */
    public static final class a implements rpa {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditorWallpaperTrimUIController f15845a;

        /* compiled from: EditorWallpaperTrimUIController.kt */
        /* renamed from: com.oplus.gallery.videoeditorpage.video.business.wallpaper.EditorWallpaperTrimUIController$a$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C1047a extends Lambda implements Function0<String> {
            public static final C1047a INSTANCE = new C1047a();

            public C1047a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "IVideoPlayerListener [onPlaybackEOF]";
            }
        }

        /* compiled from: EditorWallpaperTrimUIController.kt */
        /* loaded from: classes11.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "IVideoPlayerListener [onPlaybackPreloadingCompletion]";
            }
        }

        /* compiled from: EditorWallpaperTrimUIController.kt */
        /* loaded from: classes11.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "IVideoPlayerListener [onPlaybackStopped]";
            }
        }

        public a(EditorWallpaperTrimUIController editorWallpaperTrimUIController) {
            this.f15845a = editorWallpaperTrimUIController;
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void Q0(long j) {
            int i = EditorWallpaperTrimUIController.b0;
            this.f15845a.q0();
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void U() {
            kg8.c("EditorWallpaperTrimUIController", 3, b.INSTANCE);
            this.f15845a.r0();
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void onHardwareError(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "stringInfo");
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void p() {
            kg8.c("EditorWallpaperTrimUIController", 3, c.INSTANCE);
            this.f15845a.r0();
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void s0(long j) {
            kg8.c("EditorWallpaperTrimUIController", 3, C1047a.INSTANCE);
            EditorWallpaperTrimUIController editorWallpaperTrimUIController = this.f15845a;
            editorWallpaperTrimUIController.r0();
            editorWallpaperTrimUIController.H = true;
            kg8.b("EditorWallpaperTrimUIController", 3, "onPlayFinish()");
            editorWallpaperTrimUIController.t0(editorWallpaperTrimUIController.o0());
            editorWallpaperTrimUIController.u0(editorWallpaperTrimUIController.o0() - editorWallpaperTrimUIController.n0());
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void u1(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "exceptionString");
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void L(long j, boolean z) {
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void d1(long j, long j2, boolean z) {
        }
    }
}
