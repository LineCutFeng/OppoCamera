package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.n2l;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AutoMosaicUserAgreementDialogInterceptor.kt */
/* loaded from: classes10.dex */
public final class jg1 extends um1<Bundle> {
    public final Context e;
    public final ei5 f = null;

    /* compiled from: AutoMosaicUserAgreementDialogInterceptor.kt */
    @SourceDebugExtension({"SMAP\nAutoMosaicUserAgreementDialogInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoMosaicUserAgreementDialogInterceptor.kt\ncom/oplus/gallery/pictureeditorpage/app/mosaic/interceptor/AutoMosaicUserAgreementDialogInterceptor$createAlert$builder$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,141:1\n29#2:142\n81#3:143\n*S KotlinDebug\n*F\n+ 1 AutoMosaicUserAgreementDialogInterceptor.kt\ncom/oplus/gallery/pictureeditorpage/app/mosaic/interceptor/AutoMosaicUserAgreementDialogInterceptor$createAlert$builder$1\n*L\n91#1:142\n91#1:143\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a implements d3a<qld> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ jg1 f5880a;

        public a(jg1 jg1) {
            this.f5880a = jg1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX DEBUG: Type inference failed for r0v4. Raw type applied. Possible types: com.oplus.aiunit.vision.a3a$a<D>, com.oplus.aiunit.vision.a3a$a */
        /* JADX WARN: Type inference failed for: r4v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r4v9 */
        @Override // com.oplus.aiunit.vision.d3a
        public final void a(y2a y2a) {
            GalleryApplication galleryApplication;
            Object obj;
            Intrinsics.checkNotNullParameter((qld) y2a, "alert");
            jg1 jg1 = this.f5880a;
            Context applicationContext = jg1.e.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(yla.class);
            } else {
                obj = th;
            }
            yla yla = (yla) obj;
            if (yla != null) {
                try {
                    yla.J2();
                    ei5 ei5 = jg1.f;
                    if (ei5 != null) {
                        ei5.b();
                    }
                    a3a.a aVar = jg1.f10877a;
                    if (aVar != null) {
                        aVar.a(jg1.b, jg1.d);
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(yla, th2);
                    }
                }
            }
        }
    }

    /* compiled from: AutoMosaicUserAgreementDialogInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class b implements b3a<qld> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ jg1 f5881a;

        public b(jg1 jg1) {
            this.f5881a = jg1;
        }

        @Override // com.oplus.aiunit.vision.b3a
        public final void a(y2a y2a) {
            qld qld = (qld) y2a;
            Intrinsics.checkNotNullParameter(qld, "alert");
            jg1 jg1 = this.f5881a;
            z2a z2a = jg1.b;
            if (z2a != null) {
                z2a.a(qld.b);
            }
            ei5 ei5 = jg1.f;
            if (ei5 != null) {
                ei5.a();
            }
        }
    }

    /* compiled from: AutoMosaicUserAgreementDialogInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class c implements pca<qld> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ jg1 f5882a;

        public c(jg1 jg1) {
            this.f5882a = jg1;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x003d, code lost:
            if (r5 == 1) goto L_0x0041;
         */
        @Override // com.oplus.aiunit.vision.pca
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean a(com.oplus.aiunit.vision.y2a r4, int r5, android.view.KeyEvent r6) {
            /*
                r3 = this;
                com.oplus.aiunit.vision.qld r4 = (com.oplus.aiunit.vision.qld) r4
                java.lang.String r0 = "alert"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "[onKey]: 4==keyCode->"
                r0.<init>(r1)
                r0.append(r5)
                java.lang.String r1 = ",1=="
                r0.append(r1)
                r1 = 0
                if (r6 == 0) goto L_0x0022
                int r2 = r6.getAction()
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                goto L_0x0023
            L_0x0022:
                r2 = r1
            L_0x0023:
                r0.append(r2)
                java.lang.String r2 = " alertType->"
                r0.append(r2)
                int r4 = r4.b
                java.lang.String r2 = "AutoMosaicUserAgreementDialogInterceptor"
                com.oplus.aiunit.vision.d3c.a(r0, r4, r2, r1)
                r0 = 4
                r1 = 0
                if (r5 != r0) goto L_0x0053
                if (r6 == 0) goto L_0x0040
                int r5 = r6.getAction()
                r6 = 1
                if (r5 != r6) goto L_0x0040
                goto L_0x0041
            L_0x0040:
                r6 = r1
            L_0x0041:
                if (r6 == 0) goto L_0x0053
                com.oplus.aiunit.vision.jg1 r3 = r3.f5882a
                com.oplus.aiunit.vision.z2a r5 = r3.b
                if (r5 == 0) goto L_0x004c
                r5.a(r4)
            L_0x004c:
                com.oplus.aiunit.vision.ei5 r3 = r3.f
                if (r3 == 0) goto L_0x0053
                r3.a()
            L_0x0053:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jg1.c.a(com.oplus.aiunit.vision.y2a, int, android.view.KeyEvent):boolean");
        }
    }

    public jg1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        if (bq4.e("is_region_cn", false, 6) || bq4.e("is_authorize_access_auto_mosaic", false, 4)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        n2l n2l;
        n2l n2l2 = new n2l(R$string.authorizing_auto_mosaic_statement, (int[]) null, (n2l.a[]) null, 14);
        if (bq4.e("is_agree_user_agreement", false, 4)) {
            n2l = new n2l(R$string.authorizing_check_details_msg_1, new int[]{com.oplus.gallery.basebiz.R$string.base_ai_personal_privacy_policy}, new n2l.a[]{new gt7(this)}, true);
        } else {
            n2l = new n2l(R$string.authorizing_check_details_msg_2, new int[]{com.oplus.gallery.basebiz.R$string.base_user_agreement, com.oplus.gallery.basebiz.R$string.base_ai_personal_privacy_policy}, new n2l.a[]{new ht7(this), new it7(this)}, true);
        }
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        int i = com.oplus.gallery.basebiz.R$string.base_permission_statement_dialog_title;
        int i2 = com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_agree_and_use;
        int i3 = com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_disagree;
        Intrinsics.checkNotNullParameter(n2l2, "spanParams");
        Intrinsics.checkNotNullParameter(n2l, "spanParams");
        a aVar = new a(this);
        b bVar = new b(this);
        c cVar = new c(this);
        qld qld = new qld(context, 1);
        qld.c = i;
        qld.d = i3;
        qld.e = i2;
        qld.f = n2l2;
        qld.g = n2l;
        qld.h = bVar;
        qld.i = aVar;
        qld.j = cVar;
        return qld;
    }

    public final void d() {
        if (e01.j().b() != null) {
            new a7l.a((Object) this, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
        }
    }
}
