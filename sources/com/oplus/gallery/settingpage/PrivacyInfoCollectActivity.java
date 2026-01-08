package com.oplus.gallery.settingpage;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.preference.Preference;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.tgd;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PrivacyInfoCollectActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/settingpage/PrivacyInfoCollectActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "CollectPersonInfoFragment", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPrivacyInfoCollectActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyInfoCollectActivity.kt\ncom/oplus/gallery/settingpage/PrivacyInfoCollectActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,81:1\n27#2,11:82\n*S KotlinDebug\n*F\n+ 1 PrivacyInfoCollectActivity.kt\ncom/oplus/gallery/settingpage/PrivacyInfoCollectActivity\n*L\n40#1:82,11\n*E\n"})
/* loaded from: classes10.dex */
public final class PrivacyInfoCollectActivity extends BaseActivity {

    /* compiled from: PrivacyInfoCollectActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/settingpage/PrivacyInfoCollectActivity$CollectPersonInfoFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BasePreferenceWithAppbarFragment;", "<init>", "()V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static final class CollectPersonInfoFragment extends BasePreferenceWithAppbarFragment {
        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
        public final String getTitle() {
            String string = getResources().getString(R$string.picture_user_info_detail);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
        public final void onCreatePreferences(Bundle bundle, String str) {
            super.onCreatePreferences(bundle, str);
            addPreferencesFromResource(R$xml.setting_privacy_collect);
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.PreferenceManager.OnPreferenceTreeClickListener
        public final boolean onPreferenceTreeClick(Preference preference) {
            Intrinsics.checkNotNullParameter(preference, "preference");
            String key = preference.getKey();
            CharSequence title = preference.getTitle();
            kg8.b("PrivacyInfoCollectActivity", 3, "onPreferenceTreeClick, clickedKey = " + key + ",clickedTitle = " + ((Object) title));
            Bundle bundle = new Bundle();
            bundle.putString("key_title", title.toString());
            bundle.putString("key_id", key);
            new a7l.a((Object) this, bundle, new pkh("router://setting/collection_of_personal_collect_info_detail"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
            return false;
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
        CollectPersonInfoFragment collectPersonInfoFragment = new CollectPersonInfoFragment();
        collectPersonInfoFragment.setArguments(getIntent().getExtras());
        Unit unit = Unit.INSTANCE;
        beginTransaction.replace(i, collectPersonInfoFragment);
        beginTransaction.commit();
    }
}
