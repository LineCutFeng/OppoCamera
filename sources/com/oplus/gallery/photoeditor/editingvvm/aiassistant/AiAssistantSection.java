package com.oplus.gallery.photoeditor.editingvvm.aiassistant;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.bxc;
import com.oplus.aiunit.vision.ct;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.ef8;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hm4;
import com.oplus.aiunit.vision.k8i;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.la7;
import com.oplus.aiunit.vision.lg5;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.ng5;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.q2d;
import com.oplus.aiunit.vision.qbd;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.wh;
import com.oplus.aiunit.vision.xpa;
import com.oplus.aiunit.vision.y4a;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeMenuItemViewUpdater;
import com.oplus.gallery.photoeditor.editingvvm.detect.HasPersonState;
import com.oplus.gallery.photoeditor.editingvvm.menu.EditingMenuAdapter;
import com.oplus.gallery.photoeditor.editingvvm.preview.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiAssistantSection.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aiassistant/AiAssistantSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter$a;", "Lcom/oplus/aiunit/vision/sl6;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAiAssistantSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiAssistantSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/aiassistant/AiAssistantSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,353:1\n1#2:354\n1855#3,2:355\n350#3,3:357\n1747#3,3:360\n353#3,4:363\n262#4,2:367\n*S KotlinDebug\n*F\n+ 1 AiAssistantSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/aiassistant/AiAssistantSection\n*L\n246#1:355,2\n271#1:357,3\n271#1:360,3\n271#1:363,4\n285#1:367,2\n*E\n"})
/* loaded from: classes10.dex */
public final class AiAssistantSection extends BaseEditingSection implements BaseRecyclerAdapter.a<sl6> {
    public static final doj y = new doj(AiAssistantSection.class);
    public EditorLinearListView q;
    public gmd<Unit> u;
    public k8i<hm4.a> v;
    public gmd<Unit> w;
    public final ArrayList r = new ArrayList();
    public final c s = new c(this);
    public final d t = new d(this);
    public boolean x = true;

    /* compiled from: AiAssistantSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14698a;

        static {
            int[] iArr = new int[ItemStatus.values().length];
            try {
                iArr[ItemStatus.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ItemStatus.READY_LOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14698a = iArr;
        }
    }

    /* compiled from: AiAssistantSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<ng5, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final void invoke(ng5 ng5) {
            Intrinsics.checkNotNullParameter(ng5, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ng5 ng5) {
            invoke(ng5);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AiAssistantSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<qbd, Unit> {
        final /* synthetic */ AiAssistantSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AiAssistantSection aiAssistantSection) {
            super(1);
            this.this$0 = aiAssistantSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(qbd qbd) {
            invoke(qbd);
            return Unit.INSTANCE;
        }

        public final void invoke(qbd qbd) {
            Intrinsics.checkNotNullParameter(qbd, "it");
            AiAssistantSection aiAssistantSection = this.this$0;
            doj doj = AiAssistantSection.y;
            aiAssistantSection.z0(qbd);
        }
    }

    /* compiled from: AiAssistantSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ AiAssistantSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(AiAssistantSection aiAssistantSection) {
            super(1);
            this.this$0 = aiAssistantSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            if (i >= 0) {
                EditorLinearListView editorLinearListView = this.this$0.q;
                EditingMenuAdapter editingMenuAdapter = null;
                RecyclerView.Adapter adapter = editorLinearListView != null ? editorLinearListView.getAdapter() : null;
                if (adapter instanceof EditingMenuAdapter) {
                    editingMenuAdapter = (EditingMenuAdapter) adapter;
                }
                if (editingMenuAdapter != null) {
                    editingMenuAdapter.notifyItemChanged(i);
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AiAssistantSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.photo_editor_ai_assistant_toolbar_landscape;
        }
        return R$layout.photo_editor_ai_assistant_toolbar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void H(View view, int i, sl6 sl6) {
        Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void J(View view, int i, sl6 sl6) {
        Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        AppUiResponder.b bVar = pd6.f8441a;
        EditorLinearListView editorLinearListView = this.q;
        if (editorLinearListView != null) {
            x0(editorLinearListView, bVar);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void i(View view, int i, sl6 sl6) {
        sl6 sl62 = sl6;
        Intrinsics.checkNotNullParameter(sl62, MapController.ITEM_LAYER_TAG);
        if (!e8k.g()) {
            int i2 = a.f14698a[sl62.getStatus().ordinal()];
            if (i2 == 1 || i2 == 2) {
                han.e(this.j, "MenuVM/SelectMenu", Integer.valueOf(sl62.getViewId()));
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        return R$dimen.picture3d_preview_container_bar_height;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        return R$dimen.photo_editor_toolbar_container_width;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        EditorLinearListView editorLinearListView;
        super.onCreate();
        ViewGroup viewGroup = this.e;
        k8i k8i = null;
        if (viewGroup != null) {
            editorLinearListView = (EditorLinearListView) viewGroup.findViewById(R$id.ai_preview_horizontal_list);
        } else {
            editorLinearListView = null;
        }
        this.q = editorLinearListView;
        vpa vpa = this.j;
        qbd qbd = (qbd) han.b(vpa, "MenuVM/MenuList");
        if (qbd == null) {
            kg8.o("AiAssistantSection", "[initMenuList] can't update because menuData is null", null);
        } else {
            z0(qbd);
        }
        ObjectAnimator a2 = nd6.a(this.q, true, 180, la7.f6680a, 180);
        Intrinsics.checkNotNullExpressionValue(a2, "createAlphaAnimator(...)");
        e0(a2);
        han.l(vpa, "MenuVM/MenuList", this.s);
        this.w = han.k(vpa, "DetectingVM/DetectByStrategy");
        this.u = han.h(vpa, "MenuVM/UpdateMenuItem", this.t);
        y4a y4a = this.c.X().x;
        if (y4a != null) {
            k8i = y4a.j(null, "MenuVM/MenuListDownloadListener");
        }
        this.v = k8i;
        s0(new ct(this, 8));
        han.e(vpa, "DetectingVM/DetectResultByAlgo", new ng5.b(HasPersonState.UNKNOW));
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        xpa xpa;
        super.onDestroy();
        vpa vpa = this.j;
        han.e(vpa, "Preview/AnimationCommand", c.f.f14989a);
        k8i<hm4.a> k8i = this.v;
        if (!(k8i == null || (xpa = this.c.X().x) == null)) {
            xpa.l("MenuVM/MenuListDownloadListener", k8i);
        }
        vpa.h("MenuVM/MenuList", this.s);
        vpa.h("MenuVM/UpdateMenuItem", this.t);
        han.s(vpa, "DetectingVM/DetectByStrategy", this.w);
        Iterator it = this.r.iterator();
        while (it.hasNext()) {
            ((bxc) it.next()).c();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        if (this.x) {
            this.x = false;
            gmd<Unit> gmd = this.w;
            if (gmd != null) {
                gmd.a(new lg5(R$id.strategy_ai_lighting, b.INSTANCE, false));
            }
        }
    }

    public final void x0(EditorLinearListView editorLinearListView, AppUiResponder.b bVar) {
        int i;
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            Lazy lazy = kw6.f6492a;
            Intrinsics.checkNotNullParameter(bVar, "config");
            boolean t = kw6.t(bVar);
            if (kw6.t(bVar) || viewGroup.getPaddingLeft() > 0) {
                i = 0;
            } else {
                i = editorLinearListView.getResources().getDimensionPixelOffset(R$dimen.picture3d_list_common_padding_horizontal);
            }
            RecyclerView.LayoutManager layoutManager = editorLinearListView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition() == 0) {
                editorLinearListView.scrollToPosition(0);
            }
            editorLinearListView.setPadding(i, 0, i, 0);
            editorLinearListView.setOrientation(t ? 1 : 0);
            if (editorLinearListView.g) {
                editorLinearListView.n = 0;
                if (editorLinearListView.r != -1) {
                    editorLinearListView.post(new ef8(editorLinearListView, 2));
                }
            }
        }
    }

    public final EditorMenuAdapter<sl6> y0(qbd qbd, int i) {
        RecyclerView.Adapter adapter;
        boolean z;
        boolean z2;
        Iterator<List<sl6>> it = qbd.f8903a.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            List<sl6> next = it.next();
            if (!(next instanceof Collection) || !next.isEmpty()) {
                for (sl6 sl6 : next) {
                    if (sl6.getViewId() == i) {
                        z2 = true;
                        continue;
                    } else {
                        z2 = false;
                        continue;
                    }
                    if (z2) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            if (z) {
                break;
            }
            i2++;
        }
        if (i2 != 1) {
            return null;
        }
        EditorLinearListView editorLinearListView = this.q;
        if (editorLinearListView != null) {
            adapter = editorLinearListView.getAdapter();
        } else {
            adapter = null;
        }
        if (adapter instanceof EditorMenuAdapter) {
            return (EditorMenuAdapter) adapter;
        }
        return null;
    }

    public final void z0(qbd qbd) {
        EditingMenuAdapter editingMenuAdapter;
        ala<EditingFragment, EditingVM> ala = this.c;
        AppUiResponder.b k = ala.Y().k();
        EditorLinearListView editorLinearListView = this.q;
        if (editorLinearListView != null) {
            Context context = editorLinearListView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            EditingMenuAdapter editingMenuAdapter2 = new EditingMenuAdapter(context, CollectionsKt.emptyList());
            editingMenuAdapter2.f = this;
            editorLinearListView.setAdapter(editingMenuAdapter2);
            editorLinearListView.setVisibility(0);
            x0(editorLinearListView, k);
        }
        EditorLinearListView editorLinearListView2 = this.q;
        if (editorLinearListView2 != null) {
            RecyclerView.Adapter adapter = editorLinearListView2.getAdapter();
            if (adapter instanceof EditingMenuAdapter) {
                editingMenuAdapter = (EditingMenuAdapter) adapter;
            } else {
                editingMenuAdapter = null;
            }
            boolean z = true;
            if (editingMenuAdapter != null) {
                editingMenuAdapter.O(qbd.f8903a.get(1));
            }
            editorLinearListView2.f(this.f.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_menu_list_common_spacing), false);
            if (qbd.f8903a.get(1).size() <= 4) {
                z = false;
            }
            editorLinearListView2.setOverScrollEnable(z);
        }
        List<q2d> list = (List) han.b(this.j, "ComponentVM/progressItem");
        if (list == null) {
            kg8.o("AiAssistantSection", "[registerProgressListener] progress item is empty", null);
        } else {
            Context context2 = ala.e().getContext();
            ArrayList arrayList = this.r;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((bxc) it.next()).c();
            }
            arrayList.clear();
            for (q2d q2d : list) {
                EditorMenuAdapter<sl6> y0 = y0(qbd, q2d.f8788a);
                if (y0 != null) {
                    Intrinsics.checkNotNull(context2);
                    arrayList.add(new wh(context2, y0, q2d));
                }
            }
            EditorMenuAdapter<sl6> y02 = y0(qbd, R$id.strategy_ai_best_take);
            if (y02 != null) {
                Intrinsics.checkNotNull(context2);
                arrayList.add(new AIBestTakeMenuItemViewUpdater(context2, y02));
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((bxc) it2.next()).d();
            }
        }
        gmd<Unit> gmd = this.u;
        if (gmd != null) {
            gmd.a(new Object[0]);
        }
    }
}
