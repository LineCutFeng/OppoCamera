package com.oplus.aiunit.vision;

import android.view.MenuItem;
import android.view.View;
import com.oplus.gallery.photo_page.widget.menu.MenuActionView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoTopMenuDecoration.kt */
/* loaded from: classes9.dex */
public final class c2h extends Lambda implements Function1<Integer, View> {
    final /* synthetic */ MenuItem $this_showTextTips;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c2h(MenuItem menuItem) {
        super(1);
        this.$this_showTextTips = menuItem;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ View invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final View invoke(int i) {
        Integer currentMenuItemId;
        View actionView = this.$this_showTextTips.getActionView();
        MenuActionView menuActionView = actionView instanceof MenuActionView ? (MenuActionView) actionView : null;
        if (menuActionView == null) {
            return null;
        }
        if ((menuActionView.getCurrentContent() == null || (currentMenuItemId = menuActionView.getCurrentMenuItemId()) == null || currentMenuItemId.intValue() != i) ? false : true) {
            return menuActionView;
        }
        return null;
    }
}
