package com.oplus.gallery.settingpage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.coui.appcompat.preference.COUIMenuPreference;
import com.coui.appcompat.preference.COUIPreferenceCategory;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.customer.feedback.sdk.FeedbackHelper;
import com.oplus.aiunit.vision.a2k;
import com.oplus.aiunit.vision.a3k;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.b2k;
import com.oplus.aiunit.vision.bc3;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.dn9;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.eoa;
import com.oplus.aiunit.vision.et4;
import com.oplus.aiunit.vision.f0n;
import com.oplus.aiunit.vision.g2k;
import com.oplus.aiunit.vision.ga5;
import com.oplus.aiunit.vision.h5b;
import com.oplus.aiunit.vision.hh2;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.hw8;
import com.oplus.aiunit.vision.i5b;
import com.oplus.aiunit.vision.joc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.mu0;
import com.oplus.aiunit.vision.o0n;
import com.oplus.aiunit.vision.o63;
import com.oplus.aiunit.vision.p5b;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.q5b;
import com.oplus.aiunit.vision.r5b;
import com.oplus.aiunit.vision.rkb;
import com.oplus.aiunit.vision.s2k;
import com.oplus.aiunit.vision.tgd;
import com.oplus.aiunit.vision.tj8;
import com.oplus.aiunit.vision.u6j;
import com.oplus.aiunit.vision.v1k;
import com.oplus.aiunit.vision.v2k;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.w2k;
import com.oplus.aiunit.vision.w63;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.x2k;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.zbn;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.api.CloudSyncChannelType;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.business_lib.model.data.config.PhotoPresentType;
import com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.settingpage.feedback.IFeedBack;
import com.oplus.gallery.settingpage.viewmodel.SettingViewModel;
import com.oplus.gallery.settingpage.widget.preference.TipsSwitchPreference;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

@w6j
@SuppressLint({"HandlerLeak"})
/* loaded from: classes10.dex */
public class SettingsActivity extends BaseActivity {
    public static final /* synthetic */ int D = 0;
    public SettingFragment B;
    public final v1k A = new v1k();
    public String C = "";

    /* loaded from: classes10.dex */
    public static abstract class PreferenceChangeListener<T> implements Preference.OnPreferenceChangeListener {
        public abstract boolean a(Object obj);

        @Override // androidx.preference.Preference.OnPreferenceChangeListener
        public final boolean onPreferenceChange(Preference preference, Object obj) {
            if (!bc3.a()) {
                return false;
            }
            return a(obj);
        }
    }

    /* loaded from: classes10.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15399a;

        static {
            int[] iArr = new int[PhotoPresentType.values().length];
            f15399a = iArr;
            try {
                iArr[PhotoPresentType.IMMERSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15399a[PhotoPresentType.DATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @FunctionalInterface
    /* loaded from: classes10.dex */
    public interface b {
        void d(FragmentActivity fragmentActivity);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        return new tgd(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, @Nullable Intent intent) {
        GalleryApplication galleryApplication;
        Object obj;
        super.onActivityResult(i, i2, intent);
        Intrinsics.checkNotNullParameter(this, "context");
        kg8.c("TravelPermissionManager", 3, new o0n(i, i2));
        if (i != 1) {
            if (i == 2) {
                if (i2 == -1) {
                    Intent intent2 = new Intent("oplus.intent.action.sceneservice.REQUEST_ALL_PERMISSION");
                    intent2.setPackage("com.coloros.sceneservice");
                    startActivityForResult(intent2, 1);
                    return;
                }
                f0n.a aVar = f0n.f3916a;
                if (aVar != null) {
                    ((joc) aVar).b(false);
                }
            }
        } else if (i2 == -1) {
            f0n.a aVar2 = f0n.f3916a;
            if (aVar2 != null) {
                ((joc) aVar2).b(true);
            }
            Context applicationContext = getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(yla.class);
            } else {
                obj = th;
            }
            yla yla = (yla) obj;
            if (yla != null) {
                try {
                    yla.L0(1);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(yla, th2);
                    }
                }
            }
        } else {
            f0n.a aVar3 = f0n.f3916a;
            if (aVar3 != null) {
                ((joc) aVar3).b(false);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        eoa eoa;
        super.onCreate(bundle);
        setContentView(R$layout.base_activity_common_fragment_layout);
        if (getIntent() != null) {
            this.C = getCallingPackage();
        }
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        if (getSupportFragmentManager().findFragmentByTag("SETTINGS_FRAGMENT") != null) {
            this.B = (SettingFragment) getSupportFragmentManager().findFragmentByTag("SETTINGS_FRAGMENT");
        } else {
            this.B = new SettingFragment();
        }
        this.B.setArguments(getIntent().getExtras());
        beginTransaction.replace(R$id.settingContent, this.B, "SETTINGS_FRAGMENT");
        beginTransaction.commitAllowingStateLoss();
        WeakReference weakReference = new WeakReference(this);
        rkb.f9520a.getClass();
        rkb.c("setting_page", weakReference);
        Lifecycle.Event event = Lifecycle.Event.ON_CREATE;
        v1k v1k = this.A;
        v1k.a(event);
        if ((getApplicationContext() instanceof GalleryApplication) && (eoa = (eoa) ((GalleryApplication) getApplicationContext()).a(eoa.class)) != null) {
            eoa.S4(v1k);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        eoa eoa;
        super.onDestroy();
        FeedbackHelper.setRequestMadeListener(null);
        Lifecycle.Event event = Lifecycle.Event.ON_DESTROY;
        v1k v1k = this.A;
        v1k.a(event);
        if ((getApplicationContext() instanceof GalleryApplication) && (eoa = (eoa) ((GalleryApplication) getApplicationContext()).a(eoa.class)) != null) {
            eoa.W3(v1k);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.A.a(Lifecycle.Event.ON_PAUSE);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.A.a(Lifecycle.Event.ON_RESUME);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        this.A.a(Lifecycle.Event.ON_START);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        this.A.a(Lifecycle.Event.ON_STOP);
    }

    /* loaded from: classes10.dex */
    public static class SettingFragment extends BasePreferenceWithAppbarFragment implements SharedPreferences.OnSharedPreferenceChangeListener {
        public static final /* synthetic */ int R = 0;
        public COUISwitchPreference A;
        public COUISwitchPreference B;
        public PreferenceScreen l;
        public COUIPreferenceCategory m;
        public COUIPreferenceCategory n;
        public boolean o;
        public COUISwitchPreference p;
        public COUISwitchPreference q;
        public TipsSwitchPreference r;
        public COUISwitchPreference s;
        public COUIJumpPreference t;
        public COUIMenuPreference u;
        public COUIJumpPreference v;
        public COUIMenuPreference x;
        public COUIMenuPreference y;
        public TipsSwitchPreference z;
        public q5b g = null;
        public SettingViewModel h = null;
        public final w2k i = new w2k(this);
        public final x2k j = new x2k(this, 0);
        public final a k = new a();
        public boolean w = true;
        public w C = null;
        public String D = "";
        public Boolean E = Boolean.FALSE;
        public yla F = null;
        public boolean G = false;
        public boolean H = false;
        public boolean O = false;
        public b P = null;
        public s2k Q = null;

        /* loaded from: classes10.dex */
        public class a implements ICloudSyncProxyDM.a {
            public a() {
            }

            @Override // com.oplus.gallery.business_lib.api.ICloudSyncProxyDM.a
            public final void a() {
                int i = SettingFragment.R;
                SettingFragment.this.Q1();
            }
        }

        /* loaded from: classes10.dex */
        public class b extends dn9 {
            public b(Handler handler) {
                super(handler);
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                super.onChange(z);
                boolean d = vid.d();
                int i = SettingFragment.R;
                SettingFragment.this.Y1(d);
            }
        }

        /* loaded from: classes10.dex */
        public class c extends PreferenceChangeListener<Boolean> {
            public c() {
            }

            @Override // com.oplus.gallery.settingpage.SettingsActivity.PreferenceChangeListener
            public final boolean a(Object obj) {
                Boolean bool = (Boolean) obj;
                SettingFragment settingFragment = SettingFragment.this;
                if (settingFragment.w) {
                    boolean d = vid.d();
                    if (!CTAHelper.i() && d) {
                        CTAHelper.o();
                    }
                    COUISwitchPreference cOUISwitchPreference = settingFragment.q;
                    if (cOUISwitchPreference != null) {
                        settingFragment.w = false;
                        boolean z = !d;
                        cOUISwitchPreference.setChecked(z);
                        vid.h(z);
                        Context context = settingFragment.getContext();
                        if (context != null) {
                            if (!d) {
                                context.getContentResolver().notifyChange(hh2.b(), null);
                                hw8.d(context);
                            }
                            ynm.c(kom.b, "2006003001", "2006003", null, false, new g2k(d), 12);
                        }
                    }
                    settingFragment.w = true;
                }
                if (!bool.booleanValue()) {
                    FragmentActivity activity = settingFragment.getActivity();
                    if (activity == null) {
                        kg8.G(3, "SettingsActivity", "openNetworkPreference onPreferenceChanged activity is null return");
                    } else {
                        ((IFeedBack) u6j.b.b(IFeedBack.class, ga5.f4494a)).a(activity);
                    }
                }
                return false;
            }
        }

        public static void U1(Preference preference, boolean z) {
            if (preference != null) {
                preference.setVisible(z);
                PreferenceGroup parent = preference.getParent();
                if (parent != null) {
                    if (z) {
                        parent.setVisible(true);
                        return;
                    }
                    int preferenceCount = parent.getPreferenceCount();
                    if (preferenceCount > 0) {
                        int i = 0;
                        while (true) {
                            if (i >= preferenceCount) {
                                break;
                            } else if (parent.getPreference(i).isVisible()) {
                                z = true;
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                    parent.setVisible(z);
                }
            }
        }

        public final void O1(boolean z) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                kg8.o("SettingsActivity", "onShareAlbumPrefClicked activity is null", null);
                return;
            }
            ICloudSyncProxyDM c2 = e01.c();
            if (!z || NetworkMonitor.d) {
                BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new a3k(this, z, c2, activity));
            } else {
                kim.g(R$string.common_network_disconnected);
            }
        }

        public final void P1() {
            if (getContext() == null) {
                kg8.o("SettingsActivity", "refreshShareAlbumPref context is null", null);
            } else if (!e01.l().g()) {
                U1(this.p, false);
            } else {
                U1(this.p, true);
                if (e01.c().k()) {
                    this.p.setEnabled(true);
                    this.p.setSummary(R$string.setting_pref_share_album_summary);
                    boolean b2 = e01.l().b();
                    if (b2 != this.p.isChecked()) {
                        kg8.K("SettingsActivity", "refreshShareAlbumPref status change:" + b2, null);
                        if (b2) {
                            e01.c().e1(this.D, false);
                        }
                        this.p.setChecked(b2);
                        return;
                    }
                    return;
                }
                this.p.setChecked(false);
                this.p.setEnabled(false);
                this.p.setSummary(R$string.setting_pref_share_album_disable_summary);
            }
        }

        public final void Q1() {
            ICloudSyncProxyDM c2 = e01.c();
            w2k w2k = this.i;
            c2.T0(w2k);
            e01.c().q0(CloudSyncChannelType.OPLUS_CHANNEL).T0(w2k);
            e01.c().m0(this.j);
        }

        public final String R1(int i) {
            if (getContext() == null || !isAdded()) {
                return null;
            }
            return getString(i);
        }

        public final void S1(b bVar) {
            FragmentActivity activity = getActivity();
            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                activity.runOnUiThread(new mu0(4, bVar, activity));
            }
        }

        public final void T1(boolean z) {
            TipsSwitchPreference tipsSwitchPreference;
            FragmentActivity activity = getActivity();
            if (activity != null && !activity.isFinishing() && (tipsSwitchPreference = this.z) != null) {
                tipsSwitchPreference.setChecked(z);
                w63.g(activity, z);
                o63.b(z, true);
            }
        }

        public final void V1(boolean z) {
            String str;
            if (this.G) {
                COUIPreferenceCategory cOUIPreferenceCategory = (COUIPreferenceCategory) findPreference("pref_category_key_cloud_sync");
                COUIPreferenceCategory cOUIPreferenceCategory2 = (COUIPreferenceCategory) findPreference("pref_category_key_cloud_storage_space");
                if (cOUIPreferenceCategory != null && cOUIPreferenceCategory2 != null) {
                    cOUIPreferenceCategory2.setVisible(z);
                    String str2 = null;
                    if (z) {
                        str = R1(R$string.setting_category_cloud_sync_title);
                    } else {
                        str = null;
                    }
                    cOUIPreferenceCategory2.setTitle(str);
                    if (!z) {
                        str2 = R1(R$string.setting_category_cloud_sync_title);
                    }
                    cOUIPreferenceCategory.setTitle(str2);
                }
            }
        }

        public final void W1(FragmentActivity fragmentActivity) {
            int i;
            String str = null;
            kg8.e("SettingsActivity", "updateCloudSyncPref", null);
            COUIJumpPreference cOUIJumpPreference = (COUIJumpPreference) findPreference("pref_key_auto_sync_2");
            if (cOUIJumpPreference == null) {
                kg8.K("SettingsActivity", "initCloudSyncPref: autoSyncPreference is null.", null);
                return;
            }
            COUIPreferenceCategory cOUIPreferenceCategory = (COUIPreferenceCategory) findPreference("pref_category_key_cloud_sync");
            COUIJumpPreference cOUIJumpPreference2 = (COUIJumpPreference) findPreference("pref_key_auto_sync_2");
            ICloudSyncProxyDM c2 = e01.c();
            int i2 = R$string.setting_category_cloud_sync_title;
            int i3 = R$string.setting_sync_pref_auto_upload_title;
            if (!c2.w() || !Boolean.TRUE.equals(c2.E0())) {
                i = i2;
            } else {
                i = com.oplus.gallery.framework.datatmp.R$string.google_cloud_setting_auto_sync;
                i3 = com.oplus.gallery.framework.datatmp.R$string.google_cloud_setting_title;
                if (cOUIJumpPreference2 != null) {
                    cOUIJumpPreference2.setIcon(R$drawable.google_photo);
                }
            }
            if (e01.j().c()) {
                i = com.oplus.gallery.framework.datatmp.R$string.google_cloud_setting_auto_sync;
                if (cOUIJumpPreference2 != null) {
                    cOUIJumpPreference2.setIcon((Drawable) null);
                }
            } else {
                i2 = i3;
            }
            if (cOUIPreferenceCategory != null) {
                cOUIPreferenceCategory.setTitle(i);
            }
            if (cOUIJumpPreference2 != null) {
                cOUIJumpPreference2.setTitle(i2);
            }
            if (!e01.c().w()) {
                U1(cOUIJumpPreference, false);
                return;
            }
            U1(cOUIJumpPreference, true);
            if (e01.c().R0() || ((this.G && Boolean.TRUE.equals(e01.c().I0())) || bq4.c("global_enabled", false))) {
                if (e01.c().b1() || e01.c().q0(CloudSyncChannelType.OPLUS_CHANNEL).b1()) {
                    str = R1(R$string.setting_sync_has_opened);
                    V1(true);
                } else {
                    str = R1(R$string.setting_sync_closed);
                    V1(false);
                }
            }
            int i4 = R$color.setting_sync_state;
            if (fragmentActivity != null) {
                i4 = COUIContextUtil.getAttrColor(fragmentActivity, R$attr.gColorPrimaryText, i4);
            }
            SpannableString spannableString = new SpannableString("");
            spannableString.setSpan(new ForegroundColorSpan(i4), 0, spannableString.length(), 0);
            cOUIJumpPreference.setAssignment(str);
            cOUIJumpPreference.setSummary(spannableString);
        }

        public final void X1() {
            String str;
            FragmentActivity activity = getActivity();
            if (activity == null || activity.isFinishing()) {
                kg8.I("SettingsActivity", "[updateEditorSavePref] activity is not alive");
            } else if (this.u == null) {
                kg8.I("SettingsActivity", "[updateEditorSavePref] editor save preference is null");
            } else {
                if (bq4.b("feature_is_sell_mode")) {
                    this.u.setEnabled(false);
                    str = activity.getResources().getString(R$string.setting_pref_editor_save_mode_new);
                } else {
                    int f = bq4.f("image_editor_save_status", 2);
                    if (f == 0) {
                        str = activity.getResources().getString(R$string.setting_pref_editor_save_mode_overwrite);
                    } else if (f != 1) {
                        str = activity.getResources().getString(R$string.setting_pref_editor_save_mode_ask);
                    } else {
                        str = activity.getResources().getString(R$string.setting_pref_editor_save_mode_new);
                    }
                    kg8.d("SettingsActivity", "[updateEditorSavePref] mode=" + f + ", assignment=" + str);
                }
                this.u.setAssignment(str);
                this.u.setValue(str);
            }
        }

        public final void Y1(boolean z) {
            if (this.q == null) {
                this.q = (COUISwitchPreference) findPreference("pref_key_open_network");
            }
            COUISwitchPreference cOUISwitchPreference = this.q;
            if (cOUISwitchPreference != null) {
                this.w = false;
                cOUISwitchPreference.setChecked(z);
                this.w = true;
            }
            COUISwitchPreference cOUISwitchPreference2 = this.q;
            if (cOUISwitchPreference2 != null) {
                cOUISwitchPreference2.setOnPreferenceChangeListener(new c());
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0043, code lost:
            if (r0 != false) goto L_0x0047;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void Z1() {
            /*
                r4 = this;
                boolean r0 = r4.H
                if (r0 != 0) goto L_0x0005
                return
            L_0x0005:
                com.coui.appcompat.preference.COUIMenuPreference r0 = r4.y
                if (r0 == 0) goto L_0x006e
                com.oplus.gallery.business_lib.model.data.config.PhotoPresentType r0 = com.oplus.gallery.business_lib.model.data.config.PhotoPresentType.NIL
                int r0 = r0.value()
                java.lang.String r1 = "photo_view_present_type"
                int r0 = com.oplus.aiunit.vision.bq4.f(r1, r0)
                int[] r1 = com.oplus.gallery.settingpage.SettingsActivity.a.f15399a
                com.oplus.gallery.business_lib.model.data.config.PhotoPresentType r0 = com.oplus.gallery.business_lib.model.data.config.PhotoPresentType.valueToType(r0)
                int r0 = r0.ordinal()
                r0 = r1[r0]
                r1 = 1
                if (r0 == r1) goto L_0x005e
                r2 = 2
                if (r0 == r2) goto L_0x0057
                r0 = 36
                boolean r0 = com.oplus.aiunit.vision.csd.c(r0)
                if (r0 != 0) goto L_0x0047
                r0 = 37
                boolean r0 = com.oplus.aiunit.vision.csd.b(r0)
                r2 = 0
                if (r0 == 0) goto L_0x0046
                int r0 = com.oplus.aiunit.vision.bi8.c0()
                r3 = 35
                if (r0 > r3) goto L_0x0042
                r0 = r1
                goto L_0x0043
            L_0x0042:
                r0 = r2
            L_0x0043:
                if (r0 == 0) goto L_0x0046
                goto L_0x0047
            L_0x0046:
                r1 = r2
            L_0x0047:
                if (r1 == 0) goto L_0x0050
                int r0 = com.oplus.gallery.basebiz.R$string.base_photos_present_type_date
                java.lang.String r0 = r4.getString(r0)
                goto L_0x0064
            L_0x0050:
                int r0 = com.oplus.gallery.basebiz.R$string.base_photos_present_type_immerse
                java.lang.String r0 = r4.getString(r0)
                goto L_0x0064
            L_0x0057:
                int r0 = com.oplus.gallery.basebiz.R$string.base_photos_present_type_date
                java.lang.String r0 = r4.getString(r0)
                goto L_0x0064
            L_0x005e:
                int r0 = com.oplus.gallery.basebiz.R$string.base_photos_present_type_immerse
                java.lang.String r0 = r4.getString(r0)
            L_0x0064:
                com.coui.appcompat.preference.COUIMenuPreference r1 = r4.y
                r1.setAssignment(r0)
                com.coui.appcompat.preference.COUIMenuPreference r4 = r4.y
                r4.setValue(r0)
            L_0x006e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.settingpage.SettingsActivity.SettingFragment.Z1():void");
        }

        public final void a2() {
            boolean z;
            SharedPreferences sharedPreferences = this.A.getSharedPreferences();
            boolean z2 = false;
            if (sharedPreferences != null) {
                z = sharedPreferences.getBoolean("pref_key_safe_box_album", false);
            } else {
                z = false;
            }
            if (z || bq4.d("show_safe_box_album", true, true)) {
                z2 = true;
            }
            this.A.setChecked(z2);
        }

        public final void b2() {
            String str;
            if (this.x != null) {
                if (e01.j().e()) {
                    str = getString(R$string.settings_photos_sort_asc);
                } else {
                    str = getString(R$string.settings_photos_sort_desc);
                }
                this.x.setAssignment(str);
                this.x.setValue(str);
            }
        }

        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
        @NonNull
        public final String getTitle() {
            if (this.E.booleanValue()) {
                return getString(R$string.common_settings);
            }
            return getString(R$string.common_app_name);
        }

        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
        public final void onConfigurationChanged(@NonNull Configuration configuration) {
            super.onConfigurationChanged(configuration);
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
        /* JADX WARNING: Removed duplicated region for block: B:113:0x02f4  */
        /* JADX WARNING: Removed duplicated region for block: B:118:0x030c  */
        /* JADX WARNING: Removed duplicated region for block: B:163:0x03c9  */
        /* JADX WARNING: Removed duplicated region for block: B:166:0x03d5  */
        /* JADX WARNING: Removed duplicated region for block: B:171:0x03ee  */
        /* JADX WARNING: Removed duplicated region for block: B:174:0x0408  */
        /* JADX WARNING: Removed duplicated region for block: B:176:0x040e  */
        /* JADX WARNING: Removed duplicated region for block: B:45:0x0138  */
        /* JADX WARNING: Removed duplicated region for block: B:54:0x0166  */
        /* JADX WARNING: Removed duplicated region for block: B:58:0x0179  */
        /* JADX WARNING: Removed duplicated region for block: B:59:0x0181  */
        /* JADX WARNING: Removed duplicated region for block: B:62:0x01a8  */
        /* JADX WARNING: Removed duplicated region for block: B:63:0x01ae  */
        /* JADX WARNING: Removed duplicated region for block: B:67:0x01c2  */
        /* JADX WARNING: Removed duplicated region for block: B:70:0x01d1  */
        /* JADX WARNING: Removed duplicated region for block: B:78:0x01f6  */
        /* JADX WARNING: Removed duplicated region for block: B:79:0x01fc  */
        /* JADX WARNING: Removed duplicated region for block: B:82:0x0213  */
        /* JADX WARNING: Removed duplicated region for block: B:85:0x0229  */
        /* JADX WARNING: Removed duplicated region for block: B:90:0x0256  */
        /* JADX WARNING: Removed duplicated region for block: B:91:0x025d  */
        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onCreatePreferences(android.os.Bundle r12, java.lang.String r13) {
            /*
            // Method dump skipped, instructions count: 1120
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.settingpage.SettingsActivity.SettingFragment.onCreatePreferences(android.os.Bundle, java.lang.String):void");
        }

        @Override // androidx.fragment.app.Fragment
        public final void onDestroy() {
            super.onDestroy();
            q5b q5b = this.g;
            if (q5b != null) {
                kg8.c("IntelliFuncSwitchHelper", 5, h5b.INSTANCE);
                q5b.h = null;
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new i5b(q5b, null), 2, null);
            }
            if (this.C != null) {
                try {
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        et4.b(activity, this.C);
                    }
                } catch (Exception e) {
                    kg8.o("SettingsActivity", "unregisterShareAlbumObserver error:", e);
                }
            }
            yfa.b(this.F);
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.PreferenceManager.OnPreferenceTreeClickListener
        public final boolean onPreferenceTreeClick(Preference preference) {
            String key = preference.getKey();
            kg8.F("SettingsActivity", "onPreferenceTreeClick, clickedKey = " + key);
            key.getClass();
            char c2 = 65535;
            switch (key.hashCode()) {
                case -2141192784:
                    if (key.equals("pref_collection_of_personal_information_key")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1480839535:
                    if (key.equals("pref_key_about")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -572424820:
                    if (key.equals("pref_key_privacy")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 402706945:
                    if (key.equals("pref_key_feedback")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 426864749:
                    if (key.equals("pref_key_compatible_formats")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 522321023:
                    if (key.equals("pref_third_party_information_key")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 968332875:
                    if (key.equals("pref_key_security_share_send")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 1266864162:
                    if (key.equals("pref_key_auto_sync_2")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 1716943644:
                    if (key.equals("pref_key_local_hdr_settings")) {
                        c2 = '\b';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    new a7l.a((Object) this, new Bundle(), new pkh("router://setting/collection_of_personal_collect_info"), (Integer) null, (Bundle) null, true, false, true, (Function1<? super Intent, Unit>) null).a();
                    break;
                case 1:
                    new a7l.a((Object) this, new Bundle(), new pkh("router://setting/settings_about_activity"), (Integer) null, (Bundle) null, true, false, true, (Function1<? super Intent, Unit>) null).a();
                    break;
                case 2:
                    new a7l.a((Object) this, new Bundle(), new pkh("router://setting/privacy"), (Integer) null, (Bundle) null, true, false, true, (Function1<? super Intent, Unit>) null).a();
                    break;
                case 3:
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        ((IFeedBack) u6j.b.b(IFeedBack.class, ga5.f4494a)).b(activity);
                        ynm.c(kom.b, "2006003001", "2006003", null, false, b2k.INSTANCE, 12);
                        break;
                    }
                    break;
                case 4:
                    new a7l.a((Object) this, new Bundle(), new pkh("router://setting/compatible_format_activity"), (Integer) null, (Bundle) null, true, true, true, (Function1<? super Intent, Unit>) null).a();
                    break;
                case 5:
                    new a7l.a((Object) this, new Bundle(), new pkh("router://setting/third_party_info_sharing"), (Integer) null, (Bundle) null, true, false, true, (Function1<? super Intent, Unit>) null).a();
                    break;
                case 6:
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("from-external", false);
                    new a7l.a((Object) this, bundle, new pkh("router://setting/open_security_activity"), (Integer) null, (Bundle) null, true, true, true, (Function1<? super Intent, Unit>) null).a();
                    break;
                case 7:
                    if (!e01.j().c()) {
                        if (getActivity() == null) {
                            kg8.o("SettingsActivity", "gotoCloudSyncSettings, activiti is null.", null);
                            break;
                        } else {
                            e01.c().o(getActivity(), null, false);
                            ynm.c(kom.b, "2006003001", "2006003", null, false, a2k.INSTANCE, 12);
                            break;
                        }
                    } else {
                        new a7l.a((Object) this, new Bundle(), new pkh("router://setting/cloud_channel_select_activity"), (Integer) null, (Bundle) null, true, true, true, (Function1<? super Intent, Unit>) null).a();
                        break;
                    }
                case '\b':
                    new a7l.a((Object) this, new Bundle(), new pkh("router://setting/settings_hdr_image_activity"), (Integer) null, (Bundle) null, true, true, true, (Function1<? super Intent, Unit>) null).a();
                    break;
            }
            return false;
        }

        @Override // androidx.fragment.app.Fragment
        public final void onResume() {
            String str;
            boolean z;
            super.onResume();
            W1(getActivity());
            b2();
            Z1();
            Y1(vid.d());
            this.s.setChecked(zbn.b());
            getListView().setBackgroundColor(0);
            SettingsActivity settingsActivity = (SettingsActivity) getActivity();
            if (settingsActivity != null) {
                str = settingsActivity.C;
            } else {
                str = "";
            }
            if (TextUtils.isEmpty(str) || !str.equals("com.android.settings")) {
                z = true;
            } else {
                z = false;
            }
            if (z && !this.o) {
                this.o = true;
            }
            if (this.A != null) {
                U1(this.A, bq4.d("feature_is_support_safe_box_album", false, false));
                a2();
            }
            X1();
            if (this.B != null) {
                U1(this.B, bq4.d("feature_is_support_show_ai_logo", false, false));
                this.B.setChecked(bq4.d("is_ai_logo_enable", true, false));
            }
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public final void onStart() {
            super.onStart();
            if (this.Q == null) {
                s2k s2k = new s2k(this);
                this.Q = s2k;
                bq4.j("cloud_storage_space_info", s2k);
            }
            Q1();
            e01.c().f0(this.k);
            q5b q5b = this.g;
            if (q5b != null) {
                Function1<? super Boolean, Unit> function1 = q5b.h;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(bq4.e("intelligent_editing_recommendation", false, 6)));
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new r5b(q5b, new p5b(q5b, null), null), 2, null);
            }
            Context context = getContext();
            if (context == null) {
                kg8.l("SettingsActivity", 3, "onStart init failed: context is null", null);
                return;
            }
            if (this.P == null) {
                b bVar = new b(new Handler(Looper.getMainLooper()));
                this.P = bVar;
                CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
                vid.f(context, bVar);
            }
            if (this.G) {
                e01.c().s0(context);
            }
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public final void onStop() {
            Context context;
            super.onStop();
            s2k s2k = this.Q;
            if (s2k != null) {
                bq4.k("cloud_storage_space_info", s2k);
                this.Q = null;
            }
            e01.c().J0(this.k);
            e01.c().Z0(this.j);
            ICloudSyncProxyDM c2 = e01.c();
            w2k w2k = this.i;
            c2.E(w2k);
            e01.c().q0(CloudSyncChannelType.OPLUS_CHANNEL).E(w2k);
            e01.c().e1(this.D, true);
            if (this.P != null && (context = getContext()) != null) {
                CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
                vid.i(context, this.P);
                this.P = null;
            }
        }

        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public final void onViewCreated(View view, Bundle bundle) {
            super.onViewCreated(view, bundle);
            getResources().getConfiguration();
            this.h.f15411a.observe(getViewLifecycleOwner(), new v2k(this, 0));
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        }
    }
}
