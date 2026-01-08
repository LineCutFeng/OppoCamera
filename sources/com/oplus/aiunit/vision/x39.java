package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.SizeF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import com.oplus.aiunit.vision.vnb;
import com.oplus.aiunit.vision.za3;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.oplus.gallery.pictureeditorpage.R$style;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ClipRatio;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.l;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: GifSynthesisPreviewState.kt */
@SourceDebugExtension({"SMAP\nGifSynthesisPreviewState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisPreviewState.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/GifSynthesisPreviewState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,303:1\n1#2:304\n*E\n"})
/* loaded from: classes10.dex */
public final class x39 extends ym6 {

    /* compiled from: GifSynthesisPreviewState.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<List<? extends fue>, Unit> {
        final /* synthetic */ GifSynthesisDataManager $dataManager;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(GifSynthesisDataManager gifSynthesisDataManager) {
            super(1);
            this.$dataManager = gifSynthesisDataManager;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list) {
            invoke((List<fue>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<fue> list) {
            this.$dataManager.a().K(this.$dataManager.f);
        }
    }

    /* compiled from: GifSynthesisPreviewState.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<List<? extends GifSynthesisDataManager.b>, Unit> {
        final /* synthetic */ GifSynthesisDataManager $dataManager;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(GifSynthesisDataManager gifSynthesisDataManager) {
            super(1);
            this.$dataManager = gifSynthesisDataManager;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends GifSynthesisDataManager.b> list) {
            invoke((List<GifSynthesisDataManager.b>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<GifSynthesisDataManager.b> list) {
            this.$dataManager.a().K(this.$dataManager.f);
        }
    }

    /* compiled from: GifSynthesisPreviewState.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ GifSynthesisDataManager $dataManager;
        final /* synthetic */ x39 this$0;

        /* compiled from: GifSynthesisPreviewState.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.GifSynthesisPreviewState$create$1$3$1$1", f = "GifSynthesisPreviewState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ x39 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(x39 x39, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = x39;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    kim.g(R$string.picture3d_editor_olive_photo_error_hint_broken);
                    this.this$0.U();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(GifSynthesisDataManager gifSynthesisDataManager, x39 x39) {
            super(1);
            this.$dataManager = gifSynthesisDataManager;
            this.this$0 = x39;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            if (!z && this.$dataManager.f.f15273a == 2) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new a(this.this$0, null), 2, null);
            }
        }
    }

    /* compiled from: GifSynthesisPreviewState.kt */
    /* loaded from: classes10.dex */
    public static final class e implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f11950a;

        public e(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f11950a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f11950a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f11950a;
        }

        public final int hashCode() {
            return this.f11950a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f11950a.invoke(obj);
        }
    }

    public x39(q8h q8h, RelativeLayout relativeLayout, PhotoEditorView photoEditorView) {
        super("GifSynthesis", q8h, relativeLayout, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final boolean B() {
        kg8.b("GifSynthesisPreviewState", 3, "onBackPressed");
        U();
        return true;
    }

    @Override // com.oplus.aiunit.vision.ym6
    public final zm6 T() {
        q8h q8h = this.d;
        Intrinsics.checkNotNullExpressionValue(q8h, "mPictureContext");
        e49 e49 = new e49(q8h, this.f, this);
        e49.A = this;
        return e49;
    }

    @Override // com.oplus.aiunit.vision.ym6
    public final void V(int i) {
        GifSynthesisDataManager gifSynthesisDataManager;
        if (i == R$id.picture_gif_synthesis_id_clip) {
            kg8.c("GifSynthesisPreviewState", 3, a49.INSTANCE);
            return;
        }
        int i2 = R$id.picture_gif_synthesis_id_photo;
        PhotoEditorView photoEditorView = this.c;
        ViewGroup viewGroup = this.f;
        if (i == i2) {
            r86 r86 = this.b;
            if (r86 != null && (gifSynthesisDataManager = r86.H) != null) {
                StringBuilder sb = new StringBuilder("enterPhotoAddEditorState jumpType = ");
                GifSynthesisDataManager.a aVar = gifSynthesisDataManager.f;
                ij8.b(sb, aVar.f15273a, "GifSynthesisPreviewState", 3);
                if (aVar.f15273a == 0) {
                    GifSynthesisSpecificationChecker gifSynthesisSpecificationChecker = GifSynthesisSpecificationChecker.f13557a;
                    CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(gifSynthesisDataManager.b());
                    long j = gifSynthesisDataManager.d;
                    y39 y39 = y39.INSTANCE;
                    z39 z39 = new z39(gifSynthesisDataManager, this);
                    gifSynthesisSpecificationChecker.getClass();
                    GifSynthesisSpecificationChecker.b(viewModelScope, j, y39, z39);
                    return;
                }
                gifSynthesisDataManager.b().c0(false, true);
                l(new b29(gifSynthesisDataManager.f15272a, viewGroup, photoEditorView));
                return;
            }
            return;
        }
        int i3 = R$id.picture_gif_synthesis_id_ratio;
        q8h q8h = this.d;
        if (i == i3) {
            l(new k49(q8h, viewGroup, photoEditorView));
        } else if (i == R$id.picture_gif_synthesis_id_speed) {
            l(new x49(q8h, viewGroup, photoEditorView));
        } else if (i == R$id.picture_gif_synthesis_id_play_order) {
            l(new g39(q8h, viewGroup, photoEditorView));
        }
    }

    public final void W(Uri uri, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("not_display_cshot_btn", true);
        if (z) {
            bundle.putBoolean("is_remove_animation", true);
        }
        new a7l.a((Object) this.d.r0(), bundle, new pkh("router://main/view_gallery_activity"), (Integer) null, (Bundle) null, false, false, (Function1) new d(uri), 248).a();
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.w9e
    public final void d(int i, View view) {
        hs6 hs6;
        r86 r86 = this.b;
        if (!(r86 == null || (hs6 = r86.F) == null)) {
            hs6.l();
        }
        super.d(i, view);
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        e49 e49;
        pe6 pe6 = this.h;
        if (pe6 instanceof e49) {
            e49 = (e49) pe6;
        } else {
            e49 = null;
        }
        if (e49 != null) {
            e49.D0(e49, "2");
        }
        U();
    }

    @Override // com.oplus.aiunit.vision.ym6, com.oplus.aiunit.vision.zd6
    public final void o() {
        View view;
        e49 e49;
        GifSynthesisViewModel gifSynthesisViewModel;
        boolean z;
        float f;
        boolean z2;
        boolean z3;
        boolean z4;
        za3 za3;
        vnb vnb;
        EditorBottomActionBar editorBottomActionBar;
        pe6 pe6 = this.h;
        if (pe6 == null || (editorBottomActionBar = pe6.k) == null) {
            view = null;
        } else {
            view = editorBottomActionBar.findViewById(R$id.editor_id_text_action_save);
        }
        pe6 pe62 = this.h;
        if (pe62 instanceof e49) {
            e49 = (e49) pe62;
        } else {
            e49 = null;
        }
        if (e49 != null && (gifSynthesisViewModel = e49.H) != null) {
            Lazy lazy = g59.f4426a;
            boolean z5 = true;
            if (!StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, 31457280)) {
                kim.e(R$string.picture_gif_synthesis_save_space_not_enough);
                gifSynthesisViewModel.c0(true, true);
                return;
            }
            gifSynthesisViewModel.c0(false, true);
            za3 za32 = e49.R;
            if (za32 != null) {
                vnb vnb2 = za32.e;
                if (vnb2 == null || !vnb2.f()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!(!z4 || (za3 = e49.R) == null || (vnb = za3.e) == null)) {
                    vnb.b();
                    Unit unit = Unit.INSTANCE;
                }
                e49.R = null;
            }
            Context context = e49.c;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            za3 za33 = new za3(context, gifSynthesisViewModel);
            e49.R = za33;
            f49 f49 = new f49(gifSynthesisViewModel);
            g49 g49 = new g49(gifSynthesisViewModel, e49);
            kg8.i("ChooseSaveSizeDialog", new bb3(view), 2);
            vnb vnb3 = za33.e;
            if (vnb3 != null) {
                if (vnb3 == null || !vnb3.f()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    vnb3 = null;
                }
                if (vnb3 != null) {
                    vnb3.b();
                }
            }
            vnb.a aVar = new vnb.a(za33.f12903a, R$style.GifSynthesisChooseSize);
            aVar.l(com.oplus.gallery.basebiz.R$string.common_cancel, new nqm(f49, 1));
            aVar.f8573a.setPositiveButton(com.oplus.gallery.basebiz.R$string.common_save, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(g49, za33) { // from class: com.oplus.aiunit.vision.ya3

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Function2 f12464a;
                public final /* synthetic */ za3 b;

                {
                    this.f12464a = r1;
                    this.b = r2;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r5v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
                /* JADX WARN: Type inference failed for: r5v9 */
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    GalleryApplication galleryApplication;
                    Object obj;
                    za3 za34 = this.b;
                    Intrinsics.checkNotNullParameter(za34, "this$0");
                    kg8.i("ChooseSaveSizeDialog", new db3(za34), 2);
                    Function2 function2 = this.f12464a;
                    if (function2 != null) {
                        function2.invoke(za34.d.getValue(), za34.c);
                    }
                    za3.a aVar2 = za34.d;
                    Context applicationContext = za34.f12903a.getApplicationContext();
                    Throwable th = null;
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = th;
                    }
                    if (galleryApplication != 0) {
                        obj = galleryApplication.a(yla.class);
                    } else {
                        obj = th;
                    }
                    yla yla = (yla) obj;
                    if (yla != null) {
                        try {
                            yla.D5(aVar2.getValue());
                            Unit unit2 = Unit.INSTANCE;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } finally {
                                AutoCloseableKt.closeFinally(yla, th2);
                            }
                        }
                    }
                    if (dialogInterface != null) {
                        dialogInterface.dismiss();
                    }
                }
            });
            aVar.h = false;
            aVar.k(view);
            aVar.i(R$string.picture_gif_synthesis_save_dialog_title);
            aVar.e(false);
            vnb vnb4 = (vnb) aVar.a();
            vnb4.k();
            za33.e = vnb4;
            View c2 = vnb4.c(R$id.gif_synthesis_save_choose_size_standard_definition);
            if (c2 != null) {
                c2.setOnClickListener(za33);
                TextView textView = (TextView) c2.findViewById(R$id.tv_title);
                if (textView != null) {
                    textView.setText(R$string.picture_gif_synthesis_save_dialog_standard_definition_name);
                }
                TextView textView2 = (TextView) c2.findViewById(R$id.tv_subtitle);
                if (textView2 != null) {
                    textView2.setText(R$string.picture_gif_synthesis_save_dialog_standard_definition_description);
                }
                za33.f = (RadioButton) c2.findViewById(R$id.rb_choose);
            }
            View c3 = vnb4.c(R$id.gif_synthesis_save_choose_size_high_definition);
            if (c3 != null) {
                c3.setOnClickListener(za33);
                TextView textView3 = (TextView) c3.findViewById(R$id.tv_title);
                if (textView3 != null) {
                    textView3.setText(R$string.picture_gif_synthesis_save_dialog_high_definition_name);
                }
                TextView textView4 = (TextView) c3.findViewById(R$id.tv_subtitle);
                if (textView4 != null) {
                    textView4.setText(R$string.picture_gif_synthesis_save_dialog_high_definition_description);
                }
                za33.g = (RadioButton) c3.findViewById(R$id.rb_choose);
            }
            View c4 = vnb4.c(R$id.gif_synthesis_save_choose_size_super_definition);
            if (c4 != null) {
                c4.setOnClickListener(za33);
                TextView textView5 = (TextView) c4.findViewById(R$id.tv_title);
                if (textView5 != null) {
                    textView5.setText(com.oplus.gallery.pictureeditorpage.R$string.picture_gif_synthesis_save_dialog_super_1080p_definition_name);
                }
                TextView textView6 = (TextView) c4.findViewById(R$id.tv_subtitle);
                if (textView6 != null) {
                    textView6.setText(R$string.picture_gif_synthesis_save_dialog_super_definition_description);
                }
                za33.h = (RadioButton) c4.findViewById(R$id.rb_choose);
                c4.findViewById(R$id.line).setVisibility(8);
            }
            ab3 ab3 = new ab3(za33);
            GifSynthesisViewModel gifSynthesisViewModel2 = za33.b;
            SizeF sizeF = gifSynthesisViewModel2.g;
            Intrinsics.checkNotNullParameter(sizeF, "originSize");
            Intrinsics.checkNotNullParameter(ab3, "sizeCallback");
            if (sizeF.getHeight() == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                kg8.P("GifSynthesisViewModel", null, new h59(sizeF), 2);
            } else {
                ClipRatio clipRatio = gifSynthesisViewModel2.c;
                if (clipRatio == ClipRatio.RATIO_ORIGINAL) {
                    f = sizeF.getWidth() / sizeF.getHeight();
                } else {
                    f = clipRatio.getValue();
                }
                SizeF a2 = xsk.a(sizeF, f);
                Intrinsics.checkNotNullParameter(a2, "<this>");
                float max = Math.max(a2.getWidth(), a2.getHeight());
                if (max != 0.0f) {
                    z5 = false;
                }
                if (z5) {
                    kg8.K("GifSynthesisViewModel", "calculateDefinitionSize maxSizeLen is 0", null);
                } else {
                    float f2 = ((float) DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_HEIGHT) / max;
                    float f3 = ((float) 960) / max;
                    float f4 = ((float) VideoUtils.VIDEO_RESOLUTION_1080) / max;
                    ab3.invoke((ab3) xsk.g(new SizeF(a2.getWidth() * f2, a2.getHeight() * f2)), xsk.g(new SizeF(a2.getWidth() * f3, a2.getHeight() * f3)), xsk.g(new SizeF(a2.getWidth() * f4, a2.getHeight() * f4)));
                }
            }
            za33.a();
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        GifSynthesisDataManager gifSynthesisDataManager;
        float f;
        qlc qlc;
        super.p();
        r86 r86 = this.b;
        if (r86 != null && (gifSynthesisDataManager = r86.H) != null) {
            GifSynthesisViewModel b2 = gifSynthesisDataManager.b();
            GifSynthesisDataManager.a aVar = gifSynthesisDataManager.f;
            int i = aVar.f15273a;
            if (i == 2) {
                f = 0.2f;
            } else {
                f = 0.5f;
            }
            b2.b = f;
            q8h q8h = this.d;
            if (i != 2) {
                gifSynthesisDataManager.b().m.observe(q8h.r0(), new e(new a(gifSynthesisDataManager)));
            } else {
                gifSynthesisDataManager.b().n.observe(q8h.r0(), new e(new b(gifSynthesisDataManager)));
            }
            CompletableDeferred CompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            GifSynthesisViewModel b3 = gifSynthesisDataManager.b();
            OperateMode operateMode = OperateMode.APPLY;
            c cVar = new c(gifSynthesisDataManager, this);
            b3.getClass();
            Intrinsics.checkNotNullParameter(operateMode, RequestParamConstant.RSP_KEY_MODE);
            Intrinsics.checkNotNullParameter(aVar, "gifSynthesisData");
            Intrinsics.checkNotNullParameter(cVar, "resultCallback");
            b3.q = aVar;
            int i2 = aVar.f15273a;
            if (i2 == 0) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(b3), tfj.b(Dispatchers.INSTANCE), null, new l(b3, aVar.b, aVar.c, operateMode, 0, cVar, GifSynthesisViewModel.GifContentSizeType.PreviewThumb, new ArrayList(), null), 2, null);
            } else if (i2 == 1) {
                GifSynthesisViewModel.Y(b3, operateMode, aVar.d, null, cVar, 4);
            } else if (i2 != 2) {
                kg8.K("GifSynthesisViewModel", "[loadBitmapData] invalid jumpType, no need loading gif synthesis data!", null);
            } else {
                MediaObject f2 = fue.b(aVar.f).f();
                if (f2 instanceof qlc) {
                    qlc = (qlc) f2;
                } else {
                    qlc = null;
                }
                if (qlc == null) {
                    kg8.s("GifSynthesisViewModel", 5, null, s59.INSTANCE, 4);
                } else {
                    Job unused2 = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(b3), Dispatchers.getIO(), null, new t59(b3, operateMode, qlc, CompletableDeferred$default, cVar, null), 2, null);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new w39();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }

    /* compiled from: GifSynthesisPreviewState.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<Intent, Unit> {
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Uri uri) {
            super(1);
            this.$uri = uri;
        }

        public final void invoke(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            intent.setAction("android.intent.action.VIEW");
            intent.setData(this.$uri);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
            invoke(intent);
            return Unit.INSTANCE;
        }
    }
}
