package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.adjustment.AdjustEntry;
import com.oplus.gallery.photoeditor.widget.RuleScrollerView;
import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.collections.CollectionsKt;

/* compiled from: EditorAdjustmentUIController.java */
/* loaded from: classes10.dex */
public final class nb6 extends pe6 implements RuleScrollerView.a, EditorLinearListView.d, EditorLinearListView.e {
    public b A;
    public AdjustEntry B;
    public HashMap D;
    public mb6 E;
    public int G;
    public int H;
    public int O;
    public int P;
    public AdjustEntry C = null;
    public ArrayList F = null;
    public int Q = 0;
    public int R = -1;

    /* compiled from: EditorAdjustmentUIController.java */
    /* loaded from: classes10.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7518a;

        static {
            int[] iArr = new int[AdjustEntry.AdjustState.values().length];
            f7518a = iArr;
            try {
                iArr[AdjustEntry.AdjustState.DISABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7518a[AdjustEntry.AdjustState.ENABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: EditorAdjustmentUIController.java */
    /* loaded from: classes10.dex */
    public interface b {
    }

    public nb6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        this.b = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.toolbar_layout), Integer.valueOf(R$id.menu_item_list), Integer.valueOf(R$id.scroller_view)});
    }

    public final void A0(AdjustEntry adjustEntry, int i, sl6 sl6) {
        boolean z;
        int i2;
        if (this.B != null && sl6 != null) {
            boolean z2 = true;
            if (this.R != 1) {
                this.R = 2;
            }
            this.B = adjustEntry;
            this.Q = i;
            EditorLinearListView editorLinearListView = this.o;
            if (editorLinearListView != null) {
                editorLinearListView.setKeepFocusItemPosition(i);
            }
            AdjustEntry adjustEntry2 = this.B;
            AdjustEntry.AdjustState adjustState = adjustEntry2.h;
            AdjustEntry.AdjustState adjustState2 = AdjustEntry.AdjustState.ENABLE;
            boolean z3 = false;
            if (adjustState == adjustState2) {
                z = true;
            } else {
                z = false;
            }
            if (this.C == adjustEntry2) {
                boolean z4 = !z;
                sl6.setDisableStyle(!z4);
                if (!z4) {
                    sl6.setCenterText("");
                }
                int c = this.B.c();
                AdjustEntry.AdjustAttr adjustAttr = AdjustEntry.AdjustAttr.AUTO_ENHANCE;
                if (c == adjustAttr.getOrder() && z4) {
                    AdjustEntry adjustEntry3 = this.B;
                    if (adjustEntry3.f == 0) {
                        adjustEntry3.d(adjustEntry3.d);
                        sl6.setCenterText(String.valueOf(this.B.f));
                    }
                }
                z0();
                AdjustEntry adjustEntry4 = this.B;
                if (!(this.E == null || this.n == null || adjustEntry4 == null)) {
                    int i3 = a.f7518a[adjustEntry4.h.ordinal()];
                    if (i3 == 1) {
                        adjustEntry4.h = adjustState2;
                    } else if (i3 == 2) {
                        adjustEntry4.h = AdjustEntry.AdjustState.DISABLE;
                        if (adjustAttr.equals(adjustEntry4.f14690a)) {
                            this.B.d(0);
                        }
                    }
                }
                b bVar = this.A;
                if (bVar != null) {
                    HashMap hashMap = this.D;
                    AdjustEntry adjustEntry5 = this.B;
                    cw cwVar = (cw) ((vnk) bVar).f11350a;
                    if (!(cwVar.r == 0 || adjustEntry5 == null)) {
                        cwVar.v = adjustEntry5;
                        if (hashMap != null) {
                            cwVar.u.putAll(hashMap);
                        }
                        cwVar.d0(cwVar.v);
                    }
                }
                this.E.Q(i);
            }
            sl6 sl62 = (sl6) this.F.get(i);
            if (this.B.c() == AdjustEntry.AdjustAttr.AUTO_ENHANCE.getOrder()) {
                this.n.setEnabled(true);
            } else {
                this.n.setEnabled(!sl62.isDisableStyle());
            }
            int startValue = this.n.getStartValue();
            int i4 = this.B.b;
            if (startValue != i4) {
                this.n.setStartValue(i4);
                z3 = true;
            }
            int endValue = this.n.getEndValue();
            int i5 = this.B.c;
            if (endValue != i5) {
                this.n.setEndValue(i5);
                z3 = true;
            }
            if (this.B.d == 0) {
                i2 = this.P;
            } else {
                i2 = this.O;
            }
            if (this.n.getMinPrecise() != i2) {
                this.n.setMinPrecise(i2);
                z3 = true;
            }
            int i6 = this.B.f;
            if (this.n.getCurrentValue() == i6) {
                z2 = z3;
            }
            this.n.setCurrentValue(i6);
            this.G = i6;
            if (z2 && !sl62.isDisableStyle()) {
                this.n.r();
            }
            this.C = this.B;
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final void B(int i, boolean z) {
        AdjustEntry adjustEntry;
        boolean z2;
        if (z && this.G != i) {
            if (!(this.A == null || (adjustEntry = this.B) == null)) {
                adjustEntry.d(i);
                AdjustEntry adjustEntry2 = this.B;
                boolean z3 = false;
                if (adjustEntry2 == null) {
                    kg8.o("EditorAdjustmentUIController", "updateAdjustmentDotUI mCurrentEntry == null", null);
                } else if (adjustEntry2.b().equals(Const.KEY_ADJUSTMENT_AUTO)) {
                    for (AdjustEntry adjustEntry3 : this.D.values()) {
                        if (adjustEntry3.e != adjustEntry3.f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        sl6 sl6 = (sl6) this.F.get(adjustEntry3.c());
                        if (!(sl6 == null || sl6.isTopTipsShow() == z2)) {
                            sl6.setTopTipsShow(z2);
                            this.E.Q(adjustEntry3.c());
                        }
                    }
                }
                AdjustEntry adjustEntry4 = this.B;
                if (adjustEntry4.e != adjustEntry4.f) {
                    z3 = true;
                }
                sl6 sl62 = (sl6) this.F.get(adjustEntry4.c());
                if (sl62 != null) {
                    sl62.setTopTipsShow(z3);
                    sl62.setCenterText(String.valueOf(this.B.f));
                    AdjustEntry adjustEntry5 = this.B;
                    int i2 = adjustEntry5.f;
                    if (adjustEntry5.c() == AdjustEntry.AdjustAttr.AUTO_ENHANCE.getOrder()) {
                        if (i2 > 0) {
                            AdjustEntry adjustEntry6 = this.B;
                            if (adjustEntry6.h != AdjustEntry.AdjustState.ENABLE) {
                                A0(adjustEntry6, this.Q, (sl6) this.F.get(adjustEntry6.c()));
                            }
                        }
                        if (i2 <= 0) {
                            AdjustEntry adjustEntry7 = this.B;
                            if (adjustEntry7.h != AdjustEntry.AdjustState.DISABLE) {
                                A0(adjustEntry7, this.Q, (sl6) this.F.get(adjustEntry7.c()));
                            }
                        }
                    }
                    this.E.Q(this.B.c());
                }
                z0();
                b bVar = this.A;
                HashMap hashMap = this.D;
                AdjustEntry adjustEntry8 = this.B;
                cw cwVar = (cw) ((vnk) bVar).f11350a;
                if (!(cwVar.r == 0 || adjustEntry8 == null)) {
                    cwVar.v = adjustEntry8;
                    if (hashMap != null) {
                        cwVar.u.putAll(hashMap);
                    }
                    cwVar.d0(cwVar.v);
                }
            }
            this.G = i;
            int scrollerIndex = this.n.getScrollerIndex();
            if (scrollerIndex != this.H) {
                this.H = scrollerIndex;
                VibratorUtils.e(this.c, VibratorUtils.EffectType.VIBRATE_TYPE_WEAKEST, true);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void H(View view, int i, Object obj) {
        if (this.n != null && view != null) {
            ((sl6) obj).setCenterText("");
            this.E.Q(i);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture3d_editor_text_adjust;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int R() {
        return R$dimen.picture3d_adjustment_container_bar_height;
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final void S(int i) {
        EditorLinearListView editorLinearListView = this.o;
        if (editorLinearListView != null) {
            editorLinearListView.setTouchable(true);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int T() {
        return R$dimen.picture3d_editor_adjustment_toolbar_width_landscape;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(@NonNull AppUiResponder.b bVar) {
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_adjust_old_toolbar_landscape;
        }
        return R$layout.picture3d_editor_adjust_old_toolbar;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.d
    public final void a0(int i, View view) {
        AdjustEntry adjustEntry = (AdjustEntry) this.D.get(Integer.valueOf(view.getId()));
        this.B = adjustEntry;
        if (adjustEntry != null && this.C != adjustEntry) {
            view.performClick();
            this.R = 1;
        }
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(@NonNull BaseActivity baseActivity, int i, @NonNull pd6 pd6) {
        boolean z;
        super.b0(baseActivity, i, pd6);
        int i2 = kw6.i(pd6.f8441a);
        if (i2 != this.z) {
            z = true;
        } else {
            z = false;
        }
        this.z = i2;
        if (z) {
            this.E.notifyDataSetChanged();
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final void d() {
        EditorLinearListView editorLinearListView = this.o;
        if (editorLinearListView != null) {
            editorLinearListView.setTouchable(false);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x0152  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x015b A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.pe6
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e0() {
        /*
        // Method dump skipped, instructions count: 532
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nb6.e0():void");
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final boolean f() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void i(View view, int i, Object obj) {
        HashMap hashMap;
        if (view != null && (hashMap = this.D) != null) {
            A0((AdjustEntry) hashMap.get(Integer.valueOf(view.getId())), i, (sl6) obj);
        }
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.e
    public final void w(int i, int i2, View view) {
        if (this.o.p) {
            g0(new Runnable(view, i2) { // from class: com.oplus.aiunit.vision.lb6
                public final /* synthetic */ View b;
                public final /* synthetic */ int c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    nb6.this.a0(this.c, this.b);
                }
            });
        }
    }

    public final void z0() {
        boolean z;
        HashMap hashMap;
        AdjustEntry adjustEntry;
        String b2 = this.B.b();
        if (Const.KEY_ADJUSTMENT_CONTRAST.equals(b2) || Const.KEY_ADJUSTMENT_VIBRANCE.equals(b2) || Const.KEY_ADJUSTMENT_EXPOSURE.equals(b2) || Const.KEY_ADJUSTMENT_HIGHLIGHT.equals(b2) || Const.KEY_ADJUSTMENT_SHADOW.equals(b2) || Const.KEY_ADJUSTMENT_BRIGHTNESS.equals(b2) || Const.KEY_ADJUSTMENT_TEMPERATURE.equals(b2)) {
            z = true;
        } else {
            z = false;
        }
        if (z && (hashMap = this.D) != null && (adjustEntry = (AdjustEntry) hashMap.get(Integer.valueOf(R$id.picture3d_editor_id_adjust_auto_adjust))) != null) {
            adjustEntry.d(0);
            adjustEntry.h = AdjustEntry.AdjustState.DISABLE;
            sl6 sl6 = (sl6) this.F.get(0);
            if (sl6 != null && !sl6.isDisableStyle()) {
                sl6.setDisableStyle(true);
                this.E.Q(0);
            }
        }
    }
}
