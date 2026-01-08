package com.oplus.gallery.settingpage;

import android.os.Bundle;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.oplus.aiunit.vision.bd8;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tgd;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener;
import com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: FunctionManageActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/settingpage/FunctionManageActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "FunctionSettingFragment", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FunctionManageActivity extends BaseActivity {

    /* compiled from: FunctionManageActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/settingpage/FunctionManageActivity$FunctionSettingFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BasePreferenceWithAppbarFragment;", "<init>", "()V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static final class FunctionSettingFragment extends BasePreferenceWithAppbarFragment {
        public static final /* synthetic */ int i = 0;
        public final Lazy g = LazyKt.lazy(a.INSTANCE);
        public OnCloudSwitchListener h;

        /* compiled from: FunctionManageActivity.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<bd8> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final bd8 invoke() {
                return new bd8();
            }
        }

        public static final void O1(FunctionSettingFragment functionSettingFragment, Preference preference, boolean z) {
            functionSettingFragment.getClass();
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(functionSettingFragment), tfj.i(Dispatchers.INSTANCE), null, new c(preference, z, null), 2, null);
            e01.c().r0(z);
        }

        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
        public final String getTitle() {
            String string = getString(R$string.setting_pref_function);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            addPreferencesFromResource(R$xml.setting_function);
        }

        @Override // androidx.fragment.app.Fragment
        public final void onDestroy() {
            super.onDestroy();
            e01.c().E(this.h);
        }

        @Override // androidx.fragment.app.Fragment
        public final void onResume() {
            super.onResume();
            SwitchPreference switchPreference = (SwitchPreference) findPreference("pref_function_cloud_sync");
            Lazy lazy = this.g;
            if (switchPreference != null) {
                ((bd8) lazy.getValue()).getClass();
                switchPreference.setVisible(bd8.a());
                switchPreference.setChecked(e01.c().g());
                switchPreference.setOnPreferenceChangeListener(new FunctionManageActivity$FunctionSettingFragment$updateCloudPreference$1$1(this));
            }
            SwitchPreference switchPreference2 = (SwitchPreference) findPreference("pref_function_cloud_data");
            if (switchPreference2 != null) {
                ((bd8) lazy.getValue()).getClass();
                switchPreference2.setVisible(bd8.a());
                switchPreference2.setOnPreferenceChangeListener(new FunctionManageActivity$FunctionSettingFragment$updateCloudPreference$2$1());
            }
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
        FunctionSettingFragment functionSettingFragment = new FunctionSettingFragment();
        if (getSupportFragmentManager().findFragmentByTag("FunctionSettingFragment") == null) {
            FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
            beginTransaction.replace(R$id.settingContent, functionSettingFragment, "FunctionSettingFragment");
            beginTransaction.commitAllowingStateLoss();
            Intrinsics.checkNotNullExpressionValue(beginTransaction, "let(...)");
        }
    }
}
