package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.basebiz.task.a;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.business_lib.R$id;
import com.oplus.gallery.business_lib.R$layout;
import com.oplus.gallery.business_lib.ui.view.SlotWithSortView;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumWithSortViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class en0 extends wm0 {
    public final Function1<Integer, Integer> A;
    public final Function1<Integer, AutoCloseable> B;
    public final js4 C;
    public final Function0<String> D;
    public final Function0<Boolean> E;
    public final Function0<Boolean> F;
    public SlotWithSortView G;

    /* JADX DEBUG: Multi-variable search result rejected for r16v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> */
    /* JADX DEBUG: Multi-variable search result rejected for r17v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.AutoCloseable> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public en0(Context context, ina ina, Function1<? super Integer, Integer> function1, Function1<? super Integer, ? extends AutoCloseable> function12, js4 js4, Function0<String> function0, Function0<Boolean> function02, Function0<Boolean> function03) {
        super(context, ina, function1, function12, js4, function0, function02, function03, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function02, "isMaskVisibleGet");
        Intrinsics.checkNotNullParameter(function03, "checkboxAnimEnableGet");
        this.A = function1;
        this.B = function12;
        this.C = js4;
        this.D = function0;
        this.E = function02;
        this.F = function03;
    }

    @Override // com.oplus.aiunit.vision.wm0, com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        SlotWithSortView slotWithSortView;
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.base_album_with_sort_item, viewGroup, false);
        if (inflate instanceof SlotWithSortView) {
            slotWithSortView = (SlotWithSortView) inflate;
        } else {
            slotWithSortView = (SlotWithSortView) inflate.findViewById(R$id.base_album_item_img);
        }
        this.G = slotWithSortView;
        this.q = slotWithSortView;
        inflate.setForceDarkAllowed(false);
        t(null);
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    @Override // com.oplus.aiunit.vision.wm0
    /* renamed from: v */
    public final bob<vbb> c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new en0(context, this.f, this.A, this.B, this.C, this.D, this.E, this.F);
    }

    @Override // com.oplus.aiunit.vision.wm0
    /* renamed from: w */
    public final void e(BaseListViewHolder<vbb> baseListViewHolder, int i, vbb vbb) {
        Drawable drawable;
        Drawable drawable2;
        a aVar;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        if (bi8.g()) {
            StringBuilder a2 = be8.a("onBindViewHolder position: ", i, " thumbnail.content=");
            if (vbb == null || (aVar = vbb.d) == null) {
                drawable2 = null;
            } else {
                drawable2 = aVar.d();
            }
            a2.append(drawable2);
            a2.append(" viewData: ");
            a2.append(vbb);
            kg8.e("AlbumWithSortViewDataBinding", a2.toString(), null);
        }
        super.e(baseListViewHolder, i, vbb);
        baseListViewHolder.f15517a.setTag(vbb);
        SlotView slotView = this.q;
        if (slotView == null || (drawable = slotView.getDrawable()) == null) {
            drawable = this.n;
        }
        if (vbb != null) {
            ExtraMap extraMap = vbb.e;
            int i2 = extraMap.getInt("sortNumber", -1);
            boolean z = extraMap.getBoolean("isImported", false);
            SlotWithSortView slotWithSortView = this.G;
            if (slotWithSortView != null) {
                slotWithSortView.setSortNumber(i2);
                slotWithSortView.setImportShow(z);
            }
        }
        t(drawable);
    }
}
