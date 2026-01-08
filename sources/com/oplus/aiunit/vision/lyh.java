package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import co.polarr.processing.R;
import com.baidu.mapapi.http.HttpClient;
import com.coui.component.privacypolicy.COUIPrivacyPolicyView;
import com.oplus.aiunit.vision.byh;
import com.oplus.gallery.settingpage.R$string;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;

/* compiled from: PrivacyPolicyViewContentImpl.kt */
/* loaded from: classes10.dex */
public final class lyh extends Lambda implements Function1<COUIPrivacyPolicyView.Section, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ byh this$0;

    /* compiled from: PrivacyPolicyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;
        final /* synthetic */ byh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, byh byh) {
            super(1);
            this.$context = context;
            this.this$0 = byh;
        }

        public static final void invoke$lambda$0(byh byh, View view) {
            int i;
            String str;
            Intrinsics.checkNotNullParameter(byh, "this$0");
            byh.a aVar = (byh.a) byh.c.getValue();
            StringBuilder sb = new StringBuilder();
            Context context = aVar.f2588a;
            Resources resources = context.getResources();
            int i2 = R$string.settings_privacy_statement_title_gallery;
            sb.append(resources.getString(i2));
            sb.append('_');
            sb.append(context.getResources().getString(R.string.app_name));
            sb.append(".txt");
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(byh.d);
            String a2 = vdo.a(sb3, tt7.c, sb2);
            tt7 i3 = pv7.i(a2);
            if (i3 != null) {
                long currentTimeMillis = System.currentTimeMillis();
                FileOutputStream fileOutputStream = new FileOutputStream(a2);
                String string = context.getResources().getString(i2);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Charset charset = Charsets.UTF_8;
                byte[] bytes = string.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                fileOutputStream.write(bytes);
                byte[] bytes2 = HttpClient.NEWLINE.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                fileOutputStream.write(bytes2);
                yxh.b(context.getResources(), R$string.settings_privacy_statement_title_gallery05, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_title_gallery06, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_update_title, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_update_content3, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_update_content4, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string2 = context.getResources().getString(R$string.settings_privacy_statement_title_gallery13);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                Object[] objArr = new Object[2];
                Resources resources2 = context.getResources();
                boolean z = byh.e;
                if (z) {
                    i = R$string.settings_privacy_statement_013_002_gallery_realme;
                } else {
                    i = R$string.settings_privacy_statement_013_002_gallery;
                }
                objArr[0] = resources2.getString(i);
                Resources resources3 = context.getResources();
                int i4 = R$string.settings_privacy_statement_title_gallery14;
                objArr[1] = resources3.getString(i4);
                String format = String.format(string2, Arrays.copyOf(objArr, 2));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                byte[] bytes3 = format.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                fileOutputStream.write(bytes3);
                String string3 = context.getResources().getString(i4);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                byte[] bytes4 = string3.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                fileOutputStream.write(bytes4);
                byte[] bytes5 = HttpClient.NEWLINE.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes5, "getBytes(...)");
                fileOutputStream.write(bytes5);
                if (z) {
                    yxh.b(context.getResources(), R$string.settings_privacy_statement_title_gallery15_realme, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                } else {
                    yxh.b(context.getResources(), R$string.settings_privacy_statement_title_gallery15, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                }
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                if (z) {
                    yxh.b(context.getResources(), R$string.settings_privacy_statement_title_gallery16_realme, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                } else {
                    yxh.b(context.getResources(), R$string.settings_privacy_statement_title_gallery16, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                }
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_0_0_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_0_0_0_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_1_0_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_2_0_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_0_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                String string4 = xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context).getString(R$string.settings_privacy_statement_1_3_0_0_gallery02);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                byte[] bytes6 = string4.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes6, "getBytes(...)");
                fileOutputStream.write(bytes6);
                String string5 = context.getResources().getString(R$string.settings_privacy_statement_collection_of_person_info_gallery);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                byte[] bytes7 = string5.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes7, "getBytes(...)");
                fileOutputStream.write(bytes7);
                String string6 = context.getResources().getString(R$string.settings_privacy_statement_1_3_0_0_gallery03);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                byte[] bytes8 = string6.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes8, "getBytes(...)");
                fileOutputStream.write(bytes8);
                yxh.b(context.getResources(), R$string.settings_privacy_statement_1_3_0_0_gallery04, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                String string7 = xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context).getString(R$string.settings_privacy_statement_1_3_0_0_gallery05);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                byte[] bytes9 = string7.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes9, "getBytes(...)");
                fileOutputStream.write(bytes9);
                String string8 = context.getResources().getString(R$string.settings_privacy_statement_1_3_0_0_gallery06);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                byte[] bytes10 = string8.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes10, "getBytes(...)");
                fileOutputStream.write(bytes10);
                yxh.b(context.getResources(), R$string.settings_privacy_statement_1_3_0_0_gallery07, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_0_0_gallery08, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_0_0_gallery09, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_1_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_1_0_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_1_0_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_1_0_gallery04, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_1_1_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_1_1_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_1_2_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_1_2_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_1_3_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_1_3_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                byte[] bytes11 = HttpClient.NEWLINE.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes11, "getBytes(...)");
                fileOutputStream.write(bytes11);
                byte[] bytes12 = HttpClient.NEWLINE.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes12, "getBytes(...)");
                fileOutputStream.write(bytes12);
                yxh.b(context.getResources(), R$string.settings_privacy_statement_1_3_1_5_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_1_5_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_1_6_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_1_6_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_1_7_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_1_7_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_1_8_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_1_8_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                if (bq4.e("feature_privacy_is_support_caption", false, 6)) {
                    yxh.b(context.getResources(), R$string.settings_privacy_statement_1_3_1_9_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                    yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_1_9_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                    zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                }
                yxh.b(context.getResources(), R$string.settings_privacy_statement_1_3_2_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_2_2_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_2_2_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_2_2_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_2_3_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_2_3_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_2_3_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_2_4_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                if (z) {
                    yxh.b(context.getResources(), R$string.realme_settings_privacy_statement_1_3_2_4_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                    yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_2_5_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                    yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.realme_settings_privacy_statement_1_3_2_5_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                    zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                } else {
                    yxh.b(context.getResources(), R$string.settings_privacy_statement_1_3_2_4_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                    yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_2_5_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                    yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_2_5_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                    zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                }
                yxh.b(context.getResources(), R$string.settings_privacy_statement_1_3_2_6_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_2_6_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_2_7_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_2_7_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_2_8_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_2_8_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_2_9_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                if (bq4.e("feature_is_support_ai_composition", false, 6)) {
                    if (!bq4.e("feature_is_support_ai_lighting", false, 6)) {
                        str = context.getString(R$string.settings_privacy_statement_1_3_2_9_gallery03_v2);
                    } else if (bq4.e("feature_is_support_live_photo_slow_motion", false, 6)) {
                        str = context.getString(R$string.settings_privacy_statement_1_3_2_9_gallery02_v5);
                    } else {
                        str = context.getString(R$string.settings_privacy_statement_1_3_2_9_gallery03_v4);
                    }
                } else if (bq4.e("feature_is_support_ai_lighting", false, 6)) {
                    str = context.getString(R$string.settings_privacy_statement_1_3_2_9_gallery03_v3);
                } else {
                    str = context.getString(R$string.settings_privacy_statement_1_3_2_9_gallery03);
                }
                Intrinsics.checkNotNull(str);
                byte[] bytes13 = str.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes13, "getBytes(...)");
                fileOutputStream.write(bytes13);
                byte[] bytes14 = HttpClient.NEWLINE.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes14, "getBytes(...)");
                fileOutputStream.write(bytes14);
                yxh.b(context.getResources(), R$string.settings_privacy_statement_1_3_3_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_3_0_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_3_1_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_3_1_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_0_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_1_gallery00, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_1_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_1_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_1_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_1_gallery04, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_1_gallery05, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_2_gallery00, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_2_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_2_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_2_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_2_gallery04, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_2_gallery05, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_3_gallery00, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_3_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_3_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_3_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_3_gallery04, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_3_gallery05, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_4_gallery00, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_4_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_4_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_4_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_4_gallery04, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_4_gallery05, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_1_3_4_4_gallery06, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_5_gallery00, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_5_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_5_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_5_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_5_gallery04, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_5_gallery05, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_5_gallery06, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_6_gallery00, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_6_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_6_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_6_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_6_gallery04, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_6_gallery05, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_6_gallery06, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_7_gallery00, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_7_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_7_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_7_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_7_gallery04, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_7_gallery05, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                zxh.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream);
                yn.b(context, R$string.settings_privacy_statement_1_3_4_7_gallery06, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_2_1_0_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                String string9 = xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context).getString(R$string.settings_privacy_statement_2_1_0_0_gallery02);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                byte[] bytes15 = string9.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes15, "getBytes(...)");
                fileOutputStream.write(bytes15);
                yxh.b(context.getResources(), R$string.settings_privacy_statement_2_1_0_0_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_2_2_0_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_2_2_0_0_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_2_2_0_0_gallery03, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_2_2_1_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_2_2_1_0_gallery02, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_2_2_2_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                yxh.b(xn.b(HttpClient.NEWLINE, charset, "getBytes(...)", fileOutputStream, context), R$string.settings_privacy_statement_2_2_3_0_gallery01, "getString(...)", charset, "getBytes(...)", fileOutputStream);
                byte[] bytes16 = HttpClient.NEWLINE.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes16, "getBytes(...)");
                fileOutputStream.write(bytes16);
                aVar.b(fileOutputStream);
                aVar.a(fileOutputStream);
                aVar.b.post(new aqi(5, aVar, i3));
                kg8.c("PrivacyPolicyViewContentImpl_Domestic", 3, new ayh(currentTimeMillis));
            }
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            String string = this.$context.getString(R$string.settings_privacy_statement_title_gallery01);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            wxh f = fq4.f(textView, string);
            Context context = this.$context;
            int i = R$string.settings_privacy_statement_title_gallery02;
            f.append((CharSequence) context.getString(i));
            String string2 = this.$context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            wxh.a(f, string2, new jm2(this.this$0, 3));
            return f;
        }
    }

    /* compiled from: PrivacyPolicyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(1);
            this.$context = context;
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            String string = this.$context.getString(R$string.settings_privacy_statement_title_gallery05);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: PrivacyPolicyViewContentImpl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(1);
            this.$context = context;
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            String string = this.$context.getString(R$string.settings_privacy_statement_title_gallery06);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lyh(Context context, byh byh) {
        super(1);
        this.$context = context;
        this.this$0 = byh;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(COUIPrivacyPolicyView.Section section) {
        invoke(section);
        return Unit.INSTANCE;
    }

    public final void invoke(COUIPrivacyPolicyView.Section section) {
        Intrinsics.checkNotNullParameter(section, "$this$section");
        zk2.a(section, new a(this.$context, this.this$0));
        zk2.a(section, new b(this.$context));
        zk2.a(section, new c(this.$context));
    }
}
