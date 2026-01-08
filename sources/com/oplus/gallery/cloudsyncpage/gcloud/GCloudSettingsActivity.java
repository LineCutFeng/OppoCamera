package com.oplus.gallery.cloudsyncpage.gcloud;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.coui.appcompat.tips.def.COUIDefaultTopTips;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.ce8;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.f9e;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.rkb;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tgd;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.xxb;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity;
import com.oplus.gallery.business_lib.api.CloudSyncChannelType;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.business_lib.cloudsync.EntryPoint;
import com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment;
import com.oplus.gallery.cloudsyncpage.R$id;
import com.oplus.gallery.cloudsyncpage.R$string;
import com.oplus.gallery.cloudsyncpage.R$xml;
import com.oplus.gallery.cloudsyncpage.gcloud.StorageSpacePreference;
import com.oplus.gallery.foundation.ui.ImageButtonTopTipsPreference;
import com.oplus.gallery.foundation.ui.TextButtonTopTipsPreference;
import com.oplus.gallery.framework.abilities.gcloudsync.statistics.GCloudSyncTrackHelper;
import com.oplus.gallery.framework.abilities.gcloudsync.utils.GCloudPageHelper;
import com.support.appcompat.R$attr;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: GCloudSettingsActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cloudsyncpage/gcloud/GCloudSettingsActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity;", "<init>", "()V", "GCloudSettingFragment", "cloudsyncpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGCloudSettingsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GCloudSettingsActivity.kt\ncom/oplus/gallery/cloudsyncpage/gcloud/GCloudSettingsActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,302:1\n27#2,11:303\n*S KotlinDebug\n*F\n+ 1 GCloudSettingsActivity.kt\ncom/oplus/gallery/cloudsyncpage/gcloud/GCloudSettingsActivity\n*L\n68#1:303,11\n*E\n"})
/* loaded from: classes8.dex */
public final class GCloudSettingsActivity extends BasePermissionsActivity {
    public static final Regex C = new Regex("(\\d+)\\.0+");

    /* compiled from: GCloudSettingsActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/cloudsyncpage/gcloud/GCloudSettingsActivity$GCloudSettingFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BasePreferenceWithAppbarFragment;", "<init>", "()V", "cloudsyncpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nGCloudSettingsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GCloudSettingsActivity.kt\ncom/oplus/gallery/cloudsyncpage/gcloud/GCloudSettingsActivity$GCloudSettingFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n1#2:303\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class GCloudSettingFragment extends BasePreferenceWithAppbarFragment {
        public static final /* synthetic */ int r = 0;
        public final Lazy g = LazyKt.lazy(new d(this));
        public final a h = new a();
        public final c i = new c(this);
        public final b j = new b(this);
        public COUISwitchPreference k;
        public COUIJumpPreference l;
        public COUIJumpPreference m;
        public StorageSpacePreference n;
        public TextButtonTopTipsPreference o;
        public ImageButtonTopTipsPreference p;
        public boolean q;

        /* compiled from: GCloudSettingsActivity.kt */
        /* loaded from: classes8.dex */
        public static final class a implements f9e {
        }

        /* compiled from: GCloudSettingsActivity.kt */
        /* loaded from: classes8.dex */
        public static final class b implements ICloudSyncProxyDM.a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ GCloudSettingFragment f13754a;

            public b(GCloudSettingFragment gCloudSettingFragment) {
                this.f13754a = gCloudSettingFragment;
            }

            @Override // com.oplus.gallery.business_lib.api.ICloudSyncProxyDM.a
            public final void a() {
                int i = GCloudSettingFragment.r;
                GCloudSettingFragment gCloudSettingFragment = this.f13754a;
                gCloudSettingFragment.getClass();
                kg8.e("GCloudSettingsActivity", "registerStatusListeners", null);
                ICloudSyncProxyDM c = e01.c();
                c.f1(gCloudSettingFragment.h);
                c.m0(gCloudSettingFragment.i);
            }
        }

        /* compiled from: GCloudSettingsActivity.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<Unit> {
            final /* synthetic */ GCloudSettingFragment this$0;

            /* compiled from: GCloudSettingsActivity.kt */
            @DebugMetadata(c = "com.oplus.gallery.cloudsyncpage.gcloud.GCloudSettingsActivity$GCloudSettingFragment$connectStatusListener$1$1", f = "GCloudSettingsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* loaded from: classes8.dex */
            public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ GCloudSettingFragment this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(GCloudSettingFragment gCloudSettingFragment, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.this$0 = gCloudSettingFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new a(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        GCloudSettingFragment gCloudSettingFragment = this.this$0;
                        int i = GCloudSettingFragment.r;
                        gCloudSettingFragment.P1();
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(GCloudSettingFragment gCloudSettingFragment) {
                super(0);
                this.this$0 = gCloudSettingFragment;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                kg8.e("GCloudSettingsActivity", "onConnectStatusChanged", null);
                BuildersKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new a(this.this$0, null), 2, null);
            }
        }

        /* compiled from: GCloudSettingsActivity.kt */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function0<GCloudPageHelper> {
            final /* synthetic */ GCloudSettingFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(GCloudSettingFragment gCloudSettingFragment) {
                super(0);
                this.this$0 = gCloudSettingFragment;
            }

            @Override // kotlin.jvm.functions.Function0
            public final GCloudPageHelper invoke() {
                return new GCloudPageHelper(new WeakReference(this.this$0.getActivity()), "setting_page");
            }
        }

        public final GCloudPageHelper O1() {
            return (GCloudPageHelper) this.g.getValue();
        }

        public final void P1() {
            boolean z;
            StorageSpacePreference storageSpacePreference;
            int i;
            kg8.e("GCloudSettingsActivity", "refreshAllItems", null);
            boolean z2 = true;
            if (!Intrinsics.areEqual(e01.c().E0(), Boolean.TRUE) || !e01.c().b1()) {
                z = false;
            } else {
                z = true;
            }
            COUISwitchPreference cOUISwitchPreference = this.k;
            if (cOUISwitchPreference != null) {
                cOUISwitchPreference.setChecked(z);
            }
            COUIJumpPreference cOUIJumpPreference = this.l;
            if (cOUIJumpPreference != null) {
                cOUIJumpPreference.setVisible(z);
            }
            StorageSpacePreference storageSpacePreference2 = this.n;
            if (storageSpacePreference2 != null) {
                storageSpacePreference2.setVisible(z);
            }
            COUIJumpPreference cOUIJumpPreference2 = this.m;
            if (cOUIJumpPreference2 != null) {
                cOUIJumpPreference2.setVisible(z);
            }
            if (z && (storageSpacePreference = this.n) != null) {
                Long Y = e01.c().Y();
                Long d0 = e01.c().d0();
                kg8.c("GCloudSettingsActivity", 3, new a(Y, d0));
                if (Y == null || Y.longValue() == 0 || d0 == null) {
                    String string = getString(R$string.google_cloud_storage_not_obtained);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    int attrColor = COUIContextUtil.getAttrColor(storageSpacePreference.getContext(), R$attr.couiColorBlue);
                    Intrinsics.checkNotNullParameter(string, "error");
                    storageSpacePreference.f13755a = StorageSpacePreference.a.ERROR;
                    storageSpacePreference.b = null;
                    storageSpacePreference.c = null;
                    storageSpacePreference.d = 0;
                    storageSpacePreference.e = attrColor;
                    storageSpacePreference.f = string;
                } else {
                    int coerceAtMost = RangesKt.coerceAtMost((int) ((((float) d0.longValue()) / ((float) Y.longValue())) * ((float) 100)), 100);
                    String c2 = xxb.c(Float.valueOf(((float) coerceAtMost) / 100.0f));
                    int i2 = R$string.google_cloud_storage_usage;
                    String A = com.oplus.gallery.standard_lib.file.utils.a.A(d0.longValue(), storageSpacePreference.getContext());
                    String A2 = com.oplus.gallery.standard_lib.file.utils.a.A(Y.longValue(), storageSpacePreference.getContext());
                    Intrinsics.checkNotNullExpressionValue(A2, "getUnitValue(...)");
                    String string2 = getString(i2, A, GCloudSettingsActivity.C.replace(A2, "$1"));
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    if (coerceAtMost >= 90) {
                        i = R$attr.couiColorRed;
                    } else if (coerceAtMost >= 80) {
                        i = R$attr.couiColorYellow;
                    } else {
                        i = R$attr.couiColorBlue;
                    }
                    int attrColor2 = COUIContextUtil.getAttrColor(storageSpacePreference.getContext(), i);
                    Intrinsics.checkNotNullParameter(c2, "percentage");
                    Intrinsics.checkNotNullParameter(string2, "usage");
                    storageSpacePreference.f13755a = StorageSpacePreference.a.NORMAL;
                    storageSpacePreference.b = c2;
                    storageSpacePreference.c = string2;
                    storageSpacePreference.d = coerceAtMost;
                    storageSpacePreference.e = attrColor2;
                    storageSpacePreference.f = null;
                }
                int i3 = R$id.button_clean;
                b bVar = b.INSTANCE;
                Intrinsics.checkNotNullParameter(bVar, "listener");
                ArrayList arrayList = storageSpacePreference.g;
                arrayList.add(new Pair(Integer.valueOf(i3), bVar));
                int i4 = R$id.button_get_more_storage;
                c cVar = c.INSTANCE;
                Intrinsics.checkNotNullParameter(cVar, "listener");
                arrayList.add(new Pair(Integer.valueOf(i4), cVar));
            }
            TextButtonTopTipsPreference textButtonTopTipsPreference = this.o;
            if (textButtonTopTipsPreference != null) {
                if (!e01.c().R0() || e01.c().b1()) {
                    z2 = false;
                }
                textButtonTopTipsPreference.setVisible(z2);
            }
            Q1(z);
        }

        /* JADX WARNING: Removed duplicated region for block: B:26:0x0062  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x0083  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void Q1(boolean r12) {
            /*
                r11 = this;
                r0 = 0
                if (r12 == 0) goto L_0x0089
                boolean r12 = r11.q
                if (r12 == 0) goto L_0x0009
                goto L_0x0089
            L_0x0009:
                com.oplus.gallery.framework.abilities.gcloudsync.GCloudSyncStatusManager r12 = com.oplus.gallery.framework.abilities.gcloudsync.GCloudSyncStatusManager.INSTANCE
                java.lang.Long r12 = r12.getCloudStorageLimit()
                r1 = -1
                if (r12 == 0) goto L_0x0018
                long r3 = r12.longValue()
                goto L_0x0019
            L_0x0018:
                r3 = r1
            L_0x0019:
                com.oplus.gallery.framework.abilities.gcloudsync.GCloudSyncStatusManager r12 = com.oplus.gallery.framework.abilities.gcloudsync.GCloudSyncStatusManager.INSTANCE
                java.lang.Long r12 = r12.getCloudStorageUsage()
                if (r12 == 0) goto L_0x0026
                long r5 = r12.longValue()
                goto L_0x0027
            L_0x0026:
                r5 = r1
            L_0x0027:
                long r5 = r3 - r5
                double r7 = (double) r5
                double r9 = (double) r3
                double r7 = r7 / r9
                int r12 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                r3 = 0
                if (r12 == 0) goto L_0x005f
                int r12 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                if (r12 != 0) goto L_0x0036
                goto L_0x005f
            L_0x0036:
                r1 = 0
                int r12 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
                if (r12 > 0) goto L_0x0043
                int r12 = com.oplus.gallery.framework.abilities.gcloudsync.R.string.google_cloud_storage_space_full
                java.lang.String r12 = r11.getString(r12)
                goto L_0x0060
            L_0x0043:
                r1 = 4591870180066957722(0x3fb999999999999a, double:0.1)
                int r12 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
                if (r12 >= 0) goto L_0x005f
                int r12 = com.oplus.gallery.framework.abilities.gcloudsync.R.string.google_cloud_storage_space_low
                java.lang.Double r1 = java.lang.Double.valueOf(r1)
                java.lang.String r1 = com.oplus.aiunit.vision.xxb.c(r1)
                java.lang.Object[] r1 = new java.lang.Object[]{r1}
                java.lang.String r12 = r11.getString(r12, r1)
                goto L_0x0060
            L_0x005f:
                r12 = r3
            L_0x0060:
                if (r12 == 0) goto L_0x007e
                com.oplus.gallery.foundation.ui.ImageButtonTopTipsPreference r1 = r11.p
                if (r1 == 0) goto L_0x007c
                r2 = 1
                r1.setVisible(r2)
                r1.setTitle(r12)
                int r12 = com.support.tips.R$drawable.coui_ic_toptips_close
                java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
                com.oplus.aiunit.vision.de8 r2 = new com.oplus.aiunit.vision.de8
                r2.<init>(r11, r0)
                r1.a(r12, r2)
                r3 = r1
            L_0x007c:
                if (r3 != 0) goto L_0x0088
            L_0x007e:
                com.oplus.gallery.foundation.ui.ImageButtonTopTipsPreference r11 = r11.p
                if (r11 != 0) goto L_0x0083
                goto L_0x0086
            L_0x0083:
                r11.setVisible(r0)
            L_0x0086:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
            L_0x0088:
                return
            L_0x0089:
                com.oplus.gallery.foundation.ui.ImageButtonTopTipsPreference r11 = r11.p
                if (r11 != 0) goto L_0x008e
                goto L_0x0091
            L_0x008e:
                r11.setVisible(r0)
            L_0x0091:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cloudsyncpage.gcloud.GCloudSettingsActivity.GCloudSettingFragment.Q1(boolean):void");
        }

        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
        public final String getTitle() {
            String string = getString(com.oplus.gallery.framework.datatmp.R$string.google_cloud_setting_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            kg8.e("GCloudSettingsActivity", "registerStatusListeners", null);
            ICloudSyncProxyDM c2 = e01.c();
            c2.f1(this.h);
            c2.m0(this.i);
            e01.c().f0(this.j);
        }

        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
        public final void onCreatePreferences(Bundle bundle, String str) {
            super.onCreatePreferences(bundle, str);
            addPreferencesFromResource(R$xml.google_setting_album_cloud_settings);
            PreferenceScreen preferenceScreen = getPreferenceScreen();
            if (preferenceScreen != null) {
                this.o = (TextButtonTopTipsPreference) preferenceScreen.findPreference("pref_top_tips");
                this.k = (COUISwitchPreference) preferenceScreen.findPreference("pref_key_cloud_setting_auto_sync");
                this.l = (COUIJumpPreference) preferenceScreen.findPreference("perf_key_cloud_setting_album_check");
                this.m = (COUIJumpPreference) preferenceScreen.findPreference("perf_key_cloud_setting_mobile_data_usage");
                this.n = (StorageSpacePreference) preferenceScreen.findPreference("perf_key_cloud_setting_storage_space");
                this.p = (ImageButtonTopTipsPreference) preferenceScreen.findPreference("pref_cloud_storage_tips");
                COUISwitchPreference cOUISwitchPreference = this.k;
                if (cOUISwitchPreference != null) {
                    cOUISwitchPreference.setOnPreferenceChangeListener(new be8());
                }
                TextButtonTopTipsPreference textButtonTopTipsPreference = this.o;
                if (textButtonTopTipsPreference != null) {
                    Integer valueOf = Integer.valueOf(com.oplus.gallery.framework.datatmp.R$string.google_cloud_go_to_set);
                    ce8 ce8 = new ce8();
                    textButtonTopTipsPreference.f13994a = valueOf;
                    textButtonTopTipsPreference.b = ce8;
                    COUIDefaultTopTips cOUIDefaultTopTips = textButtonTopTipsPreference.c;
                    if (cOUIDefaultTopTips != null) {
                        cOUIDefaultTopTips.setPositiveButton(null);
                        cOUIDefaultTopTips.setPositiveButtonListener(textButtonTopTipsPreference.b);
                        Integer num = textButtonTopTipsPreference.f13994a;
                        if (num != null) {
                            cOUIDefaultTopTips.setPositiveButton(cOUIDefaultTopTips.getContext().getString(num.intValue()));
                        }
                    }
                }
            }
        }

        @Override // androidx.fragment.app.Fragment
        public final void onDestroy() {
            super.onDestroy();
            ICloudSyncProxyDM c2 = e01.c();
            c2.l(this.h);
            c2.Z0(this.i);
            e01.c().J0(this.j);
            O1().unregisterAppStateListener();
        }

        @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.PreferenceManager.OnPreferenceTreeClickListener
        public final boolean onPreferenceTreeClick(Preference preference) {
            Intrinsics.checkNotNullParameter(preference, "preference");
            String key = preference.getKey();
            if (key != null) {
                int hashCode = key.hashCode();
                if (hashCode != -2085160294) {
                    if (hashCode != -192299511) {
                        if (hashCode == 403367542 && key.equals("pref_key_cloud_setting_auto_sync")) {
                            if (e01.c().q0(CloudSyncChannelType.OPLUS_CHANNEL).b1()) {
                                FragmentActivity activity = getActivity();
                                if (activity == null) {
                                    return false;
                                }
                                O1().oCloudSwitchToGCloudSync(activity);
                                return false;
                            }
                            FragmentActivity activity2 = getActivity();
                            if (activity2 == null) {
                                return false;
                            }
                            O1().launchBackupPage(activity2, EntryPoint.SETTINGS);
                            GCloudSyncTrackHelper.INSTANCE.trackItemClick("google_cloud_sync_setting");
                            return false;
                        }
                    } else if (key.equals("perf_key_cloud_setting_album_check")) {
                        e01.c().D0();
                        GCloudSyncTrackHelper.INSTANCE.trackItemClick("google_sync_album_setting");
                        return false;
                    }
                } else if (key.equals("perf_key_cloud_setting_mobile_data_usage")) {
                    e01.c().j0();
                    GCloudSyncTrackHelper.INSTANCE.trackItemClick("google_mobile_data_setting");
                    return false;
                }
            }
            kg8.e("GCloudSettingsActivity", "onPreferenceTreeClick other:" + preference.getKey(), null);
            return false;
        }

        @Override // androidx.fragment.app.Fragment
        public final void onResume() {
            super.onResume();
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

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.base_activity_common_fragment_layout);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(beginTransaction, "beginTransaction()");
        int i = com.oplus.gallery.basebiz.R$id.settingContent;
        GCloudSettingFragment gCloudSettingFragment = new GCloudSettingFragment();
        gCloudSettingFragment.setArguments(getIntent().getExtras());
        Unit unit = Unit.INSTANCE;
        beginTransaction.replace(i, gCloudSettingFragment);
        beginTransaction.commit();
        WeakReference weakReference = new WeakReference(this);
        rkb.f9520a.getClass();
        rkb.c("gcloud_setting_page", weakReference);
    }
}
