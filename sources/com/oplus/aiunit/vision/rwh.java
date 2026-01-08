package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.i4a;
import com.oplus.backup.sdk.component.plugin.AbstractPlugin;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PrivacyBRComponent.kt */
@SourceDebugExtension({"SMAP\nPrivacyBRComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/PrivacyBRComponent\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,349:1\n29#2:350\n29#2:352\n29#2:354\n29#2:356\n29#2:358\n81#3:351\n81#3:353\n81#3:355\n81#3:357\n81#3:359\n*S KotlinDebug\n*F\n+ 1 PrivacyBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/PrivacyBRComponent\n*L\n76#1:350\n163#1:352\n167#1:354\n214#1:356\n259#1:358\n76#1:351\n163#1:353\n167#1:355\n214#1:357\n259#1:359\n*E\n"})
/* loaded from: classes9.dex */
public final class rwh implements i4a {

    /* compiled from: PrivacyBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        @SerializedName("privacyPolicyAlertShouldShow")
        private Boolean b;
        @SerializedName("authorizeRequestServerUpdateAndDownload")
        private Boolean d;
        @SerializedName("authorizeLocationResolve")
        private Boolean e;
        @SerializedName("authorizeAiRepair")
        private Boolean f;
        @SerializedName("authorizeAiIdPhoto")
        private Boolean g;
        @SerializedName("authorizeGetUsualLocation")
        private Boolean h;
        @SerializedName("authorizeShareAlbum")
        private Boolean i;
        @SerializedName("authorizeEnhanceText")
        private Boolean j;
        @SerializedName("authorizeTextCcrService")
        private Boolean k;
        @SerializedName("authorizeFaceScan")
        private Boolean l;
        @SerializedName("authorizeTravelScan")
        private Boolean m;
        @SerializedName("authorizeGalleryMap")
        private Boolean n;
        @SerializedName("authorizeCloudSync")
        private Boolean o;
        @SerializedName("authorizeAccessMedia")
        private Boolean p;
        @SerializedName("authorizeOLiveSlowMotion")
        private Boolean q;
        @SerializedName("codeDefinitionPrivacyStatementVersion")

        /* renamed from: a  reason: collision with root package name */
        private Integer f9673a = -1;
        @SerializedName("userAgreePrivacyStatementVersion")
        private Integer c = -1;

        public final void A(Boolean bool) {
            this.i = bool;
        }

        public final void B(Boolean bool) {
            this.k = bool;
        }

        public final void C(Boolean bool) {
            this.m = bool;
        }

        public final void D(Integer num) {
            this.f9673a = num;
        }

        public final void E(Boolean bool) {
            this.b = bool;
        }

        public final void F(Integer num) {
            this.c = num;
        }

        public final Boolean a() {
            return this.p;
        }

        public final Boolean b() {
            return this.g;
        }

        public final Boolean c() {
            return this.f;
        }

        public final Boolean d() {
            return this.o;
        }

        public final Boolean e() {
            return this.j;
        }

        public final Boolean f() {
            return this.l;
        }

        public final Boolean g() {
            return this.n;
        }

        public final Boolean h() {
            return this.h;
        }

        public final Boolean i() {
            return this.e;
        }

        public final Boolean j() {
            return this.d;
        }

        public final Boolean k() {
            return this.i;
        }

        public final Boolean l() {
            return this.k;
        }

        public final Boolean m() {
            return this.m;
        }

        public final Integer n() {
            return this.f9673a;
        }

        public final Boolean o() {
            return this.b;
        }

        public final Integer p() {
            return this.c;
        }

        public final void q(Boolean bool) {
            this.p = bool;
        }

        public final void r(Boolean bool) {
            this.g = bool;
        }

        public final void s(Boolean bool) {
            this.f = bool;
        }

        public final void t(Boolean bool) {
            this.o = bool;
        }

        public final void u(Boolean bool) {
            this.j = bool;
        }

        public final void v(Boolean bool) {
            this.l = bool;
        }

        public final void w(Boolean bool) {
            this.n = bool;
        }

        public final void x(Boolean bool) {
            this.h = bool;
        }

        public final void y(Boolean bool) {
            this.e = bool;
        }

        public final void z(Boolean bool) {
            this.d = bool;
        }
    }

    /* compiled from: PrivacyBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $configStr;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.$configStr = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "restoreConfig: err " + this.$configStr;
        }
    }

    /* compiled from: PrivacyBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $configStr;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.$configStr = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "restoreConfig: data is null " + this.$configStr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v7 */
    public static void f(Context context, Boolean bool, String str) {
        GalleryApplication galleryApplication;
        Object obj;
        if (bool != null) {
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
                    if (!Intrinsics.areEqual(bool, bja.A1(str))) {
                        if (bool.booleanValue()) {
                            bja.r8(str);
                        } else {
                            bja.K6(str);
                        }
                    }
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
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // com.oplus.aiunit.vision.i4a
    public final String a(Context context, AbstractPlugin abstractPlugin, String str) {
        GalleryApplication galleryApplication;
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Intrinsics.checkNotNullParameter(abstractPlugin, "plugin");
        a aVar = new a();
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
                aVar.D(bja.U7());
                aVar.F(bja.S1());
                aVar.z(bja.A1("authorize_request_server_update_and_download"));
                aVar.y(bja.A1("authorize_location_resolve"));
                aVar.s(bja.A1("authorize_ai_repair"));
                aVar.r(bja.A1("authorize_ai_id_photo"));
                aVar.x(bja.A1("authorize_get_usual_location"));
                aVar.A(bja.A1("authorize_share_album"));
                aVar.u(bja.A1("authorize_enhance_text"));
                aVar.B(bja.A1("authorize_text_ocr_service"));
                aVar.v(bja.A1("authorize_face_scan"));
                aVar.C(bja.A1("authorize_travel_scan"));
                aVar.w(bja.A1("authorize_gallery_map"));
                aVar.t(bja.A1("authorize_cloud_sync"));
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        aVar.E(Boolean.valueOf(r8j.b(context, "privacy_policy_alert", "privacy_policy_alert_should_show", true)));
        aVar.q(Boolean.valueOf(bq4.d("authorize_access_media", false, false)));
        String h = ydb.h(aVar);
        kg8.c("PrivacyBRComponent", 3, new swh(h));
        String str2 = h.toString();
        boolean o = ehc.o(abstractPlugin.getFileDescriptor(str + "/Gallery/Privacy/config"), str2);
        v8n.f11143a.C(0, "PrivacyBRComponent", str2, o);
        if (o) {
            return "success";
        }
        return "io_exception";
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final String b(Context context, AbstractPlugin abstractPlugin, String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Intrinsics.checkNotNullParameter(abstractPlugin, "plugin");
        String j = ehc.j(abstractPlugin.getFileDescriptor(str + "/Gallery/Privacy/config"));
        if (j == null) {
            return "string_parser_exception";
        }
        try {
            Result.Companion companion = Result.Companion;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (e(context, j)) {
            return "success";
        }
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 == null) {
            return "string_parser_exception";
        }
        kg8.m("PrivacyBRComponent", 3, r1, new twh(j));
        return "string_parser_exception";
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final aj1 c(AbstractPlugin abstractPlugin, String str) {
        return i4a.a.b(str, abstractPlugin);
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final aj1 d() {
        return i4a.a.a();
    }

    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Throwable, android.database.ContentObserver] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0049  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(android.content.Context r10, java.lang.String r11) {
        /*
        // Method dump skipped, instructions count: 443
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rwh.e(android.content.Context, java.lang.String):boolean");
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final void onCancel() {
    }
}
