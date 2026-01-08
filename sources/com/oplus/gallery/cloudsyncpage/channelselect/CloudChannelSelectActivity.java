package com.oplus.gallery.cloudsyncpage.channelselect;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.preference.Preference;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tgd;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.api.CloudSyncChannelType;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment;
import com.oplus.gallery.cloudsyncpage.R$xml;
import com.oplus.gallery.foundation.ui.RtlCOUIJumpPreference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CloudChannelSelectActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cloudsyncpage/channelselect/CloudChannelSelectActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "CloudChannelSelectFragment", "cloudsyncpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCloudChannelSelectActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudChannelSelectActivity.kt\ncom/oplus/gallery/cloudsyncpage/channelselect/CloudChannelSelectActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,155:1\n27#2,11:156\n*S KotlinDebug\n*F\n+ 1 CloudChannelSelectActivity.kt\ncom/oplus/gallery/cloudsyncpage/channelselect/CloudChannelSelectActivity\n*L\n45#1:156,11\n*E\n"})
/* loaded from: classes8.dex */
public final class CloudChannelSelectActivity extends BaseActivity {

    /* compiled from: CloudChannelSelectActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/cloudsyncpage/channelselect/CloudChannelSelectActivity$CloudChannelSelectFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BasePreferenceWithAppbarFragment;", "<init>", "()V", "cloudsyncpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes8.dex */
    public static final class CloudChannelSelectFragment extends BasePreferenceWithAppbarFragment {
        public RtlCOUIJumpPreference g;
        public RtlCOUIJumpPreference h;

        public final void O1(CloudSyncChannelType cloudSyncChannelType) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                e01.c().q0(cloudSyncChannelType).o(activity, null, false);
            } else {
                kg8.l("CloudChannelSelectActivity", 3, "gotoCloudSyncSettingsByChannel, activity is null.", null);
            }
        }

        public final void P1() {
            String str;
            RtlCOUIJumpPreference rtlCOUIJumpPreference = this.g;
            if (rtlCOUIJumpPreference != null) {
                if (e01.c().q0(CloudSyncChannelType.GOOGLE_CHANNEL).b1()) {
                    str = getString(R$string.setting_sync_has_opened);
                } else {
                    str = getString(com.oplus.gallery.cloudsyncpage.R$string.setting_sync_has_closed);
                }
                rtlCOUIJumpPreference.setAssignment(str);
            }
        }

        public final void Q1() {
            String str;
            RtlCOUIJumpPreference rtlCOUIJumpPreference = this.h;
            if (rtlCOUIJumpPreference != null) {
                if (e01.c().q0(CloudSyncChannelType.OPLUS_CHANNEL).b1()) {
                    str = getString(R$string.setting_sync_has_opened);
                } else {
                    str = getString(com.oplus.gallery.cloudsyncpage.R$string.setting_sync_has_closed);
                }
                rtlCOUIJumpPreference.setAssignment(str);
            }
        }

        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
        public final String getTitle() {
            String string = getResources().getString(R$string.setting_category_cloud_sync_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
        public final void onCreatePreferences(Bundle bundle, String str) {
            super.onCreatePreferences(bundle, str);
            addPreferencesFromResource(R$xml.cloud_channel_select);
            this.g = (RtlCOUIJumpPreference) findPreference("pref_key_g_cloud_channel");
            P1();
            this.h = (RtlCOUIJumpPreference) findPreference("pref_key_o_cloud_channel");
            Q1();
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.PreferenceManager.OnPreferenceTreeClickListener
        public final boolean onPreferenceTreeClick(Preference preference) {
            Intrinsics.checkNotNull(preference);
            String key = preference.getKey();
            kg8.b("CloudChannelSelectActivity", 3, "onPreferenceTreeClick, clickedKey = " + key);
            if (Intrinsics.areEqual(key, "pref_key_g_cloud_channel")) {
                O1(CloudSyncChannelType.GOOGLE_CHANNEL);
                return false;
            } else if (!Intrinsics.areEqual(key, "pref_key_o_cloud_channel")) {
                return false;
            } else {
                if (e01.c().q0(CloudSyncChannelType.GOOGLE_CHANNEL).b1()) {
                    ICloudSyncProxyDM c = e01.c();
                    CloudSyncChannelType cloudSyncChannelType = CloudSyncChannelType.OPLUS_CHANNEL;
                    if (!c.q0(cloudSyncChannelType).Y0()) {
                        FragmentActivity activity = getActivity();
                        if (activity == null) {
                            return false;
                        }
                        e01.c().q0(cloudSyncChannelType).e0(activity);
                        return false;
                    }
                }
                O1(CloudSyncChannelType.OPLUS_CHANNEL);
                return false;
            }
        }

        @Override // androidx.fragment.app.Fragment
        public final void onResume() {
            super.onResume();
            Q1();
            P1();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final boolean X(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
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
        CloudChannelSelectFragment cloudChannelSelectFragment = new CloudChannelSelectFragment();
        cloudChannelSelectFragment.setArguments(getIntent().getExtras());
        Unit unit = Unit.INSTANCE;
        beginTransaction.replace(i, cloudChannelSelectFragment);
        beginTransaction.commit();
    }
}
