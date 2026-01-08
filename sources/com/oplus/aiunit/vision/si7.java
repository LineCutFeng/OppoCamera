package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.coui.appcompat.statement.COUIUserStatementDialog;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.n2l;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ExportPermissionManager.kt */
@SourceDebugExtension({"SMAP\nExportPermissionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportPermissionManager.kt\ncom/oplus/gallery/basebiz/permission/ExportPermissionManager\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,216:1\n29#2:217\n81#3:218\n1#4:219\n*S KotlinDebug\n*F\n+ 1 ExportPermissionManager.kt\ncom/oplus/gallery/basebiz/permission/ExportPermissionManager\n*L\n49#1:217\n49#1:218\n*E\n"})
/* loaded from: classes8.dex */
public final class si7 {

    /* renamed from: a */
    public final BaseActivity f9936a;
    public final txh b;
    public COUIUserStatementDialog c;
    public final yla d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final int h;
    public final int i;
    public final Lazy j;
    public final Lazy k;

    /* compiled from: ExportPermissionManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<n2l> {
        final /* synthetic */ si7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(si7 si7) {
            super(0);
            this.this$0 = si7;
        }

        public static final void invoke$lambda$0(si7 si7) {
            Intrinsics.checkNotNullParameter(si7, "this$0");
            COUIUserStatementDialog cOUIUserStatementDialog = si7.c;
            if (cOUIUserStatementDialog != null) {
                cOUIUserStatementDialog.dismiss();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final n2l invoke() {
            int i;
            if (((Boolean) this.this$0.e.getValue()).booleanValue()) {
                return new n2l(R$string.authorizing_privacy_full_statement_v6, new int[]{R$string.authorizing_basic_functions}, new n2l.a[]{new sok(this.this$0)}, 8);
            }
            if (((Boolean) this.this$0.g.getValue()).booleanValue()) {
                i = R$string.realme_export_authorizing_privacy_full_statement;
            } else {
                i = R$string.export_authorizing_privacy_full_statement_v6;
            }
            return new n2l(i, (int[]) null, (n2l.a[]) null, 14);
        }
    }

    /* compiled from: ExportPermissionManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ si7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(si7 si7) {
            super(0);
            this.this$0 = si7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            si7 si7 = this.this$0;
            return Boolean.valueOf(ps7.e(si7.f9936a, (String) si7.f.getValue(), (String) this.this$0.f.getValue()));
        }
    }

    /* compiled from: ExportPermissionManager.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
        }
    }

    /* compiled from: ExportPermissionManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ si7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(si7 si7) {
            super(0);
            this.this$0 = si7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return qxi.j(com.oplus.gallery.foundation.util.R$string.sys_feature_product_light_h, this.this$0.f9936a);
        }
    }

    /* compiled from: ExportPermissionManager.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<n2l> {
        final /* synthetic */ si7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(si7 si7) {
            super(0);
            this.this$0 = si7;
        }

        public static final void invoke$lambda$0(si7 si7) {
            Intrinsics.checkNotNullParameter(si7, "this$0");
            new a7l.a((Object) si7.f9936a, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
        }

        public static final void invoke$lambda$1(si7 si7) {
            Intrinsics.checkNotNullParameter(si7, "this$0");
            new a7l.a((Object) si7.f9936a, new Bundle(), new pkh("router://setting/user_agreement"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
        }

        public static final void invoke$lambda$2(si7 si7) {
            Intrinsics.checkNotNullParameter(si7, "this$0");
            new a7l.a((Object) si7.f9936a, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
        }

        public static final void invoke$lambda$3(si7 si7) {
            Intrinsics.checkNotNullParameter(si7, "this$0");
            new a7l.a((Object) si7.f9936a, new Bundle(), new pkh("router://setting/user_agreement"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
        }

        @Override // kotlin.jvm.functions.Function0
        public final n2l invoke() {
            if (((Boolean) this.this$0.e.getValue()).booleanValue()) {
                int i = R$string.authorizing_check_details_msg_2;
                int[] iArr = {R$string.authorizing_privacy_policy, R$string.authorizing_user_agreement};
                si7 si7 = this.this$0;
                return new n2l(i, iArr, new n2l.a[]{new et7(si7), new ti7(si7)}, 8);
            }
            int i2 = R$string.authorizing_check_details_msg_2;
            int[] iArr2 = {R$string.authorizing_privacy_policy, R$string.authorizing_user_agreement};
            si7 si72 = this.this$0;
            return new n2l(i2, iArr2, new n2l.a[]{new ui7(si72), new vi7(si72, 0)}, 8);
        }
    }

    public si7(BaseActivity baseActivity, txh txh) {
        GalleryApplication galleryApplication;
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(txh, Constants.METHOD_CALLBACK);
        this.f9936a = baseActivity;
        this.b = txh;
        Context applicationContext = baseActivity.getApplicationContext();
        AutoCloseable autoCloseable = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        this.d = (yla) (galleryApplication != null ? galleryApplication.a(yla.class) : autoCloseable);
        this.e = LazyKt.lazy(c.INSTANCE);
        this.f = LazyKt.lazy(new d(this));
        this.g = LazyKt.lazy(new b(this));
        this.h = com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_agree_and_use;
        this.i = com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_disagree;
        this.j = LazyKt.lazy(new a(this));
        this.k = LazyKt.lazy(new e(this));
    }

    public static final void a(si7 si7, boolean z) {
        yla yla = si7.d;
        if (yla != null) {
            try {
                yla.u5(z);
                if (z) {
                    yla.C0();
                }
                Unit unit = Unit.INSTANCE;
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        COUIUserStatementDialog cOUIUserStatementDialog = si7.c;
        if (cOUIUserStatementDialog != null) {
            cOUIUserStatementDialog.dismiss();
        }
        si7.b();
    }

    public final void b() {
        yla yla = this.d;
        if (yla != null) {
            try {
                yla.P0(true);
                Unit unit = Unit.INSTANCE;
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        txh txh = this.b;
        txh.b();
        CTAHelper.b = false;
        r8j.h(this.f9936a, "privacy_policy_alert", "export_privacy_policy_alert_should_show", false);
        txh.e();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0027, code lost:
        if (r1.isShowing() == true) goto L_0x002b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Pair<java.lang.Boolean, java.lang.Boolean> c() {
        /*
            r10 = this;
            com.oplus.gallery.basebiz.uikit.activity.BaseActivity r0 = r10.f9936a
            java.lang.String r1 = "export_privacy_policy_alert_should_show"
            boolean r1 = com.oplus.gallery.basebiz.permission.helper.CTAHelper.g(r0, r1)
            if (r1 == 0) goto L_0x00d3
            r1 = 30
            boolean r1 = com.oplus.aiunit.vision.csd.b(r1)
            if (r1 == 0) goto L_0x00c6
            boolean r1 = r0.isFinishing()
            if (r1 != 0) goto L_0x00be
            boolean r1 = r0.isDestroyed()
            if (r1 != 0) goto L_0x00be
            com.coui.appcompat.statement.COUIUserStatementDialog r1 = r10.c
            if (r1 == 0) goto L_0x002a
            boolean r1 = r1.isShowing()
            r2 = 1
            if (r1 != r2) goto L_0x002a
            goto L_0x002b
        L_0x002a:
            r2 = 0
        L_0x002b:
            if (r2 != 0) goto L_0x00be
            com.coui.appcompat.statement.COUIUserStatementDialog r1 = new com.coui.appcompat.statement.COUIUserStatementDialog
            com.oplus.gallery.basebiz.uikit.activity.BaseActivity r4 = r10.f9936a
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 14
            r9 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9)
            android.content.Context r2 = r1.getContext()
            int r3 = com.oplus.gallery.basebiz.R$drawable.app_icon_system_application_gallery3d
            android.graphics.drawable.Drawable r2 = r2.getDrawable(r3)
            r1.setLogoDrawable(r2)
            android.content.Context r2 = r1.getContext()
            int r3 = com.oplus.gallery.basebiz.R$string.base_app_name
            java.lang.String r2 = r2.getString(r3)
            r1.setAppName(r2)
            int r2 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_welcome_use
            r1.setTitleText(r2)
            android.content.Context r2 = r1.getContext()
            int r3 = r10.h
            java.lang.String r2 = r2.getString(r3)
            r1.setBottomButtonText(r2)
            android.content.Context r2 = r1.getContext()
            int r3 = r10.i
            java.lang.String r2 = r2.getString(r3)
            r1.setExitButtonText(r2)
            kotlin.Lazy r2 = r10.j
            java.lang.Object r2 = r2.getValue()
            com.oplus.aiunit.vision.n2l r2 = (com.oplus.aiunit.vision.n2l) r2
            java.lang.CharSequence r2 = r2.a(r0)
            r1.setStatement(r2)
            kotlin.Lazy r2 = r10.k
            java.lang.Object r2 = r2.getValue()
            com.oplus.aiunit.vision.n2l r2 = (com.oplus.aiunit.vision.n2l) r2
            java.lang.CharSequence r0 = r2.a(r0)
            r1.setProtocolText(r0)
            com.oplus.aiunit.vision.wi7 r0 = new com.oplus.aiunit.vision.wi7
            r0.<init>(r10)
            r1.setOnButtonClickListener(r0)
            com.oplus.aiunit.vision.ri7 r0 = new com.oplus.aiunit.vision.ri7
            r0.<init>()
            r1.setOnCancelListener(r0)
            r10.c = r1
            com.oplus.gallery.basebiz.permission.ExportPermissionManager$addBackCallback$backCallback$1 r0 = new com.oplus.gallery.basebiz.permission.ExportPermissionManager$addBackCallback$backCallback$1
            r0.<init>(r1)
            androidx.activity.OnBackPressedDispatcher r2 = r1.getOnBackPressedDispatcher()
            if (r2 == 0) goto L_0x00b2
            r2.addCallback(r1, r0)
        L_0x00b2:
            com.coui.appcompat.statement.COUIUserStatementDialog r0 = r10.c
            if (r0 == 0) goto L_0x00b9
            r0.show()
        L_0x00b9:
            com.oplus.aiunit.vision.txh r10 = r10.b
            r10.c()
        L_0x00be:
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r10.<init>(r0, r0)
            goto L_0x00d2
        L_0x00c6:
            r10.b()
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r10.<init>(r0, r1)
        L_0x00d2:
            return r10
        L_0x00d3:
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r10.<init>(r0, r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.si7.c():kotlin.Pair");
    }
}
