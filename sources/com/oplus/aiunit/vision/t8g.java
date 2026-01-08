package com.oplus.aiunit.vision;

import android.content.Intent;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.MutableLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class t8g extends Lambda implements Function4<Intent, Boolean, fue, fue, Unit> {
    final /* synthetic */ String $hintPath;
    final /* synthetic */ String $invoker;
    final /* synthetic */ x6g this$0;

    /* compiled from: PhotoMenuEditActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[suppressTopMenuIconShowIfNeed] no need to suppress top menu show, return. isNewDataSource = true";
        }
    }

    /* compiled from: PhotoMenuEditActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<com.oplus.gallery.photo_page.viewmodel.pagemanagement.a, Boolean> {
        final /* synthetic */ String $hintPath;
        final /* synthetic */ x6g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(x6g x6g, String str) {
            super(1);
            this.this$0 = x6g;
            this.$hintPath = str;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0036, code lost:
            if (kotlin.jvm.internal.Intrinsics.areEqual(r0, r1 != null ? r1.c : null) != false) goto L_0x003a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke(com.oplus.gallery.photo_page.viewmodel.pagemanagement.a r5) {
            /*
                r4 = this;
                java.lang.String r0 = "state"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                com.oplus.aiunit.vision.x6g r0 = r4.this$0
                com.oplus.gallery.photo_page.viewmodel.pagemanagement.a r0 = r0.v
                r0.getClass()
                com.oplus.gallery.photo_page.viewmodel.pagemanagement.a$h r1 = com.oplus.gallery.photo_page.viewmodel.pagemanagement.a.h.b
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                r2 = 1
                r0 = r0 ^ r2
                r3 = 0
                if (r0 == 0) goto L_0x0039
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
                if (r0 == 0) goto L_0x0039
                java.lang.String r0 = r4.$hintPath
                com.oplus.aiunit.vision.x6g r1 = r4.this$0
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r1 = r1.c
                com.oplus.gallery.photo_page.viewmodel.dataloading.j r1 = r1.H()
                com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r1 = com.oplus.aiunit.vision.e7j.f(r1)
                if (r1 == 0) goto L_0x0031
                java.lang.String r1 = r1.c
                goto L_0x0032
            L_0x0031:
                r1 = 0
            L_0x0032:
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                if (r0 == 0) goto L_0x0039
                goto L_0x003a
            L_0x0039:
                r2 = r3
            L_0x003a:
                com.oplus.aiunit.vision.x6g r0 = r4.this$0
                r0.v = r5
                if (r2 == 0) goto L_0x005e
                com.oplus.gallery.basebiz.uikit.activity.BaseActivity r5 = r0.l
                android.view.Window r5 = r5.getWindow()
                if (r5 == 0) goto L_0x0053
                android.view.View r5 = r5.getDecorView()
                if (r5 == 0) goto L_0x0053
                com.oplus.aiunit.vision.mtg r0 = r0.y
                r5.removeCallbacks(r0)
            L_0x0053:
                com.oplus.aiunit.vision.x6g r4 = r4.this$0
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r4 = r4.c
                com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel r4 = r4.L()
                r4.B(r3)
            L_0x005e:
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r2)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.t8g.b.invoke(com.oplus.gallery.photo_page.viewmodel.pagemanagement.a):java.lang.Boolean");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t8g(String str, x6g x6g, String str2) {
        super(4);
        this.$invoker = str;
        this.this$0 = x6g;
        this.$hintPath = str2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Intent intent, Boolean bool, fue fue, fue fue2) {
        invoke(intent, bool.booleanValue(), fue, fue2);
        return Unit.INSTANCE;
    }

    public final void invoke(Intent intent, boolean z, fue fue, fue fue2) {
        View decorView;
        Intrinsics.checkNotNullParameter(intent, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(fue, "<anonymous parameter 2>");
        Intrinsics.checkNotNullParameter(fue2, "<anonymous parameter 3>");
        if (z) {
            kg8.c("PhotoMenuEditActionRule", 3, a.INSTANCE);
            return;
        }
        if (Intrinsics.areEqual("gallery_export_olive", this.$invoker)) {
            bd2.f(this.this$0.c.U().l, Boolean.TRUE);
        }
        this.this$0.c.L().B(true);
        Window window = this.this$0.l.getWindow();
        if (!(window == null || (decorView = window.getDecorView()) == null)) {
            decorView.postDelayed(this.this$0.y, 500);
        }
        x6g x6g = this.this$0;
        MutableLiveData<com.oplus.gallery.photo_page.viewmodel.pagemanagement.a> mutableLiveData = x6g.c.S().T;
        x6g x6g2 = this.this$0;
        x6g.w = bd2.e(mutableLiveData, x6g2.k, new b(x6g2, this.$hintPath));
    }
}
