package com.oplus.gallery.photoeditor.editingvvm.menu;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.a96;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.bxc;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hm4;
import com.oplus.aiunit.vision.k8i;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.la7;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.q2d;
import com.oplus.aiunit.vision.qbd;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.wh;
import com.oplus.aiunit.vision.xpa;
import com.oplus.aiunit.vision.xz1;
import com.oplus.aiunit.vision.y4a;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.data.CornerTipType;
import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.operating.SaveStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MenuSection.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/menu/MenuSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter$a;", "Lcom/oplus/aiunit/vision/sl6;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMenuSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/menu/MenuSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,369:1\n1#2:370\n262#3,2:371\n262#3,2:385\n1855#4,2:373\n350#4,3:375\n1747#4,3:378\n353#4,4:381\n1855#4,2:387\n*S KotlinDebug\n*F\n+ 1 MenuSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/menu/MenuSection\n*L\n190#1:371,2\n249#1:385,2\n213#1:373,2\n228#1:375,3\n228#1:378,3\n228#1:381,4\n317#1:387,2\n*E\n"})
/* loaded from: classes10.dex */
public final class MenuSection extends BaseEditingSection implements BaseRecyclerAdapter.a<sl6> {
    public static final doj A = new doj(MenuSection.class);
    public RelativeLayout q;
    public gmd<Unit> x;
    public k8i<hm4.a> y;
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public final LinkedHashMap t = new LinkedHashMap();
    public final c u = new c(this);
    public final b v = new b(this);
    public final d w = new d(this);
    public final e z = new e(this);

    /* compiled from: MenuSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14824a;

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
            f14824a = iArr;
        }
    }

    /* compiled from: MenuSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<DataStatus, Unit> {
        final /* synthetic */ MenuSection this$0;

        /* compiled from: MenuSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14825a;

            static {
                int[] iArr = new int[DataStatus.values().length];
                try {
                    iArr[DataStatus.READY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DataStatus.NOT_READY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f14825a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MenuSection menuSection) {
            super(1);
            this.this$0 = menuSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DataStatus dataStatus) {
            invoke(dataStatus);
            return Unit.INSTANCE;
        }

        public final void invoke(DataStatus dataStatus) {
            Intrinsics.checkNotNullParameter(dataStatus, "it");
            int i = a.f14825a[dataStatus.ordinal()];
            if (i == 1) {
                MenuSection menuSection = this.this$0;
                doj doj = MenuSection.A;
                menuSection.q0(0);
            } else if (i == 2) {
                MenuSection menuSection2 = this.this$0;
                doj doj2 = MenuSection.A;
                menuSection2.v0(0);
            }
        }
    }

    /* compiled from: MenuSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<qbd, Unit> {
        final /* synthetic */ MenuSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MenuSection menuSection) {
            super(1);
            this.this$0 = menuSection;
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
            MenuSection menuSection = this.this$0;
            doj doj = MenuSection.A;
            menuSection.z0(qbd);
        }
    }

    /* compiled from: MenuSection.kt */
    @SourceDebugExtension({"SMAP\nMenuSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/menu/MenuSection$updateMenuReply$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,369:1\n1864#2,3:370\n*S KotlinDebug\n*F\n+ 1 MenuSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/menu/MenuSection$updateMenuReply$1\n*L\n104#1:370,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ MenuSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(MenuSection menuSection) {
            super(1);
            this.this$0 = menuSection;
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
                Iterator it = this.this$0.r.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    RecyclerView.Adapter adapter = ((EditorLinearListView) next).getAdapter();
                    EditingMenuAdapter editingMenuAdapter = adapter instanceof EditingMenuAdapter ? (EditingMenuAdapter) adapter : null;
                    if (editingMenuAdapter != null) {
                        editingMenuAdapter.notifyItemChanged(i);
                    }
                    i2 = i3;
                }
            }
        }
    }

    /* compiled from: MenuSection.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<Drawable, Unit> {
        final /* synthetic */ MenuSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(MenuSection menuSection) {
            super(1);
            this.this$0 = menuSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
            invoke(drawable);
            return Unit.INSTANCE;
        }

        public final void invoke(Drawable drawable) {
            Iterable iterable;
            boolean z;
            Intrinsics.checkNotNullParameter(drawable, "drawable");
            if (!this.this$0.r.isEmpty()) {
                RecyclerView.Adapter adapter = ((EditorLinearListView) this.this$0.r.get(0)).getAdapter();
                Object obj = null;
                EditingMenuAdapter editingMenuAdapter = adapter instanceof EditingMenuAdapter ? (EditingMenuAdapter) adapter : null;
                if (editingMenuAdapter != null && (iterable = editingMenuAdapter.c) != null) {
                    Iterator it = iterable.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        sl6 sl6 = (sl6) next;
                        if (sl6.getCornerTipType() == CornerTipType.RESTRICT_WATERMARK && sl6.getCornerDrawable() == null) {
                            z = true;
                            continue;
                        } else {
                            z = false;
                            continue;
                        }
                        if (z) {
                            obj = next;
                            break;
                        }
                    }
                    sl6 sl62 = (sl6) obj;
                    if (sl62 != null) {
                        sl62.setCornerDrawable(drawable);
                        editingMenuAdapter.notifyItemChanged(editingMenuAdapter.c.indexOf(sl62));
                    }
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MenuSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    public final void A0(AppUiResponder.b bVar) {
        int i;
        Iterator it = this.r.iterator();
        while (it.hasNext()) {
            EditorLinearListView editorLinearListView = (EditorLinearListView) it.next();
            a96.a(this.e, editorLinearListView, bVar);
            LinkedHashMap linkedHashMap = this.t;
            StringBuilder sb = new StringBuilder();
            sb.append(editorLinearListView.getTag());
            if (kw6.t(bVar)) {
                i = R$layout.picture3d_editor_preview_toolbar_landscape;
            } else {
                i = R$layout.picture3d_editor_preview_toolbar;
            }
            sb.append(i);
            ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) linkedHashMap.get(sb.toString());
            if (layoutParams == null) {
                RelativeLayout relativeLayout = this.q;
                if (relativeLayout != null) {
                    layoutParams = x0(relativeLayout, bVar).getLayoutParams();
                } else {
                    layoutParams = null;
                }
            }
            editorLinearListView.setLayoutParams(layoutParams);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.photo_editor_preview_with_partition_toolbar_landscape;
        }
        return R$layout.photo_editor_preview_with_partition_toolbar;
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
        A0(pd6.f8441a);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void i(View view, int i, sl6 sl6) {
        sl6 sl62 = sl6;
        Intrinsics.checkNotNullParameter(sl62, MapController.ITEM_LAYER_TAG);
        if (!e8k.g()) {
            vpa vpa = this.j;
            if (han.b(vpa, "OperatingAction/SaveStatus") == SaveStatus.SAVE_BEGIN) {
                kg8.G(3, "MenuSection", "[onItemClick] position:" + i + " ignore because of saving.");
                return;
            }
            int i2 = a.f14824a[sl62.getStatus().ordinal()];
            if (i2 == 1 || i2 == 2) {
                han.e(vpa, "MenuVM/SelectMenu", Integer.valueOf(sl62.getViewId()));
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
        RelativeLayout relativeLayout;
        super.onCreate();
        ViewGroup viewGroup = this.e;
        k8i k8i = null;
        if (viewGroup != null) {
            relativeLayout = (RelativeLayout) viewGroup.findViewById(R$id.preview_menu_list_container);
        } else {
            relativeLayout = null;
        }
        this.q = relativeLayout;
        vpa vpa = this.j;
        qbd qbd = (qbd) han.b(vpa, "MenuVM/MenuList");
        if (qbd == null) {
            kg8.l("MenuSection", 3, "[initMenuList] can't update because menuData is null", null);
        } else {
            z0(qbd);
        }
        ObjectAnimator a2 = nd6.a(this.q, true, 180, la7.f6680a, 180);
        Intrinsics.checkNotNullExpressionValue(a2, "createAlphaAnimator(...)");
        e0(a2);
        han.l(vpa, "MenuVM/MenuList", this.u);
        han.l(vpa, "MenuVM/DataStatus", this.v);
        this.x = han.h(vpa, "MenuVM/UpdateMenuItem", this.w);
        han.l(vpa, "MenuVM/UpdateWatermarkCorner", this.z);
        y4a y4a = this.c.X().x;
        if (y4a != null) {
            k8i = y4a.j(null, "MenuVM/MenuListDownloadListener");
        }
        this.y = k8i;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        xpa xpa;
        super.onDestroy();
        k8i<hm4.a> k8i = this.y;
        if (!(k8i == null || (xpa = this.c.X().x) == null)) {
            xpa.l("MenuVM/MenuListDownloadListener", k8i);
        }
        vpa vpa = this.j;
        vpa.h("MenuVM/MenuList", this.u);
        vpa.h("MenuVM/UpdateMenuItem", this.w);
        vpa.h("MenuVM/DataStatus", this.v);
        vpa.h("MenuVM/UpdateWatermarkCorner", this.z);
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            ((bxc) it.next()).c();
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onResume() {
        EditingMenuAdapter editingMenuAdapter;
        super.onResume();
        ArrayList arrayList = this.r;
        if (!arrayList.isEmpty()) {
            AppUiResponder.b k = this.c.Y().k();
            RecyclerView.Adapter adapter = ((EditorLinearListView) arrayList.get(0)).getAdapter();
            Integer num = null;
            if (adapter instanceof EditingMenuAdapter) {
                editingMenuAdapter = (EditingMenuAdapter) adapter;
            } else {
                editingMenuAdapter = null;
            }
            if (editingMenuAdapter != null) {
                num = Integer.valueOf(editingMenuAdapter.n);
            }
            int i = kw6.i(k);
            if (num == null || num.intValue() != i) {
                A0(k);
            }
        }
        gmd<Unit> gmd = this.x;
        if (gmd != null) {
            gmd.a(new Object[0]);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final List<Integer> r() {
        return CollectionsKt.listOf(Integer.valueOf(R$id.preview_menu_list_container));
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: java.lang.Object : 0x0033: INVOKE  (r2v0 java.lang.Object A[REMOVE]) = (r0v4 com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView) type: VIRTUAL call: android.view.View.getTag():java.lang.Object), (r5v2 int)] */
    public final EditorLinearListView x0(RelativeLayout relativeLayout, AppUiResponder.b bVar) {
        int i;
        if (kw6.t(bVar)) {
            i = R$layout.picture3d_editor_preview_toolbar_landscape;
        } else {
            i = R$layout.picture3d_editor_preview_toolbar;
        }
        View findViewById = LayoutInflater.from(relativeLayout.getContext()).inflate(i, (ViewGroup) relativeLayout, false).findViewById(R$id.preview_horizontal_list);
        EditorLinearListView editorLinearListView = (EditorLinearListView) findViewById;
        editorLinearListView.setTag(editorLinearListView.getAutofillId().toString());
        LinkedHashMap linkedHashMap = this.t;
        StringBuilder sb = new StringBuilder();
        sb.append(editorLinearListView.getTag());
        sb.append(i);
        String sb2 = sb.toString();
        ViewGroup.LayoutParams layoutParams = editorLinearListView.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        linkedHashMap.put(sb2, layoutParams);
        Intrinsics.checkNotNullExpressionValue(findViewById, "also(...)");
        return editorLinearListView;
    }

    public final EditorMenuAdapter<sl6> y0(qbd qbd, int i) {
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
                    z = true;
                    if (sl6.getViewId() == i) {
                        z2 = true;
                        continue;
                    } else {
                        z2 = false;
                        continue;
                    }
                    if (z2) {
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
        if (i2 == 0) {
            RecyclerView.Adapter adapter = ((EditorLinearListView) this.r.get(i2)).getAdapter();
            if (adapter instanceof EditorMenuAdapter) {
                return (EditorMenuAdapter) adapter;
            }
        }
        return null;
    }

    public final void z0(qbd qbd) {
        EditingMenuAdapter editingMenuAdapter;
        boolean z;
        RelativeLayout relativeLayout = this.q;
        if (relativeLayout == null) {
            kg8.l("MenuSection", 3, "[updateMenuList] menuList is null", null);
        } else {
            int size = qbd.f8903a.size();
            ArrayList arrayList = this.r;
            int size2 = arrayList.size();
            List<List<sl6>> list = qbd.f8903a;
            ala<EditingFragment, EditingVM> ala = this.c;
            if (size == size2) {
                kg8.b("MenuSection", 3, "[ensureListView] unnecessary create list view");
            } else {
                relativeLayout.removeAllViews();
                arrayList.clear();
                AppUiResponder.b k = ala.Y().k();
                list.get(0);
                EditorLinearListView x0 = x0(relativeLayout, k);
                Context context = relativeLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                EditingMenuAdapter editingMenuAdapter2 = new EditingMenuAdapter(context, CollectionsKt.emptyList());
                editingMenuAdapter2.f = this;
                x0.setAdapter(editingMenuAdapter2);
                x0.setVisibility(8);
                relativeLayout.addView(x0);
                a96.a(relativeLayout, x0, k);
                arrayList.add(x0);
            }
            EditorLinearListView editorLinearListView = (EditorLinearListView) arrayList.get(0);
            RecyclerView.Adapter adapter = editorLinearListView.getAdapter();
            if (adapter instanceof EditingMenuAdapter) {
                editingMenuAdapter = (EditingMenuAdapter) adapter;
            } else {
                editingMenuAdapter = null;
            }
            if (editingMenuAdapter != null) {
                editingMenuAdapter.O(list.get(0));
            }
            editorLinearListView.setVisibility(0);
            editorLinearListView.f(this.f.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_preview_menu_list_spacing), false);
            if (list.get(0).size() > 4) {
                z = true;
            } else {
                z = false;
            }
            editorLinearListView.setOverScrollEnable(z);
            List<q2d> list2 = (List) han.b(this.j, "ComponentVM/progressItem");
            if (list2 == null) {
                kg8.l("MenuSection", 3, "[registerProgressListener] progress item is empty", null);
            } else {
                Context context2 = ala.e().getContext();
                ArrayList arrayList2 = this.s;
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((bxc) it.next()).c();
                }
                arrayList2.clear();
                for (q2d q2d : list2) {
                    EditorMenuAdapter<sl6> y0 = y0(qbd, q2d.f8788a);
                    if (y0 != null) {
                        Intrinsics.checkNotNull(context2);
                        arrayList2.add(new wh(context2, y0, q2d));
                    }
                }
                int i = R$id.strategy_beauty;
                EditorMenuAdapter<sl6> y02 = y0(qbd, i);
                if (y02 != null) {
                    xz1 xz1 = new xz1(y02, i);
                    arrayList2.add(xz1);
                    k8i<hm4.a> k8i = this.y;
                    if (k8i != null) {
                        k8i.a(xz1.d);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((bxc) it2.next()).d();
                }
            }
        }
        gmd<Unit> gmd = this.x;
        if (gmd != null) {
            gmd.a(new Object[0]);
        }
    }
}
