package com.oplus.gallery.videoeditorpage.video.business.ringtone;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.cq6;
import com.oplus.aiunit.vision.dp3;
import com.oplus.aiunit.vision.dq6;
import com.oplus.aiunit.vision.i6i;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.np6;
import com.oplus.aiunit.vision.op6;
import com.oplus.aiunit.vision.pp6;
import com.oplus.aiunit.vision.qdn;
import com.oplus.aiunit.vision.rp6;
import com.oplus.aiunit.vision.sp6;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.tp6;
import com.oplus.aiunit.vision.up6;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.GalleryVideoThumbnailView;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import com.oplus.gallery.videoeditorpage.widget.BottomActionBar;
import com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoCustomTrimTouchView;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: EditorRingtoneUIController.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/ringtone/EditorRingtoneUIController;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorBaseUIController;", "", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditorRingtoneUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorRingtoneUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/ringtone/EditorRingtoneUIController\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,612:1\n29#2:613\n*S KotlinDebug\n*F\n+ 1 EditorRingtoneUIController.kt\ncom/oplus/gallery/videoeditorpage/video/business/ringtone/EditorRingtoneUIController\n*L\n337#1:613\n*E\n"})
/* loaded from: classes11.dex */
public final class EditorRingtoneUIController extends EditorBaseUIController<Object> {
    public TextView A;
    public int B;
    public boolean C;
    public long E;
    public long F;
    public i6i H;
    public final Context s;
    public final np6 t;
    public final long u;
    public final long v;
    public GalleryVideoThumbnailView w;
    public GalleryVideoCustomTrimTouchView x;
    public ImageView y;
    public TextView z;
    public float D = -1.0f;
    public final long G = -1;
    public final FrameLayout O = (FrameLayout) this.k.findViewById(R$id.toolbar_container);
    public final ViewGroup P = (ViewGroup) this.k.findViewById(R$id.toolbar_playback_container);
    public final Lazy Q = LazyKt.lazy(new a(this));
    public final op6 R = new op6(this);
    public final pp6 S = new pp6(this);
    public final cq6 T = new cq6(this);
    public final dq6 U = new dq6(this);

    /* compiled from: EditorRingtoneUIController.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ EditorRingtoneUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditorRingtoneUIController editorRingtoneUIController) {
            super(0);
            this.this$0 = editorRingtoneUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "EditorTrimState() trimMin:" + this.this$0.u + ",  trimMax:" + this.this$0.v + ", videoDuration:" + this.this$0.E;
        }
    }

    /* compiled from: EditorRingtoneUIController.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $currentPlayTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j) {
            super(0);
            this.$currentPlayTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getCurrentPlayTime, currentPlayTime =" + this.$currentPlayTime;
        }
    }

    /* compiled from: EditorRingtoneUIController.kt */
    /* loaded from: classes11.dex */
    public static final class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15786a;

        public c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f15786a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15786a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15786a;
        }

        public final int hashCode() {
            return this.f15786a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15786a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorRingtoneUIController(Context context, EditorControlView editorControlView, np6 np6, long j, long j2) {
        super(context, editorControlView, np6);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "rootView");
        Intrinsics.checkNotNullParameter(np6, "state");
        this.s = context;
        this.t = np6;
        this.u = j;
        this.v = j2;
    }

    public static final void j0(EditorRingtoneUIController editorRingtoneUIController, long j) {
        editorRingtoneUIController.F = ((Number) tgc.f(Long.valueOf(j), 0L, Long.valueOf(editorRingtoneUIController.o0().f15787a.D()))).longValue();
        EditorRingtoneVM o0 = editorRingtoneUIController.o0();
        o0.f15787a.b0(editorRingtoneUIController.n0());
        editorRingtoneUIController.t0(0);
        editorRingtoneUIController.o0().j = false;
    }

    public static final void k0(EditorRingtoneUIController editorRingtoneUIController) {
        boolean z;
        GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView = editorRingtoneUIController.x;
        GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView2 = null;
        if (galleryVideoCustomTrimTouchView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
            galleryVideoCustomTrimTouchView = null;
        }
        float leftBorderPosPercent = galleryVideoCustomTrimTouchView.getLeftBorderPosPercent();
        GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView3 = editorRingtoneUIController.x;
        if (galleryVideoCustomTrimTouchView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
            galleryVideoCustomTrimTouchView3 = null;
        }
        if (leftBorderPosPercent == galleryVideoCustomTrimTouchView3.getCurrentPlayPos()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView4 = editorRingtoneUIController.x;
            if (galleryVideoCustomTrimTouchView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
                galleryVideoCustomTrimTouchView4 = null;
            }
            GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView5 = editorRingtoneUIController.x;
            if (galleryVideoCustomTrimTouchView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
            } else {
                galleryVideoCustomTrimTouchView2 = galleryVideoCustomTrimTouchView5;
            }
            float leftBorderPosPercent2 = galleryVideoCustomTrimTouchView2.getLeftBorderPosPercent();
            galleryVideoCustomTrimTouchView4.l = leftBorderPosPercent2;
            galleryVideoCustomTrimTouchView4.k = (((float) galleryVideoCustomTrimTouchView4.p) * leftBorderPosPercent2) + galleryVideoCustomTrimTouchView4.f;
            if (galleryVideoCustomTrimTouchView4.n) {
                galleryVideoCustomTrimTouchView4.postInvalidate();
            }
        }
    }

    public static final void l0(EditorRingtoneUIController editorRingtoneUIController, boolean z) {
        long j;
        if (z) {
            j = editorRingtoneUIController.q0();
        } else {
            j = editorRingtoneUIController.r0();
        }
        GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView = editorRingtoneUIController.x;
        if (galleryVideoCustomTrimTouchView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
            galleryVideoCustomTrimTouchView = null;
        }
        galleryVideoCustomTrimTouchView.h(qdn.a(qdn.c(j / 1000), editorRingtoneUIController.c));
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void O() {
        BottomActionBar bottomActionBar;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        LayoutInflater from = LayoutInflater.from(this.s);
        int i = R$layout.videoeditor_video_editor_ringtone_trim_bottom_menu_layout;
        FrameLayout frameLayout = this.O;
        frameLayout.addView(from.inflate(i, (ViewGroup) frameLayout, false));
        this.w = (GalleryVideoThumbnailView) m0(R$id.video_thumb_view);
        this.x = (GalleryVideoCustomTrimTouchView) m0(R$id.trim_touch_view);
        this.z = (TextView) m0(R$id.video_current_position);
        this.A = (TextView) m0(R$id.video_duration);
        this.y = (ImageView) m0(R$id.editor_btn_play);
        GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView = null;
        ViewGroup viewGroup3 = this.k;
        if (viewGroup3 != null) {
            bottomActionBar = (BottomActionBar) viewGroup3.findViewById(R$id.title_bar_container);
        } else {
            bottomActionBar = null;
        }
        this.g = bottomActionBar;
        if (bottomActionBar != null) {
            bottomActionBar.setTitle(this.c.getResources().getString(R$string.videoeditor_ringtone_title));
            bottomActionBar.a(false);
            ((TextView) bottomActionBar.findViewById(R$id.editor_id_action_done)).setText(this.c.getResources().getString(R$string.videoeditor_ringtone_done));
        }
        if (viewGroup3 != null) {
            viewGroup = (ViewGroup) viewGroup3.findViewById(R$id.ll_preview_icon_layout);
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        if (viewGroup3 != null) {
            viewGroup2 = (ViewGroup) viewGroup3.findViewById(R$id.action_bar);
        } else {
            viewGroup2 = null;
        }
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(4);
        }
        this.E = o0().A();
        o0().f15787a.a0(0, 0);
        long j = this.E;
        TextView textView = this.A;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoDurationTimeTextView");
            textView = null;
        }
        textView.setText(qdn.a(qdn.c(j), this.c));
        kg8.c("EditorRingtoneUIController", 3, new a(this));
        GalleryVideoThumbnailView galleryVideoThumbnailView = this.w;
        if (galleryVideoThumbnailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
            galleryVideoThumbnailView = null;
        }
        galleryVideoThumbnailView.addOnLayoutChangeListener(this.R);
        GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView2 = this.x;
        if (galleryVideoCustomTrimTouchView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
            galleryVideoCustomTrimTouchView2 = null;
        }
        galleryVideoCustomTrimTouchView2.addOnLayoutChangeListener(this.S);
        GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView3 = this.x;
        if (galleryVideoCustomTrimTouchView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
        } else {
            galleryVideoCustomTrimTouchView = galleryVideoCustomTrimTouchView3;
        }
        galleryVideoCustomTrimTouchView.setTrimPositionChangeListener(this.U);
        this.P.setOnClickListener(new dp3(this, 4));
        o0().c.observe(this, new c(new rp6(this)));
        o0().e.observe(this, new c(new sp6(this)));
        o0().g.observe(this, new c(new tp6(this)));
        o0().i.observe(this, new c(new up6(this)));
        EditorRingtoneVM o0 = o0();
        o0.f15787a.c(o0.k);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void P() {
        super.P();
        GalleryVideoThumbnailView galleryVideoThumbnailView = this.w;
        GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView = null;
        if (galleryVideoThumbnailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
            galleryVideoThumbnailView = null;
        }
        galleryVideoThumbnailView.removeOnLayoutChangeListener(this.R);
        GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView2 = this.x;
        if (galleryVideoCustomTrimTouchView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
        } else {
            galleryVideoCustomTrimTouchView = galleryVideoCustomTrimTouchView2;
        }
        galleryVideoCustomTrimTouchView.removeOnLayoutChangeListener(this.S);
        EditorRingtoneVM o0 = o0();
        o0.f15787a.T(o0.k);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int T() {
        return R$string.videoeditor_ringtone_title;
    }

    public final <T extends View> T m0(int i) {
        T t = (T) this.k.findViewById(i);
        Intrinsics.checkNotNullExpressionValue(t, "findViewById(...)");
        return t;
    }

    public final long n0() {
        GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView = this.x;
        if (galleryVideoCustomTrimTouchView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
            galleryVideoCustomTrimTouchView = null;
        }
        long floor = this.F + ((long) Math.floor((double) ((((float) galleryVideoCustomTrimTouchView.s) * galleryVideoCustomTrimTouchView.l) + 0.5f)));
        kg8.c("EditorRingtoneUIController", 3, new b(floor));
        return floor;
    }

    public final EditorRingtoneVM o0() {
        return (EditorRingtoneVM) this.Q.getValue();
    }

    public final long p0() {
        return RangesKt.coerceIn((long) ((this.D * ((float) Math.min(this.v * 1000, this.E))) + ((float) (this.F * 1000))), q0() * 1000, r0() * 1000);
    }

    public final long q0() {
        GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView = this.x;
        if (galleryVideoCustomTrimTouchView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
            galleryVideoCustomTrimTouchView = null;
        }
        return this.F + ((long) Math.floor((double) ((galleryVideoCustomTrimTouchView.getLeftBorderPosPercent() * ((float) galleryVideoCustomTrimTouchView.s)) + 0.5f)));
    }

    public final long r0() {
        GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView = this.x;
        if (galleryVideoCustomTrimTouchView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
            galleryVideoCustomTrimTouchView = null;
        }
        return this.F + ((long) Math.floor((double) ((galleryVideoCustomTrimTouchView.getRightBorderPosPercent() * ((float) galleryVideoCustomTrimTouchView.s)) + 0.5f)));
    }

    public final void s0(long j) {
        long min = Math.min(this.v, this.E / 1000);
        if (min > 0) {
            if (this.x == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
            }
            this.D = (((float) RangesKt.coerceIn(j, q0(), r0())) - ((float) this.F)) / ((float) min);
            GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView = this.x;
            if (galleryVideoCustomTrimTouchView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
                galleryVideoCustomTrimTouchView = null;
            }
            float f = this.D;
            galleryVideoCustomTrimTouchView.l = f;
            galleryVideoCustomTrimTouchView.k = (((float) galleryVideoCustomTrimTouchView.p) * f) + galleryVideoCustomTrimTouchView.f;
            if (galleryVideoCustomTrimTouchView.n) {
                galleryVideoCustomTrimTouchView.postInvalidate();
            }
        }
    }

    public final void t0(long j) {
        if (Math.abs(j - r0()) <= 10) {
            j = qdn.c(j);
        }
        long r0 = r0() - q0();
        TextView textView = this.z;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentTimeTextView");
            textView = null;
        }
        textView.setText(qdn.b(this.c, j, r0));
        long r02 = r0() - q0();
        TextView textView3 = this.A;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoDurationTimeTextView");
        } else {
            textView2 = textView3;
        }
        textView2.setText(qdn.a(qdn.c(r02), this.c));
    }
}
