package com.oplus.gallery.pictureeditorpage.app.aiidphoto.size;

import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.aiunit.vision.cea;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.fd8;
import com.oplus.aiunit.vision.gc6;
import com.oplus.aiunit.vision.gy4;
import com.oplus.aiunit.vision.ic6;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.pe6;
import com.oplus.aiunit.vision.q8h;
import com.oplus.aiunit.vision.rug;
import com.oplus.aiunit.vision.yb6;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.AiIDPhotoSizeMenuDataAdapter;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizePanelFragment;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.support.appcompat.R$attr;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorAiIDPhotoSizeUIController.kt */
/* loaded from: classes10.dex */
public final class c extends pe6 {
    public final ArrayList<rug> A;
    public AiIDPhotoSizeMenuDataAdapter B;
    public PanelDialog C;
    public a D;
    public int E;
    public int F;
    public rug G;
    public er4 H;
    public boolean O = true;

    /* compiled from: EditorAiIDPhotoSizeUIController.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a(rug rug);
    }

    /* compiled from: EditorAiIDPhotoSizeUIController.kt */
    /* loaded from: classes10.dex */
    public static final class b implements AiIDPhotoSizeMenuDataAdapter.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ c f15255a;

        public b(c cVar) {
            this.f15255a = cVar;
        }

        @Override // com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.AiIDPhotoSizeMenuDataAdapter.a
        public final void a(rug rug) {
            boolean z;
            Intrinsics.checkNotNullParameter(rug, TrackHelper.KEY_ENTRY);
            c cVar = this.f15255a;
            cVar.getClass();
            Intrinsics.checkNotNullParameter(rug, TrackHelper.KEY_ENTRY);
            PanelDialog panelDialog = cVar.C;
            if (panelDialog != null) {
                z = panelDialog.isVisible();
            } else {
                z = false;
            }
            if (!z && !cVar.A.isEmpty()) {
                int i = R$string.picture3d_aiidphoto_diy;
                Context context = cVar.c;
                String string = context.getString(i);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ic6 ic6 = new ic6(cVar);
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentActivity fragmentActivity = (FragmentActivity) context;
                int panelFinalNavColor = PanelFragment.getPanelFinalNavColor(fragmentActivity, false);
                Integer valueOf = Integer.valueOf(COUIContextUtil.getAttrColor(context, R$attr.couiColorSurfaceWithCard));
                DiySizePanelFragment diySizePanelFragment = new DiySizePanelFragment(rug, ic6);
                PanelFragment panelFragment = new PanelFragment();
                PanelFragment.access$600(panelFragment, diySizePanelFragment);
                panelFragment.setToolbarEnable(true);
                panelFragment.setTitle(string);
                panelFragment.setPreventDismissEnable(true);
                PanelFragment.access$700(panelFragment, true);
                panelFragment.setMenuLayoutId(0);
                panelFragment.setDragViewVisibility(0);
                panelFragment.setBackgroundColor(valueOf);
                panelFragment.setNavColor(null);
                Integer valueOf2 = Integer.valueOf(panelFinalNavColor);
                PanelDialog panelDialog2 = new PanelDialog();
                panelDialog2.setPeekHeight(0);
                panelDialog2.setFirstShowCollapsed(false);
                panelDialog2.S1(panelFragment);
                panelDialog2.setSkipCollapsed(true);
                panelDialog2.f = null;
                panelDialog2.setIsShowInMaxHeight(false);
                if (valueOf2 != null) {
                    panelDialog2.setFinalNavColorAfterDismiss(valueOf2.intValue());
                }
                panelDialog2.setExecuteNavColorAnimAfterDismiss(true);
                panelDialog2.m = null;
                Intrinsics.checkNotNullExpressionValue(panelDialog2, "create(...)");
                cVar.C = panelDialog2;
                panelDialog2.f = new gc6(cVar);
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                panelDialog2.T1(fragmentActivity.getSupportFragmentManager());
            }
        }

        @Override // com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.AiIDPhotoSizeMenuDataAdapter.a
        public final void b(rug rug, int i) {
            Intrinsics.checkNotNullParameter(rug, TrackHelper.KEY_ENTRY);
            c cVar = this.f15255a;
            cVar.E = cVar.F;
            cVar.F = i;
            EditorLinearListView editorLinearListView = cVar.o;
            if (editorLinearListView != null) {
                editorLinearListView.setKeepFocusItemPosition(i);
            }
            a aVar = cVar.D;
            if (aVar != null) {
                aVar.a(rug);
            }
        }
    }

    public c(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        ArrayList<rug> arrayList = new ArrayList<>();
        Context context = this.c;
        String string = context.getResources().getString(R$string.picture3d_aiidphoto_default);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Lazy<gy4> lazy = gy4.h;
        arrayList.add(new rug(string, 0, gy4.l.a().d, gy4.l.a().e, 0, false, gy4.l.a().b));
        String string2 = context.getResources().getString(R$string.picture3d_aiidphoto_one_inch);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Lazy<gy4> lazy2 = gy4.i;
        arrayList.add(new rug(string2, 0, lazy2.getValue().d, lazy2.getValue().e, 0, false, lazy2.getValue().b));
        String string3 = context.getResources().getString(R$string.picture3d_aiidphoto_two_inch);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Lazy<gy4> lazy3 = gy4.l;
        arrayList.add(new rug(string3, 0, lazy3.getValue().d, lazy3.getValue().e, 0, false, lazy3.getValue().b));
        String string4 = context.getResources().getString(R$string.picture3d_aiidphoto_resume_photo);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        Lazy<gy4> lazy4 = gy4.r;
        arrayList.add(new rug(string4, 0, lazy4.getValue().d, lazy4.getValue().e, 0, false, lazy4.getValue().b));
        Map<String, cea> map = fd8.f4086a;
        if (fd8.b("pref_drivelicense_enable")) {
            String string5 = context.getResources().getString(R$string.picture3d_aiidphoto_drive_license);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            Lazy<gy4> lazy5 = gy4.q;
            arrayList.add(new rug(string5, 0, lazy5.getValue().d, lazy5.getValue().e, 0, false, lazy5.getValue().b));
        }
        if (fd8.b("pref_socialsecurecard_enable")) {
            String string6 = context.getResources().getString(R$string.picture3d_aiidphoto_social_secure_card);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            Lazy<gy4> lazy6 = gy4.p;
            arrayList.add(new rug(string6, 0, lazy6.getValue().d, lazy6.getValue().e, 28, false, lazy6.getValue().b));
        }
        String string7 = context.getResources().getString(R$string.picture3d_aiidphoto_one_inch_smaller);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        Lazy<gy4> lazy7 = gy4.j;
        arrayList.add(new rug(string7, 0, lazy7.getValue().d, lazy7.getValue().e, 0, false, lazy7.getValue().b));
        String string8 = context.getResources().getString(R$string.picture3d_aiidphoto_two_inch_smaller);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        Lazy<gy4> lazy8 = gy4.m;
        arrayList.add(new rug(string8, 0, lazy8.getValue().d, lazy8.getValue().e, 0, false, lazy8.getValue().b));
        String string9 = context.getResources().getString(R$string.picture3d_aiidphoto_one_inch_larger);
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        Lazy<gy4> lazy9 = gy4.k;
        arrayList.add(new rug(string9, 0, lazy9.getValue().d, lazy9.getValue().e, 0, false, lazy9.getValue().b));
        String string10 = context.getResources().getString(R$string.picture3d_aiidphoto_two_inch_larger);
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        Lazy<gy4> lazy10 = gy4.n;
        arrayList.add(new rug(string10, 0, lazy10.getValue().d, lazy10.getValue().e, 0, false, lazy10.getValue().b));
        String string11 = context.getResources().getString(R$string.picture3d_aiidphoto_diy);
        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
        arrayList.add(new rug(string11, 0, 0, 0, 500, true, -1));
        this.A = arrayList;
        this.b = CollectionsKt.listOf(Integer.valueOf(R$id.editor_size_horizontal_list));
    }

    public final void A0() {
        boolean z;
        rug rug;
        ArrayList<rug> arrayList = this.A;
        if (arrayList == null || arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            int size = arrayList.size() - 1;
            if (this.E != arrayList.size() - 1 || (rug = this.G) == null) {
                String string = this.c.getResources().getString(R$string.picture3d_aiidphoto_diy);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                rug = new rug(string, 0, 0, 0, 500, true, -1);
            } else {
                Intrinsics.checkNotNull(rug);
            }
            arrayList.set(size, rug);
            int i = this.E;
            this.F = i;
            EditorLinearListView editorLinearListView = this.o;
            if (editorLinearListView != null) {
                editorLinearListView.setKeepFocusItemPosition(i);
            }
            AiIDPhotoSizeMenuDataAdapter aiIDPhotoSizeMenuDataAdapter = this.B;
            if (aiIDPhotoSizeMenuDataAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                aiIDPhotoSizeMenuDataAdapter = null;
            }
            aiIDPhotoSizeMenuDataAdapter.z(this.F);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        this.O = false;
        super.G();
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture3d_aiidphoto_size;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int T() {
        return R$dimen.picture3d_editor_ai_id_photo_size_toolbar_width_landscape;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_size_toolbar_landscape;
        }
        return R$layout.picture3d_editor_size_toolbar;
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        yb6 yb6;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        zd6 zd6 = this.p;
        if (zd6 instanceof yb6) {
            yb6 = (yb6) zd6;
        } else {
            yb6 = null;
        }
        if (yb6 != null) {
            yb6.T();
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        EditorLinearListView editorLinearListView = (EditorLinearListView) this.g.findViewById(R$id.editor_size_horizontal_list);
        this.o = editorLinearListView;
        editorLinearListView.setItemChangeAnimationEnable(false);
        Context context = this.c;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        AiIDPhotoSizeMenuDataAdapter aiIDPhotoSizeMenuDataAdapter = new AiIDPhotoSizeMenuDataAdapter(context, this.A);
        this.B = aiIDPhotoSizeMenuDataAdapter;
        this.o.setAdapter(aiIDPhotoSizeMenuDataAdapter);
        AiIDPhotoSizeMenuDataAdapter aiIDPhotoSizeMenuDataAdapter2 = this.B;
        AiIDPhotoSizeMenuDataAdapter aiIDPhotoSizeMenuDataAdapter3 = null;
        if (aiIDPhotoSizeMenuDataAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aiIDPhotoSizeMenuDataAdapter2 = null;
        }
        aiIDPhotoSizeMenuDataAdapter2.z(0);
        AiIDPhotoSizeMenuDataAdapter aiIDPhotoSizeMenuDataAdapter4 = this.B;
        if (aiIDPhotoSizeMenuDataAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            aiIDPhotoSizeMenuDataAdapter3 = aiIDPhotoSizeMenuDataAdapter4;
        }
        aiIDPhotoSizeMenuDataAdapter3.c = new b(this);
    }

    public final void z0(boolean z) {
        AiIDPhotoSizeMenuDataAdapter aiIDPhotoSizeMenuDataAdapter = this.B;
        if (aiIDPhotoSizeMenuDataAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aiIDPhotoSizeMenuDataAdapter = null;
        }
        aiIDPhotoSizeMenuDataAdapter.d = z;
        if (z) {
            AiIDPhotoSizeMenuDataAdapter aiIDPhotoSizeMenuDataAdapter2 = this.B;
            if (aiIDPhotoSizeMenuDataAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                aiIDPhotoSizeMenuDataAdapter2 = null;
            }
            aiIDPhotoSizeMenuDataAdapter2.f = null;
        }
        y0(z);
    }
}
