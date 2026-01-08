package com.oplus.gallery.pictureeditorpage.app.blur;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.af6;
import com.oplus.aiunit.vision.c82;
import com.oplus.aiunit.vision.cy8;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kkl;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.pe6;
import com.oplus.aiunit.vision.q8h;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.u72;
import com.oplus.aiunit.vision.vi7;
import com.oplus.aiunit.vision.ws4;
import com.oplus.aiunit.vision.zd6;
import com.oplus.aiunit.vision.zia;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$integer;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.blur.BlurEntry;
import com.oplus.gallery.photoeditor.widget.EditorCompareButton;
import com.oplus.gallery.photoeditor.widget.RuleScrollerView;
import com.oplus.gallery.pictureeditorpage.app.blur.b;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.collections.CollectionsKt;

/* compiled from: EditorBlurringUIController.java */
/* loaded from: classes10.dex */
public final class b extends pe6 implements EditorLinearListView.d, EditorLinearListView.e {
    public int A = 0;
    public BlurView B;
    public BlurEntry C;
    public int D;
    public int E;
    public HashMap F;
    public c G;
    public d H;
    public a O;
    public ArrayList P;

    /* compiled from: EditorBlurringUIController.java */
    /* loaded from: classes10.dex */
    public class a extends EditorMenuAdapter {
        public final int q = this.d.getColor(R$color.base_editor_menu_item_mask);

        public a(Context context, ArrayList arrayList) {
            super(context, arrayList);
        }

        @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
        public final BaseRecycleViewHolder C(int i, View view) {
            BaseRecycleViewHolder C = super.C(i, view);
            ((zia) C).f(new af6(this, (EditorAnimViewHolder) C));
            return C;
        }

        @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
        public final int D(int i) {
            return R$layout.base_editor_menu_adjust_item_layout;
        }

        @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
        public final void R(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
            super.z(baseRecycleViewHolder, i, sl6);
            EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
            editorMenuItemView.setNormalDrawFlag(3);
            editorMenuItemView.setSelectedDrawFlag(19);
        }
    }

    /* compiled from: EditorBlurringUIController.java */
    /* renamed from: com.oplus.gallery.pictureeditorpage.app.blur.b$b  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public class C0985b implements RuleScrollerView.a {
        public C0985b() {
        }

        @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
        public final void B(int i, boolean z) {
            boolean z2;
            sl6 sl6;
            if (i != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            b bVar = b.this;
            bVar.p0(z2);
            if (z && (sl6 = (sl6) bVar.P.get(bVar.A)) != null) {
                sl6.setCenterText(String.valueOf(i));
                bVar.O.Q(bVar.A);
            }
            bVar.C.h = i;
            HashMap hashMap = bVar.F;
            if (hashMap != null && z) {
                hashMap.put(Integer.valueOf(bVar.D), bVar.C);
            }
            int scrollerIndex = bVar.n.getScrollerIndex();
            if (scrollerIndex != bVar.E && z) {
                bVar.E = scrollerIndex;
                VibratorUtils.e(bVar.c, VibratorUtils.EffectType.VIBRATE_TYPE_WEAKEST, true);
            }
        }

        @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
        public final void S(int i) {
            BlurView blurView;
            b bVar = b.this;
            if (bVar.G != null && (blurView = bVar.B) != null) {
                bVar.C.a(blurView.getBlurRadius(), bVar.B.getCenterX(), bVar.B.getCenterY(), bVar.B.getRotatedAngle(), bVar.B.getImageDrawingBound(), i);
                c cVar = bVar.G;
                BlurEntry blurEntry = bVar.C;
                a aVar = a.this;
                aVar.t = blurEntry;
                u72 u72 = (u72) aVar.r;
                u72.i(new c82(aVar.g, u72.i, blurEntry));
                bVar.o.setTouchable(true);
            }
        }

        @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
        public final void d() {
            b bVar = b.this;
            bVar.o.setTouchable(false);
            BlurView blurView = bVar.B;
            if (blurView != null) {
                blurView.getClass();
            }
        }

        @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
        public final boolean f() {
            return true;
        }
    }

    /* compiled from: EditorBlurringUIController.java */
    /* loaded from: classes10.dex */
    public interface c {
    }

    /* compiled from: EditorBlurringUIController.java */
    /* loaded from: classes10.dex */
    public interface d {
    }

    public b(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        this.b = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(com.oplus.gallery.photoeditor.R$id.toolbar_layout), Integer.valueOf(com.oplus.gallery.photoeditor.R$id.menu_item_list), Integer.valueOf(com.oplus.gallery.photoeditor.R$id.scroller_view)});
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        super.G();
        i0(this.B, false);
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void H(View view, int i, Object obj) {
        sl6 sl6 = (sl6) this.P.get(i);
        if (sl6 != null) {
            sl6.setCenterText("");
            this.O.Q(this.A);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void J(View view, int i, Object obj) {
        boolean z;
        if (this.n != null && this.B != null) {
            this.A = i;
            EditorLinearListView editorLinearListView = this.o;
            if (editorLinearListView != null) {
                editorLinearListView.setKeepFocusItemPosition(i);
            }
            int id = view.getId();
            this.D = id;
            HashMap hashMap = this.F;
            if (hashMap != null) {
                this.C = (BlurEntry) hashMap.get(Integer.valueOf(id));
            }
            BlurEntry blurEntry = this.C;
            if (blurEntry != null) {
                String name = blurEntry.f14772a.name();
                if (!BlurEntry.BlurAttr.GRADIENT.name().equals(name)) {
                    BlurEntry.BlurAttr.RADIAL.name().equals(name);
                }
                BlurView blurView = this.B;
                BlurEntry.BlurAttr blurAttr = this.C.f14772a;
                blurView.getClass();
                if (this.G != null) {
                    this.C.a(this.B.getBlurRadius(), this.B.getCenterX(), this.B.getCenterY(), this.B.getRotatedAngle(), this.B.getImageDrawingBound(), this.C.h);
                    c cVar = this.G;
                    BlurEntry blurEntry2 = this.C;
                    a aVar = a.this;
                    aVar.t = blurEntry2;
                    u72 u72 = (u72) aVar.r;
                    u72.i(new c82(aVar.g, u72.i, blurEntry2));
                }
                EditorCompareButton editorCompareButton = this.l;
                if (this.C.h != 0) {
                    z = true;
                } else {
                    z = false;
                }
                editorCompareButton.setVisible(z);
                z0();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture3d_editor_text_blurring;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int R() {
        return R$dimen.picture3d_blurring_container_bar_height;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int T() {
        return R$dimen.picture3d_editor_toolbar_width_landscape;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(@NonNull AppUiResponder.b bVar) {
        if (kw6.t(bVar)) {
            return com.oplus.gallery.photoeditor.R$layout.picture3d_editor_adjust_old_toolbar_landscape;
        }
        return com.oplus.gallery.photoeditor.R$layout.picture3d_editor_adjust_old_toolbar;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void Z() {
        kg8.d("EditorBlurringUIController", "onJobProcessCancel");
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            BlurView blurView = this.B;
            if (blurView != null) {
                blurView.getClass();
                return;
            }
            return;
        }
        this.f.post(new ws4(this, 4));
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.d
    public final void a0(int i, View view) {
        if (i != this.O.F()) {
            view.performClick();
        }
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(@NonNull BaseActivity baseActivity, int i, @NonNull pd6 pd6) {
        super.b0(baseActivity, i, pd6);
        EditorLinearListView editorLinearListView = this.o;
        if (editorLinearListView != null) {
            editorLinearListView.setPositionInCenter(this.A);
            this.n.setOrientation(kw6.i(pd6.f8441a));
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void c0(boolean z) {
        StringBuilder a2 = ddo.a("onJobProcessDone, succeed = ", z, ", mBlurView = ");
        a2.append(this.B);
        kg8.d("EditorBlurringUIController", a2.toString());
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            BlurView blurView = this.B;
            if (blurView != null) {
                blurView.getClass();
                return;
            }
            return;
        }
        this.f.post(new kkl(this, 7));
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        BlurEntry.BlurAttr blurAttr;
        Context context = this.c;
        BlurView blurView = new BlurView(context);
        this.B = blurView;
        x(blurView, false, false);
        BlurView blurView2 = this.B;
        BlurEntry.BlurAttr blurAttr2 = BlurEntry.BlurAttr.RADIAL;
        blurView2.getClass();
        cy8 cy8 = this.p.b.O;
        if (cy8 != null) {
            this.B.setGestureAnimator(cy8);
        } else {
            kg8.K("EditorBlurringUIController", "addBlurView, animator is null!", null);
        }
        this.B.setBlurChangedListener(new vi7(this, 3));
        this.B.setSimpleGestureListener(new c(this));
        this.B.setForceDarkAllowed(false);
        EditorLinearListView editorLinearListView = (EditorLinearListView) this.g.findViewById(com.oplus.gallery.photoeditor.R$id.menu_item_list);
        this.o = editorLinearListView;
        editorLinearListView.setDisplayInCenter(true);
        this.o.setHorizontalFlingFriction(EditorLinearListView.E);
        this.o.setOverScrollEnable(true);
        int i = R$array.picture3d_editor_array_blurring_state_id_array;
        ArrayList<sl6> o = kw6.o(context, i, R$array.picture3d_editor_array_blurring_state_icon_array, R$array.picture3d_editor_array_blurring_state_text_array);
        this.P = o;
        a aVar = new a(context, o);
        this.O = aVar;
        aVar.f = this;
        aVar.L(this.A);
        int i2 = this.A;
        this.A = i2;
        EditorLinearListView editorLinearListView2 = this.o;
        if (editorLinearListView2 != null) {
            editorLinearListView2.setKeepFocusItemPosition(i2);
        }
        a aVar2 = this.O;
        aVar2.m = true;
        aVar2.l = false;
        this.o.setAdapter(aVar2);
        RuleScrollerView ruleScrollerView = (RuleScrollerView) this.g.findViewById(com.oplus.gallery.photoeditor.R$id.scroller_view);
        this.n = ruleScrollerView;
        ruleScrollerView.setOnSelectValueChangeListener(new C0985b());
        int[] b = ResourceUtils.b(i, context);
        if (b.length <= 0) {
            kg8.K("EditorBlurringUIController", "initializeConfig, ids is empty!", null);
        } else if (this.F == null) {
            this.F = new HashMap();
            for (int i3 : b) {
                if (i3 == com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_blurring_circular) {
                    blurAttr = BlurEntry.BlurAttr.RADIAL;
                } else if (i3 == com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_blurring_linear) {
                    blurAttr = BlurEntry.BlurAttr.GRADIENT;
                } else {
                    blurAttr = null;
                }
                if (blurAttr != null) {
                    context.getResources().getInteger(R$integer.picture3d_rule_scroller_view_default_start_value);
                    this.F.put(Integer.valueOf(i3), new BlurEntry(blurAttr, context.getResources().getInteger(R$integer.picture3d_rule_scroller_view_default_end_value), context.getResources().getInteger(R$integer.picture3d_rule_scroller_view_blurring_default_value)));
                }
            }
            HashMap hashMap = this.F;
            int i4 = com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_blurring_circular;
            this.C = (BlurEntry) hashMap.get(Integer.valueOf(i4));
            this.D = i4;
        }
        z0();
        this.o.setOnAdsorptionChangeListener(this);
        this.o.setOnCenterViewChangedListener(this);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.e
    public final void w(int i, int i2, View view) {
        if (this.o.p) {
            g0(new Runnable(view, i2) { // from class: com.oplus.aiunit.vision.ze6
                public final /* synthetic */ View b;
                public final /* synthetic */ int c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    b.this.a0(this.c, this.b);
                }
            });
        }
    }

    public final void z0() {
        boolean z;
        int currentValue = this.n.getCurrentValue();
        int i = this.C.h;
        if (currentValue != i) {
            z = true;
        } else {
            z = false;
        }
        this.n.setCurrentValue(i);
        if (z) {
            this.n.r();
        }
    }
}
