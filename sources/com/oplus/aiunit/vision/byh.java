package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.baidu.mapapi.http.HttpClient;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.settingpage.R$string;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;

/* compiled from: PrivacyPolicyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class byh {
    public static final String d;
    public static final boolean e = bq4.e("is_realme_brand", false, 6);

    /* renamed from: a  reason: collision with root package name */
    public final Context f2587a;
    public final View b;
    public final Lazy c = LazyKt.lazy(new b(this));

    /* compiled from: PrivacyPolicyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Context f2588a;
        public final Handler b;
        public final View c;

        public a(Context context, Handler handler, View view) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(handler, "handler");
            this.f2588a = context;
            this.b = handler;
            this.c = view;
        }

        @SuppressLint({"StringFormatInvalid"})
        public final void a(FileOutputStream fileOutputStream) {
            int i;
            String str;
            int i2;
            int i3;
            int i4;
            Context context = this.f2588a;
            String string = context.getResources().getString(R$string.settings_privacy_statement_6_0_0_0_gallery04);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Charset charset = Charsets.UTF_8;
            yxh.b(xn.b(string, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_6_0_0_0_gallery05, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_6_0_0_0_gallery06, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_7_0_0_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_7_0_0_0_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_8_0_0_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_8_0_0_0_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_8_0_0_0_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_9_0_0_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string2 = context.getString(R$string.settings_privacy_statement_9_0_0_0_gallery02);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String format = String.format(string2, Arrays.copyOf(new Object[]{context.getString(R$string.setting_pref_personanl_privacy_policy_title)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            byte[] bytes = format.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            byte[] bytes2 = HttpClient.NEWLINE.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            fileOutputStream.write(bytes2);
            yxh.b(context.getResources(), R$string.settings_privacy_statement_9_0_0_0_gallery05, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            Resources b = xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context);
            boolean z = byh.e;
            if (z) {
                i = R$string.settings_privacy_statement_130_gallery_realme;
            } else {
                i = R$string.settings_privacy_statement_130_gallery;
            }
            String string3 = b.getString(i);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            if (bq4.e("is_realme_brand", false, 6)) {
                str = "https://www.realme.com/cn/privacy-feedback";
            } else {
                str = "https://www.oppo.com/cn/privacy-feedback/";
            }
            String format2 = String.format(string3, Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
            byte[] bytes3 = format2.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
            fileOutputStream.write(bytes3);
            byte[] bytes4 = HttpClient.NEWLINE.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
            fileOutputStream.write(bytes4);
            yn.b(context, R$string.settings_privacy_statement_9_0_0_0_gallery06, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            Resources b2 = xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context);
            if (z) {
                i2 = R$string.settings_privacy_statement_company_name_gallery_realme;
            } else {
                i2 = R$string.settings_privacy_statement_company_name_gallery;
            }
            yxh.b(b2, i2, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            Resources b3 = xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context);
            if (z) {
                i3 = R$string.settings_privacy_statement_company_address_gallery_realme;
            } else {
                i3 = R$string.settings_privacy_statement_company_address_gallery;
            }
            yxh.b(b3, i3, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            Resources b4 = xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context);
            if (z) {
                i4 = R$string.settings_privacy_statement_post_code_gallery_realme;
            } else {
                i4 = R$string.settings_privacy_statement_post_code_gallery;
            }
            yxh.b(b4, i4, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            byte[] bytes5 = HttpClient.NEWLINE.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes5, "getBytes(...)");
            fileOutputStream.write(bytes5);
            fileOutputStream.flush();
            fileOutputStream.close();
        }

        public final void b(FileOutputStream fileOutputStream) {
            Context context = this.f2588a;
            String string = context.getResources().getString(R$string.settings_privacy_statement_3_0_0_0_gallery01);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Charset charset = Charsets.UTF_8;
            byte[] bytes = string.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            byte[] bytes2 = HttpClient.NEWLINE.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            fileOutputStream.write(bytes2);
            yxh.b(context.getResources(), R$string.settings_privacy_statement_3_0_0_0_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_3_0_0_0_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            String string2 = xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context).getString(R$string.settings_privacy_statement_3_0_0_0_gallery04);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            byte[] bytes3 = string2.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
            fileOutputStream.write(bytes3);
            String string3 = context.getResources().getString(R$string.settings_privacy_statement_thrid_party_info_sharing_gallery);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            byte[] bytes4 = string3.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
            fileOutputStream.write(bytes4);
            yxh.b(context.getResources(), R$string.settings_privacy_statement_3_0_0_0_gallery05, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_4_0_0_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_4_0_0_0_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            String string4 = xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context).getString(R$string.settings_privacy_statement_4_0_0_0_gallery03);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            byte[] bytes5 = string4.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes5, "getBytes(...)");
            fileOutputStream.write(bytes5);
            yxh.b(context.getResources(), R$string.settings_privacy_statement_4_0_0_0_gallery04, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_5_0_0_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            String string5 = xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context).getString(R$string.settings_privacy_statement_5_0_0_0_gallery02);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            byte[] bytes6 = string5.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes6, "getBytes(...)");
            fileOutputStream.write(bytes6);
            String string6 = context.getResources().getString(R$string.settings_privacy_statement_5_0_0_0_gallery03);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            byte[] bytes7 = string6.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes7, "getBytes(...)");
            fileOutputStream.write(bytes7);
            yxh.b(context.getResources(), R$string.settings_privacy_statement_5_0_0_0_gallery04, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_5_0_0_0_gallery05, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_5_0_0_0_gallery06, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_5_0_0_0_gallery07, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_5_0_0_0_gallery08, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_5_0_0_0_gallery09, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_5_0_0_0_gallery10, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_6_0_0_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            String string7 = xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context).getString(R$string.settings_privacy_statement_6_0_0_0_gallery02);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            byte[] bytes8 = string7.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes8, "getBytes(...)");
            fileOutputStream.write(bytes8);
            yxh.b(context.getResources(), R$string.settings_privacy_statement_6_0_0_0_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
            zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
        }
    }

    /* compiled from: PrivacyPolicyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<a> {
        final /* synthetic */ byh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(byh byh) {
            super(0);
            this.this$0 = byh;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0.f2587a, new Handler(Looper.getMainLooper()), this.this$0.b);
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(OplusEnvironment.g());
        d = vdo.a(sb, tt7.c, "Documents");
        bq4.e("is_show_special_company_name", false, 6);
    }

    public byh(Context context, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        this.f2587a = context;
        this.b = view;
    }
}
