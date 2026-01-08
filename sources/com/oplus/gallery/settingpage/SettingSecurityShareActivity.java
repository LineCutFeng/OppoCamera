package com.oplus.gallery.settingpage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.tgd;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.x1k;
import com.oplus.aiunit.vision.y1k;
import com.oplus.aiunit.vision.zn4;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SettingSecurityShareActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/settingpage/SettingSecurityShareActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "SettingSecurityShareFragment", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSettingSecurityShareActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingSecurityShareActivity.kt\ncom/oplus/gallery/settingpage/SettingSecurityShareActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,137:1\n27#2,11:138\n*S KotlinDebug\n*F\n+ 1 SettingSecurityShareActivity.kt\ncom/oplus/gallery/settingpage/SettingSecurityShareActivity\n*L\n44#1:138,11\n*E\n"})
/* loaded from: classes10.dex */
public final class SettingSecurityShareActivity extends BaseActivity {
    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final boolean U(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = getIntent();
        if (intent != null) {
            return intent.getBooleanExtra("from-external", true);
        }
        return true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final Context Z(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = getIntent();
        boolean z = true;
        if (intent != null) {
            z = intent.getBooleanExtra("from-external", true);
        }
        if (z) {
            return context;
        }
        return super.Z(context);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        return new tgd(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle bundle2;
        super.onCreate(bundle);
        setContentView(R$layout.base_activity_common_fragment_layout);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(beginTransaction, "beginTransaction()");
        int i = R$id.settingContent;
        SettingSecurityShareFragment settingSecurityShareFragment = new SettingSecurityShareFragment();
        Intent intent = getIntent();
        if (intent != null) {
            bundle2 = intent.getExtras();
        } else {
            bundle2 = null;
        }
        settingSecurityShareFragment.setArguments(bundle2);
        Unit unit = Unit.INSTANCE;
        beginTransaction.replace(i, settingSecurityShareFragment);
        beginTransaction.commit();
    }

    /* compiled from: SettingSecurityShareActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/settingpage/SettingSecurityShareActivity$SettingSecurityShareFragment;", "Lcom/oplus/gallery/settingpage/HighlightPreferenceFragment;", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "<init>", "()V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static final class SettingSecurityShareFragment extends HighlightPreferenceFragment implements SharedPreferences.OnSharedPreferenceChangeListener {
        public static final /* synthetic */ int l = 0;

        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
        public final String getTitle() {
            String string = getString(R$string.setting_privacy_info_erasure);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
        public final void onCreatePreferences(Bundle bundle, String str) {
            COUISwitchPreference cOUISwitchPreference;
            COUISwitchPreference cOUISwitchPreference2;
            super.onCreatePreferences(bundle, str);
            addPreferencesFromResource(R$xml.setting_security_share);
            PreferenceScreen preferenceScreen = getPreferenceScreen();
            Context context = null;
            if (preferenceScreen != null) {
                cOUISwitchPreference = (COUISwitchPreference) preferenceScreen.findPreference("pref_key_security_share_send_erase_location");
            } else {
                cOUISwitchPreference = null;
            }
            if (cOUISwitchPreference != null) {
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                cOUISwitchPreference.setChecked(zn4.b(context2, "pref_security_share_send_erase_location", false));
                cOUISwitchPreference.setOnPreferenceChangeListener(new x1k(cOUISwitchPreference));
            }
            PreferenceScreen preferenceScreen2 = getPreferenceScreen();
            if (preferenceScreen2 != null) {
                cOUISwitchPreference2 = (COUISwitchPreference) preferenceScreen2.findPreference("pref_key_security_share_send_erase_take_photo");
            } else {
                cOUISwitchPreference2 = null;
            }
            if (cOUISwitchPreference2 != null) {
                Context context3 = zt4.f13129a;
                if (context3 != null) {
                    context = context3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                cOUISwitchPreference2.setChecked(zn4.b(context, "pref_security_share_send_erase_take_photo", false));
                cOUISwitchPreference2.setOnPreferenceChangeListener(new y1k(cOUISwitchPreference2));
            }
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        }
    }
}
