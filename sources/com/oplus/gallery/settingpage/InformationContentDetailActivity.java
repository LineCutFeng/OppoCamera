package com.oplus.gallery.settingpage;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.preference.Preference;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.customer.feedback.sdk.FeedbackHelper;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.bxh;
import com.oplus.aiunit.vision.ga5;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.tgd;
import com.oplus.aiunit.vision.u6j;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.yn;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment;
import com.oplus.gallery.settingpage.feedback.IFeedBack;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: InformationContentDetailActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/settingpage/InformationContentDetailActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "CollectInformationContentDetailFragment", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nInformationContentDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InformationContentDetailActivity.kt\ncom/oplus/gallery/settingpage/InformationContentDetailActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,171:1\n27#2,11:172\n*S KotlinDebug\n*F\n+ 1 InformationContentDetailActivity.kt\ncom/oplus/gallery/settingpage/InformationContentDetailActivity\n*L\n53#1:172,11\n*E\n"})
/* loaded from: classes10.dex */
public final class InformationContentDetailActivity extends BaseActivity {

    /* compiled from: InformationContentDetailActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/settingpage/InformationContentDetailActivity$CollectInformationContentDetailFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BasePreferenceWithAppbarFragment;", "<init>", "()V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nInformationContentDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InformationContentDetailActivity.kt\ncom/oplus/gallery/settingpage/InformationContentDetailActivity$CollectInformationContentDetailFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,171:1\n1#2:172\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class CollectInformationContentDetailFragment extends BasePreferenceWithAppbarFragment {
        public int g;

        public final void O1(String str) {
            CharSequence charSequence;
            Bundle a2 = yn.a("key_id", str);
            if (Intrinsics.areEqual(str, "pref_key_information_share_with_function")) {
                a2.putInt("key_model_type", this.g);
                COUIJumpPreference cOUIJumpPreference = (COUIJumpPreference) findPreference("pref_key_information_share_with_function");
                String str2 = null;
                if (cOUIJumpPreference != null) {
                    charSequence = cOUIJumpPreference.getSummary();
                } else {
                    charSequence = null;
                }
                a2.putBoolean("key_has_information", !TextUtils.isEmpty(charSequence));
                Bundle arguments = getArguments();
                if (arguments != null) {
                    str2 = arguments.getString("key_id");
                }
                a2.putString("key_privacy_info_collect_item_id", str2);
            }
            new a7l.a((Object) this, a2, new pkh("router://setting/collection_of_information_share_with_function_detail"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
        }

        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
        public final String getTitle() {
            String string = getResources().getString(R$string.link_personal_detail_info);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0029, code lost:
            if (r10.equals("pref_key_device_language_and_regional_settings") == false) goto L_0x0078;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0053, code lost:
            if (r10.equals("pref_key_device_operator_information") == false) goto L_0x0078;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x006d, code lost:
            if (r10.equals("pref_key_device_app_version") == false) goto L_0x0078;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0070, code lost:
            r0 = new com.oplus.aiunit.vision.cxh(30);
         */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x0085  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x008c  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x009a  */
        /* JADX WARNING: Removed duplicated region for block: B:36:0x00aa  */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x00bc  */
        /* JADX WARNING: Removed duplicated region for block: B:42:0x00ca  */
        /* JADX WARNING: Removed duplicated region for block: B:45:0x00da  */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x00e1  */
        /* JADX WARNING: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onCreatePreferences(android.os.Bundle r10, java.lang.String r11) {
            /*
            // Method dump skipped, instructions count: 270
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.settingpage.InformationContentDetailActivity.CollectInformationContentDetailFragment.onCreatePreferences(android.os.Bundle, java.lang.String):void");
        }

        @Override // androidx.fragment.app.Fragment
        public final void onDestroy() {
            super.onDestroy();
            FeedbackHelper.Companion.setRequestMadeListener(null);
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.PreferenceManager.OnPreferenceTreeClickListener
        public final boolean onPreferenceTreeClick(Preference preference) {
            Intrinsics.checkNotNullParameter(preference, "preference");
            String key = preference.getKey();
            CharSequence title = preference.getTitle();
            kg8.b("InformationContentDetailActivity", 3, "onPreferenceTreeClick, clickedKey = " + key + ",clickedTitle = " + ((Object) title));
            if (key != null) {
                switch (key.hashCode()) {
                    case 499960942:
                        if (key.equals("pref_key_main_timeline_tab_button_my_photo")) {
                            bxh.i(getContext());
                            return false;
                        }
                        break;
                    case 759506242:
                        if (key.equals("pref_key_information_share_with_function")) {
                            O1("pref_key_information_share_with_function");
                            return false;
                        }
                        break;
                    case 1194444850:
                        if (key.equals("pref_key_my_feedback_page")) {
                            FragmentActivity activity = getActivity();
                            if (activity == null) {
                                return false;
                            }
                            ((IFeedBack) u6j.b.b(IFeedBack.class, ga5.f4494a)).c(activity);
                            return false;
                        }
                        break;
                    case 1279611167:
                        if (key.equals("pref_key_information_share_with_location")) {
                            O1("pref_key_information_share_with_location");
                            return false;
                        }
                        break;
                }
            }
            kg8.b("InformationContentDetailActivity", 3, "onPreferenceTreeClick, can not jump.");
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
        CollectInformationContentDetailFragment collectInformationContentDetailFragment = new CollectInformationContentDetailFragment();
        collectInformationContentDetailFragment.setArguments(getIntent().getExtras());
        Unit unit = Unit.INSTANCE;
        beginTransaction.replace(i, collectInformationContentDetailFragment);
        beginTransaction.commit();
    }
}
