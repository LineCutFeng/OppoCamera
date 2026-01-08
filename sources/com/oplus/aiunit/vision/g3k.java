package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.i4a;
import com.oplus.backup.sdk.component.plugin.AbstractPlugin;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.business_lib.model.data.config.PhotoPresentType;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SettingsBRComponent.kt */
@SourceDebugExtension({"SMAP\nSettingsBRComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/SettingsBRComponent\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,407:1\n29#2:408\n29#2:410\n29#2:412\n29#2:415\n81#3:409\n81#3:411\n81#3:413\n81#3:416\n1#4:414\n*S KotlinDebug\n*F\n+ 1 SettingsBRComponent.kt\ncom/oplus/gallery/phoneclonepage/br/SettingsBRComponent\n*L\n304#1:408\n308#1:410\n315#1:412\n318#1:415\n304#1:409\n308#1:411\n315#1:413\n318#1:416\n*E\n"})
/* loaded from: classes9.dex */
public final class g3k implements i4a {

    /* compiled from: SettingsBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        @JvmStatic
        public static void a(int i, boolean z) {
            kg8.b("SettingsBRComponent", 3, "restoreSort. sortOrder=" + i + ", existBackConfig=" + z);
            Context context = null;
            if (z) {
                hh2.f5064a = Integer.valueOf(i);
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                zn4.f(context2, "pref_photo_order", i);
                Context context3 = zt4.f13129a;
                if (context3 != null) {
                    context = context3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                zn4.e(context, "pref_photo_order_guide_should_show", false);
                return;
            }
            Context context4 = zt4.f13129a;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context4 = null;
            }
            if (r8j.b(context4, "privacy_policy_alert", "privacy_policy_alert_should_show", true)) {
                kg8.b("SettingsBRComponent", 3, "restoreSort. enable order guide.");
                Context context5 = zt4.f13129a;
                if (context5 != null) {
                    context = context5;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                zn4.e(context, "pref_photo_order_guide_should_show", true);
                return;
            }
            Context context6 = zt4.f13129a;
            if (context6 != null) {
                context = context6;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            zn4.e(context, "pref_photo_order_guide_should_show", false);
        }
    }

    /* compiled from: SettingsBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class b {
        @SerializedName("netWorkSwitchStatus")

        /* renamed from: a  reason: collision with root package name */
        private Boolean f4408a;
        @SerializedName("locationInfoEraseSwitchStatus")
        private Boolean b;
        @SerializedName("shotInfoEraseSwitchStatus")
        private Boolean c;
        @SerializedName("heifConvertSwitchStatus")
        private Boolean d;
        @SerializedName("hdrConvertSwitchStatus")
        private Boolean e;
        @SerializedName("videoAutoSwitchStatus")
        private Boolean f;
        @SerializedName("cardCaseSwitchStatus")
        private Boolean g;
        @SerializedName("localHdrSwitchStatus")
        private Boolean h;
        @SerializedName("accountUserId")
        private String i;
        @SerializedName("isAlbumSyncSwitchOpen")
        private Boolean j;
        @SerializedName("isGprsSyncEnable")
        private Boolean k;
        @SerializedName("isUploadBigFileAllowed")
        private Boolean l;
        @SerializedName("isSlimmingEnable")
        private Boolean m;
        @SerializedName("isSharedAlbumSwitchOpen")
        private Boolean n;
        @SerializedName("isShowSafeBoxAlbum")
        private Boolean o;
        @SerializedName("photoPresentType")
        private Integer p;
        @SerializedName("versionCode")
        private Integer q = -1;

        public final void A(Boolean bool) {
            this.c = bool;
        }

        public final void B(Boolean bool) {
            this.o = bool;
        }

        public final void C(Boolean bool) {
            this.m = bool;
        }

        public final void D(Boolean bool) {
            this.l = bool;
        }

        public final void E(Integer num) {
            this.q = num;
        }

        public final void F(Boolean bool) {
            this.f = bool;
        }

        public final String a() {
            return this.i;
        }

        public final Boolean b() {
            return this.g;
        }

        public final Boolean c() {
            return this.e;
        }

        public final Boolean d() {
            return this.h;
        }

        public final Boolean e() {
            return this.d;
        }

        public final Boolean f() {
            return this.b;
        }

        public final Boolean g() {
            return this.f4408a;
        }

        public final Integer h() {
            return this.p;
        }

        public final Boolean i() {
            return this.c;
        }

        public final Boolean j() {
            return this.f;
        }

        public final Boolean k() {
            return this.j;
        }

        public final Boolean l() {
            return this.k;
        }

        public final Boolean m() {
            return this.n;
        }

        public final Boolean n() {
            return this.o;
        }

        public final Boolean o() {
            return this.m;
        }

        public final void p(String str) {
            this.i = str;
        }

        public final void q(Boolean bool) {
            this.j = bool;
        }

        public final void r(Boolean bool) {
            this.g = bool;
        }

        public final void s(Boolean bool) {
            this.k = bool;
        }

        public final void t(Boolean bool) {
            this.e = bool;
        }

        public final void u(Boolean bool) {
            this.h = bool;
        }

        public final void v(Boolean bool) {
            this.d = bool;
        }

        public final void w(Boolean bool) {
            this.b = bool;
        }

        public final void x(Boolean bool) {
            this.f4408a = bool;
        }

        public final void y(Integer num) {
            this.p = num;
        }

        public final void z(Boolean bool) {
            this.n = bool;
        }
    }

    /* compiled from: SettingsBRComponent.kt */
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
            return "restoreConfig: err " + this.$configStr;
        }
    }

    /* compiled from: SettingsBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ String $configStr;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.$configStr = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "restoreConfig: data is null " + this.$configStr;
        }
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final String a(Context context, AbstractPlugin abstractPlugin, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Intrinsics.checkNotNullParameter(abstractPlugin, "plugin");
        b bVar = new b();
        bVar.x(Boolean.valueOf(vid.d()));
        Context context2 = zt4.f13129a;
        Context context3 = null;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        bVar.w(Boolean.valueOf(zn4.b(context2, "pref_security_share_send_erase_location", false)));
        Context context4 = zt4.f13129a;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context4 = null;
        }
        bVar.A(Boolean.valueOf(zn4.b(context4, "pref_security_share_send_erase_take_photo", false)));
        ax9.a();
        if (ax9.b) {
            ax9.a();
            bVar.v(Boolean.valueOf(ax9.c));
        }
        if (ps7.k()) {
            bVar.t(Boolean.valueOf(xl9.a()));
        }
        bVar.F(Boolean.valueOf(zbn.b()));
        if (ps7.j()) {
            Context context5 = zt4.f13129a;
            if (context5 != null) {
                context3 = context5;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            if (w63.f(context3)) {
                bVar.r(Boolean.TRUE);
            }
        }
        if (bq4.e("feature_is_support_local_hdr", false, 6)) {
            bVar.u(Boolean.valueOf(bq4.e("local_hdr_switch_read", false, 6)));
        }
        ICloudSyncProxyDM c2 = e01.c();
        kg8.b("SettingsBRComponent", 3, "getBackConfig, old phone isLogin:" + c2.u());
        if (c2.u()) {
            bVar.p(c2.c0());
            bVar.q(Boolean.valueOf(c2.b1()));
            bVar.s(Boolean.valueOf(c2.e()));
            bVar.C(c2.z());
            bVar.z(Boolean.valueOf(e01.l().b()));
            bVar.D(Boolean.TRUE);
        }
        if (bq4.a("show_safe_box_album")) {
            kg8.b("SettingsBRComponent", 3, "getBackConfig, old phone has show_sage_box_album");
            bVar.B(Boolean.valueOf(bq4.d("show_safe_box_album", true, true)));
        }
        if (bq4.a("photo_view_present_type")) {
            bVar.y(Integer.valueOf(bq4.f("photo_view_present_type", PhotoPresentType.NIL.value())));
        }
        bVar.E(1);
        String str2 = ydb.h(bVar).toString();
        boolean o = ehc.o(abstractPlugin.getFileDescriptor(str + "/Gallery/Settings/config"), str2);
        v8n.f11143a.C(0, "SettingsBRComponent", str2, o);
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
        String j = ehc.j(abstractPlugin.getFileDescriptor(str + "/Gallery/Settings/config"));
        if (j == null) {
            return "io_exception";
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
            return "io_exception";
        }
        kg8.q("SettingsBRComponent", r1, new h3k(j));
        return "io_exception";
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final aj1 c(AbstractPlugin abstractPlugin, String str) {
        return i4a.a.b(str, abstractPlugin);
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final aj1 d() {
        return i4a.a.a();
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Throwable, android.database.ContentObserver] */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0031  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(android.content.Context r12, java.lang.String r13) {
        /*
        // Method dump skipped, instructions count: 677
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g3k.e(android.content.Context, java.lang.String):boolean");
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final void onCancel() {
    }
}
