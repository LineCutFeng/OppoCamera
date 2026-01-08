package com.oplus.aiunit.vision;

import android.view.MenuItem;
import android.view.View;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.a;
import com.oplus.gallery.photo_page.widget.menu.MenuActionView;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoTopMenuDecoration.kt */
/* loaded from: classes9.dex */
public final class t1h extends Lambda implements Function0<Unit> {
    final /* synthetic */ MenuActionView $it;
    final /* synthetic */ MenuItem $menuItem;
    final /* synthetic */ m1h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t1h(m1h m1h, MenuItem menuItem, MenuActionView menuActionView) {
        super(0);
        this.this$0 = m1h;
        this.$menuItem = menuItem;
        this.$it = menuActionView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Map<Integer, a> map;
        qxc qxc = this.this$0.h;
        a aVar = (qxc == null || (map = qxc.f) == null) ? null : map.get(Integer.valueOf(this.$menuItem.getItemId()));
        boolean z = true;
        if (!(aVar != null && aVar.b)) {
            this.$menuItem.setVisible(false);
        }
        if (this.$it.getCurrentMenuItemId() != null) {
            int itemId = this.$menuItem.getItemId();
            Integer currentMenuItemId = this.$it.getCurrentMenuItemId();
            if (currentMenuItemId == null || itemId != currentMenuItemId.intValue()) {
                z = false;
            }
        }
        if (z) {
            MenuActionView menuActionView = this.$it;
            MenuItem menuItem = menuActionView.i;
            if (menuItem != null) {
                menuItem.setActionView((View) null);
            }
            menuActionView.i = null;
            this.this$0.x.remove(this.$it);
        }
    }
}
