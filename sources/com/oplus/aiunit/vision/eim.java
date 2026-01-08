package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TitleViewDataBinding.kt */
/* loaded from: classes8.dex */
public class eim extends lm0 {
    public final Function0<Integer> r;
    public TextView s;
    public boolean t;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eim(Context context, ina ina, Function0<Integer> function0, Function0<Boolean> function02, Function0<Boolean> function03) {
        super(context, false, ina, function02, function03, 0, 34);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "onGetTotalCount");
        Intrinsics.checkNotNullParameter(function02, "isMaskVisibleGet");
        Intrinsics.checkNotNullParameter(function03, "checkboxAnimEnableGet");
        this.r = function0;
    }

    @Override // com.oplus.aiunit.vision.lm0
    /* renamed from: B */
    public void e(BaseListViewHolder<AlbumViewData> baseListViewHolder, int i, AlbumViewData albumViewData) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        View view = baseListViewHolder.f15517a;
        view.setTag(albumViewData);
        if (albumViewData != null) {
            TextView textView = this.s;
            if (textView != null) {
                String title = albumViewData.getTitle();
                if (title == null || title.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str = view.getResources().getString(R$string.base_back_title_with_no_name);
                } else {
                    str = albumViewData.getTitle();
                }
                textView.setText(str);
            }
        } else {
            TextView textView2 = this.s;
            if (textView2 != null) {
                textView2.setText("");
            }
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int intValue = this.r.invoke().intValue() - 1;
        if ((i != intValue || rmn.b(h())) && (i != intValue || !this.t)) {
            layoutParams.width = -1;
            layoutParams.height = -2;
            view.setVisibility(0);
        } else {
            layoutParams.width = 0;
            layoutParams.height = 0;
            view.setVisibility(8);
        }
        view.setLayoutParams(layoutParams);
    }

    @Override // com.oplus.aiunit.vision.lm0, com.oplus.aiunit.vision.bob
    public View j(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.base_title_item, viewGroup, false);
        this.s = (TextView) inflate.findViewById(R$id.album_set_title);
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    @Override // com.oplus.aiunit.vision.bob
    public final void l() {
        i().setEnabled(false);
    }

    @Override // com.oplus.aiunit.vision.lm0
    /* renamed from: v */
    public bob<AlbumViewData> c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this;
    }
}
