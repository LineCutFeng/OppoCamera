package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ContextThemeWrapper;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$style;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIsolationTopMenu.kt */
/* loaded from: classes9.dex */
public final class dkm extends Lambda implements Function0<COUIToolbar> {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<Integer> $menuResId;
    final /* synthetic */ ekm this$0;

    /* compiled from: PhotoIsolationTopMenu.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<COUIToolbar> {
        final /* synthetic */ Context $context;
        final /* synthetic */ List<Integer> $menuResId;
        final /* synthetic */ ekm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, ekm ekm, List<Integer> list) {
            super(0);
            this.$context = context;
            this.this$0 = ekm;
            this.$menuResId = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUIToolbar invoke() {
            qi8.d("TopMenuPreloader.createToolbarAsyncObj.initAppBarLayout");
            AppBarLayout appBarLayout = new AppBarLayout(new ContextThemeWrapper(this.$context, R$style.Photo_AppBarLayout));
            appBarLayout.setMinimumHeight(this.$context.getResources().getDimensionPixelSize(R$dimen.photopage_toolbar_min_height));
            qi8.g();
            qi8.d("TopMenuPreloader.createToolbarAsyncObj.initCouiToolbar");
            COUIToolbar cOUIToolbar = new COUIToolbar(new ContextThemeWrapper(this.$context, R$style.Photo_ToolBar));
            qi8.g();
            qi8.d("TopMenuPreloader.createToolbarAsyncObj.addView");
            appBarLayout.addView(cOUIToolbar);
            qi8.g();
            cOUIToolbar.setId(R$id.toolbar);
            qi8.d("TopMenuPreloader.createToolbarAsyncObj.inflateMenu");
            ekm ekm = this.this$0;
            List<Integer> list = this.$menuResId;
            ekm.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Number) obj).intValue() != 0) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                cOUIToolbar.inflateMenu(((Number) it.next()).intValue());
            }
            qi8.g();
            return cOUIToolbar;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dkm(Context context, ekm ekm, List<Integer> list) {
        super(0);
        this.$context = context;
        this.this$0 = ekm;
        this.$menuResId = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final COUIToolbar invoke() {
        return (COUIToolbar) qi8.b("PhotoIsolationTopMenu.viewAsync", new a(this.$context, this.this$0, this.$menuResId));
    }
}
