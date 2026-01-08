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

/* compiled from: GroupPhotoUserAgreementDialogInterceptor.kt */
/* loaded from: classes8.dex */
public final class xf9 extends um1<Bundle> {
    public final Context e;
    public final ei5 f = null;

    /* compiled from: GroupPhotoUserAgreementDialogInterceptor.kt */
    @SourceDebugExtension({"SMAP\nGroupPhotoUserAgreementDialogInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoUserAgreementDialogInterceptor.kt\ncom/oplus/gallery/business/aiunitdownload/groupphoto/GroupPhotoUserAgreementDialogInterceptor$createAlert$builder$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,146:1\n29#2:147\n81#3:148\n*S KotlinDebug\n*F\n+ 1 GroupPhotoUserAgreementDialogInterceptor.kt\ncom/oplus/gallery/business/aiunitdownload/groupphoto/GroupPhotoUserAgreementDialogInterceptor$createAlert$builder$1\n*L\n96#1:147\n96#1:148\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements d3a<qld> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ xf9 f12089a;

        public a(xf9 xf9) {
            this.f12089a = xf9;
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
            xf9 xf9 = this.f12089a;
            Context applicationContext = xf9.e.getApplicationContext();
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
                    yla.W6();
                    ei5 ei5 = xf9.f;
                    if (ei5 != null) {
                        ei5.b();
                    }
                    a3a.a aVar = xf9.f10877a;
                    if (aVar != null) {
                        aVar.a(xf9.b, xf9.d);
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

    /* compiled from: GroupPhotoUserAgreementDialogInterceptor.kt */
    /* loaded from: classes8.dex */
    public static final class b implements b3a<qld> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ xf9 f12090a;

        public b(xf9 xf9) {
            this.f12090a = xf9;
        }

        @Override // com.oplus.aiunit.vision.b3a
        public final void a(y2a y2a) {
            qld qld = (qld) y2a;
            Intrinsics.checkNotNullParameter(qld, "alert");
            xf9 xf9 = this.f12090a;
            z2a z2a = xf9.b;
            if (z2a != null) {
                z2a.a(qld.b);
            }
            ei5 ei5 = xf9.f;
            if (ei5 != null) {
                ei5.a();
            }
        }
    }

    /* compiled from: GroupPhotoUserAgreementDialogInterceptor.kt */
    /* loaded from: classes8.dex */
    public static final class c implements pca<qld> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ xf9 f12091a;

        public c(xf9 xf9) {
            this.f12091a = xf9;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:6:0x001d, code lost:
            if (r5 == 1) goto L_0x0021;
         */
        @Override // com.oplus.aiunit.vision.pca
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean a(com.oplus.aiunit.vision.y2a r4, int r5, android.view.KeyEvent r6) {
            /*
                r3 = this;
                com.oplus.aiunit.vision.qld r4 = (com.oplus.aiunit.vision.qld) r4
                java.lang.String r0 = "alert"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                com.oplus.aiunit.vision.yf9 r0 = new com.oplus.aiunit.vision.yf9
                r0.<init>(r5, r6, r4)
                java.lang.String r1 = "GroupPhotoUserAgreementDialogInterceptor"
                r2 = 2
                com.oplus.aiunit.vision.kg8.i(r1, r0, r2)
                r0 = 4
                r1 = 0
                if (r5 != r0) goto L_0x0035
                if (r6 == 0) goto L_0x0020
                int r5 = r6.getAction()
                r6 = 1
                if (r5 != r6) goto L_0x0020
                goto L_0x0021
            L_0x0020:
                r6 = r1
            L_0x0021:
                if (r6 == 0) goto L_0x0035
                com.oplus.aiunit.vision.xf9 r3 = r3.f12091a
                com.oplus.aiunit.vision.z2a r5 = r3.b
                if (r5 == 0) goto L_0x002e
                int r4 = r4.b
                r5.a(r4)
            L_0x002e:
                com.oplus.aiunit.vision.ei5 r3 = r3.f
                if (r3 == 0) goto L_0x0035
                r3.a()
            L_0x0035:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xf9.c.a(com.oplus.aiunit.vision.y2a, int, android.view.KeyEvent):boolean");
        }
    }

    public xf9(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        if (bq4.e("is_region_cn", false, 6) || bq4.e("is_authorize_access_ai_group_photo", false, 4)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        n2l n2l;
        n2l n2l2 = new n2l(R$string.authorizing_ai_group_photo_statement, (int[]) null, (n2l.a[]) null, 14);
        if (bq4.e("is_agree_user_agreement", false, 4)) {
            n2l = new n2l(R$string.authorizing_check_details_msg_1, new int[]{com.oplus.gallery.basebiz.R$string.base_ai_personal_privacy_policy}, new n2l.a[]{new qk2(this, 1)}, true);
        } else {
            n2l = new n2l(R$string.authorizing_check_details_msg_2, new int[]{com.oplus.gallery.basebiz.R$string.base_user_agreement, com.oplus.gallery.basebiz.R$string.base_ai_personal_privacy_policy}, new n2l.a[]{new pnk(this), new qnk(this)}, true);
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
        qld qld = new qld(context, 16);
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
            new a7l.a((Object) this.e, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
        }
    }
}
