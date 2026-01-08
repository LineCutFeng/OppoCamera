package com.oplus.gallery.settingpage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.coui.appcompat.preference.COUIPreference;
import com.coui.appcompat.preference.COUIPreferenceCategory;
import com.oplus.aiunit.vision.axh;
import com.oplus.aiunit.vision.bxh;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.tgd;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.ywh;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PrivacyInfoCollectDetailActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/settingpage/PrivacyInfoCollectDetailActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "CollectPersonInfoDetailFragment", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPrivacyInfoCollectDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyInfoCollectDetailActivity.kt\ncom/oplus/gallery/settingpage/PrivacyInfoCollectDetailActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,307:1\n27#2,11:308\n*S KotlinDebug\n*F\n+ 1 PrivacyInfoCollectDetailActivity.kt\ncom/oplus/gallery/settingpage/PrivacyInfoCollectDetailActivity\n*L\n65#1:308,11\n*E\n"})
/* loaded from: classes10.dex */
public final class PrivacyInfoCollectDetailActivity extends BaseActivity {

    /* compiled from: PrivacyInfoCollectDetailActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/settingpage/PrivacyInfoCollectDetailActivity$CollectPersonInfoDetailFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BasePreferenceWithAppbarFragment;", "<init>", "()V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nPrivacyInfoCollectDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyInfoCollectDetailActivity.kt\ncom/oplus/gallery/settingpage/PrivacyInfoCollectDetailActivity$CollectPersonInfoDetailFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,307:1\n1549#2:308\n1620#2,3:309\n*S KotlinDebug\n*F\n+ 1 PrivacyInfoCollectDetailActivity.kt\ncom/oplus/gallery/settingpage/PrivacyInfoCollectDetailActivity$CollectPersonInfoDetailFragment\n*L\n236#1:308\n236#1:309,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class CollectPersonInfoDetailFragment extends BasePreferenceWithAppbarFragment {
        public static final /* synthetic */ int j = 0;
        public COUIPopupListWindow g;
        public int h;
        public axh i;

        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
        public final String getTitle() {
            String str;
            Bundle arguments = getArguments();
            if (arguments != null) {
                str = arguments.getString("key_title");
            } else {
                str = null;
            }
            if (str != null) {
                return str;
            }
            String string = getResources().getString(R$string.picture_user_info_detail);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r0v52, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r0v57, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
        public final void onCreatePreferences(Bundle bundle, String str) {
            String str2;
            T t;
            Resources resources;
            String str3;
            Map map;
            String str4;
            String str5;
            String str6;
            String str7;
            String str8;
            String str9;
            String str10;
            Resources resources2;
            super.onCreatePreferences(bundle, str);
            addPreferencesFromResource(R$xml.setting_privacy_collect_detail);
            Bundle arguments = getArguments();
            if (arguments != null) {
                str2 = arguments.getString("key_id");
            } else {
                str2 = null;
            }
            COUIPreferenceCategory cOUIPreferenceCategory = (COUIPreferenceCategory) findPreference("pref_category_key_collect_information_introduce");
            Context context = getContext();
            COUIPopupListWindow cOUIPopupListWindow = this.g;
            if (cOUIPopupListWindow == null) {
                cOUIPopupListWindow = new COUIPopupListWindow(context);
                cOUIPopupListWindow.setUseBackgroundBlur(true);
                cOUIPopupListWindow.setDismissTouchOutside(true);
                cOUIPopupListWindow.setWindowLayoutType(1002);
                this.g = cOUIPopupListWindow;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Context context2 = getContext();
            if (context2 == null || (resources2 = context2.getResources()) == null) {
                t = 0;
            } else {
                t = resources2.getString(R$string.link_personal_last_7_days);
            }
            objectRef.element = t;
            if (cOUIPreferenceCategory != null) {
                cOUIPreferenceCategory.setWidgetLayoutClickListener(new ywh(cOUIPopupListWindow, this, objectRef, cOUIPreferenceCategory, str2));
            }
            Context context3 = getContext();
            bxh bxh = bxh.f2578a;
            if (context3 != null) {
                resources = context3.getResources();
            } else {
                resources = null;
            }
            if (resources == null) {
                map = MapsKt.emptyMap();
                str3 = str2;
            } else {
                Intrinsics.checkNotNullExpressionValue(resources.getString(R$string.question_contact), "getString(...)");
                String string = resources.getString(R$string.help_and_feedback);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = resources.getString(R$string.improve_picture);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = resources.getString(R$string.repair_picture);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = resources.getString(R$string.user_editor_function);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String string5 = resources.getString(R$string.location_information_use);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                String string6 = resources.getString(R$string.location_display);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                String string7 = resources.getString(R$string.user_manager_picture);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                String string8 = resources.getString(R$string.duid_purpose);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                String string9 = resources.getString(R$string.duid_case);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                String string10 = resources.getString(R$string.device_brand_purpose);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                String string11 = resources.getString(R$string.device_brand_case);
                Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                String string12 = resources.getString(R$string.device_purpose);
                Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                String string13 = resources.getString(R$string.device_case);
                Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                String string14 = resources.getString(R$string.rom_purpose);
                Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                String string15 = resources.getString(R$string.rom_case);
                Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                String string16 = resources.getString(R$string.app_version_purpose);
                Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
                String string17 = resources.getString(R$string.app_version_case);
                Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
                String string18 = resources.getString(R$string.text_in_picture_convert);
                Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
                String string19 = resources.getString(R$string.super_text_identify);
                Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
                String string20 = resources.getString(R$string.long_press_text_identify);
                Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
                bxh.f2578a.getClass();
                Lazy lazy = bxh.b;
                if (((Boolean) lazy.getValue()).booleanValue()) {
                    str6 = string20;
                    str7 = resources.getString(R$string.realme_picture_user_purpose);
                } else {
                    str6 = string20;
                    str7 = resources.getString(R$string.picture_user_purpose);
                }
                Intrinsics.checkNotNull(str7);
                if (((Boolean) lazy.getValue()).booleanValue()) {
                    str8 = resources.getString(R$string.picture_user_ai_aihd_realme);
                } else {
                    str8 = resources.getString(R$string.picture_user_ai_common);
                }
                Intrinsics.checkNotNull(str8);
                if (((Boolean) lazy.getValue()).booleanValue()) {
                    str9 = string9;
                    str10 = resources.getString(R$string.realme_picture_user_ai_user, str8);
                } else {
                    str9 = string9;
                    str10 = resources.getString(R$string.picture_user_ai_user_update, str8);
                }
                Intrinsics.checkNotNull(str10);
                String string21 = resources.getString(R$string.picture_user_action);
                Intrinsics.checkNotNullExpressionValue(string21, "getString(...)");
                String string22 = resources.getString(R$string.analysis_with_help);
                Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
                String string23 = resources.getString(R$string.purpose_invite_contact);
                Intrinsics.checkNotNullExpressionValue(string23, "getString(...)");
                String string24 = resources.getString(R$string.scene_share_album_set);
                Intrinsics.checkNotNullExpressionValue(string24, "getString(...)");
                String string25 = resources.getString(R$string.purpose_device_identification);
                Intrinsics.checkNotNullExpressionValue(string25, "getString(...)");
                String string26 = resources.getString(R$string.scene_ai_repair);
                Intrinsics.checkNotNullExpressionValue(string26, "getString(...)");
                String string27 = resources.getString(R$string.purpose_token);
                Intrinsics.checkNotNullExpressionValue(string27, "getString(...)");
                String string28 = resources.getString(R$string.scene_token);
                Intrinsics.checkNotNullExpressionValue(string28, "getString(...)");
                String string29 = resources.getString(R$string.duid_purpose_2);
                Intrinsics.checkNotNullExpressionValue(string29, "getString(...)");
                String string30 = resources.getString(R$string.duid_case_2);
                Intrinsics.checkNotNullExpressionValue(string30, "getString(...)");
                String string31 = resources.getString(R$string.purpose_phone_number);
                Intrinsics.checkNotNullExpressionValue(string31, "getString(...)");
                String string32 = resources.getString(R$string.scene_phone_number);
                Intrinsics.checkNotNullExpressionValue(string32, "getString(...)");
                map = MapsKt.mapOf(TuplesKt.to("pref_key_expressage_tel_number", new axh(string31, string32, null, "/", 4)), TuplesKt.to("pref_key_name", new axh(string23, string24, null, "/", 4)), TuplesKt.to("pref_key_face", new axh(string2, string3, string4, null, 8)), TuplesKt.to("pref_key_location", new axh(string5, string6, string7, null, 8)), TuplesKt.to("pref_key_device_identify_code", new axh(string29, string30, null, null, 12)), TuplesKt.to("pref_key_device_brand", new axh(string10, string11, null, null, 12)), TuplesKt.to("pref_key_device_os_version", new axh(string8, str9, null, null, 12)), TuplesKt.to("pref_key_phone_type", new axh(string8, str9, null, null, 12)), TuplesKt.to("pref_key_device_type", new axh(string12, string13, null, null, 12)), TuplesKt.to("pref_key_device_rom_version", new axh(string14, string15, null, null, 12)), TuplesKt.to("pref_key_device_app_version", new axh(string16, string17, null, null, 12)), TuplesKt.to("pref_key_device_operator_information", new axh(string16, string17, null, null, 12)), TuplesKt.to("pref_key_device_language_and_regional_settings", new axh(string16, string17, null, null, 12)), TuplesKt.to("pref_key_token", new axh(string27, string28, null, "/", 4)), TuplesKt.to("pref_key_udid", new axh(string25, string24, null, "/", 4)), TuplesKt.to("pref_key_oaid", new axh(string25, string24, null, "/", 4)), TuplesKt.to("pref_key_aaid", new axh(string25, string26, null, "/", 4)), TuplesKt.to("pref_key_text", new axh(string18, string19, str6, null, 8)), TuplesKt.to("pref_key_file", new axh(str7, str10, string21, null, 8)), TuplesKt.to("pref_key_error_log_report", new axh(string22, string, null, "/", 4)), TuplesKt.to("pref_key_buried_information", new axh(string22, string, null, "/", 4)), TuplesKt.to("pref_key_feedback_context_attachment", new axh(string22, string, null, "/", 4)));
                str3 = str2;
            }
            this.i = (axh) map.get(str3);
            COUIPreference cOUIPreference = (COUIPreference) findPreference("pref_key_link_personal_use_purpose");
            if (cOUIPreference != null) {
                axh axh = this.i;
                if (axh != null) {
                    str5 = axh.f2136a;
                } else {
                    str5 = null;
                }
                cOUIPreference.setSummary(str5);
            }
            COUIPreference cOUIPreference2 = (COUIPreference) findPreference("pref_key_link_personal_use_scenes");
            if (cOUIPreference2 != null) {
                axh axh2 = this.i;
                if (axh2 != null) {
                    str4 = axh2.b;
                } else {
                    str4 = null;
                }
                cOUIPreference2.setSummary(str4);
            }
            int i = this.h;
            this.h = i;
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new m(i, str3, this, null), 2, null);
            COUIPreference cOUIPreference3 = (COUIPreference) findPreference("pref_key_link_personal_information_content");
            COUIJumpPreference cOUIJumpPreference = (COUIJumpPreference) findPreference("pref_key_link_personal_information_content_jump");
            axh axh3 = this.i;
            if (axh3 != null) {
                String str11 = axh3.d;
                if (str11 != null) {
                    if (cOUIPreference3 != null) {
                        cOUIPreference3.setVisible(true);
                    }
                    if (cOUIPreference3 != null) {
                        cOUIPreference3.setSummary(str11);
                    }
                    if (cOUIJumpPreference != null) {
                        cOUIJumpPreference.setVisible(false);
                        return;
                    }
                    return;
                }
                if (cOUIPreference3 != null) {
                    cOUIPreference3.setVisible(false);
                }
                if (cOUIJumpPreference != null) {
                    cOUIJumpPreference.setVisible(true);
                }
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:13:0x005a, code lost:
            if (r1.equals("pref_key_udid") == false) goto L_0x00e6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0064, code lost:
            if (r1.equals("pref_key_text") == false) goto L_0x00e6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x006e, code lost:
            if (r1.equals("pref_key_oaid") == false) goto L_0x00e6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0078, code lost:
            if (r1.equals("pref_key_name") == false) goto L_0x00e6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0082, code lost:
            if (r1.equals("pref_key_file") == false) goto L_0x00e6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x008b, code lost:
            if (r1.equals("pref_key_face") == false) goto L_0x00e6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0094, code lost:
            if (r1.equals("pref_key_aaid") == false) goto L_0x00e6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x009d, code lost:
            if (r1.equals("pref_key_expressage_tel_number") != false) goto L_0x00a9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x00a6, code lost:
            if (r1.equals("pref_key_token") == false) goto L_0x00e6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x00a9, code lost:
            r5 = new android.os.Bundle();
            r5.putString("key_id", r1);
            r5.putBoolean("key_has_information", true);
            r5.putInt("key_model_type", r13.h);
            new com.oplus.aiunit.vision.a7l.a((java.lang.Object) r13, r5, new com.oplus.aiunit.vision.pkh("router://setting/collection_of_information_share_with_function_detail"), (java.lang.Integer) null, (android.os.Bundle) null, false, false, (kotlin.jvm.functions.Function1) null, 504).a();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x00db, code lost:
            if (r1.equals("pref_key_location") == false) goto L_0x00e6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x00de, code lost:
            com.oplus.aiunit.vision.bxh.i(getContext());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
            return false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
            return false;
         */
        @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.PreferenceManager.OnPreferenceTreeClickListener
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean onPreferenceTreeClick(androidx.preference.Preference r14) {
            /*
            // Method dump skipped, instructions count: 320
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.settingpage.PrivacyInfoCollectDetailActivity.CollectPersonInfoDetailFragment.onPreferenceTreeClick(androidx.preference.Preference):boolean");
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        return new tgd(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.base_activity_common_fragment_layout);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(beginTransaction, "beginTransaction()");
        int i = R$id.settingContent;
        CollectPersonInfoDetailFragment collectPersonInfoDetailFragment = new CollectPersonInfoDetailFragment();
        collectPersonInfoDetailFragment.setArguments(getIntent().getExtras());
        Unit unit = Unit.INSTANCE;
        beginTransaction.replace(i, collectPersonInfoDetailFragment);
        beginTransaction.commit();
    }
}
