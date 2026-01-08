package com.oplus.gallery.pictureeditorpage.app.olive;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import android.view.PixelCopy;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelProvider;
import com.oplus.aiunit.vision.a21;
import com.oplus.aiunit.vision.ard;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.brd;
import com.oplus.aiunit.vision.c7a;
import com.oplus.aiunit.vision.db1;
import com.oplus.aiunit.vision.ega;
import com.oplus.aiunit.vision.eqd;
import com.oplus.aiunit.vision.fn6;
import com.oplus.aiunit.vision.fqd;
import com.oplus.aiunit.vision.gn6;
import com.oplus.aiunit.vision.gp3;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.in6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.lp6;
import com.oplus.aiunit.vision.mpd;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.npd;
import com.oplus.aiunit.vision.nq0;
import com.oplus.aiunit.vision.on6;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.pe6;
import com.oplus.aiunit.vision.q8h;
import com.oplus.aiunit.vision.sqd;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tmc;
import com.oplus.aiunit.vision.vod;
import com.oplus.aiunit.vision.w52;
import com.oplus.aiunit.vision.wod;
import com.oplus.aiunit.vision.xk4;
import com.oplus.aiunit.vision.yge;
import com.oplus.aiunit.vision.zd6;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zqd;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.olivesdk.view.OliveView;
import com.oplus.gallery.olivesdk.view.SurfaceOliveVideoView;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.olive.a;
import com.oplus.gallery.photoeditor.editingvvm.olive.d;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveRecommendLayout;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveSetCoverTipsView;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveThumbnailLayoutAdapter;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveThumbnailSeekBar;
import com.oplus.gallery.pictureeditorpage.PhotoEditorActivity;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorOliveUIController.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/olive/EditorOliveUIController;", "Lcom/oplus/aiunit/vision/pe6;", "Lcom/oplus/aiunit/vision/sqd;", "Landroidx/lifecycle/LifecycleOwner;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditorOliveUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorOliveUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/olive/EditorOliveUIController\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,928:1\n260#2:929\n260#2:930\n*S KotlinDebug\n*F\n+ 1 EditorOliveUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/olive/EditorOliveUIController\n*L\n414#1:929\n415#1:930\n*E\n"})
/* loaded from: classes10.dex */
public final class EditorOliveUIController extends pe6 implements sqd, LifecycleOwner {
    public final LifecycleRegistry E;
    public int U;
    public Uri V;
    public npd X;
    public wod Y;
    public Bitmap a0;
    public Bitmap c0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public AppUiResponder.b l0;
    public final fn6 A = new fn6(this);
    public final nq0 B = new nq0(this, 1);
    public final gn6 C = new gn6(this);
    public final l D = new l(this);
    public final Lazy F = LazyKt.lazy(new d(this));
    public final Lazy G = LazyKt.lazy(new h(this));
    public final Lazy H = LazyKt.lazy(new f(this));
    public final Lazy O = LazyKt.lazy(new g(this));
    public final Lazy P = LazyKt.lazy(new n(this));
    public final Lazy Q = LazyKt.lazy(new j(this));
    public final Lazy R = LazyKt.lazy(new e(this));
    public final Lazy S = LazyKt.lazy(new i(this));
    public final Lazy T = LazyKt.lazy(new m(this));
    public String W = "";
    public long Z = -1;
    public long b0 = -1;
    public com.oplus.gallery.photoeditor.editingvvm.olive.a d0 = a.C0935a.a(this.d.k());
    public long e0 = -1;
    public long f0 = this.Z;
    public final ArrayList<Long> g0 = new ArrayList<>();

    /* compiled from: EditorOliveUIController.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Function1<Integer, Unit> $resultCallback;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super Integer, Unit> function1) {
            super(1);
            this.$resultCallback = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            this.$resultCallback.invoke(Integer.valueOf(i));
        }
    }

    /* compiled from: EditorOliveUIController.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ vod $coverItem;
        final /* synthetic */ EditorOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(EditorOliveUIController editorOliveUIController, vod vod) {
            super(0);
            this.this$0 = editorOliveUIController;
            this.$coverItem = vod;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[coverItemObserver] currentTimeMs: ");
            sb.append(this.this$0.Z);
            sb.append(", timeMs=");
            return tmc.a(sb, this.$coverItem.b, ", bitmap is recycled");
        }
    }

    /* compiled from: EditorOliveUIController.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController$finishSelfWhenError$1", f = "EditorOliveUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EditorOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(EditorOliveUIController editorOliveUIController, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = editorOliveUIController;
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
                this.this$0.p.n(null);
                kim.g(R$string.picture3d_editor_olive_photo_error_hint_broken);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: EditorOliveUIController.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<OLiveEditViewModel> {
        final /* synthetic */ EditorOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(EditorOliveUIController editorOliveUIController) {
            super(0);
            this.this$0 = editorOliveUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final OLiveEditViewModel invoke() {
            Context context = this.this$0.c;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.PhotoEditorActivity");
            return (OLiveEditViewModel) new ViewModelProvider((PhotoEditorActivity) context).get(OLiveEditViewModel.class);
        }
    }

    /* compiled from: EditorOliveUIController.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<OLiveRecommendLayout> {
        final /* synthetic */ EditorOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(EditorOliveUIController editorOliveUIController) {
            super(0);
            this.this$0 = editorOliveUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final OLiveRecommendLayout invoke() {
            return (OLiveRecommendLayout) this.this$0.G0().findViewById(R$id.olive_edit_olive_recommend_container);
        }
    }

    /* compiled from: EditorOliveUIController.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<OliveView> {
        final /* synthetic */ EditorOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(EditorOliveUIController editorOliveUIController) {
            super(0);
            this.this$0 = editorOliveUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final OliveView invoke() {
            return (OliveView) this.this$0.i.findViewById(R$id.olive_edit_oliveview);
        }
    }

    /* compiled from: EditorOliveUIController.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<com.oplus.gallery.photoeditor.editingvvm.olive.e> {
        final /* synthetic */ EditorOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(EditorOliveUIController editorOliveUIController) {
            super(0);
            this.this$0 = editorOliveUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final com.oplus.gallery.photoeditor.editingvvm.olive.e invoke() {
            return new com.oplus.gallery.photoeditor.editingvvm.olive.e(this.this$0.d.r0(), this.this$0.C0());
        }
    }

    /* compiled from: EditorOliveUIController.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<FrameLayout> {
        final /* synthetic */ EditorOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(EditorOliveUIController editorOliveUIController) {
            super(0);
            this.this$0 = editorOliveUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return (FrameLayout) this.this$0.i.findViewById(R$id.olive_section_root_view);
        }
    }

    /* compiled from: EditorOliveUIController.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<OLiveSetCoverTipsView> {
        final /* synthetic */ EditorOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(EditorOliveUIController editorOliveUIController) {
            super(0);
            this.this$0 = editorOliveUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final OLiveSetCoverTipsView invoke() {
            return (OLiveSetCoverTipsView) this.this$0.G0().findViewById(R$id.olive_set_cover_tips);
        }
    }

    /* compiled from: EditorOliveUIController.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<OLiveThumbnailSeekBar> {
        final /* synthetic */ EditorOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(EditorOliveUIController editorOliveUIController) {
            super(0);
            this.this$0 = editorOliveUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final OLiveThumbnailSeekBar invoke() {
            return (OLiveThumbnailSeekBar) this.this$0.G0().findViewById(R$id.olive_edit_thumbnail_container);
        }
    }

    /* compiled from: EditorOliveUIController.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ vod $originalCoverItem;
        final /* synthetic */ EditorOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(EditorOliveUIController editorOliveUIController, vod vod) {
            super(0);
            this.this$0 = editorOliveUIController;
            this.$originalCoverItem = vod;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[originalCoverItemObserver] currentOriginalTimeMs: ");
            sb.append(this.this$0.b0);
            sb.append(", timeMs=");
            return tmc.a(sb, this.$originalCoverItem.b, ", bitmap is recycled");
        }
    }

    /* compiled from: EditorOliveUIController.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<OLiveThumbnailLayoutAdapter> {
        final /* synthetic */ EditorOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(EditorOliveUIController editorOliveUIController) {
            super(0);
            this.this$0 = editorOliveUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final OLiveThumbnailLayoutAdapter invoke() {
            Context context = this.this$0.c;
            Intrinsics.checkNotNullExpressionValue(context, "access$getMContext$p$s543649950(...)");
            return new OLiveThumbnailLayoutAdapter(context);
        }
    }

    /* compiled from: EditorOliveUIController.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<View> {
        final /* synthetic */ EditorOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(EditorOliveUIController editorOliveUIController) {
            super(0);
            this.this$0 = editorOliveUIController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            EditorOliveUIController editorOliveUIController = this.this$0;
            return editorOliveUIController.e.inflate(R$layout.picture3d_editor_olive_toolbar, editorOliveUIController.f, false);
        }
    }

    /* compiled from: EditorOliveUIController.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ EditorOliveUIController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(EditorOliveUIController editorOliveUIController) {
            super(1);
            this.this$0 = editorOliveUIController;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(EditorOliveUIController editorOliveUIController, int i) {
            Intrinsics.checkNotNullParameter(editorOliveUIController, "this$0");
            OLiveSetCoverTipsView E0 = editorOliveUIController.E0();
            int dimensionPixelSize = E0.getResources().getDimensionPixelSize(R$dimen.olive_edit_tips_padding_horizontal);
            TextView textView = E0.b;
            int min = Math.min((int) (textView.getPaint().measureText(textView.getText().toString()) + ((float) (dimensionPixelSize * 2))), textView.getMaxWidth());
            int i2 = min / 2;
            int i3 = i - i2;
            Context context = E0.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
            int intValue = ((BaseActivity) context).k().f14055a.f14056a.intValue();
            int dimensionPixelSize2 = E0.getResources().getDimensionPixelSize(R$dimen.olive_edit_tips_margin_horizontal);
            kg8.e("OLiveEditTipsView", yge.a(bl2.a("[updateMarginStart] percentWidth: ", i, ", halfContentWidth: ", i2, "windowWidth: "), intValue, ", tipsMarginHorizontal: ", dimensionPixelSize2), null);
            if (i3 < dimensionPixelSize2) {
                i3 = dimensionPixelSize2;
            } else {
                int i4 = intValue - dimensionPixelSize2;
                if (i3 + min > i4) {
                    i3 = i4 - min;
                }
            }
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams != null) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                kg8.e("OLiveEditTipsView", "[updateContentViewParams] marginStart: " + i3, null);
                layoutParams2.setMarginStart(i3);
                textView.setLayoutParams(layoutParams2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            this.this$0.E0().post(new on6(this.this$0, i));
        }
    }

    public EditorOliveUIController(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.E = lifecycleRegistry;
        Uri uri = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(uri, "EMPTY");
        this.V = uri;
        lifecycleRegistry.setCurrentState(Lifecycle.State.INITIALIZED);
    }

    public final void A0() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.i(Dispatchers.INSTANCE), null, new c(this, null), 2, null);
    }

    public final OLiveEditViewModel B0() {
        return (OLiveEditViewModel) this.F.getValue();
    }

    public final OliveView C0() {
        Object value = this.H.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (OliveView) value;
    }

    public final com.oplus.gallery.photoeditor.editingvvm.olive.e D0() {
        return (com.oplus.gallery.photoeditor.editingvvm.olive.e) this.O.getValue();
    }

    public final OLiveSetCoverTipsView E0() {
        Object value = this.S.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (OLiveSetCoverTipsView) value;
    }

    public final OLiveThumbnailSeekBar F0() {
        Object value = this.Q.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (OLiveThumbnailSeekBar) value;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        Bitmap bitmap;
        kg8.e("EditorOliveUIController", "[destroyView]", null);
        com.oplus.gallery.photoeditor.editingvvm.olive.e D0 = D0();
        Job job = D0.i;
        boolean z = true;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        D0.i = null;
        D0.f.b.stop();
        com.oplus.gallery.photoeditor.editingvvm.olive.e D02 = D0();
        Job job2 = D02.i;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        D02.i = null;
        com.oplus.gallery.photoeditor.editingvvm.olive.d dVar = D02.f;
        dVar.b.t();
        dVar.c.clear();
        Bitmap bitmap2 = D02.e;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            z = false;
        }
        if (z && (bitmap = D02.e) != null) {
            bitmap.recycle();
        }
        D02.e = null;
        Bitmap bitmap3 = this.a0;
        if (bitmap3 != null) {
            bitmap3.recycle();
        }
        this.a0 = null;
        Bitmap bitmap4 = this.c0;
        if (bitmap4 != null) {
            bitmap4.recycle();
        }
        this.c0 = null;
        ((OLiveThumbnailLayoutAdapter) this.T.getValue()).z();
        this.E.setCurrentState(Lifecycle.State.DESTROYED);
        super.G();
        i0(G0(), false);
        J0(this.U);
        RelativeLayout relativeLayout = this.i;
        Object value = this.G.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        relativeLayout.removeView((FrameLayout) value);
    }

    public final View G0() {
        Object value = this.P.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final void H0(long j2) {
        if (j2 == this.Z) {
            I0(j2, this.a0);
        } else if (j2 == this.b0) {
            I0(j2, this.c0);
        } else {
            db1.a("[setVideoBitmap] timeMs=", j2, "EditorOliveUIController", null);
            if (j2 >= 0 && j2 <= this.e0) {
                this.k0 = true;
                this.j0 = true;
                D0().b(j2);
            }
        }
    }

    public final void I0(long j2, Bitmap bitmap) {
        Boolean bool;
        StringBuilder a2 = gq.a("[showCoverBitmap] coverTimeMs: ", j2, ", isRecycled: ");
        if (bitmap != null) {
            bool = Boolean.valueOf(bitmap.isRecycled());
        } else {
            bool = null;
        }
        a2.append(bool);
        kg8.e("EditorOliveUIController", a2.toString(), null);
        if (j2 >= 0 && bitmap != null && !bitmap.isRecycled()) {
            D0().c(bitmap);
            D0().a(true);
            this.j0 = true;
            D0().b(j2);
        }
    }

    public final void J0(int i2) {
        RelativeLayout relativeLayout = this.i;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "mPreviewArea");
        zln.p(relativeLayout, 0, 0, 0, i2, 7);
    }

    public final void K0() {
        long j2 = this.e0;
        if (j2 <= 0) {
            kg8.K("EditorOliveUIController", "[updateSetCoverTipsViewPosition] duration is invalid. duration = " + this.e0, null);
            return;
        }
        F0().c(this.d0, ((float) this.f0) / ((float) j2), new o(this));
    }

    public final void L0(boolean z, boolean z2) {
        nl.f("[updateSetCoverTipsViewVisibility] isShow = ", z, "EditorOliveUIController", null);
        if (z) {
            OLiveSetCoverTipsView E0 = E0();
            if (E0.getVisibility() == 0) {
                kg8.e("OLiveEditTipsView", "show return", null);
            } else if (z2) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(E0.d, E0.f, E0.h);
                animatorSet.addListener(new fqd(E0));
                animatorSet.start();
            } else {
                E0.setVisibility(0);
            }
        } else {
            OLiveSetCoverTipsView E02 = E0();
            if (E02.getVisibility() != 0) {
                kg8.e("OLiveEditTipsView", "hide return", null);
            } else if (z2) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(E02.e, E02.g, E02.i);
                animatorSet2.addListener(new eqd(E02));
                animatorSet2.start();
            } else {
                E02.setVisibility(8);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return com.oplus.gallery.basebiz.R$string.base_olive_title;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int R() {
        return R$dimen.picture3d_olive_container_bar_height;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int T() {
        return R$dimen.picture3d_editor_toolbar_width_landscape_default;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return 0;
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i2, pd6 pd6) {
        boolean z;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i2, pd6);
        AppUiResponder.b bVar = pd6.f8441a;
        if (!bVar.b()) {
            kg8.e("EditorOliveUIController", "[onUIConfigChanged] not changed", null);
            return;
        }
        AppUiResponder.c<Integer> cVar = bVar.e;
        boolean b2 = cVar.b();
        AppUiResponder.b bVar2 = this.l0;
        if (bVar2 != null && cVar.f14056a.intValue() == bVar2.e.f14056a.intValue() && bVar.f14055a.f14056a.intValue() == bVar2.f14055a.f14056a.intValue() && bVar.b.f14056a.intValue() == bVar2.b.f14056a.intValue()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.e("EditorOliveUIController", "[onUIConfigChanged] isChanged", null);
            com.oplus.gallery.photoeditor.editingvvm.olive.a a2 = a.C0935a.a(bVar);
            this.d0 = a2;
            Resources resources = this.i.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            J0(a2.d(resources));
            OLiveThumbnailSeekBar F0 = F0();
            in6 in6 = new in6(this);
            F0.getClass();
            Intrinsics.checkNotNullParameter(in6, Constants.METHOD_CALLBACK);
            F0.post(new gp3(1, F0, in6));
            if (b2) {
                K0();
            }
            this.l0 = bVar;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0199, code lost:
        if (r4 != false) goto L_0x019b;
     */
    @Override // com.oplus.aiunit.vision.pe6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e0() {
        /*
        // Method dump skipped, instructions count: 529
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController.e0():void");
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.E;
    }

    @Override // com.oplus.aiunit.vision.sqd
    public final void j(float f2) {
        long j2 = (long) (f2 * ((float) this.e0));
        if (j2 == this.f0) {
            kg8.e("EditorOliveUIController", "[onSelectSeeking] seek timeMs is not change, do nothing", null);
            return;
        }
        this.f0 = j2;
        H0(j2);
    }

    @Override // com.oplus.aiunit.vision.sqd
    public final void l() {
        kg8.e("EditorOliveUIController", "[onSeekStart]", null);
        com.oplus.gallery.photoeditor.editingvvm.olive.e D0 = D0();
        Job job = D0.i;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        D0.f.b.pause();
        com.oplus.gallery.photoeditor.editingvvm.olive.d dVar = D0().f;
        dVar.d = true;
        AVPlayer aVPlayer = dVar.b;
        aVPlayer.a(aVPlayer.getCurrentPosition(), AVController.SeekType.ENABLE_PREVIEW);
        ArrayList<Long> arrayList = this.g0;
        arrayList.clear();
        long j2 = this.Z;
        if (j2 >= 0) {
            arrayList.add(Long.valueOf(j2));
        }
        long j3 = this.b0;
        if (j3 >= 0) {
            arrayList.add(Long.valueOf(j3));
        }
        F0().setAdsorbentLengthList(arrayList);
        L0(false, false);
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void m0(boolean z) {
        super.m0(z);
        this.E.setCurrentState(Lifecycle.State.RESUMED);
    }

    @Override // com.oplus.aiunit.vision.sqd
    public final void o(float f2) {
        this.f0 = MathKt.roundToLong(((float) this.e0) * f2);
        kg8.e("EditorOliveUIController", "[onSelectSeekComplete] selectPosPercent: " + f2 + ", isSelectAutoSeeking: " + this.h0 + ", slidingCoverPhotoTimeMs: " + this.f0 + ", coverPhotoTimeMs: " + this.Z, null);
        com.oplus.gallery.photoeditor.editingvvm.olive.d dVar = D0().f;
        boolean z = false;
        dVar.d = false;
        AVPlayer aVPlayer = dVar.b;
        aVPlayer.a(aVPlayer.getCurrentPosition(), AVController.SeekType.DISABLE_PREVIEW);
        H0(this.f0);
        if (!this.h0) {
            K0();
            if (this.f0 != this.Z) {
                z = true;
            }
            L0(z, true);
            return;
        }
        this.h0 = false;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void t0() {
        this.E.setCurrentState(Lifecycle.State.STARTED);
    }

    public final void z0(long j2, Function1<? super Integer, Unit> function1) {
        long j3 = this.e0;
        if (j3 <= 0) {
            kg8.K("EditorOliveUIController", "[calculationRecommendPosition] duration is invalid, duration=" + this.e0, null);
            return;
        }
        F0().c(this.d0, ((float) j2) / ((float) j3), new a(function1));
    }

    /* compiled from: EditorOliveUIController.kt */
    /* loaded from: classes10.dex */
    public static final class l implements d.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditorOliveUIController f15309a;

        public l(EditorOliveUIController editorOliveUIController) {
            this.f15309a = editorOliveUIController;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r8v11, resolved type: java.lang.Object */
        /* JADX DEBUG: Multi-variable search result rejected for r8v18, resolved type: java.lang.Object */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.gallery.photoeditor.editingvvm.olive.d.a
        public final void a(AVController aVController, int i, String str) {
            SurfaceOliveVideoView surfaceOliveVideoView;
            Bitmap bitmap;
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            Intrinsics.checkNotNullParameter(aVController, "avController");
            Intrinsics.checkNotNullParameter(str, "details");
            if (i == -16777210) {
                EditorOliveUIController editorOliveUIController = this.f15309a;
                Bitmap bitmap2 = null;
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(editorOliveUIController), tfj.i(Dispatchers.INSTANCE), null, new a(editorOliveUIController, null), 2, null);
                if (editorOliveUIController.j0) {
                    long j = editorOliveUIController.f0;
                    if (j == editorOliveUIController.Z) {
                        bitmap2 = editorOliveUIController.a0;
                    } else if (j == editorOliveUIController.b0) {
                        bitmap2 = editorOliveUIController.c0;
                    } else {
                        com.oplus.gallery.photoeditor.editingvvm.olive.e D0 = editorOliveUIController.D0();
                        ega video = D0.b.getVideo();
                        if (video instanceof SurfaceOliveVideoView) {
                            surfaceOliveVideoView = (SurfaceOliveVideoView) video;
                        } else {
                            surfaceOliveVideoView = null;
                        }
                        if (surfaceOliveVideoView != null) {
                            if (surfaceOliveVideoView.getPlayer() == null || !surfaceOliveVideoView.getHolder().getSurface().isValid()) {
                                kg8.P("OLiveViewController", null, ard.INSTANCE, 2);
                            } else {
                                try {
                                    Result.Companion companion = Result.Companion;
                                    mpd player = surfaceOliveVideoView.getPlayer();
                                    Intrinsics.checkNotNull(player);
                                    int videoWidth = player.getVideoWidth();
                                    mpd player2 = surfaceOliveVideoView.getPlayer();
                                    Intrinsics.checkNotNull(player2);
                                    Bitmap createBitmap = Bitmap.createBitmap(videoWidth, player2.getVideoHeight(), Bitmap.Config.ARGB_8888);
                                    Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
                                    Context applicationContext = D0.f14862a.getApplicationContext();
                                    if (applicationContext instanceof GalleryApplication) {
                                        galleryApplication = (GalleryApplication) applicationContext;
                                    } else {
                                        galleryApplication = null;
                                    }
                                    if (galleryApplication != null) {
                                        autoCloseable = galleryApplication.a(c7a.class);
                                    } else {
                                        autoCloseable = null;
                                    }
                                    c7a c7a = (c7a) autoCloseable;
                                    if (c7a != null) {
                                        w52.I(createBitmap, c7a.j(), "Olive capture ini colorSpace");
                                        xk4.a(createBitmap);
                                        Unit unit = Unit.INSTANCE;
                                        AutoCloseableKt.closeFinally(c7a, null);
                                    }
                                    PixelCopy.request(surfaceOliveVideoView, createBitmap, new zqd(createBitmap, null), new Handler(Looper.getMainLooper()));
                                    bitmap = Result.m99constructorimpl(createBitmap);
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.Companion;
                                    bitmap = Result.m99constructorimpl(ResultKt.createFailure(th));
                                }
                                Throwable r9 = Result.m102exceptionOrNullimpl(bitmap);
                                if (r9 != null) {
                                    kg8.s("OLiveViewController", 3, null, new brd(r9), 4);
                                }
                                if (!Result.m105isFailureimpl(bitmap)) {
                                    bitmap2 = bitmap;
                                }
                                bitmap2 = bitmap2;
                            }
                        }
                    }
                    editorOliveUIController.F0().setCurrentSelectBitmap(bitmap2);
                    editorOliveUIController.D0().e = bitmap2;
                    editorOliveUIController.j0 = false;
                }
            }
        }

        @Override // com.oplus.aiunit.vision.rpd
        public final void n() {
            this.f15309a.A0();
        }

        @Override // com.oplus.aiunit.vision.rpd
        public final void onPrepared() {
            EditorOliveUIController editorOliveUIController = this.f15309a;
            com.oplus.gallery.photoeditor.editingvvm.olive.d dVar = editorOliveUIController.D0().f;
            Size size = new Size(dVar.getVideoWidth(), dVar.getVideoHeight());
            if (editorOliveUIController.D0().f.b.p().c <= 0 || size.getWidth() <= 0 || size.getHeight() <= 0) {
                kg8.o("EditorOliveUIController", "[onPrepared] info duration is invalid. finish self", null);
                editorOliveUIController.A0();
                return;
            }
            long j = editorOliveUIController.D0().f.b.p().c;
            if (editorOliveUIController.e0 != j) {
                StringBuilder sb = new StringBuilder("[updateTotalDuration] totalDuration: ");
                sb.append(editorOliveUIController.e0);
                kg8.e("EditorOliveUIController", lp6.b(sb, ", duration: ", j), null);
                editorOliveUIController.e0 = j;
                OLiveThumbnailSeekBar F0 = editorOliveUIController.F0();
                in6 in6 = new in6(editorOliveUIController);
                F0.getClass();
                Intrinsics.checkNotNullParameter(in6, Constants.METHOD_CALLBACK);
                F0.post(new gp3(1, F0, in6));
            }
            com.oplus.gallery.photoeditor.editingvvm.olive.e D0 = editorOliveUIController.D0();
            D0.getClass();
            D0.b.post(new a21(D0, 7));
        }

        @Override // com.oplus.aiunit.vision.rpd
        public final void onComplete() {
        }
    }

    @Override // com.oplus.aiunit.vision.sqd
    public final void t() {
    }

    @Override // com.oplus.aiunit.vision.sqd
    public final void s(float f2, float f3, boolean z) {
    }

    @Override // com.oplus.aiunit.vision.sqd
    public final void p(float f2, float f3, float f4, boolean z) {
    }
}
