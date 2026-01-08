package com.coloros.gallery3d.app.sidepane.ui;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.coloros.gallery3d.C1084R$drawable;
import com.coloros.gallery3d.C1085R$id;
import com.coloros.gallery3d.C1086R$layout;
import com.coloros.gallery3d.R;
import com.oplus.aiunit.vision.a65;
import com.oplus.aiunit.vision.bob;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.gei;
import com.oplus.aiunit.vision.ggl;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.ina;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.rmn;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SidePaneViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nSidePaneViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SidePaneViewDataBinding.kt\ncom/coloros/gallery3d/app/sidepane/ui/SidePaneViewDataBinding\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,249:1\n1#2:250\n*E\n"})
/* loaded from: classes5.dex */
public final class a extends bob<AlbumViewData> {
    public static final /* synthetic */ int r = 0;
    public final ina f;
    public final gei g;
    public final Function0<Boolean> h;
    public final Drawable i;
    public AppCompatImageView j;
    public AppCompatImageView k;
    public TextView l;
    public AppCompatImageView m;
    public AppCompatImageView n;
    public TextView o;
    public er4 p;
    public AbstractC0069a q;

    /* compiled from: SidePaneViewDataBinding.kt */
    /* renamed from: com.coloros.gallery3d.app.sidepane.ui.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface AbstractC0069a {
        void a(BaseListViewHolder<?> baseListViewHolder);

        void b(AlbumViewData albumViewData);
    }

    /* compiled from: SidePaneViewDataBinding.kt */
    /* loaded from: classes5.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "showSlidePanelWithIcon viewData is not AlbumViewData";
        }
    }

    /* compiled from: SidePaneViewDataBinding.kt */
    /* loaded from: classes5.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "showSlidePanelWithNumber viewData is not AlbumViewData";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, ina ina, gei gei, Function0<Boolean> function0) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gei, "sidePaneAnimationHelper");
        Intrinsics.checkNotNullParameter(function0, "needVerifyPasswordGet");
        this.f = ina;
        this.g = gei;
        this.h = function0;
        this.i = ina != null ? ggl.d(new ggl(ina.getStyle(StyleType.TYPE_THUMB_STYLE)), new ColorDrawable(context.getColor(R.color.base_placeholder_color)), null, 6) : null;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        a aVar = new a(context, this.f, this.g, this.h);
        aVar.q = this.q;
        return aVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00a3, code lost:
        if (r1 != null) goto L_0x00b1;
     */
    @Override // com.oplus.aiunit.vision.gy1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder r13, int r14, com.oplus.aiunit.vision.uln r15) {
        /*
        // Method dump skipped, instructions count: 262
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coloros.gallery3d.app.sidepane.ui.a.e(com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder, int, com.oplus.aiunit.vision.uln):void");
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.f4837a).inflate(C1086R$layout.app_side_pane_item, viewGroup, false);
        View findViewById = inflate.findViewById(C1085R$id.icon_view);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.j = (AppCompatImageView) findViewById;
        View findViewById2 = inflate.findViewById(2131430016);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.k = (AppCompatImageView) findViewById2;
        View findViewById3 = inflate.findViewById(2131430289);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.l = (TextView) findViewById3;
        View findViewById4 = inflate.findViewById(C1085R$id.delete_view);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.m = (AppCompatImageView) findViewById4;
        this.n = (AppCompatImageView) inflate.findViewById(2131430065);
        this.o = (TextView) inflate.findViewById(C1085R$id.count_text);
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    public final void q(AlbumViewData albumViewData) {
        if (albumViewData == null || rmn.b(h()) || !a65.i(albumViewData, albumViewData)) {
            TextView textView = this.o;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView2 = this.o;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = this.o;
        if (textView3 != null) {
            textView3.setText(String.valueOf(albumViewData.getTotalCount()));
        }
    }

    public final void r() {
        AlbumViewData albumViewData;
        Object tag = i().getTag();
        if (tag instanceof AlbumViewData) {
            albumViewData = (AlbumViewData) tag;
        } else {
            albumViewData = null;
        }
        View i = i();
        int i2 = 0;
        if (!a65.h(albumViewData) || rmn.b(h())) {
            i().setForceDarkAllowed(true);
        } else {
            i().setForceDarkAllowed(false);
            i2 = C1084R$drawable.app_slide_select_item_bg;
        }
        i.setBackgroundResource(i2);
    }

    public final void s() {
        AlbumViewData albumViewData;
        boolean z;
        AlbumViewData albumViewData2;
        Unit unit;
        AlbumViewData albumViewData3;
        Unit unit2;
        String modelType;
        Object tag = i().getTag();
        if (tag instanceof AlbumViewData) {
            albumViewData = (AlbumViewData) tag;
        } else {
            albumViewData = null;
        }
        int i = 0;
        if (albumViewData == null || (modelType = albumViewData.getModelType()) == null || !modelType.equals("/Local/RecycleAlbum")) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            q(albumViewData);
            AppCompatImageView appCompatImageView = this.n;
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(8);
            }
        } else if (this.h.invoke().booleanValue()) {
            Object tag2 = i().getTag();
            if (tag2 instanceof AlbumViewData) {
                albumViewData3 = (AlbumViewData) tag2;
            } else {
                albumViewData3 = null;
            }
            if (albumViewData3 != null) {
                boolean z2 = !rmn.b(h());
                AppCompatImageView appCompatImageView2 = this.n;
                if (appCompatImageView2 != null) {
                    if (!z2) {
                        i = 8;
                    }
                    appCompatImageView2.setVisibility(i);
                }
                TextView textView = this.o;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                kg8.s("SidePaneViewDataBinding", 3, null, b.INSTANCE, 4);
            }
        } else {
            Object tag3 = i().getTag();
            if (tag3 instanceof AlbumViewData) {
                albumViewData2 = (AlbumViewData) tag3;
            } else {
                albumViewData2 = null;
            }
            if (albumViewData2 != null) {
                AppCompatImageView appCompatImageView3 = this.n;
                if (appCompatImageView3 != null) {
                    appCompatImageView3.setVisibility(8);
                }
                q(albumViewData2);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.s("SidePaneViewDataBinding", 3, null, c.INSTANCE, 4);
            }
        }
    }
}
