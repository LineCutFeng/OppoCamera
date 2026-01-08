package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$integer;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.beauty.BeautyFeatureType;
import com.oplus.gallery.photoeditor.editingvvm.beauty.DividerItemDecoration;
import com.oplus.gallery.photoeditor.widget.RuleScrollerView;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.beauty.EditorAiIDPhotoBeautyUIController$initAdapter$1;
import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import com.oplus.gallery.standard_lib.ui.SuitableSizeTextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorAiIDPhotoBeautyUIController.kt */
@SourceDebugExtension({"SMAP\nEditorAiIDPhotoBeautyUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorAiIDPhotoBeautyUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/beauty/EditorAiIDPhotoBeautyUIController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1199:1\n1559#2:1200\n1590#2,4:1201\n1#3:1205\n*S KotlinDebug\n*F\n+ 1 EditorAiIDPhotoBeautyUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/beauty/EditorAiIDPhotoBeautyUIController\n*L\n399#1:1200\n399#1:1201,4\n*E\n"})
/* loaded from: classes10.dex */
public final class cc6 extends pe6 implements RuleScrollerView.a, EditorLinearListView.d, EditorLinearListView.e {
    public BeautyEntry A;
    public EditorAiIDPhotoBeautyUIController$initAdapter$1 E;
    public SuitableSizeTextView G;
    public BeautyEntry H;
    public a O;
    public int P;
    public boolean Q;
    public int S;
    public int T;
    public final n4a V;
    public SuitableSizeTextView W;
    public final Handler X;
    public final c Y;
    public DividerItemDecoration Z;
    public int a0;
    public final Lazy b0;
    public final Lazy c0;
    public final LinkedHashMap B = new LinkedHashMap();
    public final LinkedHashMap C = new LinkedHashMap();
    public final LinkedHashMap D = new LinkedHashMap();
    public final ArrayList F = new ArrayList();
    public final HashMap R = new HashMap();
    public int U = -1;

    /* compiled from: EditorAiIDPhotoBeautyUIController.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a(BeautyEntry beautyEntry, LinkedHashMap linkedHashMap);
    }

    /* compiled from: EditorAiIDPhotoBeautyUIController.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2721a;

        static {
            int[] iArr = new int[BeautyEntry.BeautyState.values().length];
            try {
                iArr[BeautyEntry.BeautyState.ENABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BeautyEntry.BeautyState.DISABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2721a = iArr;
        }
    }

    /* compiled from: EditorAiIDPhotoBeautyUIController.kt */
    /* loaded from: classes10.dex */
    public static final class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ cc6 f2722a;

        public c(cc6 cc6) {
            this.f2722a = cc6;
        }

        @Override // java.lang.Runnable
        public final void run() {
            cc6 cc6 = this.f2722a;
            cc6.i.removeView(cc6.W);
        }
    }

    /* compiled from: EditorAiIDPhotoBeautyUIController.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ cc6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(cc6 cc6) {
            super(0);
            this.this$0 = cc6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.c.getResources().getInteger(R$integer.picture3d_rule_scroller_view_adjust_min_precise_graduation_value_four));
        }
    }

    /* compiled from: EditorAiIDPhotoBeautyUIController.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ cc6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(cc6 cc6) {
            super(0);
            this.this$0 = cc6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.c.getResources().getInteger(R$integer.picture3d_rule_scroller_view_adjust_min_precise_graduation_value_two));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cc6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        n4a n4a;
        Intrinsics.checkNotNullParameter(q8h, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
        Intrinsics.checkNotNullParameter(zd6, "state");
        if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
            n4a = new q8j();
        } else {
            n4a = new g5j();
        }
        this.V = n4a;
        this.X = new Handler();
        this.Y = new c(this);
        this.b0 = LazyKt.lazy(new e(this));
        this.c0 = LazyKt.lazy(new d(this));
        this.b = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.toolbar_layout), Integer.valueOf(R$id.menu_item_list), Integer.valueOf(R$id.scroller_view)});
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:101:0x0060 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v21, resolved type: java.lang.Integer */
    /* JADX DEBUG: Multi-variable search result rejected for r11v28, resolved type: java.lang.Integer */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00c2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A0(int r17, com.oplus.aiunit.vision.sl6 r18) {
        /*
        // Method dump skipped, instructions count: 557
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cc6.A0(int, com.oplus.aiunit.vision.sl6):void");
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final void B(int i, boolean z) {
        if (z && this.S != i) {
            BeautyEntry beautyEntry = this.A;
            if (beautyEntry != null) {
                EditorAiIDPhotoBeautyUIController$initAdapter$1 editorAiIDPhotoBeautyUIController$initAdapter$1 = null;
                kg8.e("EditorBeautyUIController", "updateAdjustStateWithRuleScroller currentEntry:" + this.A + " progress:" + i, null);
                beautyEntry.j = i;
                boolean e2 = beautyEntry.e();
                ArrayList arrayList = this.F;
                int i2 = beautyEntry.f;
                sl6 sl6 = (sl6) arrayList.get(i2);
                if (sl6 != null) {
                    sl6.setTopTipsShow(e2);
                    sl6.setCenterText(String.valueOf(beautyEntry.j));
                    if (beautyEntry.i && !sl6.isSelected()) {
                        EditorAiIDPhotoBeautyUIController$initAdapter$1 editorAiIDPhotoBeautyUIController$initAdapter$12 = this.E;
                        if (editorAiIDPhotoBeautyUIController$initAdapter$12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mBeautyMenuDataAdapter");
                            editorAiIDPhotoBeautyUIController$initAdapter$12 = null;
                        }
                        editorAiIDPhotoBeautyUIController$initAdapter$12.L(i2);
                    }
                    int i3 = beautyEntry.j;
                    BeautyEntry beautyEntry2 = this.A;
                    if (beautyEntry2 != null && !beautyEntry2.i) {
                        int i4 = beautyEntry2.f;
                        if (i3 > 0 && beautyEntry2.m != BeautyEntry.BeautyState.ENABLE) {
                            E0(this.T, (sl6) arrayList.get(i4), beautyEntry2);
                        } else if (i3 <= 0 && beautyEntry2.m != BeautyEntry.BeautyState.DISABLE) {
                            E0(this.T, (sl6) arrayList.get(i4), beautyEntry2);
                        }
                    }
                    EditorAiIDPhotoBeautyUIController$initAdapter$1 editorAiIDPhotoBeautyUIController$initAdapter$13 = this.E;
                    if (editorAiIDPhotoBeautyUIController$initAdapter$13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mBeautyMenuDataAdapter");
                    } else {
                        editorAiIDPhotoBeautyUIController$initAdapter$1 = editorAiIDPhotoBeautyUIController$initAdapter$13;
                    }
                    editorAiIDPhotoBeautyUIController$initAdapter$1.Q(i2);
                }
                A0(i, sl6);
                a aVar = this.O;
                if (aVar != null) {
                    aVar.a(beautyEntry, this.C);
                }
            }
            this.S = i;
            int scrollerIndex = this.n.getScrollerIndex();
            if (scrollerIndex != this.P) {
                this.P = scrollerIndex;
                Context context = this.c;
                Intrinsics.checkNotNullExpressionValue(context, "mContext");
                VibratorUtils.e(context, VibratorUtils.EffectType.VIBRATE_TYPE_WEAKEST, true);
            }
        }
    }

    public final ArrayList B0() {
        ArrayList C0 = C0();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(C0, 10));
        Iterator it = C0.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((Number) next).intValue();
            arrayList.add(Integer.valueOf(i));
            i = i2;
        }
        return arrayList;
    }

    public final ArrayList C0() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.B.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            BeautyEntry beautyEntry = (BeautyEntry) entry.getValue();
            if (beautyEntry != null && !beautyEntry.i) {
                arrayList.add(Integer.valueOf(intValue));
            }
        }
        return arrayList;
    }

    public final void D0(boolean z) {
        if (!this.u) {
            if (z) {
                if (this.G == null) {
                    View inflate = this.e.inflate(R$layout.picture3d_editor_no_face_tip_layout, this.f, false);
                    Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.ui.SuitableSizeTextView");
                    this.G = (SuitableSizeTextView) inflate;
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                    Context context = this.c;
                    layoutParams.bottomMargin = context.getResources().getDimensionPixelSize(R$dimen.picture3d_no_face_tip_margin_bottom);
                    layoutParams.leftMargin = context.getResources().getDimensionPixelSize(R$dimen.picture3d_no_face_tip_margin_start);
                    layoutParams.rightMargin = context.getResources().getDimensionPixelSize(R$dimen.picture3d_no_face_tip_margin_end);
                    layoutParams.addRule(12);
                    layoutParams.addRule(14);
                    SuitableSizeTextView suitableSizeTextView = this.G;
                    Intrinsics.checkNotNull(suitableSizeTextView);
                    suitableSizeTextView.setLayoutParams(layoutParams);
                    SuitableSizeTextView suitableSizeTextView2 = this.G;
                    Intrinsics.checkNotNull(suitableSizeTextView2);
                    suitableSizeTextView2.setText(R$string.picture3d_editor_text_face_beauty_no_face_detected);
                }
                x(this.G, true, true);
                return;
            }
            SuitableSizeTextView suitableSizeTextView3 = this.G;
            if (suitableSizeTextView3 != null) {
                i0(suitableSizeTextView3, false);
            }
        }
    }

    public final void E0(int i, sl6 sl6, BeautyEntry beautyEntry) {
        zb6 zb6;
        String str;
        z40 z40;
        if (sl6 != null && beautyEntry != null) {
            boolean z = true;
            if (this.U != 1) {
                this.U = 2;
            }
            this.A = beautyEntry;
            this.T = i;
            EditorLinearListView editorLinearListView = this.o;
            n4a n4a = this.V;
            if (editorLinearListView != null) {
                if (n4a.b() != BeautyFeatureType.IPU || !B0().contains(Integer.valueOf(i))) {
                    this.o.setKeepFocusItemPosition(i);
                } else {
                    this.o.setKeepFocusItemPosition(-1);
                }
            }
            if (beautyEntry.m != BeautyEntry.BeautyState.ENABLE) {
                z = false;
            }
            BeautyFeatureType b2 = n4a.b();
            BeautyFeatureType beautyFeatureType = BeautyFeatureType.IPU;
            boolean z2 = beautyEntry.i;
            if (b2 != beautyFeatureType || z2) {
                if (Intrinsics.areEqual(this.H, beautyEntry) || i == this.a0) {
                    F0(z, sl6, i, beautyEntry);
                }
                this.a0 = i;
            } else if (this.U == 2) {
                zd6 zd6 = this.p;
                s9b s9b = null;
                if (zd6 instanceof zb6) {
                    zb6 = (zb6) zd6;
                } else {
                    zb6 = null;
                }
                if (zb6 != null) {
                    if (sl6.isDisableStyle()) {
                        str = beautyEntry.n;
                    } else {
                        str = "";
                    }
                    Intrinsics.checkNotNull(str);
                    Intrinsics.checkNotNullParameter(str, "type");
                    ljk ljk = zb6.g;
                    if (ljk instanceof z40) {
                        z40 = (z40) ljk;
                    } else {
                        z40 = null;
                    }
                    if (z40 != null) {
                        Intrinsics.checkNotNullParameter(str, "type");
                        p40 b0 = z40.b0();
                        if (b0 != null) {
                            s9b = b0.f;
                        }
                        if (s9b != null) {
                            Intrinsics.checkNotNullParameter(str, "<set-?>");
                            s9b.s = str;
                        }
                    }
                }
                F0(z, sl6, i, beautyEntry);
            }
            if (n4a.b() == beautyFeatureType && !z2 && !B0().contains(Integer.valueOf(this.a0))) {
                this.A = (BeautyEntry) this.B.get(Integer.valueOf(((sl6) this.F.get(this.a0)).getViewId()));
            }
            G0(i, sl6.getViewId());
            this.H = beautyEntry;
        }
    }

    public final void F0(boolean z, sl6 sl6, int i, BeautyEntry beautyEntry) {
        BeautyEntry beautyEntry2;
        int i2;
        int i3;
        sl6 sl62;
        sl6.setDisableStyle(z);
        if (sl6.isDisableStyle()) {
            sl6.setCenterText("");
        }
        BeautyEntry beautyEntry3 = this.A;
        LinkedHashMap linkedHashMap = this.B;
        ArrayList arrayList = this.F;
        EditorAiIDPhotoBeautyUIController$initAdapter$1 editorAiIDPhotoBeautyUIController$initAdapter$1 = null;
        if (beautyEntry3 != null) {
            if (this.E == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBeautyMenuDataAdapter");
            }
            if (this.n == null || beautyEntry == null) {
                StringBuilder sb = new StringBuilder("switchBeautyState: mBeautyMenuDataAdapter: ");
                EditorAiIDPhotoBeautyUIController$initAdapter$1 editorAiIDPhotoBeautyUIController$initAdapter$12 = this.E;
                if (editorAiIDPhotoBeautyUIController$initAdapter$12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBeautyMenuDataAdapter");
                    editorAiIDPhotoBeautyUIController$initAdapter$12 = null;
                }
                sb.append(editorAiIDPhotoBeautyUIController$initAdapter$12);
                sb.append(", mRuleScrollerView: ");
                sb.append(this.n);
                sb.append(", Entry: ");
                sb.append(beautyEntry);
                kg8.o("EditorBeautyUIController", sb.toString(), null);
            } else {
                BeautyEntry.BeautyState beautyState = beautyEntry.m;
                if (beautyState == null) {
                    i3 = -1;
                } else {
                    i3 = b.f2721a[beautyState.ordinal()];
                }
                boolean z2 = beautyEntry.i;
                if (i3 == 1) {
                    beautyEntry.m = BeautyEntry.BeautyState.DISABLE;
                    if (!z2) {
                        beautyEntry3.j = 0;
                        BeautyEntry beautyEntry4 = this.A;
                        if (beautyEntry4 != null) {
                            if (z2) {
                                kg8.o("EditorBeautyUIController", "updateAdjustmentDotUI currentEntry " + beautyEntry4, null);
                            } else {
                                for (BeautyEntry beautyEntry5 : linkedHashMap.values()) {
                                    if (beautyEntry5 != null) {
                                        boolean e2 = beautyEntry5.e();
                                        int i4 = beautyEntry5.f;
                                        sl6 sl63 = (sl6) arrayList.get(i4);
                                        if (!(sl63 == null || sl63.isTopTipsShow() == e2)) {
                                            sl63.setTopTipsShow(e2);
                                            EditorAiIDPhotoBeautyUIController$initAdapter$1 editorAiIDPhotoBeautyUIController$initAdapter$13 = this.E;
                                            if (editorAiIDPhotoBeautyUIController$initAdapter$13 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("mBeautyMenuDataAdapter");
                                                editorAiIDPhotoBeautyUIController$initAdapter$13 = null;
                                            }
                                            editorAiIDPhotoBeautyUIController$initAdapter$13.Q(i4);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (i3 == 2) {
                    beautyEntry.m = BeautyEntry.BeautyState.ENABLE;
                    if (!z2 && beautyEntry3.j == 0) {
                        beautyEntry3.j = beautyEntry3.d;
                        BeautyEntry beautyEntry6 = (BeautyEntry) linkedHashMap.get(Integer.valueOf(sl6.getViewId()));
                        if (beautyEntry6 != null) {
                            sl62 = (sl6) arrayList.get(beautyEntry6.f);
                        } else {
                            sl62 = null;
                        }
                        if (this.V.b() != BeautyFeatureType.IPU) {
                            if (sl62 != null) {
                                sl62.setCenterText(String.valueOf(beautyEntry3.j));
                            }
                            beautyEntry3.f();
                        } else if (sl62 != null) {
                            sl62.setCenterText("");
                        }
                    }
                }
            }
        }
        if (C0().contains(Integer.valueOf(sl6.getViewId()))) {
            Iterator it = C0().iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                if (!(intValue == sl6.getViewId() || (beautyEntry2 = (BeautyEntry) linkedHashMap.get(Integer.valueOf(intValue))) == null)) {
                    int i5 = beautyEntry2.f;
                    if (!((sl6) arrayList.get(i5)).isDisableStyle()) {
                        ((sl6) arrayList.get(i5)).setDisableStyle(!sl6.isDisableStyle());
                        BeautyEntry.BeautyState beautyState2 = beautyEntry.m;
                        if (beautyState2 == null) {
                            i2 = -1;
                        } else {
                            i2 = b.f2721a[beautyState2.ordinal()];
                        }
                        if (i2 == 1) {
                            beautyEntry2.m = BeautyEntry.BeautyState.DISABLE;
                        } else if (i2 == 2) {
                            beautyEntry2.m = BeautyEntry.BeautyState.ENABLE;
                        }
                        EditorAiIDPhotoBeautyUIController$initAdapter$1 editorAiIDPhotoBeautyUIController$initAdapter$14 = this.E;
                        if (editorAiIDPhotoBeautyUIController$initAdapter$14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mBeautyMenuDataAdapter");
                            editorAiIDPhotoBeautyUIController$initAdapter$14 = null;
                        }
                        editorAiIDPhotoBeautyUIController$initAdapter$14.Q(i5);
                    }
                }
            }
        }
        A0(beautyEntry.j, sl6);
        a aVar = this.O;
        if (aVar != null) {
            aVar.a(beautyEntry, this.C);
        }
        EditorAiIDPhotoBeautyUIController$initAdapter$1 editorAiIDPhotoBeautyUIController$initAdapter$15 = this.E;
        if (editorAiIDPhotoBeautyUIController$initAdapter$15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBeautyMenuDataAdapter");
        } else {
            editorAiIDPhotoBeautyUIController$initAdapter$1 = editorAiIDPhotoBeautyUIController$initAdapter$15;
        }
        editorAiIDPhotoBeautyUIController$initAdapter$1.Q(i);
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        SuitableSizeTextView suitableSizeTextView;
        super.G();
        i0(this.G, false);
        RelativeLayout relativeLayout = this.i;
        if (!(relativeLayout == null || (suitableSizeTextView = this.W) == null)) {
            relativeLayout.removeView(suitableSizeTextView);
        }
        this.X.removeCallbacks(this.Y);
    }

    public final void G0(int i, int i2) {
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        BeautyEntry beautyEntry = this.A;
        if (beautyEntry != null) {
            int i4 = beautyEntry.j;
            sl6 sl6 = (sl6) this.F.get(i);
            int startValue = this.n.getStartValue();
            int i5 = beautyEntry.b;
            if (startValue != i5) {
                this.n.setStartValue(i5);
                z = true;
            } else {
                z = false;
            }
            int endValue = this.n.getEndValue();
            int i6 = beautyEntry.c;
            if (endValue != i6) {
                this.n.setEndValue(i6);
                z = true;
            }
            if (beautyEntry.d == 0) {
                i3 = ((Number) this.c0.getValue()).intValue();
            } else {
                i3 = ((Number) this.b0.getValue()).intValue();
            }
            RuleScrollerView ruleScrollerView = this.n;
            if (ruleScrollerView == null || ruleScrollerView.getMinPrecise() != i3) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                this.n.setMinPrecise(i3);
                z = true;
            }
            if (this.n.getCurrentValue() != i4) {
                z = true;
            }
            this.n.setCurrentValue(i4);
            this.n.p();
            BeautyEntry beautyEntry2 = (BeautyEntry) this.B.get(Integer.valueOf(i2));
            if (beautyEntry2 == null || !(!beautyEntry2.i)) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!z3) {
                this.n.setEnabled(!sl6.isDisableStyle());
                if (this.n.getVisibility() != 0) {
                    this.n.setVisibility(0);
                }
            } else if (this.V.b() != BeautyFeatureType.IPU) {
                this.n.setEnabled(true);
                if (z && !sl6.isDisableStyle()) {
                    this.n.r();
                }
            } else if (!B0().contains(Integer.valueOf(this.a0))) {
                this.n.setVisibility(0);
                this.n.setEnabled(true);
            } else {
                if (this.n.getVisibility() != 4) {
                    this.n.setVisibility(4);
                }
                this.n.clearAnimation();
                this.n.setEnabled(false);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int P() {
        return 100;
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
    public final int U(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_adjust_old_toolbar_landscape;
        }
        return R$layout.picture3d_editor_adjust_old_toolbar;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.d
    public final void a0(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.Q) {
            if (this.V.b() == BeautyFeatureType.IPU && B0().contains(Integer.valueOf(i))) {
                this.a0 = i;
            }
            BeautyEntry beautyEntry = (BeautyEntry) this.B.get(Integer.valueOf(view.getId()));
            this.A = beautyEntry;
            if (beautyEntry != null && this.H != beautyEntry) {
                this.U = 1;
                view.performClick();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        yb6 yb6;
        boolean z;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        zd6 zd6 = this.p;
        if (zd6 instanceof yb6) {
            yb6 = (yb6) zd6;
        } else {
            yb6 = null;
        }
        if (yb6 != null) {
            yb6.T();
        }
        boolean z2 = false;
        if (C0().size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            z0();
        }
        int i2 = kw6.i(pd6.f8441a);
        if (i2 != this.z) {
            z2 = true;
        }
        this.z = i2;
        if (z2) {
            super.b0(baseActivity, i, pd6);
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
        boolean z;
        boolean z2;
        BeautyEntry beautyEntry;
        BeautyEntry.BeautyType beautyType;
        EditorLinearListView editorLinearListView = (EditorLinearListView) this.g.findViewById(R$id.menu_item_list);
        this.o = editorLinearListView;
        if (editorLinearListView != null) {
            editorLinearListView.setHorizontalFlingFriction(EditorLinearListView.E);
        }
        n4a n4a = this.V;
        BeautyFeatureType b2 = n4a.b();
        BeautyFeatureType beautyFeatureType = BeautyFeatureType.LOCAL;
        LinkedHashMap linkedHashMap = this.B;
        ArrayList arrayList = this.F;
        EditorAiIDPhotoBeautyUIController$initAdapter$1 editorAiIDPhotoBeautyUIController$initAdapter$1 = null;
        Context context = this.c;
        if (b2 == beautyFeatureType) {
            arrayList.clear();
            int i = R$array.picture3d_editor_aiidphoto_array_beauty_state_id_array;
            arrayList.addAll(kw6.o(context, i, R$array.picture3d_editor_aiidphoto_array_beauty_state_icon_array, R$array.picture3d_editor_aiidphoto_array_beauty_state_text_array));
            int[] b3 = ResourceUtils.b(i, context);
            if (b3.length == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                kg8.K("EditorBeautyUIController", "initializeConfig, ids is empty!", null);
            } else {
                int length = b3.length;
                BeautyEntry beautyEntry2 = null;
                int i2 = 0;
                while (i2 < length) {
                    int i3 = b3[i2];
                    int i4 = R$id.picture3d_editor_id_beauty_one_key_beauty;
                    if (i3 == i4) {
                        beautyType = BeautyEntry.BeautyType.ONE_KEY_BEAUTY;
                        beautyEntry = new BeautyEntry(beautyType, 0, 100, 50, 0, 100.0f);
                    } else if (i3 == R$id.picture3d_editor_id_beauty_whitening) {
                        beautyType = BeautyEntry.BeautyType.SKIN_BRIGHT;
                        beautyEntry = new BeautyEntry(beautyType, 0, 100, 50, 0, 10.0f);
                    } else if (i3 == R$id.picture3d_editor_id_beauty_dermabrasion) {
                        beautyType = BeautyEntry.BeautyType.SKIN_SOFTEN;
                        beautyEntry = new BeautyEntry(beautyType, 0, 100, 50, 0, 65.0f);
                    } else if (i3 == R$id.picture3d_editor_id_beauty_eliminate_acne) {
                        beautyType = BeautyEntry.BeautyType.DEBLEMISH;
                        beautyEntry = new BeautyEntry(beautyType, 0, 100, 50, 0, 80.0f);
                    } else if (i3 == R$id.picture3d_editor_id_beauty_face_lift) {
                        beautyType = BeautyEntry.BeautyType.SLENDER_FACE;
                        beautyEntry = new BeautyEntry(beautyType, 0, 100, 50, 0, 45.0f);
                    } else if (i3 == R$id.picture3d_editor_id_beauty_enlarge_eyes) {
                        beautyType = BeautyEntry.BeautyType.ENLARGEMENT_EYE;
                        beautyEntry = new BeautyEntry(beautyType, 0, 100, 50, 0, 60.0f);
                    } else if (i3 == R$id.picture3d_editor_id_beauty_brighten_eyes) {
                        beautyType = BeautyEntry.BeautyType.EYE_BRIGHT;
                        beautyEntry = new BeautyEntry(beautyType, 0, 100, 50, 0, 80.0f);
                    } else if (i3 == R$id.picture3d_editor_id_beauty_eliminate_under_eye_bags) {
                        beautyType = BeautyEntry.BeautyType.DEPOUCH;
                        beautyEntry = new BeautyEntry(beautyType, 0, 100, 50, 0, 88.0f);
                    } else if (i3 == R$id.picture3d_editor_id_beauty_whiten_teeth) {
                        beautyType = BeautyEntry.BeautyType.TEETH_WHITE;
                        beautyEntry = new BeautyEntry(beautyType, 0, 100, 50, 0, 100.0f);
                    } else {
                        beautyEntry = beautyEntry2;
                        beautyType = null;
                    }
                    if (beautyType != null) {
                        linkedHashMap.put(Integer.valueOf(i3), beautyEntry);
                        if (beautyEntry != null) {
                            this.R.put(beautyEntry, 0);
                        }
                    }
                    this.A = (BeautyEntry) linkedHashMap.get(Integer.valueOf(i4));
                    i2++;
                    beautyEntry2 = beautyEntry;
                }
            }
        }
        EditorAiIDPhotoBeautyUIController$initAdapter$1 editorAiIDPhotoBeautyUIController$initAdapter$12 = new EditorAiIDPhotoBeautyUIController$initAdapter$1(this, context, arrayList);
        this.E = editorAiIDPhotoBeautyUIController$initAdapter$12;
        editorAiIDPhotoBeautyUIController$initAdapter$12.f = new dc6(this);
        editorAiIDPhotoBeautyUIController$initAdapter$12.m = true;
        editorAiIDPhotoBeautyUIController$initAdapter$12.l = false;
        EditorLinearListView editorLinearListView2 = this.o;
        if (editorLinearListView2 != null) {
            editorLinearListView2.setDisplayInCenter(true);
        }
        EditorLinearListView editorLinearListView3 = this.o;
        if (editorLinearListView3 != null) {
            EditorAiIDPhotoBeautyUIController$initAdapter$1 editorAiIDPhotoBeautyUIController$initAdapter$13 = this.E;
            if (editorAiIDPhotoBeautyUIController$initAdapter$13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBeautyMenuDataAdapter");
                editorAiIDPhotoBeautyUIController$initAdapter$13 = null;
            }
            editorLinearListView3.setAdapter(editorAiIDPhotoBeautyUIController$initAdapter$13);
        }
        if (C0().size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            z0();
        }
        RuleScrollerView ruleScrollerView = (RuleScrollerView) this.g.findViewById(R$id.scroller_view);
        this.n = ruleScrollerView;
        ruleScrollerView.setOnSelectValueChangeListener(this);
        if (n4a.d()) {
            this.n.setVisibility(4);
        }
        EditorLinearListView editorLinearListView4 = this.o;
        if (editorLinearListView4 != null) {
            editorLinearListView4.setOnAdsorptionChangeListener(this);
        }
        EditorLinearListView editorLinearListView5 = this.o;
        if (editorLinearListView5 != null) {
            editorLinearListView5.setOnCenterViewChangedListener(this);
        }
        BeautyEntry beautyEntry3 = this.A;
        this.H = beautyEntry3;
        if (beautyEntry3 != null) {
            beautyEntry3.m = BeautyEntry.BeautyState.DISABLE;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            BeautyEntry beautyEntry4 = (BeautyEntry) entry.getValue();
            if (beautyEntry4 != null && !beautyEntry4.i) {
                if (n4a.b() == BeautyFeatureType.IPU) {
                    this.o.C.add(Integer.valueOf(beautyEntry4.f));
                }
                BeautyEntry beautyEntry5 = (BeautyEntry) linkedHashMap.get(Integer.valueOf(intValue));
                if (beautyEntry5 != null) {
                    beautyEntry4.m = BeautyEntry.BeautyState.DISABLE;
                    ((sl6) arrayList.get(beautyEntry5.f)).setDisableStyle(true);
                }
            }
        }
        this.T = 0;
        EditorAiIDPhotoBeautyUIController$initAdapter$1 editorAiIDPhotoBeautyUIController$initAdapter$14 = this.E;
        if (editorAiIDPhotoBeautyUIController$initAdapter$14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBeautyMenuDataAdapter");
        } else {
            editorAiIDPhotoBeautyUIController$initAdapter$1 = editorAiIDPhotoBeautyUIController$initAdapter$14;
        }
        editorAiIDPhotoBeautyUIController$initAdapter$1.L(this.T);
        EditorLinearListView editorLinearListView6 = this.o;
        if (editorLinearListView6 != null) {
            editorLinearListView6.setKeepFocusItemPosition(this.T);
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.RuleScrollerView.a
    public final boolean f() {
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000d, code lost:
        if (r2.p == true) goto L_0x0011;
     */
    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.e
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void w(int r2, int r3, android.view.View r4) {
        /*
            r1 = this;
            java.lang.String r2 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView r2 = r1.o
            if (r2 == 0) goto L_0x0010
            boolean r2 = r2.p
            r0 = 1
            if (r2 != r0) goto L_0x0010
            goto L_0x0011
        L_0x0010:
            r0 = 0
        L_0x0011:
            if (r0 != 0) goto L_0x0014
            return
        L_0x0014:
            com.oplus.aiunit.vision.ac6 r2 = new com.oplus.aiunit.vision.ac6
            r2.<init>(r1, r4, r3)
            r1.g0(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cc6.w(int, int, android.view.View):void");
    }

    public final void z0() {
        EditorLinearListView editorLinearListView;
        EditorLinearListView editorLinearListView2;
        DividerItemDecoration dividerItemDecoration = this.Z;
        if (!(dividerItemDecoration == null || (editorLinearListView2 = this.o) == null)) {
            editorLinearListView2.removeItemDecoration(dividerItemDecoration);
        }
        EditorAiIDPhotoBeautyUIController$initAdapter$1 editorAiIDPhotoBeautyUIController$initAdapter$1 = this.E;
        DividerItemDecoration dividerItemDecoration2 = null;
        if (editorAiIDPhotoBeautyUIController$initAdapter$1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBeautyMenuDataAdapter");
            editorAiIDPhotoBeautyUIController$initAdapter$1 = null;
        }
        boolean z = true;
        if (editorAiIDPhotoBeautyUIController$initAdapter$1.n != 1) {
            z = false;
        }
        int intValue = ((Number) CollectionsKt.last((List<? extends Object>) B0())).intValue();
        int i = R$drawable.beauty_item_diver_port;
        Context context = this.c;
        Drawable drawable = ContextCompat.getDrawable(context, i);
        if (z) {
            drawable = ContextCompat.getDrawable(context, R$drawable.beauty_item_diver_land);
        }
        if (drawable != null) {
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            dividerItemDecoration2 = new DividerItemDecoration(intValue, this.o.getItemSpacing(), context, drawable);
        }
        this.Z = dividerItemDecoration2;
        if (dividerItemDecoration2 != null && (editorLinearListView = this.o) != null) {
            editorLinearListView.addItemDecoration(dividerItemDecoration2);
        }
    }
}
