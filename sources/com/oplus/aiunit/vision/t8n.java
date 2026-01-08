package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.n2l;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DialogInterceptors.kt */
/* loaded from: classes8.dex */
public final class t8n extends um1<Bundle> {
    public final Context e;
    public final ei5 f = null;

    /* compiled from: DialogInterceptors.kt */
    @SourceDebugExtension({"SMAP\nDialogInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogInterceptors.kt\ncom/oplus/gallery/business_lib/ui/dialog/authoring/UserAgreementDialogInterceptor$createAlert$builder$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,541:1\n29#2:542\n81#3:543\n*S KotlinDebug\n*F\n+ 1 DialogInterceptors.kt\ncom/oplus/gallery/business_lib/ui/dialog/authoring/UserAgreementDialogInterceptor$createAlert$builder$1\n*L\n285#1:542\n285#1:543\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements d3a<r8n> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ t8n f10253a;

        public a(t8n t8n) {
            this.f10253a = t8n;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX DEBUG: Type inference failed for r0v4. Raw type applied. Possible types: com.oplus.aiunit.vision.a3a$a<D>, com.oplus.aiunit.vision.a3a$a */
        /* JADX WARN: Type inference failed for: r4v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r4v9 */
        @Override // com.oplus.aiunit.vision.d3a
        public final void a(y2a y2a) {
            GalleryApplication galleryApplication;
            Object obj;
            Intrinsics.checkNotNullParameter((r8n) y2a, "alert");
            t8n t8n = this.f10253a;
            Context applicationContext = t8n.e.getApplicationContext();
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
                    yla.T();
                    ei5 ei5 = t8n.f;
                    if (ei5 != null) {
                        ei5.b();
                    }
                    a3a.a aVar = t8n.f10877a;
                    if (aVar != null) {
                        aVar.a(t8n.b, t8n.d);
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

    /* compiled from: DialogInterceptors.kt */
    /* loaded from: classes8.dex */
    public static final class b implements b3a<r8n> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ t8n f10254a;

        public b(t8n t8n) {
            this.f10254a = t8n;
        }

        @Override // com.oplus.aiunit.vision.b3a
        public final void a(y2a y2a) {
            r8n r8n = (r8n) y2a;
            Intrinsics.checkNotNullParameter(r8n, "alert");
            t8n t8n = this.f10254a;
            z2a z2a = t8n.b;
            if (z2a != null) {
                z2a.a(r8n.b);
            }
            ei5 ei5 = t8n.f;
            if (ei5 != null) {
                ei5.a();
            }
        }
    }

    /* compiled from: DialogInterceptors.kt */
    /* loaded from: classes8.dex */
    public static final class c implements pca<r8n> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ t8n f10255a;

        public c(t8n t8n) {
            this.f10255a = t8n;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x003d, code lost:
            if (r5 == 1) goto L_0x0041;
         */
        @Override // com.oplus.aiunit.vision.pca
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean a(com.oplus.aiunit.vision.y2a r4, int r5, android.view.KeyEvent r6) {
            /*
                r3 = this;
                com.oplus.aiunit.vision.r8n r4 = (com.oplus.aiunit.vision.r8n) r4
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
                java.lang.String r2 = "UserAgreementDialogInterceptor"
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
                com.oplus.aiunit.vision.t8n r3 = r3.f10255a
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
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.t8n.c.a(com.oplus.aiunit.vision.y2a, int, android.view.KeyEvent):boolean");
        }
    }

    public t8n(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        if (bq4.e("is_region_cn", false, 6) || bq4.e("is_authorize_access_ai_eliminate", false, 4)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        n2l n2l;
        if (bq4.e("is_agree_user_agreement", false, 4)) {
            n2l = new n2l(R$string.base_ai_eliminate_dialog_message_with_privacy, new int[]{R$string.base_ai_personal_privacy_policy}, new n2l.a[]{new znk(this)}, true);
        } else {
            n2l = new n2l(R$string.base_ai_eliminate_dialog_message_with_agreement_and_privacy, new int[]{R$string.base_user_agreement, R$string.base_ai_personal_privacy_policy}, new n2l.a[]{new s8n(this), new bok(this)}, true);
        }
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        int i = R$string.base_permission_statement_dialog_title;
        int i2 = com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_agree_and_use;
        int i3 = com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_disagree;
        Intrinsics.checkNotNullParameter(n2l, "spanParams");
        a aVar = new a(this);
        b bVar = new b(this);
        c cVar = new c(this);
        r8n r8n = new r8n(context, 4);
        r8n.c = i;
        r8n.d = i3;
        r8n.e = i2;
        r8n.f = n2l;
        r8n.g = bVar;
        r8n.h = aVar;
        r8n.i = cVar;
        return r8n;
    }

    public final void d() {
        if (e01.j().b() != null) {
            new a7l.a((Object) this, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
        }
    }
}
