package com.oplus.gallery.photoeditor.editingvvm.border;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.cz2;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.j42;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m92;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.r92;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.tfj;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.border.caption.CaptionTextView;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkMenuAdapter;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkTypeAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BorderSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0002\b\tB\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/border/BorderSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", com.baidu.mapauto.auth.net.a.b, "b", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class BorderSection extends BaseEditingSection {
    public ConstraintLayout q;
    public EditorLinearListView r;
    public WatermarkMenuAdapter s;
    public WatermarkTypeAdapter t;
    public EditorLinearListView u;
    public CaptionTextView v;
    public gmd<Unit> x;
    public static final doj z = new doj(BorderSection.class);
    public static final int A = R$id.picture3d_editor_id_border_movie_caption;
    public static final int B = R$id.picture3d_editor_id_watermark_model_name;
    public final j42 w = new j42(this.f);
    public final c y = new c(this);

    /* compiled from: BorderSection.kt */
    /* loaded from: classes10.dex */
    public final class a implements BaseRecyclerAdapter.a<sl6> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            CaptionTextView captionTextView;
            Intrinsics.checkNotNullParameter(view, "view");
            if (view.getId() == BorderSection.B && (captionTextView = BorderSection.this.v) != null) {
                captionTextView.e = false;
                Function0<Unit> function0 = captionTextView.s;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            CaptionTextView captionTextView;
            Intrinsics.checkNotNullParameter(view, "view");
            if (view.getId() == BorderSection.B && (captionTextView = BorderSection.this.v) != null) {
                captionTextView.e = true;
                Function0<Unit> function0 = captionTextView.s;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
        }
    }

    /* compiled from: BorderSection.kt */
    /* loaded from: classes10.dex */
    public final class b implements BaseRecyclerAdapter.a<sl6> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            boolean z;
            gmd<Unit> gmd;
            Intrinsics.checkNotNullParameter(view, "view");
            if (sl6.getItemId() == BorderSection.A) {
                z = true;
            } else {
                z = false;
            }
            if (z && (gmd = BorderSection.this.x) != null) {
                gmd.a(new r92(BorderUiBeanId.SWITCH_CAPTION, null, 30));
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BorderSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        CaptionTextView captionTextView = this.v;
        if (captionTextView != null) {
            kg8.e("CaptionTextView", "[refreshSize] needRefreshSize = true", null);
            captionTextView.g = null;
            captionTextView.postDelayed(new cz2(captionTextView, 7), 300);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        RelativeLayout.LayoutParams layoutParams;
        super.onCreate();
        ala<EditingFragment, EditingVM> ala = this.c;
        View e = ala.e();
        int i = R$id.title_bar_container;
        View findViewById = e.findViewById(i);
        int i2 = R$color.picture3d_editor_border_title_bar_bg_color;
        findViewById.setBackgroundResource(i2);
        View inflate = n0().inflate(R$layout.picture3d_editor_border_toolbar, (RelativeLayout) ala.e().findViewById(R$id.photo_editor_ui_framework), false);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
        this.q = constraintLayout;
        if (constraintLayout != null) {
            ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                layoutParams.addRule(2, i);
            }
            f0(constraintLayout, null);
            constraintLayout.setBackgroundResource(i2);
        }
        gmd<Unit> h = han.h(this.j, "BorderVM/UiBean", this.y);
        this.x = h;
        if (h != null) {
            h.a(new r92(BorderUiBeanId.INIT_DATA, null, 30));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        han.q(this.j, "BorderVM/UiBean", this.x, this.y);
        this.c.e().findViewById(R$id.title_bar_container).setBackgroundResource(17170445);
        ConstraintLayout constraintLayout = this.q;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundResource(17170445);
            u0(constraintLayout);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.f), tfj.i(Dispatchers.INSTANCE), null, new m92(this, null), 2, null);
    }

    /* compiled from: BorderSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<r92, Unit> {
        final /* synthetic */ BorderSection this$0;

        /* compiled from: BorderSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ r92 $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(r92 r92) {
                super(0);
                this.$it = r92;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "borderObserver, not support BorderUiBeanId:" + this.$it;
            }
        }

        /* compiled from: BorderSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class b {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14784a;

            static {
                int[] iArr = new int[BorderUiBeanId.values().length];
                try {
                    iArr[BorderUiBeanId.INIT_DATA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[BorderUiBeanId.SWITCH_CAPTION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[BorderUiBeanId.CONFIRM.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f14784a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BorderSection borderSection) {
            super(1);
            this.this$0 = borderSection;
        }

        /* JADX WARNING: Removed duplicated region for block: B:36:0x00b9 A[Catch: all -> 0x00f6, TRY_LEAVE, TryCatch #1 {all -> 0x00f6, blocks: (B:17:0x0091, B:20:0x0096, B:22:0x009c, B:25:0x00a2, B:31:0x00ae, B:33:0x00b2, B:34:0x00b5, B:36:0x00b9), top: B:108:0x0091 }] */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x00cc  */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x00d3  */
        /* JADX WARNING: Removed duplicated region for block: B:45:0x00e9  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.r92 r11) {
            /*
            // Method dump skipped, instructions count: 528
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.border.BorderSection.c.invoke(com.oplus.aiunit.vision.r92):void");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(r92 r92) {
            invoke(r92);
            return Unit.INSTANCE;
        }
    }
}
