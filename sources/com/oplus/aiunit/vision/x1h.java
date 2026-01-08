package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.MenuBuilder;
import com.oplus.aiunit.vision.ywc;
import com.oplus.gallery.photo_page.widget.menu.MenuActionView;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoTopMenuDecoration.kt */
@SourceDebugExtension({"SMAP\nPhotoTopMenuDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTopMenuDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoTopMenuDecoration$prepareAndBindActionViews$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1782:1\n1864#2,2:1783\n1866#2:1786\n1#3:1785\n*S KotlinDebug\n*F\n+ 1 PhotoTopMenuDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoTopMenuDecoration$prepareAndBindActionViews$2\n*L\n699#1:1783,2\n699#1:1786\n*E\n"})
/* loaded from: classes9.dex */
public final class x1h extends Lambda implements Function0<Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Menu $menu;
    final /* synthetic */ LinkedList<MenuItem> $visibleMenuItems;
    final /* synthetic */ m1h this$0;

    /* compiled from: PhotoTopMenuDecoration.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x1h(Menu menu, LinkedList<MenuItem> linkedList, m1h m1h, Context context) {
        super(0);
        this.$menu = menu;
        this.$visibleMenuItems = linkedList;
        this.this$0 = m1h;
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        MenuActionView menuActionView;
        Map<Integer, com.oplus.gallery.photo_page.viewmodel.menucontrol.a> map;
        com.oplus.gallery.photo_page.viewmodel.menucontrol.a aVar;
        Menu menu = this.$menu;
        MenuBuilder menuBuilder = menu instanceof MenuBuilder ? (MenuBuilder) menu : null;
        if (menuBuilder != null) {
            menuBuilder.stopDispatchingItemsChanged();
        }
        LinkedList<MenuItem> linkedList = this.$visibleMenuItems;
        m1h m1h = this.this$0;
        Context context = this.$context;
        int i = 0;
        for (Object obj : linkedList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MenuItem menuItem = (MenuItem) obj;
            int size = m1h.x.size();
            ArrayList arrayList = m1h.x;
            if (i < size) {
                menuActionView = (MenuActionView) arrayList.get(i);
            } else {
                menuActionView = new MenuActionView(context);
                arrayList.add(menuActionView);
                qxc qxc = m1h.h;
                if (!(qxc == null || (map = qxc.f) == null || (aVar = map.get(Integer.valueOf(menuItem.getItemId()))) == null)) {
                    ywc y = m1h.f7006a.B0().L().y(aVar.f14621a);
                    int a2 = (y == null || !(y instanceof ywc.c)) ? 0 : ((ywc.c) y).a(m1h.i);
                    if (a2 != 0) {
                        MenuActionView.i(menuActionView, menuItem, Integer.valueOf(a2), menuItem.getIcon(), false, false, true, 0, a.INSTANCE);
                    }
                }
            }
            menuActionView.getClass();
            Intrinsics.checkNotNullParameter(menuItem, "menuItem");
            MenuItem menuItem2 = menuActionView.i;
            if (menuItem2 != null) {
                menuItem2.setActionView((View) null);
            }
            menuActionView.i = null;
            menuItem.setActionView(menuActionView);
            menuActionView.i = menuItem;
            i = i2;
        }
        Menu menu2 = this.$menu;
        MenuBuilder menuBuilder2 = menu2 instanceof MenuBuilder ? (MenuBuilder) menu2 : null;
        if (menuBuilder2 == null) {
            return null;
        }
        menuBuilder2.startDispatchingItemsChanged();
        return Unit.INSTANCE;
    }
}
