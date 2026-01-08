package com.oplus.gallery.settingpage;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.preference.COUIPreferenceCategory;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.oplus.aiunit.vision.ax9;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.s1k;
import com.oplus.aiunit.vision.t1k;
import com.oplus.aiunit.vision.tcd;
import com.oplus.aiunit.vision.tgd;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.xl9;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SettingCompatibleFormatActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/settingpage/SettingCompatibleFormatActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "SettingCompatibleFormatFragment", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSettingCompatibleFormatActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingCompatibleFormatActivity.kt\ncom/oplus/gallery/settingpage/SettingCompatibleFormatActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,164:1\n27#2,11:165\n*S KotlinDebug\n*F\n+ 1 SettingCompatibleFormatActivity.kt\ncom/oplus/gallery/settingpage/SettingCompatibleFormatActivity\n*L\n50#1:165,11\n*E\n"})
/* loaded from: classes10.dex */
public final class SettingCompatibleFormatActivity extends BaseActivity {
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
        SettingCompatibleFormatFragment settingCompatibleFormatFragment = new SettingCompatibleFormatFragment();
        settingCompatibleFormatFragment.setArguments(getIntent().getExtras());
        Unit unit = Unit.INSTANCE;
        beginTransaction.replace(i, settingCompatibleFormatFragment);
        beginTransaction.commit();
    }

    /* compiled from: SettingCompatibleFormatActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/settingpage/SettingCompatibleFormatActivity$SettingCompatibleFormatFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BasePreferenceWithAppbarFragment;", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "<init>", "()V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static final class SettingCompatibleFormatFragment extends BasePreferenceWithAppbarFragment implements SharedPreferences.OnSharedPreferenceChangeListener {
        public static final /* synthetic */ int j = 0;
        public COUIPreferenceCategory g;
        public final boolean h = bq4.e("is_realme_brand", false, 6);
        public final boolean i = bq4.e("is_oneplus_brand", false, 6);

        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
        public final String getTitle() {
            String string = getString(R$string.base_setting_compatible_formats_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
        public final void onCreatePreferences(Bundle bundle, String str) {
            COUISwitchPreference cOUISwitchPreference;
            COUISwitchPreference cOUISwitchPreference2;
            int i;
            int i2;
            super.onCreatePreferences(bundle, str);
            addPreferencesFromResource(R$xml.setting_compatible_format);
            this.g = (COUIPreferenceCategory) findPreference("pref_category_key_compatible_format");
            PreferenceScreen preferenceScreen = getPreferenceScreen();
            if (preferenceScreen != null) {
                cOUISwitchPreference = (COUISwitchPreference) preferenceScreen.findPreference("pref_key_compatible_format_convert_image");
            } else {
                cOUISwitchPreference = null;
            }
            boolean z = false;
            boolean z2 = this.h;
            boolean z3 = this.i;
            if (cOUISwitchPreference != null) {
                ax9.a();
                if (!ax9.b) {
                    COUIPreferenceCategory cOUIPreferenceCategory = this.g;
                    if (cOUIPreferenceCategory != null) {
                        cOUIPreferenceCategory.removePreference(cOUISwitchPreference);
                    }
                    ax9.c = false;
                    kg8.e("SettingCompatibleFormatActivity", "initConvertImage, remove image item because device does not support Heif transcoding", null);
                } else {
                    ax9.a();
                    boolean z4 = ax9.c;
                    cOUISwitchPreference.setChecked(z4);
                    kg8.e("SettingCompatibleFormatActivity", "initConvertVideo, image category initial value is " + z4, null);
                    cOUISwitchPreference.setOnPreferenceChangeListener(new s1k(cOUISwitchPreference));
                    if (z3) {
                        i2 = R$string.base_setting_image_convert_summary_not_support_oneplus;
                    } else if (z2) {
                        i2 = R$string.base_setting_image_convert_summary_not_support_realme;
                    } else {
                        i2 = R$string.base_setting_image_convert_summary_not_support;
                    }
                    cOUISwitchPreference.setSummary(i2);
                }
            }
            PreferenceScreen preferenceScreen2 = getPreferenceScreen();
            if (preferenceScreen2 != null) {
                cOUISwitchPreference2 = (COUISwitchPreference) preferenceScreen2.findPreference("pref_key_compatible_format_convert_video");
            } else {
                cOUISwitchPreference2 = null;
            }
            if (cOUISwitchPreference2 != null) {
                boolean e = bq4.e("is_support_hlg_encode", false, 6);
                if (bq4.e("is_support_dolby_decode", false, 6) && bq4.e("is_support_dolby_encode", false, 6)) {
                    z = true;
                }
                if (!e && !z) {
                    COUIPreferenceCategory cOUIPreferenceCategory2 = this.g;
                    if (cOUIPreferenceCategory2 != null) {
                        cOUIPreferenceCategory2.removePreference(cOUISwitchPreference2);
                    }
                    Boolean bool = xl9.f12172a;
                    tcd.d(Boolean.FALSE, "pref_video_auto_convert_key");
                    kg8.e("SettingCompatibleFormatActivity", "initConvertVideo, remove video item because device does not support dolby codec and HDR transcoding", null);
                }
                if (z3) {
                    i = R$string.base_setting_hdr_convert_to_sdr_summary_not_support_oneplus;
                } else if (z2) {
                    i = R$string.base_setting_hdr_convert_to_sdr_summary_not_support_realme;
                } else {
                    i = R$string.base_setting_hdr_convert_to_sdr_summary_not_support;
                }
                cOUISwitchPreference2.setSummary(i);
                boolean b = xl9.b();
                cOUISwitchPreference2.setChecked(b);
                kg8.e("SettingCompatibleFormatActivity", "initConvertVideo, video category initial value is " + b, null);
                cOUISwitchPreference2.setOnPreferenceChangeListener(new t1k(cOUISwitchPreference2));
            }
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        }
    }
}
