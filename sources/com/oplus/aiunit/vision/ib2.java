package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ContextThemeWrapper;
import com.oplus.gallery.photo_page.R$style;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIsolationBottomMenu.kt */
/* loaded from: classes9.dex */
public final class ib2 extends Lambda implements Function0<BottomNavigationView> {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $menuResId;

    /* compiled from: PhotoIsolationBottomMenu.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<BottomNavigationView> {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $menuResId;

        /* compiled from: PhotoIsolationBottomMenu.kt */
        /* renamed from: com.oplus.aiunit.vision.ib2$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0247a extends Lambda implements Function0<String> {
            public static final C0247a INSTANCE = new C0247a();

            public C0247a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[createBottomNavAsyncObj] skip inflate menu , cause menu res id is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, int i) {
            super(0);
            this.$context = context;
            this.$menuResId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final BottomNavigationView invoke() {
            qi8.d("BottomMenuPreloader.createBottomNavAsyncObj.initNavView");
            BottomNavigationView bottomNavigationView = new BottomNavigationView(new ContextThemeWrapper(this.$context, R$style.Photo_NavigationBar));
            qi8.g();
            if (this.$menuResId == 0) {
                kg8.u("BottomMenuPreloader", null, C0247a.INSTANCE, 2);
                return bottomNavigationView;
            }
            qi8.d("BottomMenuPreloader.createBottomNavAsyncObj.inflateMenu");
            int i = this.$menuResId;
            if (bottomNavigationView.d != i) {
                bottomNavigationView.inflateMenu(i);
            }
            qi8.g();
            return bottomNavigationView;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ib2(Context context, int i) {
        super(0);
        this.$context = context;
        this.$menuResId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final BottomNavigationView invoke() {
        return (BottomNavigationView) qi8.b("PhotoIsolationBottomMenu.viewAsync", new a(this.$context, this.$menuResId));
    }
}
