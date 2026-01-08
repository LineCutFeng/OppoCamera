package com.oplus.gallery.settingpage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.preference.Preference;
import com.coui.appcompat.aboutpage.COUIAppInfoPreference;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.bd8;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.h2k;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.iy7;
import com.oplus.aiunit.vision.j2k;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.m51;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.rf8;
import com.oplus.aiunit.vision.t0m;
import com.oplus.aiunit.vision.tb6;
import com.oplus.aiunit.vision.tgd;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.zln;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.settingpage.SettingsAboutActivity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SettingsAboutActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/settingpage/SettingsAboutActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", "SettingsAboutFragment", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSettingsAboutActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsAboutActivity.kt\ncom/oplus/gallery/settingpage/SettingsAboutActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,334:1\n27#2,11:335\n*S KotlinDebug\n*F\n+ 1 SettingsAboutActivity.kt\ncom/oplus/gallery/settingpage/SettingsAboutActivity\n*L\n71#1:335,11\n*E\n"})
/* loaded from: classes10.dex */
public final class SettingsAboutActivity extends BaseActivity {
    public static final /* synthetic */ int B = 0;
    public TextView A;

    /* compiled from: SettingsAboutActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/settingpage/SettingsAboutActivity$SettingsAboutFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BasePreferenceWithAppbarFragment;", "<init>", "()V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static final class SettingsAboutFragment extends BasePreferenceWithAppbarFragment {
        public static final /* synthetic */ int l = 0;
        public COUIAppInfoPreference h;
        public SettingFlingBottomPreference i;
        public int j;
        public final Lazy g = LazyKt.lazy(a.INSTANCE);
        public final Handler k = new Handler(Looper.getMainLooper());

        /* compiled from: SettingsAboutActivity.kt */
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

        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
        public final String getTitle() {
            String string = getResources().getString(R$string.setting_pref_about_gallery_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) {
            SettingFlingBottomPreference settingFlingBottomPreference;
            boolean z;
            Intrinsics.checkNotNullParameter(configuration, "newConfig");
            super.onConfigurationChanged(configuration);
            Context context = getContext();
            if (context != null && (settingFlingBottomPreference = this.i) != null) {
                if (!ogj.k(context)) {
                    if ((ogj.j(context) || ogj.n(context)) && ps7.h()) {
                        z = true;
                        settingFlingBottomPreference.setVisible(z);
                    }
                }
                z = false;
                settingFlingBottomPreference.setVisible(z);
            }
        }

        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
        public final void onCreatePreferences(Bundle bundle, String str) {
            boolean z;
            super.onCreatePreferences(bundle, str);
            addPreferencesFromResource(R$xml.setting_album_about);
            this.h = (COUIAppInfoPreference) findPreference("pref_app_info");
            this.i = (SettingFlingBottomPreference) findPreference("pref_setting_fling_bottom");
            Context context = getContext();
            if (context != null) {
                COUIAppInfoPreference cOUIAppInfoPreference = this.h;
                if (cOUIAppInfoPreference != null) {
                    cOUIAppInfoPreference.setAppIcon(context.getDrawable(R$drawable.app_icon_system_application_gallery3d));
                    cOUIAppInfoPreference.setAppVersion(context.getString(R$string.upgrade_app_version, m51.d(context)));
                    cOUIAppInfoPreference.setCopyText(context.getString(R$string.common_copy_to));
                }
                SettingFlingBottomPreference settingFlingBottomPreference = this.i;
                if (settingFlingBottomPreference != null) {
                    if (!ogj.k(context)) {
                        if ((ogj.j(context) || ogj.n(context)) && ps7.h()) {
                            z = true;
                            settingFlingBottomPreference.setVisible(z);
                        }
                    }
                    z = false;
                    settingFlingBottomPreference.setVisible(z);
                }
            }
        }

        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public final void onDestroyView() {
            super.onDestroyView();
            this.k.removeCallbacksAndMessages(null);
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.PreferenceManager.OnPreferenceTreeClickListener
        public final boolean onPreferenceTreeClick(Preference preference) {
            Intrinsics.checkNotNullParameter(preference, "preference");
            String key = preference.getKey();
            t0m b = e01.j().b();
            kg8.F("SettingsAboutFragment", "onPreferenceTreeClick, clickedKey = " + key);
            if (key == null) {
                return false;
            }
            switch (key.hashCode()) {
                case -1522323948:
                    if (!key.equals("pref_function_key")) {
                        return false;
                    }
                    new a7l.a((Object) this, new Bundle(), new pkh("router://setting/function"), (Integer) null, (Bundle) null, true, true, (Function1) null, 408).a();
                    return false;
                case -742035331:
                    if (!key.equals("pref_key_open_source_licenses")) {
                        return false;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("key_title", -1);
                    bundle.putString("key_url", "file:///android_asset/open_source_licenses.html");
                    new a7l.a((Object) this, bundle, new pkh("router://base/common_web_activity"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
                    ynm.c(kom.b, "2006003001", "2006003", null, false, h2k.INSTANCE, 12);
                    return false;
                case 468324165:
                    if (!key.equals("pref_key_privacy_policy")) {
                        return false;
                    }
                    if (b != null) {
                        new a7l.a((Object) this, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
                    }
                    ynm.c(kom.b, "2006003001", "2006003", null, false, j2k.INSTANCE, 12);
                    return false;
                case 2084327442:
                    if (!key.equals("pref_key_user_agreement")) {
                        return false;
                    }
                    new a7l.a((Object) getActivity(), new Bundle(), new pkh("router://setting/user_agreement"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
                    return false;
                default:
                    return false;
            }
        }

        @Override // androidx.fragment.app.Fragment
        public final void onResume() {
            super.onResume();
            Preference findPreference = findPreference("pref_function_key");
            if (findPreference != null) {
                ((bd8) this.g.getValue()).getClass();
                findPreference.setVisible(bd8.a());
            }
        }

        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public final void onViewCreated(View view, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, bundle);
            view.post(new rf8(1, this, view));
        }
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        int i;
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        TextView textView = this.A;
        if (textView != null) {
            if (W()) {
                i = ogj.a(48) - i1(true);
            } else {
                i = ogj.a(48);
            }
            zln.p(textView, 0, 0, 0, i, 7);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        if (ogj.k(this) || (!(ogj.n(this) | ogj.j(this)) && !(!ps7.h()))) {
            TextView textView = this.A;
            if (textView != null) {
                textView.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView2 = this.A;
        if (textView2 != null) {
            textView2.setVisibility(8);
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
        SettingsAboutFragment settingsAboutFragment = new SettingsAboutFragment();
        settingsAboutFragment.setArguments(getIntent().getExtras());
        Unit unit = Unit.INSTANCE;
        beginTransaction.replace(i, settingsAboutFragment);
        beginTransaction.commit();
        TextView textView = (TextView) findViewById(R$id.txt_filing_info);
        this.A = textView;
        if (textView != null) {
            if (!ps7.h()) {
                textView.setVisibility(8);
            } else {
                COUIChangeTextUtil.adaptFontSize(textView, 3);
                textView.setOnClickListener(new tb6(textView, 1));
                COUITextViewCompatUtil.setPressRippleDrawable(textView);
                if (ResourceUtils.e(textView.getContext())) {
                    Drawable drawable = textView.getContext().getDrawable(R$drawable.basebiz_filing_info_arrow_left);
                    if (drawable != null) {
                        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                    }
                    textView.setCompoundDrawables(drawable, null, null, null);
                } else {
                    Drawable drawable2 = textView.getContext().getDrawable(R$drawable.basebiz_filing_info_arrow);
                    if (drawable2 != null) {
                        drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
                    }
                    textView.setCompoundDrawables(null, null, drawable2, null);
                }
                Rect rect = new Rect();
                iy7 iy7 = new iy7();
                Context context = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                iy7.a(context, textView.getText().toString(), rect);
                textView.setOnLongClickListener(new View.OnLongClickListener(textView, iy7, rect) { // from class: com.oplus.aiunit.vision.r2k

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ TextView f9256a;
                    public final /* synthetic */ iy7 b;
                    public final /* synthetic */ Rect c;

                    {
                        this.f9256a = r1;
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        Activity activity;
                        int i2 = SettingsAboutActivity.B;
                        TextView textView2 = this.f9256a;
                        Intrinsics.checkNotNullParameter(textView2, "$this_apply");
                        iy7 iy72 = this.b;
                        Intrinsics.checkNotNullParameter(iy72, "$filingPopupWindow");
                        Rect rect2 = this.c;
                        Intrinsics.checkNotNullParameter(rect2, "$rect");
                        Context context2 = textView2.getContext();
                        if (context2 instanceof Activity) {
                            activity = (Activity) context2;
                        } else {
                            activity = null;
                        }
                        if (activity == null) {
                            return true;
                        }
                        if (activity.isFinishing() || activity.isDestroyed()) {
                            kg8.e("SettingsAboutFragment", "activity is not ready", null);
                            return true;
                        }
                        Intrinsics.checkNotNull(view);
                        iy72.b(activity, rect2, view);
                        return true;
                    }
                });
            }
        }
        if (ogj.k(this) || (!(ogj.n(this) | ogj.j(this)) && !(true ^ ps7.h()))) {
            TextView textView2 = this.A;
            if (textView2 != null) {
                textView2.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView3 = this.A;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
    }
}
