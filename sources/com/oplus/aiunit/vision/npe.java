package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.pagecontainer.StrategyType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PageManagementVM.kt */
/* loaded from: classes10.dex */
public final class npe extends s96 {
    public final k8i<Integer> f;
    public k8i<StrategyType> g;
    public final k8i<Boolean> h;
    public gmd<Unit> i;
    public gmd<Unit> j;
    public gmd<Unit> k;
    public gmd<Unit> l;
    public gmd<Unit> m;
    public final c n = new c(this);
    public final a o = new a(this);
    public final b p;
    public pna q;

    /* compiled from: PageManagementVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ npe this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(npe npe) {
            super(1);
            this.this$0 = npe;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke(str);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            int i;
            Intrinsics.checkNotNullParameter(str, "it");
            npe npe = this.this$0;
            EditingVM editingVM = npe.f9810a;
            boolean z = false;
            if (Intrinsics.areEqual(str, PhotoEditorType.TRANSFORM.getTag())) {
                i = R$id.strategy_specific_transform;
            } else if (Intrinsics.areEqual(str, PhotoEditorType.PORTRAIT_BLUR.getTag())) {
                i = R$id.strategy_specific_portrait_blur;
            } else if (Intrinsics.areEqual(str, PhotoEditorType.SUPER_TEXT.getTag())) {
                i = R$id.strategy_specific_super_text;
            } else if (Intrinsics.areEqual(str, PhotoEditorType.AI_REPAIR_DEBLUR.getTag())) {
                i = R$id.strategy_specific_ai_deblur;
            } else if (Intrinsics.areEqual(str, PhotoEditorType.AI_REPAIR_DEREFLECTION.getTag())) {
                i = R$id.strategy_specific_ai_dereflection;
            } else if (Intrinsics.areEqual(str, PhotoEditorType.AI_LIGHTING.getTag())) {
                i = R$id.strategy_specific_ai_lighting;
            } else if (Intrinsics.areEqual(str, PhotoEditorType.PASSERBY_ELIMINATE.getTag())) {
                i = R$id.strategy_specific_passerby_eliminate;
            } else if (Intrinsics.areEqual(str, PhotoEditorType.AI_ELIMINATE.getTag())) {
                i = R$id.strategy_specific_ai_eliminate;
            } else if (Intrinsics.areEqual(str, PhotoEditorType.AI_COMPOSITION.getTag())) {
                i = R$id.strategy_specific_ai_composition;
            } else if (Intrinsics.areEqual(str, PhotoEditorType.IMAGE_QUALITY_ENHANCE.getTag())) {
                if (bq4.e("is_realme_brand", false, 6)) {
                    i = R$id.strategy_rm_specific_image_quality_enhance;
                } else {
                    i = R$id.strategy_specific_image_quality_enhance;
                }
            } else if (Intrinsics.areEqual(str, PhotoEditorType.AI_SCENERY.getTag())) {
                i = R$id.strategy_rm_ai_scenery;
            } else if (Intrinsics.areEqual(str, PhotoEditorType.PRIVACY_WATERMARK.getTag())) {
                i = R$id.strategy_privacy_watermark_master;
            } else if (Intrinsics.areEqual(str, PhotoEditorType.WATERMARK_CAMERA.getTag())) {
                i = R$id.strategy_watermark_camera;
            } else if (Intrinsics.areEqual(str, PhotoEditorType.AI_BESTTAKE.getTag())) {
                i = R$id.strategy_specific_ai_best_take;
            } else if (Intrinsics.areEqual(str, PhotoEditorType.OLIVE_SLOW_MOTION.getTag())) {
                i = R$id.strategy_specific_olive_slow_motion;
            } else {
                i = R$id.strategy_editing_page;
            }
            if (i == R$id.strategy_specific_super_text) {
                z = true;
            }
            k8i<Boolean> k8i = npe.h;
            if (k8i != null) {
                k8i.a(Boolean.valueOf(z));
            }
            xpa xpa = npe.c;
            if (xpa != null) {
                k8i<Integer> k8i2 = npe.f;
                if (k8i2 != null) {
                    k8i2.a(Integer.valueOf(i));
                }
                if (i == R$id.strategy_editing_page) {
                    k8i<StrategyType> k8i3 = npe.g;
                    if (k8i3 != null) {
                        k8i3.a(StrategyType.EDITING_PAGE);
                    }
                    han.e(xpa, "MenuVM/LoadMenu", Integer.valueOf(i));
                    han.e(xpa, "ComponentVM/FetchRemoteModelInfo", "PageManagementVM");
                    Job unused = BuildersKt__Builders_commonKt.launch$default(editingVM, Dispatchers.getIO(), null, new lpe(editingVM, null), 2, null);
                    return;
                }
                k8i<StrategyType> k8i4 = npe.g;
                if (k8i4 != null) {
                    k8i4.a(StrategyType.SPECIFIC_PAGE);
                }
                kg8.c("PageManagementVM", 3, new mpe(i));
            }
        }
    }

    /* compiled from: PageManagementVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends irk<Integer, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ npe f7700a;

        public b(npe npe) {
            this.f7700a = npe;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Integer num) {
            int intValue = num.intValue();
            k8i<Integer> k8i = this.f7700a.f;
            if (k8i != null) {
                k8i.a(Integer.valueOf(intValue));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PageManagementVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ npe this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(npe npe) {
            super(1);
            this.this$0 = npe;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            npe npe = this.this$0;
            npe.getClass();
            kg8.c("PageManagementVM", 3, new ope(i));
            Job unused = BuildersKt__Builders_commonKt.launch$default(npe, tfj.i(Dispatchers.INSTANCE), null, new ppe(npe, i, null), 2, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public npe(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        b bVar = new b(this);
        this.p = bVar;
        xpa xpa = this.c;
        if (xpa != null) {
            this.f = xpa.k("PageManagementVM/StrategyID", bVar);
            this.h = xpa.j(null, "PageManagementVM/StatusBarState");
        }
    }

    public final Size o() {
        mth mth;
        xpa xpa = this.c;
        if (xpa == null || (mth = (mth) han.b(xpa, "PreviewVM/PreviewAnimationProperties")) == null) {
            return new Size(0, 0);
        }
        return new Size(mth.b(), mth.a());
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            this.g = xpa.j(null, "PageManagementVM/StrategyType");
            han.l(xpa, "MenuVM/SelectedStrategyID", this.n);
            han.l(xpa, "InputArgumentsVM/EditType", this.o);
            this.j = han.k(xpa, "DetectingVM/DetectByStrategy");
            this.i = han.k(xpa, "ComponentVM/CheckSupportability");
            this.k = han.k(xpa, "HdrVM/SupportCheck");
            this.l = han.k(xpa, "VideoEditVM/SupportCheck");
            this.m = han.k(xpa, "WatermarkEditingVM/RemoveWatermarkBeforeEnterSubpage");
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.h("MenuVM/SelectedStrategyID", this.n);
            xpa.h("InputArgumentsVM/EditType", this.o);
            han.s(xpa, "ComponentVM/CheckSupportability", this.i);
            han.s(xpa, "HdrVM/SupportCheck", this.k);
            han.s(xpa, "VideoEditVM/SupportCheck", this.l);
            han.s(xpa, "WatermarkEditingVM/RemoveWatermarkBeforeEnterSubpage", this.m);
            han.s(xpa, "DetectingVM/DetectByStrategy", this.j);
            han.n(xpa, "PageManagementVM/StrategyID", this.p, this.f);
            han.p(xpa, "PageManagementVM/StatusBarState", this.h);
            han.p(xpa, "PageManagementVM/StrategyType", this.g);
        }
        pna pna = this.q;
        if (pna != null) {
            pna.destroy();
        }
        this.q = null;
    }

    public final Size p() {
        qlc qlc;
        qlc B;
        xpa xpa = this.c;
        if (xpa == null || (qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem")) == null || (B = vlc.B(qlc)) == null) {
            return new Size(0, 0);
        }
        return new Size(B.R(), B.y());
    }
}
