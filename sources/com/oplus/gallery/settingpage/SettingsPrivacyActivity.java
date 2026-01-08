package com.oplus.gallery.settingpage;

import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.preference.Preference;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.bja;
import com.oplus.aiunit.vision.dn9;
import com.oplus.aiunit.vision.dwe;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.fel;
import com.oplus.aiunit.vision.fok;
import com.oplus.aiunit.vision.gok;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.j2k;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.mwe;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.t0m;
import com.oplus.aiunit.vision.tgd;
import com.oplus.aiunit.vision.uve;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.ynm;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment;
import com.oplus.gallery.foundation.authorizing.ui.NormalStatementBuilder;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.support.dialog.R$style;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SettingsPrivacyActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/settingpage/SettingsPrivacyActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "SettingsPrivacyFragment", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSettingsPrivacyActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsPrivacyActivity.kt\ncom/oplus/gallery/settingpage/SettingsPrivacyActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,285:1\n27#2,11:286\n*S KotlinDebug\n*F\n+ 1 SettingsPrivacyActivity.kt\ncom/oplus/gallery/settingpage/SettingsPrivacyActivity\n*L\n55#1:286,11\n*E\n"})
/* loaded from: classes10.dex */
public final class SettingsPrivacyActivity extends BaseActivity {

    /* compiled from: SettingsPrivacyActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/settingpage/SettingsPrivacyActivity$SettingsPrivacyFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BasePreferenceWithAppbarFragment;", "<init>", "()V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nSettingsPrivacyActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsPrivacyActivity.kt\ncom/oplus/gallery/settingpage/SettingsPrivacyActivity$SettingsPrivacyFragment\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,285:1\n29#2:286\n29#2:288\n29#2:290\n29#2:292\n81#3:287\n81#3:289\n81#3:291\n81#3:293\n*S KotlinDebug\n*F\n+ 1 SettingsPrivacyActivity.kt\ncom/oplus/gallery/settingpage/SettingsPrivacyActivity$SettingsPrivacyFragment\n*L\n135#1:286\n147#1:288\n262#1:290\n268#1:292\n135#1:287\n147#1:289\n262#1:291\n268#1:293\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class SettingsPrivacyFragment extends BasePreferenceWithAppbarFragment {
        public static final /* synthetic */ int h = 0;
        public final a g = new a(this, new Handler(Looper.getMainLooper()));

        /* compiled from: SettingsPrivacyActivity.kt */
        /* loaded from: classes10.dex */
        public static final class a extends dn9 {
            public final /* synthetic */ SettingsPrivacyFragment b;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(SettingsPrivacyFragment settingsPrivacyFragment, Handler handler) {
                super(handler);
                this.b = settingsPrivacyFragment;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                kg8.e("SettingsPrivacyActivity", "onChange: privacy permission is changed", null);
                int i = SettingsPrivacyFragment.h;
                this.b.O1();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r4v9 */
        public final void O1() {
            Application application;
            GalleryApplication galleryApplication;
            Object obj;
            ToggleStatePreference toggleStatePreference = (ToggleStatePreference) findPreference("pref_key_cancel_all_authorizations");
            if (toggleStatePreference != null) {
                FragmentActivity activity = getActivity();
                boolean z = false;
                if (!(activity == null || (application = activity.getApplication()) == null)) {
                    Context applicationContext = application.getApplicationContext();
                    Throwable th = null;
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = th;
                    }
                    if (galleryApplication != 0) {
                        obj = galleryApplication.a(bja.class);
                    } else {
                        obj = th;
                    }
                    bja bja = (bja) obj;
                    if (bja != null) {
                        try {
                            Boolean F5 = bja.F5();
                            if (F5 != null) {
                                z = F5.booleanValue();
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } finally {
                                AutoCloseableKt.closeFinally(bja, th2);
                            }
                        }
                    }
                }
                toggleStatePreference.setEnabled(z);
            }
        }

        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
        public final String getTitle() {
            String string = getResources().getString(R$string.setting_pref_privacy_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r4v7 */
        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
        public final void onCreatePreferences(Bundle bundle, String str) {
            Context applicationContext;
            GalleryApplication galleryApplication;
            Object obj;
            super.onCreatePreferences(bundle, str);
            addPreferencesFromResource(R$xml.setting_privacy);
            O1();
            Context context = getContext();
            if (context != null && (applicationContext = context.getApplicationContext()) != null) {
                Context applicationContext2 = applicationContext.getApplicationContext();
                Throwable th = null;
                if (applicationContext2 instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext2;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != 0) {
                    obj = galleryApplication.a(bja.class);
                } else {
                    obj = th;
                }
                bja bja = (bja) obj;
                if (bja != null) {
                    try {
                        bja.u8(applicationContext, "authorize_request_server_update_and_download", this.g);
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } finally {
                            AutoCloseableKt.closeFinally(bja, th2);
                        }
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r1v6 */
        @Override // androidx.fragment.app.Fragment
        public final void onDestroy() {
            Context applicationContext;
            GalleryApplication galleryApplication;
            Object obj;
            super.onDestroy();
            Context context = getContext();
            if (context != null && (applicationContext = context.getApplicationContext()) != null) {
                Context applicationContext2 = applicationContext.getApplicationContext();
                Throwable th = null;
                if (applicationContext2 instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext2;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != 0) {
                    obj = galleryApplication.a(bja.class);
                } else {
                    obj = th;
                }
                bja bja = (bja) obj;
                if (bja != null) {
                    try {
                        bja.R1(applicationContext, this.g);
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } finally {
                            AutoCloseableKt.closeFinally(bja, th2);
                        }
                    }
                }
            }
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.PreferenceManager.OnPreferenceTreeClickListener
        public final boolean onPreferenceTreeClick(Preference preference) {
            Context context;
            Intrinsics.checkNotNullParameter(preference, "preference");
            String key = preference.getKey();
            t0m b = e01.j().b();
            kg8.F("SettingsPrivacyActivity", "onPreferenceTreeClick, clickedKey = " + key);
            if (key != null) {
                int hashCode = key.hashCode();
                if (hashCode != -1350209439) {
                    if (hashCode != 468324165) {
                        if (hashCode == 2084327442 && key.equals("pref_key_user_agreement")) {
                            new a7l.a((Object) this, new Bundle(), new pkh("router://setting/user_agreement"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
                        }
                    } else if (key.equals("pref_key_privacy_policy")) {
                        if (b != null) {
                            new a7l.a((Object) this, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
                        }
                        ynm.c(kom.b, "2006003001", "2006003", null, false, j2k.INSTANCE, 12);
                    }
                } else if (key.equals("pref_key_cancel_all_authorizations") && (context = getContext()) != null && !e8k.g()) {
                    int i = mwe.f7357a;
                    b0 b0Var = new b0();
                    c0 c0Var = new c0(this, context);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(b0Var, "positiveClick");
                    String string = context.getString(R$string.authorizing_cancel_all_authorizations_statement);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    int i2 = R$string.authorizing_check_details_msg_2;
                    int i3 = R$string.authorizing_privacy_policy;
                    String string2 = context.getString(i3);
                    int i4 = R$string.authorizing_user_agreement;
                    CharSequence a2 = new fel(context.getString(i2, string2, context.getString(i4)), new int[]{i3, i4}, new fel.a[]{new fok(context), new gok(context)}).a(context);
                    NormalStatementBuilder normalStatementBuilder = new NormalStatementBuilder(context, R$style.COUIAlertDialog_BottomWarning);
                    normalStatementBuilder.a(string);
                    normalStatementBuilder.b(a2);
                    Intrinsics.checkNotNullExpressionValue(normalStatementBuilder.mo84setTitle(R$string.authorizing_cancel_all_authorizations_title).setPositiveButton(R$string.authorizing_option_keep_authorizations, (DialogInterface.OnClickListener) new uve(b0Var)).setNegativeButton(R$string.authorizing_option_cancel_authorizations, (DialogInterface.OnClickListener) new dwe(c0Var)).show(), "show(...)");
                }
            }
            return false;
        }

        @Override // androidx.fragment.app.Fragment
        public final void onResume() {
            super.onResume();
            O1();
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
        SettingsPrivacyFragment settingsPrivacyFragment = new SettingsPrivacyFragment();
        settingsPrivacyFragment.setArguments(getIntent().getExtras());
        Unit unit = Unit.INSTANCE;
        beginTransaction.replace(i, settingsPrivacyFragment);
        beginTransaction.commit();
    }
}
