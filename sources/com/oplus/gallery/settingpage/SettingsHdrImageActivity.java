package com.oplus.gallery.settingpage;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.coui.appcompat.preference.COUIPreferenceCategory;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.oplus.aiunit.vision.aca;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.h7a;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.k3k;
import com.oplus.aiunit.vision.tgd;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.yla;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SettingsHdrImageActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/settingpage/SettingsHdrImageActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "ProXDRFragment", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSettingsHdrImageActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsHdrImageActivity.kt\ncom/oplus/gallery/settingpage/SettingsHdrImageActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,182:1\n27#2,11:183\n*S KotlinDebug\n*F\n+ 1 SettingsHdrImageActivity.kt\ncom/oplus/gallery/settingpage/SettingsHdrImageActivity\n*L\n58#1:183,11\n*E\n"})
/* loaded from: classes10.dex */
public final class SettingsHdrImageActivity extends BaseActivity {

    /* compiled from: SettingsHdrImageActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/settingpage/SettingsHdrImageActivity$ProXDRFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BasePreferenceWithAppbarFragment;", "<init>", "()V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nSettingsHdrImageActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsHdrImageActivity.kt\ncom/oplus/gallery/settingpage/SettingsHdrImageActivity$ProXDRFragment\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n29#2:183\n29#2:185\n29#2:187\n81#3:184\n81#3:186\n81#3:188\n1#4:189\n*S KotlinDebug\n*F\n+ 1 SettingsHdrImageActivity.kt\ncom/oplus/gallery/settingpage/SettingsHdrImageActivity$ProXDRFragment\n*L\n89#1:183\n90#1:185\n92#1:187\n89#1:184\n90#1:186\n92#1:188\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class ProXDRFragment extends BasePreferenceWithAppbarFragment {
        public static final /* synthetic */ int m = 0;
        public COUIPreferenceCategory g;
        public COUISwitchPreference h;
        public yla i;
        public h7a j;
        public aca k;
        public final k3k l = new k3k(this);

        public final void O1() {
            boolean z;
            boolean z2;
            Boolean l6;
            Boolean l62;
            COUISwitchPreference cOUISwitchPreference = this.h;
            if (cOUISwitchPreference != null) {
                h7a h7a = this.j;
                boolean z3 = false;
                if (h7a != null) {
                    z = Intrinsics.areEqual(h7a.l6("feature_is_support_brighten_compare", false), Boolean.TRUE);
                } else {
                    z = false;
                }
                if (!z) {
                    COUIPreferenceCategory cOUIPreferenceCategory = this.g;
                    if (cOUIPreferenceCategory != null) {
                        cOUIPreferenceCategory.removePreference(cOUISwitchPreference);
                        return;
                    }
                    return;
                }
                h7a h7a2 = this.j;
                if (h7a2 == null || (l62 = h7a2.l6("local_hdr_switch_read", false)) == null) {
                    z2 = false;
                } else {
                    z2 = l62.booleanValue();
                }
                cOUISwitchPreference.setVisible(z2);
                h7a h7a3 = this.j;
                if (!(h7a3 == null || (l6 = h7a3.l6("brighten_compare_switch", false)) == null)) {
                    z3 = l6.booleanValue();
                }
                cOUISwitchPreference.setChecked(z3);
            }
        }

        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
        public final String getTitle() {
            String string = getResources().getString(R$string.setting_pref_image_pro_xdr_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:33:0x006d, code lost:
            if (r4 != false) goto L_0x006f;
         */
        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onCreatePreferences(android.os.Bundle r4, java.lang.String r5) {
            /*
            // Method dump skipped, instructions count: 250
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.settingpage.SettingsHdrImageActivity.ProXDRFragment.onCreatePreferences(android.os.Bundle, java.lang.String):void");
        }

        @Override // androidx.fragment.app.Fragment
        public final void onDestroy() {
            super.onDestroy();
            yla yla = this.i;
            if (yla != null) {
                yla.close();
            }
            h7a h7a = this.j;
            if (h7a != null) {
                h7a.close();
            }
            aca aca = this.k;
            if (aca != null) {
                aca.close();
            }
            bq4.k("local_hdr_switch", this.l);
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
        ProXDRFragment proXDRFragment = new ProXDRFragment();
        proXDRFragment.setArguments(getIntent().getExtras());
        Unit unit = Unit.INSTANCE;
        beginTransaction.replace(i, proXDRFragment);
        beginTransaction.commit();
    }
}
