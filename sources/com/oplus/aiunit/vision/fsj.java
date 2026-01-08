package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.gallery.albumsetpage.selection.albums.ui.SelectionAlbumSetFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.foundation.ui.R$style;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionAlbumSetTitleViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class fsj extends eim {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fsj(Context context, ListViewModel listViewModel, SelectionAlbumSetFragment.e eVar, SelectionAlbumSetFragment.f fVar, SelectionAlbumSetFragment.g gVar) {
        super(context, listViewModel, eVar, fVar, gVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eVar, "onGetTotalCount");
        Intrinsics.checkNotNullParameter(fVar, "isMaskVisibleGet");
        Intrinsics.checkNotNullParameter(gVar, "checkboxAnimEnableGet");
    }

    @Override // com.oplus.aiunit.vision.eim, com.oplus.aiunit.vision.lm0, com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View j = super.j(viewGroup, i);
        TextView textView = this.s;
        if (textView != null) {
            textView.setTextAppearance(R$style.gTextAppearanceHeadline5);
        }
        TextView textView2 = this.s;
        if (textView2 != null) {
            textView2.setTextColor(COUIContextUtil.getAttrColor(viewGroup.getContext(), R$attr.gColorPrimaryNeutral));
        }
        return j;
    }
}
