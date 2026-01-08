package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import com.baidu.mapapi.http.HttpClient;
import com.coui.component.privacypolicy.COUIPrivacyPolicyView;
import com.oplus.gallery.settingpage.R$dimen;
import com.oplus.gallery.settingpage.R$string;
import com.oplus.gallery.settingpage.ThirdPartyInfoSharingActivity;
import com.support.appcompat.R$color;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThirdPartyInfoSharingActivity.kt */
/* loaded from: classes10.dex */
public final class o0m extends Lambda implements Function1<COUIPrivacyPolicyView.Section, Unit> {
    final /* synthetic */ String[] $collectionInfoStringArray;
    final /* synthetic */ String[] $getCollectionInfoStringArray;
    final /* synthetic */ String[] $getPermissionStringArray;
    final /* synthetic */ int $index;
    final /* synthetic */ String[] $methodStringArray;
    final /* synthetic */ String[] $privacyPolicyLinkStringArray;
    final /* synthetic */ String[] $sdkNameStringArray;
    final /* synthetic */ String[] $sdkNameTitleStringArray;
    final /* synthetic */ String[] $sdkTitleStringArray;
    final /* synthetic */ String[] $thirdPartyNameStringArray;
    final /* synthetic */ String[] $usePurposeStringArray;
    final /* synthetic */ String[] $useScenesStringArray;
    final /* synthetic */ String[] $websiteLinkStringArray;
    final /* synthetic */ ThirdPartyInfoSharingActivity this$0;

    /* compiled from: ThirdPartyInfoSharingActivity.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ int $index;
        final /* synthetic */ String[] $sdkTitleStringArray;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String[] strArr, int i) {
            super(1);
            this.$sdkTitleStringArray = strArr;
            this.$index = i;
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$sectionTitle");
            String str = this.$sdkTitleStringArray[this.$index];
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            return str;
        }
    }

    /* compiled from: ThirdPartyInfoSharingActivity.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<TextView, CharSequence> {
        final /* synthetic */ String[] $collectionInfoStringArray;
        final /* synthetic */ String[] $getCollectionInfoStringArray;
        final /* synthetic */ String[] $getPermissionStringArray;
        final /* synthetic */ int $index;
        final /* synthetic */ String[] $methodStringArray;
        final /* synthetic */ String[] $privacyPolicyLinkStringArray;
        final /* synthetic */ String[] $sdkNameStringArray;
        final /* synthetic */ String[] $sdkNameTitleStringArray;
        final /* synthetic */ String[] $thirdPartyNameStringArray;
        final /* synthetic */ String[] $usePurposeStringArray;
        final /* synthetic */ String[] $useScenesStringArray;
        final /* synthetic */ String[] $websiteLinkStringArray;
        final /* synthetic */ ThirdPartyInfoSharingActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ThirdPartyInfoSharingActivity thirdPartyInfoSharingActivity, String[] strArr, int i, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String[] strArr7, String[] strArr8, String[] strArr9, String[] strArr10, String[] strArr11) {
            super(1);
            this.this$0 = thirdPartyInfoSharingActivity;
            this.$sdkNameTitleStringArray = strArr;
            this.$index = i;
            this.$sdkNameStringArray = strArr2;
            this.$thirdPartyNameStringArray = strArr3;
            this.$collectionInfoStringArray = strArr4;
            this.$getCollectionInfoStringArray = strArr5;
            this.$getPermissionStringArray = strArr6;
            this.$useScenesStringArray = strArr7;
            this.$usePurposeStringArray = strArr8;
            this.$methodStringArray = strArr9;
            this.$websiteLinkStringArray = strArr10;
            this.$privacyPolicyLinkStringArray = strArr11;
        }

        public final CharSequence invoke(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "$this$body");
            textView.setTextColor(this.this$0.getColor(R$color.coui_color_label_secondary));
            String str = this.$sdkNameTitleStringArray[this.$index];
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            SpannableStringBuilder append = fq4.f(textView, str).append((CharSequence) this.$sdkNameStringArray[this.$index]).append((CharSequence) HttpClient.NEWLINE);
            ThirdPartyInfoSharingActivity thirdPartyInfoSharingActivity = this.this$0;
            int i = R$string.pip_third_party_company_name;
            SpannableStringBuilder append2 = append.append((CharSequence) thirdPartyInfoSharingActivity.getString(i)).append((CharSequence) this.$thirdPartyNameStringArray[this.$index]).append((CharSequence) HttpClient.NEWLINE);
            ThirdPartyInfoSharingActivity thirdPartyInfoSharingActivity2 = this.this$0;
            int i2 = R$string.pip_third_party_collection_info_title;
            SpannableStringBuilder append3 = append2.append((CharSequence) thirdPartyInfoSharingActivity2.getString(i2)).append((CharSequence) this.$collectionInfoStringArray[this.$index]).append((CharSequence) HttpClient.NEWLINE);
            ThirdPartyInfoSharingActivity thirdPartyInfoSharingActivity3 = this.this$0;
            int i3 = R$string.pip_get_third_party_collection_info_title;
            SpannableStringBuilder append4 = append3.append((CharSequence) thirdPartyInfoSharingActivity3.getString(i3)).append((CharSequence) this.$getCollectionInfoStringArray[this.$index]).append((CharSequence) HttpClient.NEWLINE);
            ThirdPartyInfoSharingActivity thirdPartyInfoSharingActivity4 = this.this$0;
            int i4 = R$string.pip_third_party_get_permission_title;
            SpannableStringBuilder append5 = append4.append((CharSequence) thirdPartyInfoSharingActivity4.getString(i4)).append((CharSequence) this.$getPermissionStringArray[this.$index]).append((CharSequence) HttpClient.NEWLINE);
            ThirdPartyInfoSharingActivity thirdPartyInfoSharingActivity5 = this.this$0;
            int i5 = R$string.pip_third_party_implement_functions_or_scenarios;
            SpannableStringBuilder append6 = append5.append((CharSequence) thirdPartyInfoSharingActivity5.getString(i5)).append((CharSequence) this.$useScenesStringArray[this.$index]).append((CharSequence) HttpClient.NEWLINE);
            ThirdPartyInfoSharingActivity thirdPartyInfoSharingActivity6 = this.this$0;
            int i6 = R$string.pip_third_party_achieve_purpose;
            SpannableStringBuilder append7 = append6.append((CharSequence) thirdPartyInfoSharingActivity6.getString(i6)).append((CharSequence) this.$usePurposeStringArray[this.$index]).append((CharSequence) HttpClient.NEWLINE);
            ThirdPartyInfoSharingActivity thirdPartyInfoSharingActivity7 = this.this$0;
            int i7 = R$string.pip_third_party_method_title;
            SpannableStringBuilder append8 = append7.append((CharSequence) thirdPartyInfoSharingActivity7.getString(i7)).append((CharSequence) this.$methodStringArray[this.$index]);
            if (!TextUtils.isEmpty(this.$websiteLinkStringArray[this.$index])) {
                wxh f = fq4.f(textView, HttpClient.NEWLINE);
                f.append((CharSequence) this.this$0.getString(R$string.pip_third_party_website_link_title)).append((CharSequence) this.$websiteLinkStringArray[this.$index]);
                String str2 = this.$websiteLinkStringArray[this.$index];
                Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                f.b(str2);
                append8.append((CharSequence) f);
            }
            if (!TextUtils.isEmpty(this.$privacyPolicyLinkStringArray[this.$index])) {
                wxh f2 = fq4.f(textView, HttpClient.NEWLINE);
                f2.append((CharSequence) this.this$0.getString(R$string.pip_third_party_privacy_policy_link_title)).append((CharSequence) this.$privacyPolicyLinkStringArray[this.$index]);
                String str3 = this.$privacyPolicyLinkStringArray[this.$index];
                Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
                f2.b(str3);
                append8.append((CharSequence) f2);
            }
            ThirdPartyInfoSharingActivity thirdPartyInfoSharingActivity8 = this.this$0;
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Intrinsics.checkNotNull(append8);
            String string = thirdPartyInfoSharingActivity8.getString(R$string.pip_third_party_sdk_name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ehc.k(append8, string, context);
            String string2 = thirdPartyInfoSharingActivity8.getString(R$string.pip_third_party_service_type);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            ehc.k(append8, string2, context);
            String string3 = thirdPartyInfoSharingActivity8.getString(i);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            ehc.k(append8, string3, context);
            String string4 = thirdPartyInfoSharingActivity8.getString(i3);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            ehc.k(append8, string4, context);
            String string5 = thirdPartyInfoSharingActivity8.getString(i2);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            ehc.k(append8, string5, context);
            String string6 = thirdPartyInfoSharingActivity8.getString(i4);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            ehc.k(append8, string6, context);
            String string7 = thirdPartyInfoSharingActivity8.getString(i5);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            ehc.k(append8, string7, context);
            String string8 = thirdPartyInfoSharingActivity8.getString(i6);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            ehc.k(append8, string8, context);
            String string9 = thirdPartyInfoSharingActivity8.getString(i7);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            ehc.k(append8, string9, context);
            String string10 = thirdPartyInfoSharingActivity8.getString(R$string.pip_third_party_method_001);
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            ehc.k(append8, string10, context);
            String string11 = thirdPartyInfoSharingActivity8.getString(R$string.pip_third_party_method_002);
            Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
            ehc.k(append8, string11, context);
            String string12 = thirdPartyInfoSharingActivity8.getString(R$string.pip_third_party_collection_info_001);
            Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
            ehc.k(append8, string12, context);
            String string13 = thirdPartyInfoSharingActivity8.getString(R$string.pip_third_party_use_purpose_001);
            Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
            ehc.k(append8, string13, context);
            String string14 = thirdPartyInfoSharingActivity8.getString(R$string.pip_third_party_website_link_title);
            Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
            ehc.k(append8, string14, context);
            String string15 = thirdPartyInfoSharingActivity8.getString(R$string.pip_third_party_privacy_policy_link_title);
            Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
            ehc.k(append8, string15, context);
            return append8;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o0m(String[] strArr, int i, ThirdPartyInfoSharingActivity thirdPartyInfoSharingActivity, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String[] strArr7, String[] strArr8, String[] strArr9, String[] strArr10, String[] strArr11, String[] strArr12) {
        super(1);
        this.$sdkTitleStringArray = strArr;
        this.$index = i;
        this.this$0 = thirdPartyInfoSharingActivity;
        this.$sdkNameTitleStringArray = strArr2;
        this.$sdkNameStringArray = strArr3;
        this.$thirdPartyNameStringArray = strArr4;
        this.$collectionInfoStringArray = strArr5;
        this.$getCollectionInfoStringArray = strArr6;
        this.$getPermissionStringArray = strArr7;
        this.$useScenesStringArray = strArr8;
        this.$usePurposeStringArray = strArr9;
        this.$methodStringArray = strArr10;
        this.$websiteLinkStringArray = strArr11;
        this.$privacyPolicyLinkStringArray = strArr12;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(COUIPrivacyPolicyView.Section section) {
        invoke(section);
        return Unit.INSTANCE;
    }

    public final void invoke(COUIPrivacyPolicyView.Section section) {
        Intrinsics.checkNotNullParameter(section, "$this$section");
        zk2.j(section, new a(this.$sdkTitleStringArray, this.$index)).setTextSize(section.getResources().getFloat(R$dimen.third_party_info_sharing_section_title_text_size));
        zk2.a(section, new b(this.this$0, this.$sdkNameTitleStringArray, this.$index, this.$sdkNameStringArray, this.$thirdPartyNameStringArray, this.$collectionInfoStringArray, this.$getCollectionInfoStringArray, this.$getPermissionStringArray, this.$useScenesStringArray, this.$usePurposeStringArray, this.$methodStringArray, this.$websiteLinkStringArray, this.$privacyPolicyLinkStringArray));
    }
}
