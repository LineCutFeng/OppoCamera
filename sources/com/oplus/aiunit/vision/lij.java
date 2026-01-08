package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.view.View;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.gallery.searchpage.R$dimen;
import com.oplus.gallery.searchpage.SearchActivity;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class lij implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchActivity f6787a;

    public /* synthetic */ lij(SearchActivity searchActivity) {
        this.f6787a = searchActivity;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        COUIToolbar cOUIToolbar;
        int[] iArr = SearchActivity.o0;
        SearchActivity searchActivity = this.f6787a;
        searchActivity.getClass();
        if ((i != i5 || i3 != i7) && searchActivity.O != null && (cOUIToolbar = searchActivity.Q) != null) {
            Resources resources = cOUIToolbar.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.search_header_height_margin_start);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.search_header_height_margin_end);
            COUIToolbar.LayoutParams layoutParams = new COUIToolbar.LayoutParams((searchActivity.Q.getMeasuredWidth() - dimensionPixelSize) - dimensionPixelSize2, resources.getDimensionPixelSize(R$dimen.search_header_height));
            layoutParams.setMargins(dimensionPixelSize, 0, dimensionPixelSize2, 0);
            searchActivity.O.setLayoutParams(layoutParams);
        }
    }
}
