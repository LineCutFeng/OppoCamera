package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.widget.RuleScrollerView;
import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* compiled from: EditorBeautyUIController.java */
/* loaded from: classes10.dex */
public final class xe6 extends pe6 implements RuleScrollerView.a, EditorLinearListView.d, EditorLinearListView.e {
    public we6 D;
    public SuitableSizeTextView E;
    public BeautyEntry F;
    public int O;
    public b P;
    public int Q;
    public final HashMap A = new HashMap();
    public final HashMap B = new HashMap();
    public final HashMap C = new HashMap();
    public BeautyEntry G = null;
    public ArrayList H = null;
    public boolean R = false;
    public int S = 0;
    public int T = -1;

    /* compiled from: EditorBeautyUIController.java */
    /* loaded from: classes10.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12074a;

        static {
            int[] iArr = new int[BeautyEntry.BeautyState.values().length];
            f12074a = iArr;
            try {
                iArr[BeautyEntry.BeautyState.DISABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12074a[BeautyEntry.BeautyState.ENABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: EditorBeautyUIController.java */
    /* loaded from: classes10.dex */
    public interface b {
    }

    public xe6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        this.b = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.toolbar_layout), Integer.valueOf(R$id.menu_item_list), Integer.valueOf(R$id.scroller_view)});
    }

    public final void A0(boolean z) {
        if (!this.u) {
            if (z) {
                if (this.E == null) {
                    this.E = (SuitableSizeTextView) this.e.inflate(R$layout.picture3d_editor_no_face_tip_layout, this.f, false);
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                    Context context = this.c;
                    layoutParams.bottomMargin = context.getResources().getDimensionPixelSize(R$dimen.picture3d_no_face_tip_margin_bottom);
                    layoutParams.leftMargin = context.getResources().getDimensionPixelSize(R$dimen.picture3d_no_face_tip_margin_start);
                    layoutParams.rightMargin = context.getResources().getDimensionPixelSize(R$dimen.picture3d_no_face_tip_margin_end);
                    layoutParams.addRule(12);
                    layoutParams.addRule(14);
                    this.E.setLayoutParams(layoutParams);
                    this.E.setText(R$string.picture3d_editor_text_face_beauty_no_face_detected);
                }
                x(this.E, true, true);
                return;
            }
            SuitableSizeTextView suitableSizeTextView = this.E;
            if (suitableSizeTextView != null) {
                i0(suitableSizeTextView, false);
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final void B(int i, boolean z) {
        if (z && this.O != i) {
            if (this.F != null) {
                kg8.e("EditorBeautyUIController", "updateAdjustStateWithRuleScroller mCurrentEntry:" + this.F.toString() + " progress:" + i, null);
                this.F.j = i;
                B0();
                boolean e = this.F.e();
                sl6 sl6 = (sl6) this.H.get(this.F.f);
                if (sl6 != null) {
                    sl6.setTopTipsShow(e);
                    sl6.setCenterText(String.valueOf(this.F.j));
                    BeautyEntry beautyEntry = this.F;
                    int i2 = beautyEntry.j;
                    if (beautyEntry.f == BeautyEntry.c(BeautyEntry.BeautyType.ONE_KEY_BEAUTY)) {
                        if (i2 > 0) {
                            BeautyEntry beautyEntry2 = this.F;
                            if (beautyEntry2.m != BeautyEntry.BeautyState.ENABLE) {
                                C0(this.S, (sl6) this.H.get(beautyEntry2.f), beautyEntry2);
                            }
                        }
                        if (i2 <= 0) {
                            BeautyEntry beautyEntry3 = this.F;
                            if (beautyEntry3.m != BeautyEntry.BeautyState.DISABLE) {
                                C0(this.S, (sl6) this.H.get(beautyEntry3.f), beautyEntry3);
                            }
                        }
                    }
                    this.D.Q(this.F.f);
                }
                z0(i);
                b bVar = this.P;
                if (bVar != null) {
                    ((mp) ((qok) bVar).b).a0(this.F, this.B);
                }
            }
            this.O = i;
            int scrollerIndex = this.n.getScrollerIndex();
            if (scrollerIndex != this.Q) {
                this.Q = scrollerIndex;
                VibratorUtils.e(this.c, VibratorUtils.EffectType.VIBRATE_TYPE_WEAKEST, true);
            }
        }
    }

    public final void B0() {
        BeautyEntry beautyEntry = this.F;
        if (beautyEntry != null && beautyEntry.f15319a.equals(BeautyEntry.BeautyType.ONE_KEY_BEAUTY)) {
            HashMap hashMap = this.A;
            if (!hashMap.isEmpty()) {
                for (BeautyEntry beautyEntry2 : hashMap.values()) {
                    boolean e = beautyEntry2.e();
                    ArrayList arrayList = this.H;
                    int i = beautyEntry2.f;
                    sl6 sl6 = (sl6) arrayList.get(i);
                    if (!(sl6 == null || sl6.isTopTipsShow() == e)) {
                        sl6.setTopTipsShow(e);
                        this.D.Q(i);
                    }
                }
                return;
            }
        }
        kg8.o("EditorBeautyUIController", "updateAdjustmentDotUI mCurrentEntry " + this.F, null);
    }

    public final void C0(int i, sl6 sl6, BeautyEntry beautyEntry) {
        boolean z;
        if (sl6 != null && beautyEntry != null) {
            if (this.T != 1) {
                this.T = 2;
            }
            this.F = beautyEntry;
            this.S = i;
            EditorLinearListView editorLinearListView = this.o;
            if (editorLinearListView != null) {
                editorLinearListView.setKeepFocusItemPosition(i);
            }
            BeautyEntry beautyEntry2 = this.F;
            BeautyEntry.BeautyState beautyState = beautyEntry2.m;
            BeautyEntry.BeautyState beautyState2 = BeautyEntry.BeautyState.ENABLE;
            boolean z2 = false;
            if (beautyState == beautyState2) {
                z = true;
            } else {
                z = false;
            }
            if (this.G == beautyEntry2) {
                boolean z3 = !z;
                sl6.setDisableStyle(!z3);
                if (!z3) {
                    sl6.setCenterText("");
                }
                BeautyEntry beautyEntry3 = this.F;
                if (this.D == null || this.n == null || beautyEntry3 == null) {
                    kg8.o("EditorBeautyUIController", "switchBeautyState: mBeautyMenuDataAdapter: " + this.D + ", mRuleScrollerView: " + this.n + ", Entry: " + beautyEntry3, null);
                } else {
                    int i2 = a.f12074a[beautyEntry3.m.ordinal()];
                    BeautyEntry.BeautyType beautyType = beautyEntry3.f15319a;
                    if (i2 == 1) {
                        beautyEntry3.m = beautyState2;
                        BeautyEntry.BeautyType beautyType2 = BeautyEntry.BeautyType.ONE_KEY_BEAUTY;
                        if (beautyType2.equals(beautyType)) {
                            BeautyEntry beautyEntry4 = this.F;
                            if (beautyEntry4.j == 0) {
                                beautyEntry4.j = beautyEntry4.d;
                                ((sl6) this.H.get(BeautyEntry.c(beautyType2))).setCenterText(String.valueOf(this.F.j));
                                B0();
                            }
                        }
                    } else if (i2 == 2) {
                        beautyEntry3.m = BeautyEntry.BeautyState.DISABLE;
                        if (BeautyEntry.BeautyType.ONE_KEY_BEAUTY.equals(beautyType)) {
                            this.F.j = 0;
                            B0();
                        }
                    }
                }
                z0(this.F.j);
                b bVar = this.P;
                if (bVar != null) {
                    ((mp) ((qok) bVar).b).a0(this.F, this.B);
                }
                this.D.Q(i);
            }
            sl6.getViewId();
            int i3 = this.F.j;
            sl6 sl62 = (sl6) this.H.get(i);
            if (this.n.getCurrentValue() != i3) {
                z2 = true;
            }
            this.n.setCurrentValue(i3);
            if (this.F.f == BeautyEntry.c(BeautyEntry.BeautyType.ONE_KEY_BEAUTY)) {
                this.n.setEnabled(true);
            } else {
                this.n.setEnabled(!sl62.isDisableStyle());
            }
            if (z2 && !sl62.isDisableStyle()) {
                this.n.r();
            }
            this.G = this.F;
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        super.G();
        i0(this.E, false);
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void H(View view, int i, Object obj) {
        if (this.n != null && view != null) {
            ((sl6) obj).setCenterText("");
            this.D.Q(i);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture3d_editor_text_beauty;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int R() {
        return R$dimen.picture3d_beauty_container_bar_height;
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
        return R$dimen.picture3d_editor_toolbar_width_landscape;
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
        if (this.R) {
            BeautyEntry beautyEntry = (BeautyEntry) this.A.get(Integer.valueOf(view.getId()));
            this.F = beautyEntry;
            if (beautyEntry != null && this.G != beautyEntry) {
                view.performClick();
                this.T = 1;
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final void d() {
        EditorLinearListView editorLinearListView = this.o;
        if (editorLinearListView != null) {
            editorLinearListView.setTouchable(false);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        HashMap hashMap;
        BeautyEntry beautyEntry;
        BeautyEntry.BeautyType beautyType;
        EditorLinearListView editorLinearListView = (EditorLinearListView) this.g.findViewById(R$id.menu_item_list);
        this.o = editorLinearListView;
        editorLinearListView.setHorizontalFlingFriction(EditorLinearListView.E);
        int i = R$array.picture3d_editor_array_beauty_state_id_array;
        int i2 = R$array.picture3d_editor_array_beauty_state_icon_array;
        int i3 = R$array.picture3d_editor_array_beauty_state_text_array;
        Context context = this.c;
        this.H = kw6.o(context, i, i2, i3);
        int[] b2 = ResourceUtils.b(i, context);
        if (b2.length <= 0) {
            kg8.K("EditorBeautyUIController", "initializeConfig, ids is empty!", null);
        } else {
            int length = b2.length;
            BeautyEntry beautyEntry2 = null;
            int i4 = 0;
            while (true) {
                hashMap = this.A;
                if (i4 >= length) {
                    break;
                }
                int i5 = b2[i4];
                if (i5 == R$id.picture3d_editor_id_beauty_one_key_beauty) {
                    beautyType = BeautyEntry.BeautyType.ONE_KEY_BEAUTY;
                    beautyEntry = new BeautyEntry(beautyType, 0, 100, 50, 0, 100.0f);
                } else if (i5 == R$id.picture3d_editor_id_beauty_whitening) {
                    beautyType = BeautyEntry.BeautyType.SKIN_BRIGHT;
                    beautyEntry = new BeautyEntry(beautyType, 0, 100, 50, 0, 10.0f);
                } else if (i5 == R$id.picture3d_editor_id_beauty_dermabrasion) {
                    beautyType = BeautyEntry.BeautyType.SKIN_SOFTEN;
                    beautyEntry = new BeautyEntry(beautyType, 0, 100, 50, 0, 65.0f);
                } else if (i5 == R$id.picture3d_editor_id_beauty_eliminate_acne) {
                    beautyType = BeautyEntry.BeautyType.DEBLEMISH;
                    beautyEntry = new BeautyEntry(beautyType, 0, 100, 50, 0, 80.0f);
                } else if (i5 == R$id.picture3d_editor_id_beauty_face_lift) {
                    beautyType = BeautyEntry.BeautyType.SLENDER_FACE;
                    beautyEntry = new BeautyEntry(beautyType, 0, 100, 50, 0, 45.0f);
                } else if (i5 == R$id.picture3d_editor_id_beauty_enlarge_eyes) {
                    beautyType = BeautyEntry.BeautyType.ENLARGEMENT_EYE;
                    beautyEntry = new BeautyEntry(beautyType, 0, 100, 50, 0, 60.0f);
                } else if (i5 == R$id.picture3d_editor_id_beauty_brighten_eyes) {
                    beautyType = BeautyEntry.BeautyType.EYE_BRIGHT;
                    beautyEntry = new BeautyEntry(beautyType, 0, 100, 50, 0, 80.0f);
                } else if (i5 == R$id.picture3d_editor_id_beauty_eliminate_under_eye_bags) {
                    beautyType = BeautyEntry.BeautyType.DEPOUCH;
                    beautyEntry = new BeautyEntry(beautyType, 0, 100, 50, 0, 88.0f);
                } else if (i5 == R$id.picture3d_editor_id_beauty_whiten_teeth) {
                    beautyType = BeautyEntry.BeautyType.TEETH_WHITE;
                    beautyEntry = new BeautyEntry(beautyType, 0, 100, 50, 0, 100.0f);
                } else {
                    beautyEntry = beautyEntry2;
                    beautyType = null;
                }
                if (beautyType != null) {
                    hashMap.put(Integer.valueOf(i5), beautyEntry);
                }
                i4++;
                beautyEntry2 = beautyEntry;
            }
            this.F = (BeautyEntry) hashMap.get(Integer.valueOf(R$id.picture3d_editor_id_beauty_one_key_beauty));
        }
        we6 we6 = new we6(this, context, this.H);
        this.D = we6;
        we6.m = true;
        we6.f = this;
        we6.l = false;
        this.o.setDisplayInCenter(true);
        this.o.setAdapter(this.D);
        this.o.setOnAdsorptionChangeListener(this);
        this.o.setOnCenterViewChangedListener(this);
        RuleScrollerView ruleScrollerView = (RuleScrollerView) this.g.findViewById(R$id.scroller_view);
        this.n = ruleScrollerView;
        ruleScrollerView.setOnSelectValueChangeListener(this);
        BeautyEntry beautyEntry3 = this.F;
        this.G = beautyEntry3;
        if (beautyEntry3 != null) {
            beautyEntry3.m = BeautyEntry.BeautyState.DISABLE;
            ((sl6) this.H.get(beautyEntry3.f)).setDisableStyle(true);
            this.D.L(this.S);
            int i6 = this.S;
            this.S = i6;
            EditorLinearListView editorLinearListView2 = this.o;
            if (editorLinearListView2 != null) {
                editorLinearListView2.setKeepFocusItemPosition(i6);
            }
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final boolean f() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void i(View view, int i, Object obj) {
        if (view != null) {
            C0(i, (sl6) obj, (BeautyEntry) this.A.get(Integer.valueOf(view.getId())));
        }
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.e
    public final void w(int i, int i2, View view) {
        if (this.o.p) {
            g0(new e08(i2, 1, this, view));
        }
    }

    public final void z0(int i) {
        boolean z;
        BeautyEntry beautyEntry = this.F;
        if (beautyEntry != null) {
            BeautyEntry.BeautyType beautyType = BeautyEntry.BeautyType.ONE_KEY_BEAUTY;
            BeautyEntry.BeautyType beautyType2 = beautyEntry.f15319a;
            boolean equals = beautyType.equals(beautyType2);
            HashMap hashMap = this.C;
            HashMap hashMap2 = this.B;
            HashMap hashMap3 = this.A;
            if (equals) {
                hashMap2.clear();
                for (Map.Entry entry : hashMap3.entrySet()) {
                    int intValue = ((Integer) entry.getKey()).intValue();
                    BeautyEntry beautyEntry2 = (BeautyEntry) entry.getValue();
                    BeautyEntry.BeautyType beautyType3 = beautyEntry2.f15319a;
                    if (!BeautyEntry.BeautyType.ONE_KEY_BEAUTY.equals(beautyType3)) {
                        if (BeautyEntry.BeautyType.TEETH_WHITE.equals(beautyType3)) {
                            hashMap2.put(beautyEntry2, Integer.valueOf(beautyEntry2.k));
                            hashMap.put(beautyEntry2, Integer.valueOf(beautyEntry2.k));
                        } else {
                            BeautyEntry beautyEntry3 = (BeautyEntry) hashMap3.get(Integer.valueOf(intValue));
                            if (beautyEntry3 == null) {
                                kg8.o("EditorBeautyUIController", "updateEntryValue: mConfigMaps cannot find current beauty entry", null);
                            } else {
                                beautyEntry3.k = beautyEntry3.a(i);
                                beautyEntry3.j = (int) (((((float) i) * beautyEntry3.h) / 100.0f) + 0.5f);
                                d3c.a(new StringBuilder("updateEntryValue otherBeautyProgress: "), beautyEntry3.j, "EditorBeautyUIController", null);
                            }
                            beautyEntry2.m = BeautyEntry.BeautyState.ENABLE;
                            ArrayList arrayList = this.H;
                            int i2 = beautyEntry2.f;
                            sl6 sl6 = (sl6) arrayList.get(i2);
                            if (sl6 != null) {
                                if (sl6.isDisableStyle()) {
                                    sl6.setDisableStyle(false);
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (sl6.isTopTipsShow() != beautyEntry2.e()) {
                                    sl6.setTopTipsShow(beautyEntry2.e());
                                    z = true;
                                }
                                if (z) {
                                    this.D.Q(i2);
                                }
                            }
                            hashMap2.put(beautyEntry2, Integer.valueOf(beautyEntry2.k));
                            hashMap.put(beautyEntry2, Integer.valueOf(beautyEntry2.k));
                        }
                    }
                }
                return;
            }
            BeautyEntry beautyEntry4 = (BeautyEntry) hashMap3.get(Integer.valueOf(R$id.picture3d_editor_id_beauty_one_key_beauty));
            if (!BeautyEntry.BeautyType.TEETH_WHITE.equals(beautyType2) && beautyEntry4 != null) {
                beautyEntry4.j = 0;
                beautyEntry4.m = BeautyEntry.BeautyState.DISABLE;
                sl6 sl62 = (sl6) this.H.get(BeautyEntry.c(beautyType));
                if (sl62 != null && !sl62.isDisableStyle()) {
                    sl62.setDisableStyle(true);
                    this.D.Q(BeautyEntry.c(beautyType));
                }
            }
            BeautyEntry beautyEntry5 = this.F;
            beautyEntry5.j = i;
            beautyEntry5.f();
            hashMap2.clear();
            if (BeautyEntry.BeautyState.DISABLE.equals(this.F.m)) {
                BeautyEntry beautyEntry6 = this.F;
                hashMap2.put(beautyEntry6, Integer.valueOf(beautyEntry6.a(beautyEntry6.e)));
                BeautyEntry beautyEntry7 = this.F;
                hashMap.put(beautyEntry7, Integer.valueOf(beautyEntry7.a(beautyEntry7.e)));
                return;
            }
            BeautyEntry beautyEntry8 = this.F;
            hashMap2.put(beautyEntry8, Integer.valueOf(beautyEntry8.k));
            BeautyEntry beautyEntry9 = this.F;
            hashMap.put(beautyEntry9, Integer.valueOf(beautyEntry9.k));
        }
    }
}
