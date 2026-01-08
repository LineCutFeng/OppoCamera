package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.util.ext.DrawType;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: AlbumSetViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nAlbumSetViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetViewDataBinding.kt\ncom/oplus/gallery/business_lib/ui/view/AlbumSetViewDataBinding\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,327:1\n1#2:328\n304#3,2:329\n*S KotlinDebug\n*F\n+ 1 AlbumSetViewDataBinding.kt\ncom/oplus/gallery/business_lib/ui/view/AlbumSetViewDataBinding\n*L\n264#1:329,2\n*E\n"})
/* loaded from: classes8.dex */
public class lm0 extends ch0<AlbumViewData> {
    public static final /* synthetic */ int q = 0;
    public final boolean g;
    public final Function0<Boolean> h;
    public final Function0<Boolean> i;
    public final int j;
    public final Drawable k;
    public SlotView l;
    public TextView m;
    public TextView n;
    public View o;
    public final Lazy p;

    /* compiled from: AlbumSetViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<TextView> {
        final /* synthetic */ Context $context;
        final /* synthetic */ lm0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, lm0 lm0) {
            super(0);
            this.$context = context;
            this.this$0 = lm0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            TextView textView = new TextView(this.$context);
            lm0 lm0 = this.this$0;
            textView.setTextColor(-65536);
            textView.setTextSize(30.0f);
            int i = lm0.q;
            View i2 = lm0.i();
            ViewGroup viewGroup = i2 instanceof ViewGroup ? (ViewGroup) i2 : null;
            if (viewGroup != null) {
                viewGroup.addView(textView);
            }
            return textView;
        }
    }

    /* compiled from: AlbumSetViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setChecked] Parent view is null";
        }
    }

    public /* synthetic */ lm0(Context context, boolean z, ina ina, Function0 function0, Function0 function02, int i, int i2) {
        this(context, (i2 & 2) != 0 ? true : z, ina, function0, function02, (i2 & 32) != 0 ? 0 : i);
    }

    public Drawable A() {
        return this.k;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:106:0x021a, code lost:
        if (r0 == false) goto L_0x021c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x021c, code lost:
        if (r1 == false) goto L_0x021e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x021e, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x021f, code lost:
        r2.setMaskVisible(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0222, code lost:
        return;
     */
    /* renamed from: B */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder<com.oplus.gallery.basebiz.uikit.AlbumViewData> r20, int r21, com.oplus.gallery.basebiz.uikit.AlbumViewData r22) {
        /*
        // Method dump skipped, instructions count: 547
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lm0.e(com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder, int, com.oplus.gallery.basebiz.uikit.AlbumViewData):void");
    }

    public void C(AlbumViewData albumViewData) {
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
    }

    @Override // com.oplus.aiunit.vision.bob
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public View j(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.base_albumset_item, viewGroup, false);
        this.o = inflate.findViewById(R$id.content_container);
        this.l = (SlotView) inflate.findViewById(R$id.base_album_set_item);
        this.m = (TextView) inflate.findViewById(R$id.albumset_title);
        this.n = (TextView) inflate.findViewById(R$id.albumset_detail);
        t(null);
        bt7.a(null, inflate, new COUIPressFeedbackHelper(this.l, 0));
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    @Override // com.oplus.aiunit.vision.bob
    public final void m(boolean z, boolean z2) {
        ViewParent viewParent;
        View view;
        SlotView slotView;
        SlotView slotView2 = this.l;
        if (slotView2 != null) {
            slotView2.setChecked(z);
        }
        SlotView slotView3 = this.l;
        Unit unit = null;
        if (slotView3 != null) {
            viewParent = slotView3.getParent();
        } else {
            viewParent = null;
        }
        if (viewParent instanceof View) {
            view = (View) viewParent;
        } else {
            view = null;
        }
        if (view != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new msl(this.m, !(this instanceof i46), this.n, true, z, rmn.b(h()), view, null), 3, null);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.c("AlbumSetViewDataBinding", 3, b.INSTANCE);
        }
        if (!z2 && (slotView = this.l) != null) {
            slotView.jumpDrawablesToCurrentState();
        }
    }

    @Override // com.oplus.aiunit.vision.ch0
    public final void t(Drawable drawable) {
        SlotView slotView = this.l;
        if (slotView != null) {
            if (drawable == null) {
                drawable = A();
            }
            if (drawable != null) {
                slotView.setImageDrawable(drawable);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ch0
    public final void u(uln uln) {
        AlbumViewData albumViewData;
        CharSequence text;
        TextView textView;
        int i;
        CharSequence charSequence = null;
        if (uln instanceof AlbumViewData) {
            albumViewData = (AlbumViewData) uln;
        } else {
            albumViewData = null;
        }
        if (albumViewData != null) {
            TextView textView2 = this.n;
            if (textView2 != null) {
                AlbumViewData albumViewData2 = (AlbumViewData) uln;
                if (!a65.i(albumViewData2, albumViewData2)) {
                    i = 8;
                } else {
                    i = 0;
                }
                textView2.setVisibility(i);
            }
            String y = y(albumViewData);
            TextView textView3 = this.n;
            if (textView3 != null && (text = textView3.getText()) != null) {
                Intrinsics.checkNotNull(text);
                if (!Intrinsics.areEqual(text, y)) {
                    charSequence = text;
                }
                if (charSequence != null && (textView = this.n) != null) {
                    textView.setText(y);
                }
            }
        }
    }

    /* renamed from: v */
    public bob<AlbumViewData> c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new lm0(context, this.g, this.f, this.h, this.i, this.j);
    }

    public final k99 w(Drawable drawable, int i, int i2, int i3) {
        ina ina;
        float f;
        int i4;
        StyleData style;
        StyleData style2;
        int i5;
        ina ina2;
        Drawable[] drawableArr;
        h6j h6j;
        float f2;
        Drawable drawable2;
        float f3;
        StyleData style3;
        StyleData styleData$default;
        StyleData style4;
        int i6 = i;
        Intrinsics.checkNotNullParameter(drawable, "coverDrawable");
        Drawable[][] drawableArr2 = new Drawable[i6];
        int i7 = 0;
        while (true) {
            int i8 = 2;
            float f4 = 0.0f;
            ina = this.f;
            if (i7 >= i6) {
                break;
            }
            Drawable[] drawableArr3 = new Drawable[i2];
            int i9 = 0;
            while (i9 < i2) {
                if ((i6 * i7) + i9 == i3) {
                    if (ina == null || (style4 = ina.getStyle(StyleType.TYPE_GRID_ITEM_MASK_THUMB_STYLE)) == null) {
                        drawable2 = null;
                    } else {
                        drawable2 = StyleData.getDrawable$default(style4, StyleData.KEY_THUMB_BACKGROUND, null, i8, null);
                    }
                    if (ina == null || (style3 = ina.getStyle(StyleType.TYPE_GRID_THUMB_STYLE)) == null || (styleData$default = StyleData.getStyleData$default(style3, StyleData.KEY_SUB_STYLE, null, i8, null)) == null) {
                        f3 = f4;
                    } else {
                        f3 = StyleData.getFloat$default(styleData$default, StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, f4, i8, null);
                    }
                    i5 = i9;
                    drawableArr = drawableArr3;
                    ina2 = ina;
                    f2 = f4;
                    h6j = e93.e(drawable, drawable2, 0.0f, f3, 0.0f, 0, DrawType.CENTER, 26);
                } else {
                    i5 = i9;
                    drawableArr = drawableArr3;
                    ina2 = ina;
                    f2 = f4;
                    h6j = null;
                }
                drawableArr[i5] = h6j;
                i9 = i5 + 1;
                f4 = f2;
                drawableArr3 = drawableArr;
                ina = ina2;
                i8 = 2;
                i6 = i;
            }
            drawableArr2[i7] = drawableArr3;
            i7++;
            i6 = i;
        }
        float f5 = 0.0f;
        if (ina == null || (style2 = ina.getStyle(StyleType.TYPE_GRID_THUMB_STYLE)) == null) {
            i4 = 2;
            f = 0.0f;
        } else {
            i4 = 2;
            f = StyleData.getFloat$default(style2, StyleData.KEY_THUMB_LAYOUT_PADDING_BORDER, 0.0f, 2, null);
        }
        if (!(ina == null || (style = ina.getStyle(StyleType.TYPE_GRID_THUMB_STYLE)) == null)) {
            f5 = StyleData.getFloat$default(style, StyleData.KEY_THUMB_LAYOUT_GAP_BETWEEN_CHILD, 0.0f, i4, null);
        }
        return new k99(drawableArr2, null, f, f5, 0.0f, 0.0f, 0);
    }

    public String x() {
        String string = this.f4837a.getResources().getString(R$string.base_back_title_with_no_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public String y(AlbumViewData albumViewData) {
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        if (a65.i(albumViewData, albumViewData)) {
            return xxb.b(Integer.valueOf(albumViewData.getTotalCount()));
        }
        return "";
    }

    public final Pair<Integer, Integer> z() {
        int i;
        int i2 = 2;
        ina ina = this.f;
        if (ina != null) {
            StyleType styleType = StyleType.TYPE_GRID_THUMB_STYLE;
            int i3 = ina.getStyle(styleType).getInt("thumb.layout.rowCount", 2);
            i = ina.getStyle(styleType).getInt("thumb.layout.rowCount", 2);
            i2 = i3;
        } else {
            i = 2;
        }
        return new Pair<>(Integer.valueOf(i2), Integer.valueOf(i));
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lm0(Context context, boolean z, ina ina, Function0<Boolean> function0, Function0<Boolean> function02, int i) {
        super(context, ina);
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "isMaskVisibleGet");
        Intrinsics.checkNotNullParameter(function02, "checkboxAnimEnableGet");
        this.g = z;
        this.h = function0;
        this.i = function02;
        this.j = i;
        Drawable drawable = null;
        if (ina != null) {
            ggl ggl = new ggl(ina.getStyle(StyleType.TYPE_RECT_THUMB_STYLE));
            int i3 = R$color.base_placeholder_color;
            Context context2 = this.f4837a;
            if (i != 0) {
                i2 = ContextCompat.getColor(context2, i);
            } else {
                i2 = ContextCompat.getColor(context2, i3);
            }
            drawable = ggl.d(ggl, new ColorDrawable(i2), null, 6);
        }
        this.k = drawable;
        this.p = LazyKt.lazy(new a(context, this));
    }
}
