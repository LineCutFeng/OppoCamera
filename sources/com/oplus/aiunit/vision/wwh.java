package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.n2l;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DialogInterceptors.kt */
@SourceDebugExtension({"SMAP\nDialogInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogInterceptors.kt\ncom/oplus/gallery/business_lib/ui/dialog/authoring/PrivacyDialogInterceptor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,541:1\n29#2:542\n29#2:544\n29#2:546\n81#3:543\n81#3:545\n81#3:547\n*S KotlinDebug\n*F\n+ 1 DialogInterceptors.kt\ncom/oplus/gallery/business_lib/ui/dialog/authoring/PrivacyDialogInterceptor\n*L\n135#1:542\n215#1:544\n225#1:546\n135#1:543\n215#1:545\n225#1:547\n*E\n"})
/* loaded from: classes8.dex */
public final class wwh extends he1 {
    public final Context e;
    public final String f;
    public final int g;
    public final ei5 h;
    public final d i;

    /* compiled from: DialogInterceptors.kt */
    @SourceDebugExtension({"SMAP\nDialogInterceptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogInterceptors.kt\ncom/oplus/gallery/business_lib/ui/dialog/authoring/PrivacyDialogInterceptor$createAlert$builder$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,541:1\n29#2:542\n81#3:543\n*S KotlinDebug\n*F\n+ 1 DialogInterceptors.kt\ncom/oplus/gallery/business_lib/ui/dialog/authoring/PrivacyDialogInterceptor$createAlert$builder$1\n*L\n167#1:542\n167#1:543\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements d3a<qld> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ wwh f11887a;

        public a(wwh wwh) {
            this.f11887a = wwh;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r3v10 */
        @Override // com.oplus.aiunit.vision.d3a
        public final void a(y2a y2a) {
            GalleryApplication galleryApplication;
            Object obj;
            Intrinsics.checkNotNullParameter((qld) y2a, "alert");
            wwh wwh = this.f11887a;
            Context applicationContext = wwh.e.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(bja.class);
            } else {
                obj = th;
            }
            bja bja = (bja) obj;
            if (bja != null) {
                try {
                    bja.r8(wwh.f);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(bja, th2);
                    }
                }
            }
            vid.h(true);
            ei5 ei5 = wwh.h;
            if (ei5 != null) {
                ei5.b();
            }
        }
    }

    /* compiled from: DialogInterceptors.kt */
    /* loaded from: classes8.dex */
    public static final class b implements b3a<qld> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ wwh f11888a;

        public b(wwh wwh) {
            this.f11888a = wwh;
        }

        @Override // com.oplus.aiunit.vision.b3a
        public final void a(y2a y2a) {
            qld qld = (qld) y2a;
            Intrinsics.checkNotNullParameter(qld, "alert");
            wwh wwh = this.f11888a;
            wwh.d();
            z2a z2a = wwh.b;
            if (z2a != null) {
                z2a.a(qld.b);
            }
            ei5 ei5 = wwh.h;
            if (ei5 != null) {
                ei5.a();
            }
        }
    }

    /* compiled from: DialogInterceptors.kt */
    /* loaded from: classes8.dex */
    public static final class c implements pca<qld> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ wwh f11889a;

        public c(wwh wwh) {
            this.f11889a = wwh;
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
                java.lang.String r2 = "PrivacyDialogInterceptor"
                com.oplus.aiunit.vision.d3c.a(r0, r4, r2, r1)
                r0 = 4
                r1 = 0
                if (r5 != r0) goto L_0x0056
                if (r6 == 0) goto L_0x0040
                int r5 = r6.getAction()
                r6 = 1
                if (r5 != r6) goto L_0x0040
                goto L_0x0041
            L_0x0040:
                r6 = r1
            L_0x0041:
                if (r6 == 0) goto L_0x0056
                com.oplus.aiunit.vision.wwh r3 = r3.f11889a
                r3.d()
                com.oplus.aiunit.vision.z2a r5 = r3.b
                if (r5 == 0) goto L_0x004f
                r5.a(r4)
            L_0x004f:
                com.oplus.aiunit.vision.ei5 r3 = r3.h
                if (r3 == 0) goto L_0x0056
                r3.a()
            L_0x0056:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wwh.c.a(com.oplus.aiunit.vision.y2a, int, android.view.KeyEvent):boolean");
        }
    }

    /* compiled from: DialogInterceptors.kt */
    /* loaded from: classes8.dex */
    public static final class d extends dn9 {
        public final /* synthetic */ wwh b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(wwh wwh, Handler handler) {
            super(handler);
            this.b = wwh;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            kg8.e("PrivacyDialogInterceptor", "onChange: PrivacyDialogInterceptor", null);
            wwh wwh = this.b;
            wwh.d();
            y2a y2a = wwh.c;
            if (y2a != null) {
                y2a.dismiss();
            }
            a3a.a<D> aVar = wwh.f10877a;
            if (aVar != 0) {
                aVar.a(wwh.b, wwh.d);
            }
        }
    }

    public /* synthetic */ wwh(Context context, int i) {
        this(context, "authorize_request_server_update_and_download", i, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // com.oplus.aiunit.vision.um1, com.oplus.aiunit.vision.a3a
    public final void a(ofi ofi, y2a y2a, z2a z2a, vn0 vn0) {
        GalleryApplication galleryApplication;
        Object obj;
        Intrinsics.checkNotNullParameter(ofi, "next");
        Intrinsics.checkNotNullParameter(y2a, "alert");
        Context context = this.e;
        Context applicationContext = context.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(bja.class);
        } else {
            obj = th;
        }
        bja bja = (bja) obj;
        if (bja != null) {
            try {
                bja.u8(context, this.f, this.i);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        super.a(ofi, y2a, z2a, vn0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        GalleryApplication galleryApplication;
        Object obj;
        boolean z;
        Context applicationContext = this.e.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(bja.class);
        } else {
            obj = th;
        }
        bja bja = (bja) obj;
        if (bja == null) {
            return false;
        }
        try {
            Boolean A1 = bja.A1(this.f);
            if (A1 != null) {
                z = A1.booleanValue();
            } else {
                z = true;
            }
            return !z;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        n2l n2l = new n2l(this.g, (int[]) null, (n2l.a[]) null, 14);
        n2l n2l2 = new n2l(R$string.authorizing_check_details_msg_2, new int[]{R$string.authorizing_privacy_policy, R$string.authorizing_privacy_sharing_list}, new n2l.a[]{new wnk(this, 2), new xnk(this, 1)}, 8);
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        int i = com.oplus.gallery.foundation.authorizing.R$string.authorizing_agree_use_of_privacy_title;
        int i2 = com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_agree_and_use;
        int i3 = com.oplus.gallery.foundation.authorizing.R$string.authorizing_option_disagree;
        Intrinsics.checkNotNullParameter(n2l, "spanParams");
        Intrinsics.checkNotNullParameter(n2l2, "spanParams");
        a aVar = new a(this);
        b bVar = new b(this);
        c cVar = new c(this);
        qld qld = new qld(context, 0);
        qld.c = i;
        qld.d = i3;
        qld.e = i2;
        qld.f = n2l;
        qld.g = n2l2;
        qld.h = bVar;
        qld.i = aVar;
        qld.j = cVar;
        return qld;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final void d() {
        GalleryApplication galleryApplication;
        Object obj;
        Context context = this.e;
        Context applicationContext = context.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(bja.class);
        } else {
            obj = th;
        }
        bja bja = (bja) obj;
        if (bja != null) {
            try {
                bja.R1(context, this.i);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(bja, th2);
                }
            }
        }
    }

    public wwh(Context context, String str, int i, ei5 ei5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "privacy");
        this.e = context;
        this.f = str;
        this.g = i;
        this.h = ei5;
        this.i = new d(this, new Handler(Looper.getMainLooper()));
    }
}
