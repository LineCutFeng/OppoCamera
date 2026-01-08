package com.oplus.gallery.photoeditor.editingvvm.text;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.a96;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.dyl;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.ioa;
import com.oplus.aiunit.vision.j42;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.lbe;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.pya;
import com.oplus.aiunit.vision.qxl;
import com.oplus.aiunit.vision.rxl;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.sxl;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.txl;
import com.oplus.aiunit.vision.uxl;
import com.oplus.aiunit.vision.vf6;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.vq5;
import com.oplus.aiunit.vision.z3b;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorColorAnimViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$BoldStateEntry;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$ColorEntry;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.photoeditor.common.drawable.OperationStep;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.preview.f;
import com.oplus.gallery.photoeditor.editingvvm.text.TextSection$menuAdapter$2;
import java.util.List;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: TextSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/text/TextSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class TextSection extends BaseEditingSection {
    public static final doj G = new doj(TextSection.class);
    public gmd<Unit> B;
    public EditorLinearListView q;
    public EditorLinearListView r;
    public boolean z;
    public final DoodleTextView s = new DoodleTextView(this.f);
    public final Lazy t = LazyKt.lazy(new Function0<TextSection$menuAdapter$2.AnonymousClass1>(this) { // from class: com.oplus.gallery.photoeditor.editingvvm.text.TextSection$menuAdapter$2
        final /* synthetic */ TextSection this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AnonymousClass1 invoke() {
            TextSection textSection = this.this$0;
            doj doj = TextSection.G;
            BaseActivity baseActivity = textSection.f;
            List emptyList = CollectionsKt.emptyList();
            final TextSection textSection2 = this.this$0;
            return new EditorMenuAdapter<sl6>(baseActivity, emptyList) { // from class: com.oplus.gallery.photoeditor.editingvvm.text.TextSection$menuAdapter$2.1
                @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
                public final BaseRecycleViewHolder C(int i2, View view) {
                    Intrinsics.checkNotNullParameter(view, "itemView");
                    EditorColorAnimViewHolder editorColorAnimViewHolder = new EditorColorAnimViewHolder(view, new vf6(), new go6());
                    V(editorColorAnimViewHolder);
                    editorColorAnimViewHolder.v(true);
                    editorColorAnimViewHolder.i(editorColorAnimViewHolder);
                    int i3 = R$color.base_editor_menu_item_mask;
                    Context context = this.d;
                    editorColorAnimViewHolder.w(context.getColor(i3));
                    editorColorAnimViewHolder.B(context.getColor(i3));
                    editorColorAnimViewHolder.h(context.getColor(R$color.base_white));
                    return editorColorAnimViewHolder;
                }

                @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
                /* renamed from: R */
                public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i2, sl6 sl6) {
                    int i3;
                    int i4;
                    Drawable iconDrawable;
                    Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
                    Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
                    super.z(baseRecycleViewHolder, i2, sl6);
                    if (sl6.isSelected()) {
                        i3 = 1;
                    } else {
                        i3 = 2;
                    }
                    zt1.b(baseRecycleViewHolder, i3);
                    boolean isSelected = sl6.isSelected();
                    TextSection textSection3 = textSection2;
                    if (isSelected) {
                        doj doj2 = TextSection.G;
                        i4 = textSection3.f.getResources().getColor(R$color.base_black, null);
                    } else {
                        doj doj3 = TextSection.G;
                        i4 = textSection3.f.getResources().getColor(R$color.base_white, null);
                    }
                    EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
                    if (editorMenuItemView != null && (iconDrawable = editorMenuItemView.getIconDrawable()) != null) {
                        iconDrawable.setTint(i4);
                    }
                }
            };
        }
    });
    public final TextSection$colorAdapter$1 u = new TextSection$colorAdapter$1(this.f, CollectionsKt.emptyList());
    public final d v = new d(this);
    public final a w = new a(this);
    public final c x = new c(this);
    public final j y = new j(this);
    public final j42 A = new j42(this.f);
    public final l C = new l(this);
    public final e D = new e(this);
    public final b E = new b(this);
    public final k F = new k(this);

    /* compiled from: TextSection.kt */
    /* loaded from: classes10.dex */
    public static final class a implements BaseRecyclerAdapter.a<pya> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TextSection f15035a;

        public a(TextSection textSection) {
            this.f15035a = textSection;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final /* bridge */ /* synthetic */ void H(View view, int i, pya pya) {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final /* bridge */ /* synthetic */ void J(View view, int i, pya pya) {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, pya pya) {
            gmd<Unit> gmd = this.f15035a.B;
            if (gmd != null) {
                gmd.a(new dyl(TextBeanId.COLOR_INDEX, null, false, i, null, 22));
            }
        }
    }

    /* compiled from: TextSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<List<? extends pya>, Unit> {
        final /* synthetic */ TextSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(TextSection textSection) {
            super(1);
            this.this$0 = textSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends pya> list) {
            invoke(list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends pya> list) {
            Intrinsics.checkNotNullParameter(list, "it");
            TextSection textSection = this.this$0;
            doj doj = TextSection.G;
            textSection.getClass();
            kg8.c("TextSection", 3, new sxl(list));
            textSection.u.O(list);
        }
    }

    /* compiled from: TextSection.kt */
    /* loaded from: classes10.dex */
    public static final class c implements vq5 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TextSection f15036a;

        /* compiled from: TextSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ ioa $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ioa ioa) {
                super(0);
                this.$it = ioa;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[getTextOverlayBitmap] currentTexture size: [" + this.$it.getWidth() + ", " + this.$it.getHeight() + ']';
            }
        }

        /* compiled from: TextSection.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[redo] start doodleTextView redo";
            }
        }

        /* compiled from: TextSection.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.text.TextSection$c$c  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0960c extends Lambda implements Function0<String> {
            public static final C0960c INSTANCE = new C0960c();

            public C0960c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[undo] start doodleTextView undo";
            }
        }

        public c(TextSection textSection) {
            this.f15036a = textSection;
        }

        @Override // com.oplus.aiunit.vision.vq5
        public final void a() {
            kg8.c("TextSection", 3, C0960c.INSTANCE);
            DoodleTextView doodleTextView = this.f15036a.s;
            doodleTextView.s.f();
            doodleTextView.t();
        }

        @Override // com.oplus.aiunit.vision.vq5
        public final boolean b() {
            return this.f15036a.s.isDirty();
        }

        @Override // com.oplus.aiunit.vision.vq5
        public final void e() {
            kg8.c("TextSection", 3, b.INSTANCE);
            DoodleTextView doodleTextView = this.f15036a.s;
            doodleTextView.s.e();
            doodleTextView.t();
        }

        @Override // com.oplus.aiunit.vision.vq5
        public final Bitmap f() {
            Bitmap bitmap;
            float f;
            doj doj = TextSection.G;
            TextSection textSection = this.f15036a;
            ioa ioa = (ioa) han.b(textSection.j, "PreviewVM/CurrentTexture");
            if (ioa == null) {
                return null;
            }
            kg8.c("TextSection", 3, new a(ioa));
            Bitmap createBitmap = Bitmap.createBitmap(ioa.getWidth(), ioa.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
            DoodleTextView doodleTextView = textSection.s;
            doodleTextView.getClass();
            Intrinsics.checkNotNullParameter(createBitmap, "srcBitmap");
            Bitmap createBitmap2 = Bitmap.createBitmap(doodleTextView.getWidth(), (int) doodleTextView.getFinalDrawingBound().bottom, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(createBitmap2, "createBitmap(...)");
            Canvas canvas = new Canvas(createBitmap2);
            canvas.save();
            Stack<com.oplus.gallery.photoeditor.common.drawable.a> stack = doodleTextView.r;
            int size = stack.size();
            boolean z = false;
            for (int i = 0; i < size; i++) {
                com.oplus.gallery.photoeditor.common.drawable.a aVar = stack.get(i);
                Intrinsics.checkNotNullExpressionValue(aVar, "get(...)");
                aVar.d(canvas, false);
            }
            canvas.restore();
            if (!createBitmap.isMutable()) {
                bitmap = createBitmap.copy(Bitmap.Config.ARGB_8888, true);
                Intrinsics.checkNotNull(bitmap);
            } else {
                bitmap = createBitmap;
            }
            float scale = doodleTextView.getAnimationProperties().d.a().getScale();
            if (scale == 0.0f) {
                z = true;
            }
            if (!z) {
                f = ((float) 1) / scale;
            } else {
                f = 1.0f;
            }
            Canvas canvas2 = new Canvas(bitmap);
            canvas2.scale(f, f);
            canvas2.translate(-doodleTextView.getFinalDrawingBound().left, -doodleTextView.getFinalDrawingBound().top);
            canvas2.drawBitmap(createBitmap2, 0.0f, 0.0f, (Paint) null);
            if (!Intrinsics.areEqual(bitmap, createBitmap)) {
                createBitmap.recycle();
            }
            createBitmap2.recycle();
            return bitmap;
        }
    }

    /* compiled from: TextSection.kt */
    /* loaded from: classes10.dex */
    public static final class d implements BaseRecyclerAdapter.a<sl6> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TextSection f15037a;

        public d(TextSection textSection) {
            this.f15037a = textSection;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, sl6 sl6) {
            gmd<Unit> gmd;
            Intrinsics.checkNotNullParameter(view, "view");
            int id = view.getId();
            int i2 = com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_doodle_brush_stroke;
            TextSection textSection = this.f15037a;
            if (id == i2) {
                gmd<Unit> gmd2 = textSection.B;
                if (gmd2 != null) {
                    gmd2.a(new dyl(TextBeanId.BOLD_STATE, ColorSizeEntry$BoldStateEntry.NORMAL, false, 0, null, 28));
                }
            } else if (id == com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_doodle_brush_background_fill && (gmd = textSection.B) != null) {
                gmd.a(new dyl(TextBeanId.IS_ADD_BG, null, false, 0, null, 26));
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, sl6 sl6) {
            gmd<Unit> gmd;
            Intrinsics.checkNotNullParameter(view, "view");
            int id = view.getId();
            int i2 = com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_doodle_brush_stroke;
            TextSection textSection = this.f15037a;
            if (id == i2) {
                gmd<Unit> gmd2 = textSection.B;
                if (gmd2 != null) {
                    gmd2.a(new dyl(TextBeanId.BOLD_STATE, ColorSizeEntry$BoldStateEntry.BOLD, false, 0, null, 28));
                }
            } else if (id == com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_doodle_brush_background_fill && (gmd = textSection.B) != null) {
                gmd.a(new dyl(TextBeanId.IS_ADD_BG, null, true, 0, null, 26));
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, sl6 sl6) {
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    /* compiled from: TextSection.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<List<? extends sl6>, Unit> {
        final /* synthetic */ TextSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(TextSection textSection) {
            super(1);
            this.this$0 = textSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends sl6> list) {
            invoke(list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends sl6> list) {
            Intrinsics.checkNotNullParameter(list, "it");
            TextSection textSection = this.this$0;
            doj doj = TextSection.G;
            textSection.getClass();
            kg8.c("TextSection", 3, new txl(list));
            textSection.y0().O(list);
        }
    }

    /* compiled from: TextSection.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onBoldStateChanged] menuAdapter is not init data";
        }
    }

    /* compiled from: TextSection.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ ColorSizeEntry$BoldStateEntry $boldState;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ColorSizeEntry$BoldStateEntry colorSizeEntry$BoldStateEntry) {
            super(0);
            this.$boldState = colorSizeEntry$BoldStateEntry;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onBoldStateChanged] boldState: " + this.$boldState;
        }
    }

    /* compiled from: TextSection.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onIsAddBgChanged] menuAdapter is not init data";
        }
    }

    /* compiled from: TextSection.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isAddBg;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z) {
            super(0);
            this.$isAddBg = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onIsAddBgChanged] isAddBg: " + this.$isAddBg;
        }
    }

    /* compiled from: TextSection.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function1<com.oplus.gallery.photoeditor.editingvvm.preview.f, Unit> {
        final /* synthetic */ TextSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(TextSection textSection) {
            super(1);
            this.this$0 = textSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.oplus.gallery.photoeditor.editingvvm.preview.f fVar) {
            invoke(fVar);
            return Unit.INSTANCE;
        }

        public final void invoke(com.oplus.gallery.photoeditor.editingvvm.preview.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "it");
            if (fVar instanceof f.a) {
                this.this$0.s.invalidate();
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TextSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    public final void A0(boolean z) {
        if (y0().c.isEmpty()) {
            kg8.H("TextSection", 3, h.INSTANCE);
            return;
        }
        kg8.c("TextSection", 3, new i(z));
        if (((sl6) y0().c.get(1)).isSelected() != z) {
            y0().L(1);
        }
        x0(z);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_doodle_text_toolbar_landscape;
        }
        return R$layout.picture3d_editor_doodle_text_toolbar;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i2, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i2, pd6);
        a96.b(this.e, this.q, null, pd6.f8441a);
        dyl dyl = (dyl) han.b(this.j, "TextVM/UiState");
        if (dyl != null) {
            int intValue = Integer.valueOf(dyl.d).intValue();
            EditorLinearListView editorLinearListView = this.r;
            if (editorLinearListView != null) {
                editorLinearListView.scrollToPosition(intValue);
            }
        }
        EditorLinearListView editorLinearListView2 = this.r;
        if (editorLinearListView2 != null) {
            editorLinearListView2.setOrientation(kw6.i(pd6.f8441a));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        return R$dimen.picture3d_doodle_text_container_bar_height;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return com.oplus.gallery.photoeditor.R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        return R$dimen.picture3d_editor_doodle_text_toolbar_width_landscape;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        EditorLinearListView editorLinearListView;
        EditorLinearListView editorLinearListView2;
        super.onCreate();
        y0().j = true;
        y0().f = this.v;
        ViewGroup viewGroup = this.e;
        if (viewGroup == null || (editorLinearListView = (EditorLinearListView) viewGroup.findViewById(com.oplus.gallery.photoeditor.R$id.doodle_text_horizontal_list)) == null) {
            editorLinearListView = null;
        } else {
            editorLinearListView.setOverScrollEnable(false);
            editorLinearListView.setAdapter(y0());
        }
        this.q = editorLinearListView;
        ViewGroup viewGroup2 = this.e;
        TextSection$colorAdapter$1 textSection$colorAdapter$1 = this.u;
        if (viewGroup2 == null || (editorLinearListView2 = (EditorLinearListView) viewGroup2.findViewById(com.oplus.gallery.photoeditor.R$id.color_list)) == null) {
            editorLinearListView2 = null;
        } else {
            editorLinearListView2.setHorizontalFlingFriction(5.0f);
            editorLinearListView2.setEnableAdjustToSuitableSpacing(true);
            editorLinearListView2.setAdapter(textSection$colorAdapter$1);
        }
        this.r = editorLinearListView2;
        textSection$colorAdapter$1.l = false;
        textSection$colorAdapter$1.f = this.w;
        j42 j42 = this.A;
        DoodleTextView doodleTextView = this.s;
        doodleTextView.setOpIconWidth((float) j42.a().getIntrinsicWidth());
        Drawable a2 = j42.a();
        Drawable b2 = j42.b();
        Drawable c2 = j42.c();
        doodleTextView.d = a2;
        doodleTextView.e = b2;
        doodleTextView.f = c2;
        doodleTextView.setForceDarkAllowed(false);
        f0(doodleTextView, this.c.e().findViewById(com.oplus.gallery.photoeditor.R$id.compare_button));
        nd6.e(doodleTextView, true, 300, null);
        doodleTextView.setAnimationProperties(i0());
        doodleTextView.setOnInvalid(new qxl(this));
        doodleTextView.setOnStepChangedListener(this.y);
        doodleTextView.setOnFocusStepChangeListener(new z3b(this));
        vpa vpa = this.j;
        this.B = han.h(vpa, "TextVM/UiState", this.C);
        han.l(vpa, "TextVM/MenuItemList", this.D);
        han.l(vpa, "TextVM/ColorItemList", this.E);
        han.l(vpa, "PreviewVM/PreviewRenderState", this.F);
        gmd<Unit> gmd = this.B;
        if (gmd != null) {
            gmd.a(new dyl(TextBeanId.INIT_DATA, null, false, 0, null, 30));
        }
        han.e(vpa, "TextVM/SetDoodleEventListener", this.x);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        this.A.d();
        gmd<Unit> gmd = this.B;
        vpa vpa = this.j;
        han.q(vpa, "TextVM/UiState", gmd, this.C);
        vpa.h("TextVM/MenuItemList", this.D);
        vpa.h("TextVM/ColorItemList", this.E);
        vpa.h("PreviewVM/PreviewRenderState", this.F);
        this.s.setOnStepChangedListener(null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.f), tfj.i(Dispatchers.INSTANCE), null, new uxl(this, null), 2, null);
        super.onDestroy();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        this.s.t();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final List<Integer> r() {
        return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(com.oplus.gallery.photoeditor.R$id.toolbar_layout), Integer.valueOf(com.oplus.gallery.photoeditor.R$id.doodle_text_horizontal_list), Integer.valueOf(com.oplus.gallery.photoeditor.R$id.color_list)});
    }

    public final void x0(boolean z) {
        Pair pair = (Pair) han.d(this.j, "TextVM/GetCurrentColorEntry", new Object[0]);
        if (pair != null) {
            DoodleTextView doodleTextView = this.s;
            if (z) {
                doodleTextView.v((ColorSizeEntry$ColorEntry) pair.getSecond(), (ColorSizeEntry$ColorEntry) pair.getFirst());
            } else {
                doodleTextView.setColorEntry((ColorSizeEntry$ColorEntry) pair.getFirst());
            }
        }
    }

    public final TextSection$menuAdapter$2.AnonymousClass1 y0() {
        return (TextSection$menuAdapter$2.AnonymousClass1) this.t.getValue();
    }

    public final void z0(ColorSizeEntry$BoldStateEntry colorSizeEntry$BoldStateEntry) {
        boolean z;
        if (y0().c.isEmpty()) {
            kg8.H("TextSection", 3, f.INSTANCE);
            return;
        }
        kg8.c("TextSection", 3, new g(colorSizeEntry$BoldStateEntry));
        boolean isSelected = ((sl6) y0().c.get(0)).isSelected();
        if (colorSizeEntry$BoldStateEntry == ColorSizeEntry$BoldStateEntry.BOLD) {
            z = true;
        } else {
            z = false;
        }
        if (isSelected != z) {
            y0().L(0);
        }
        this.s.setBoldTextState(colorSizeEntry$BoldStateEntry);
    }

    /* compiled from: TextSection.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function1<dyl, Unit> {
        final /* synthetic */ TextSection this$0;

        /* compiled from: TextSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ dyl $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(dyl dyl) {
                super(0);
                this.$it = dyl;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[textUiBeanReq] do nothing. id: " + this.$it.f3477a;
            }
        }

        /* compiled from: TextSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class b {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15039a;

            static {
                int[] iArr = new int[TextBeanId.values().length];
                try {
                    iArr[TextBeanId.INIT_DATA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TextBeanId.BOLD_STATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TextBeanId.IS_ADD_BG.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[TextBeanId.COLOR_INDEX.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[TextBeanId.BITMAP_SINK_RECEIVE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f15039a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(TextSection textSection) {
            super(1);
            this.this$0 = textSection;
        }

        public final void invoke(dyl dyl) {
            Intrinsics.checkNotNullParameter(dyl, "it");
            int i = b.f15039a[dyl.f3477a.ordinal()];
            if (i == 1) {
                TextSection textSection = this.this$0;
                doj doj = TextSection.G;
                textSection.getClass();
                textSection.z0(dyl.b);
                textSection.A0(dyl.c);
                int i2 = dyl.d;
                boolean z = dyl.c;
                kg8.c("TextSection", 3, new rxl(i2, z));
                textSection.u.L(i2);
                textSection.x0(z);
            } else if (i == 2) {
                TextSection textSection2 = this.this$0;
                ColorSizeEntry$BoldStateEntry colorSizeEntry$BoldStateEntry = dyl.b;
                doj doj2 = TextSection.G;
                textSection2.z0(colorSizeEntry$BoldStateEntry);
            } else if (i == 3) {
                TextSection textSection3 = this.this$0;
                boolean z2 = dyl.c;
                doj doj3 = TextSection.G;
                textSection3.A0(z2);
            } else if (i == 4) {
                TextSection textSection4 = this.this$0;
                int i3 = dyl.d;
                boolean z3 = dyl.c;
                doj doj4 = TextSection.G;
                textSection4.getClass();
                kg8.c("TextSection", 3, new rxl(i3, z3));
                textSection4.u.L(i3);
                textSection4.x0(z3);
            } else if (i != 5) {
                kg8.H("TextSection", 3, new a(dyl));
            } else {
                TextSection textSection5 = this.this$0;
                if (!textSection5.z) {
                    DoodleTextView doodleTextView = textSection5.s;
                    RectF currentDrawingOutBound = doodleTextView.getCurrentDrawingOutBound();
                    float f = currentDrawingOutBound.left;
                    float a2 = vp1.a(currentDrawingOutBound.right, f, 2.0f, f);
                    float f2 = currentDrawingOutBound.top;
                    float a3 = vp1.a(currentDrawingOutBound.bottom, f2, 2.0f, f2);
                    doodleTextView.t = OperationStep.OperateType.CREATE;
                    com.oplus.gallery.photoeditor.common.drawable.a u = doodleTextView.u();
                    float f3 = a2 - (((float) u.G) / 2.0f);
                    float f4 = a3 - (((float) u.H) / 2.0f);
                    kg8.e("DoodleTextView", "createAndSelectTextView: startPointX: " + f3 + ", startPointY: " + f4, null);
                    PointF pointF = doodleTextView.q;
                    pointF.set(f3, f4);
                    PointF pointF2 = doodleTextView.p;
                    pointF2.set(pointF);
                    OperationStep r = u.r();
                    com.oplus.gallery.photoeditor.common.drawable.e eVar = r instanceof com.oplus.gallery.photoeditor.common.drawable.e ? (com.oplus.gallery.photoeditor.common.drawable.e) r : null;
                    doodleTextView.w = eVar;
                    if (eVar != null) {
                        eVar.C(pointF);
                        com.oplus.gallery.photoeditor.common.drawable.e eVar2 = doodleTextView.w;
                        if (eVar2 != null) {
                            eVar2.H(doodleTextView.t, pointF, pointF2, true);
                        }
                        com.oplus.gallery.photoeditor.common.drawable.e eVar3 = doodleTextView.w;
                        EditableDrawable editableDrawable = eVar3 != null ? eVar3.b : null;
                        if (editableDrawable != null) {
                            editableDrawable.x(true);
                        }
                        Function0<Unit> function0 = doodleTextView.y;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        doodleTextView.invalidate();
                    }
                    if (DoodleTextView.z) {
                        kg8.e("DoodleTextView", "onDown, created text drawable", null);
                    }
                    textSection5.z = true;
                }
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(dyl dyl) {
            invoke(dyl);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TextSection.kt */
    /* loaded from: classes10.dex */
    public static final class j implements lbe {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TextSection f15038a;

        /* compiled from: TextSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onPushStack] emit empty record";
            }
        }

        public j(TextSection textSection) {
            this.f15038a = textSection;
        }

        @Override // com.oplus.aiunit.vision.lbe
        public final void k() {
            kg8.c("TextSection", 3, a.INSTANCE);
            doj doj = TextSection.G;
            han.e(this.f15038a.j, "TextVM/EmitEmptyRecord", new Object[0]);
        }

        @Override // com.oplus.aiunit.vision.lbe
        public final void b(boolean z, boolean z2) {
        }
    }
}
