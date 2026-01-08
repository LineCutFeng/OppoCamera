package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import com.oplus.aiunit.vision.w2n;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: EditorUIConfig.kt */
/* loaded from: classes8.dex */
public final class kw6 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f6492a = LazyKt.lazy(l.INSTANCE);
    public static final Lazy b = LazyKt.lazy(j.INSTANCE);
    public static final Lazy c = LazyKt.lazy(k.INSTANCE);
    public static final Lazy d = LazyKt.lazy(d.INSTANCE);
    public static final Lazy e = LazyKt.lazy(w.INSTANCE);
    public static final Lazy f = LazyKt.lazy(e.INSTANCE);
    public static final Lazy g = LazyKt.lazy(z.INSTANCE);
    public static final Lazy h = LazyKt.lazy(a0.INSTANCE);
    public static final Lazy i = LazyKt.lazy(x.INSTANCE);
    public static final Lazy j = LazyKt.lazy(y.INSTANCE);
    public static final Lazy k = LazyKt.lazy(u.INSTANCE);
    public static final Lazy l = LazyKt.lazy(v.INSTANCE);
    public static final Lazy m = LazyKt.lazy(f.INSTANCE);
    public static final Lazy n = LazyKt.lazy(h.INSTANCE);
    public static final Lazy o = LazyKt.lazy(g.INSTANCE);
    public static final Lazy p = LazyKt.lazy(m.INSTANCE);
    public static final Lazy q = LazyKt.lazy(n.INSTANCE);
    public static final Lazy r = LazyKt.lazy(i.INSTANCE);
    public static final Lazy s = LazyKt.lazy(o.INSTANCE);
    public static final Lazy t = LazyKt.lazy(p.INSTANCE);
    public static final Lazy u = LazyKt.lazy(r.INSTANCE);
    public static final Lazy v = LazyKt.lazy(q.INSTANCE);
    public static final Lazy w = LazyKt.lazy(s.INSTANCE);
    public static final Lazy x = LazyKt.lazy(t.INSTANCE);

    /* compiled from: EditorUIConfig.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes8.dex */
    public static final class a extends Enum<a> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a T0 = new a("T0", 0);
        public static final a T1 = new a("T1", 1);
        public static final a T2 = new a("T2", 2);

        private static final /* synthetic */ a[] $values() {
            return new a[]{T0, T1, T2};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class a0 extends Lambda implements Function0<Integer> {
        public static final a0 INSTANCE = new a0();

        public a0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.business_lib_grid_window_width_divided_by8));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public int f6493a;
        public int b;
        public int c;
        public int d;
        public int e;

        public b() {
            this(0);
        }

        public final void a(int i, int i2, int i3, int i4, int i5, int i6) {
            int i7 = i2 * 2;
            w2n.a a2 = w2n.a((float) i, (float) i7, (float) i6, RangesKt.rangeTo((float) i4, (float) i5));
            int i8 = a2.b;
            if (i8 > 1) {
                i3 = i8;
            }
            if (i3 <= 1) {
                kg8.o("EditorUIConfig", "resetStickerGridViewConfig column num must > 1", null);
                return;
            }
            int i9 = a2.f11537a;
            int i10 = (int) (((((float) ((i - i7) - (i3 * i9))) * 1.0f) / ((float) (i3 - 1))) + 0.5f);
            this.f6493a = (i - (((i9 + i10) * i3) - i10)) / 2;
            this.b = i3;
            this.c = i9;
            this.d = i10;
            this.e = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f6493a == bVar.f6493a && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d && this.e == bVar.e) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.e) + l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f6493a) * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ListUIConfig(margin=");
            sb.append(this.f6493a);
            sb.append(", column=");
            sb.append(this.b);
            sb.append(", itemWidth=");
            sb.append(this.c);
            sb.append(", verticalSpacing=");
            sb.append(this.d);
            sb.append(", horizontalSpacing=");
            return kj1.a(sb, this.e, ')');
        }

        public b(int i) {
            this.f6493a = 0;
            this.b = 0;
            this.c = 0;
            this.d = 0;
            this.e = 0;
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6494a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.T0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.T1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.T2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f6494a = iArr;
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelOffset(R$dimen.business_lib_editor_menu_default_margin_bottom));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.business_lib_grid_window_default_padding));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Integer> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.business_lib_grid_window_window_gap));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<Integer> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.business_lib_grid_window_no_padding_height));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<Integer> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.business_lib_landscape_toolbar_margin));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<Integer> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.business_lib_editor_title_bar_height_default_window_old));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<Integer> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelOffset(R$dimen.business_lib_editor_menu_gap));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<Integer> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelOffset(R$dimen.business_lib_editor_menu_need_padding_width));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<Integer> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelOffset(R$dimen.business_lib_editor_menu_padding));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<Integer> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.business_lib_editor_safe_edge_width_default_landscape));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<Integer> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.business_lib_editor_safe_edge_width_table_landscape));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<Integer> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.business_lib_editor_title_bar_height_default_window));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<Integer> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.business_lib_editor_title_bar_land_height_default_window));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<Integer> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.business_lib_editor_title_bar_land_height_micro_window));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<Integer> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.business_lib_editor_title_bar_height_micro_window));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function0<Integer> {
        public static final s INSTANCE = new s();

        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.base_editor_menu_item_icon_padding));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function0<Integer> {
        public static final t INSTANCE = new t();

        public t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.base_timeline_title_region_padding_top));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class u extends Lambda implements Function0<Integer> {
        public static final u INSTANCE = new u();

        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.business_lib_grid_window_height_divided_by8));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class v extends Lambda implements Function0<Integer> {
        public static final v INSTANCE = new v();

        public v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.business_lib_grid_window_height_divided_by12));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class w extends Lambda implements Function0<Integer> {
        public static final w INSTANCE = new w();

        public w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.business_lib_memories_editor_photo_image_item_width));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class x extends Lambda implements Function0<Integer> {
        public static final x INSTANCE = new x();

        public x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.business_lib_grid_window_height_divided_by12));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class y extends Lambda implements Function0<Integer> {
        public static final y INSTANCE = new y();

        public y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.business_lib_grid_window_height_divided_by8));
        }
    }

    /* compiled from: EditorUIConfig.kt */
    /* loaded from: classes8.dex */
    public static final class z extends Lambda implements Function0<Integer> {
        public static final z INSTANCE = new z();

        public z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.business_lib_grid_window_width_divided_by12));
        }
    }

    static {
        new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);
        new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
    }

    public static Pair a(zda zda, View view, View view2, View view3, WindowSizeForm windowSizeForm) {
        int i2;
        Intrinsics.checkNotNullParameter(zda, "naviBarController");
        Intrinsics.checkNotNullParameter(view, "leftEdge");
        Intrinsics.checkNotNullParameter(view2, "rightEdge");
        Intrinsics.checkNotNullParameter(windowSizeForm, "sizeForm");
        if (windowSizeForm == WindowSizeForm.STANDARD_LANDSCAPE || windowSizeForm == WindowSizeForm.STANDARD_PORTRAIT_MIDDLE) {
            i2 = ((Number) p.getValue()).intValue();
        } else {
            i2 = ((Number) q.getValue()).intValue();
        }
        int max = Math.max(i2, zda.O0(false));
        int max2 = Math.max(i2, zda.k1(false));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = max;
        view.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        layoutParams2.width = max2;
        view2.setLayoutParams(layoutParams2);
        if (view3 != null) {
            ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
            layoutParams3.width = max2;
            view3.setLayoutParams(layoutParams3);
        }
        return new Pair(Integer.valueOf(max), Integer.valueOf(max2));
    }

    public static final boolean b(int i2, List list, int i3, int i4, int i5, int i6) {
        boolean z2;
        int i7 = i2 - i3;
        int i8 = i4 + i6;
        int i9 = i7 / i8;
        int i10 = i7 - (i8 * i9);
        if (i9 > 0 && i9 < i5) {
            int intValue = ((Number) list.get(0)).intValue();
            if (i10 > ((Number) list.get(1)).intValue() || intValue > i10) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                return true;
            }
        }
        if (i9 != i5 || i10 > i3) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final int c(float f2, int i2) {
        return RangesKt.coerceAtMost(255, RangesKt.coerceAtLeast(0, (int) ((((float) (255 - i2)) * f2) + ((float) i2))));
    }

    @JvmStatic
    public static final int d(float f2, int i2) {
        return Color.argb(c(f2, Color.alpha(i2)), RangesKt.coerceAtMost(255, Color.red(i2)), RangesKt.coerceAtMost(255, Color.green(i2)), RangesKt.coerceAtMost(255, Color.blue(i2)));
    }

    public static int e() {
        return ((Number) f.getValue()).intValue();
    }

    public static int f() {
        return ((Number) m.getValue()).intValue();
    }

    public static int g(int i2) {
        int i3;
        int i4;
        int e2 = e();
        if (i2 >= ((Number) g.getValue()).intValue()) {
            i3 = ((i2 - (e() * 2)) - f()) / 6;
            i4 = f() * 2;
        } else if (i2 < ((Number) h.getValue()).intValue()) {
            return e2;
        } else {
            i3 = ((i2 - (e() * 2)) - f()) / 8;
            i4 = f();
        }
        return e2 + i4 + i3;
    }

    public static int h() {
        return ((Number) n.getValue()).intValue();
    }

    @JvmStatic
    public static final int i(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return t(bVar) ? 1 : 0;
    }

    @JvmStatic
    public static final int j(a aVar) {
        int i2 = c.f6494a[aVar.ordinal()];
        if (i2 == 1) {
            return 4;
        }
        if (i2 == 2) {
            return 8;
        }
        if (i2 == 3) {
            return 12;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static int k(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (t(bVar)) {
            return ((Number) v.getValue()).intValue();
        }
        return ((Number) u.getValue()).intValue();
    }

    @JvmStatic
    public static final int l(int i2, boolean z2) {
        a aVar;
        int i3;
        int i4;
        if (i2 < 540) {
            aVar = a.T0;
        } else if (i2 < 840) {
            aVar = a.T1;
        } else {
            aVar = a.T2;
        }
        if (aVar != a.T0) {
            i3 = 48;
        } else {
            i3 = 0;
        }
        int i5 = c.f6494a[aVar.ordinal()];
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (!z2) {
                i4 = 6;
            }
            i4 = 8;
        } else {
            i4 = 4;
        }
        int j2 = j(aVar);
        return (int) ((((((float) (i2 - i3)) - (((float) 8) * ((float) (j2 - 1)))) / ((float) j2)) * ((float) i4)) + ((float) ((i4 - 1) * 8)));
    }

    public static int m() {
        return ((Number) k.getValue()).intValue();
    }

    @JvmStatic
    public static final int n(int i2) {
        a aVar;
        int i3;
        if (i2 < 600) {
            aVar = a.T0;
        } else if (i2 < 840) {
            aVar = a.T1;
        } else {
            aVar = a.T2;
        }
        int i4 = c.f6494a[aVar.ordinal()];
        if (i4 == 1) {
            i3 = 4;
        } else if (i4 == 2) {
            i3 = 6;
        } else if (i4 == 3) {
            i3 = 8;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        int j2 = j(aVar);
        return (int) ((((((float) (i2 - 48)) - (((float) 8) * ((float) (j2 - 1)))) / ((float) j2)) * ((float) i3)) + ((float) ((i3 - 1) * 8)));
    }

    @JvmStatic
    public static final ArrayList<sl6> o(Context context, int i2, int i3, int i4) {
        ArrayList<sl6> arrayList = new ArrayList<>();
        int[] b2 = ResourceUtils.b(i2, context);
        int[] b3 = ResourceUtils.b(i3, context);
        int[] b4 = ResourceUtils.b(i4, context);
        int min = Math.min(Math.min(b2.length, b3.length), b4.length);
        for (int i5 = 0; i5 < min; i5++) {
            arrayList.add(new sl6(b2[i5], true, true, false, b3[i5], null, b4[i5], -1, null, "", 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16760832, null));
        }
        return arrayList;
    }

    @JvmStatic
    public static final ArrayList<sl6> p(Context context, int i2, int i3, int i4, int i5) {
        int[] iArr;
        ArrayList<sl6> arrayList = new ArrayList<>();
        int[] b2 = ResourceUtils.b(i2, context);
        int[] b3 = ResourceUtils.b(i3, context);
        int[] b4 = ResourceUtils.b(i4, context);
        if (i5 != 0) {
            iArr = context.getResources().getIntArray(i5);
        } else {
            iArr = null;
        }
        int min = Math.min(Math.min(b2.length, b3.length), b4.length);
        int i6 = 0;
        for (int i7 = 0; i7 < min; i7++) {
            if (iArr != null) {
                i6 = iArr[i7];
            }
            arrayList.add(new sl6(b2[i7], true, false, false, b3[i7], null, b4[i7], i6, null, "", 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16760832, null));
        }
        return arrayList;
    }

    @JvmStatic
    public static final ArrayList q(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        Intrinsics.checkNotNullParameter(arrayList, "idArray");
        Intrinsics.checkNotNullParameter(arrayList2, "iconArray");
        Intrinsics.checkNotNullParameter(arrayList3, "textArray");
        ArrayList arrayList4 = new ArrayList();
        int min = Math.min(arrayList.size(), arrayList3.size());
        for (int i2 = 0; i2 < min; i2++) {
            arrayList4.add(new sl6(((Number) arrayList.get(i2)).intValue(), true, true, false, ((Number) arrayList2.get(i2)).intValue(), null, ((Number) arrayList3.get(i2)).intValue(), -1, null, "", 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16760832, null));
        }
        return arrayList4;
    }

    @JvmStatic
    public static final ArrayList<sl6> r(List<Integer> list, List<Integer> list2) {
        Intrinsics.checkNotNullParameter(list, "idArray");
        Intrinsics.checkNotNullParameter(list2, "textArray");
        ArrayList<sl6> arrayList = new ArrayList<>();
        int min = Math.min(list.size(), list2.size());
        for (int i2 = 0; i2 < min; i2++) {
            Integer num = list.get(i2);
            Intrinsics.checkNotNull(num);
            int intValue = num.intValue();
            Integer num2 = list2.get(i2);
            Intrinsics.checkNotNull(num2);
            arrayList.add(new sl6(intValue, true, true, false, 0, null, num2.intValue(), -1, null, "", 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16760832, null));
        }
        return arrayList;
    }

    @JvmStatic
    public static final ArrayList<tyl> s(Context context, int i2, int i3) {
        ArrayList<tyl> arrayList = new ArrayList<>();
        int[] b2 = ResourceUtils.b(i2, context);
        int[] b3 = ResourceUtils.b(i3, context);
        int min = Math.min(b2.length, b3.length);
        for (int i4 = 0; i4 < min; i4++) {
            arrayList.add(new tyl(b2[i4], true, true, false, 0, null, b3[i4], -1, null, 0, 512, null));
        }
        return arrayList;
    }

    @JvmStatic
    public static final boolean t(AppUiResponder.b bVar) {
        if (bVar == null) {
            return false;
        }
        WindowSizeForm.Companion.getClass();
        WindowSizeForm a2 = WindowSizeForm.a.a(bVar);
        if (a2 == WindowSizeForm.STANDARD_LANDSCAPE || a2 == WindowSizeForm.TABLET_LANDSCAPE) {
            return true;
        }
        return false;
    }
}
