package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.preference.COUIBottomPreference;
import com.coui.appcompat.preference.COUIPreference;
import com.coui.appcompat.preference.COUIPreferenceCategory;
import com.oplus.aiunit.vision.ws3;
import com.oplus.aiunit.vision.xs3;
import com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment;
import com.oplus.gallery.framework.abilities.ocloudsync.R$string;
import com.oplus.gallery.framework.abilities.ocloudsync.R$xml;
import com.oplus.gallery.framework.abilities.ocloudsync.opendevices.CloudOpenDevicesEmptyErrorPreference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: CloudSyncOpenDevicesFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSyncOpenDevicesFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BasePreferenceWithAppbarFragment;", "<init>", "()V", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCloudSyncOpenDevicesFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSyncOpenDevicesFragment.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSyncOpenDevicesFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,120:1\n1855#2,2:121\n262#3,2:123\n*S KotlinDebug\n*F\n+ 1 CloudSyncOpenDevicesFragment.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSyncOpenDevicesFragment\n*L\n95#1:121,2\n118#1:123,2\n*E\n"})
/* loaded from: classes9.dex */
public final class CloudSyncOpenDevicesFragment extends BasePreferenceWithAppbarFragment {
    public static final /* synthetic */ int l = 0;
    public COUIPreference g;
    public Preference h;
    public CloudOpenDevicesEmptyErrorPreference i;
    public COUIPreferenceCategory j;
    public COUIBottomPreference k;

    public final void O1(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        COUIPreference cOUIPreference = this.g;
        int i2 = 0;
        boolean z6 = true;
        if (cOUIPreference != null) {
            if ((i & 1) != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            cOUIPreference.setVisible(z5);
        }
        CloudOpenDevicesEmptyErrorPreference cloudOpenDevicesEmptyErrorPreference = this.i;
        if (cloudOpenDevicesEmptyErrorPreference != null) {
            if ((i & 4) != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            cloudOpenDevicesEmptyErrorPreference.setVisible(z4);
        }
        Preference preference = this.h;
        if (preference != null) {
            if ((i & 2) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            preference.setVisible(z3);
        }
        COUIPreferenceCategory cOUIPreferenceCategory = this.j;
        if (cOUIPreferenceCategory != null) {
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            cOUIPreferenceCategory.setVisible(z2);
        }
        COUIBottomPreference cOUIBottomPreference = this.k;
        if (cOUIBottomPreference != null) {
            if ((i & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            cOUIBottomPreference.setVisible(z);
        }
        View view = this.f;
        if (view != null) {
            if ((i & 2) == 0) {
                z6 = false;
            }
            if (!z6) {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
    public final String getTitle() {
        String string = getString(R$string.cloud_sync_setting_open_devices);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
    public final void onCreatePreferences(Bundle bundle, String str) {
        super.onCreatePreferences(bundle, str);
        addPreferencesFromResource(R$xml.setting_sync_switch_open_device_list);
        PreferenceScreen preferenceScreen = getPreferenceScreen();
        if (preferenceScreen != null) {
            this.h = preferenceScreen.findPreference("key_header");
            this.g = (COUIPreference) preferenceScreen.findPreference("key_loading_view");
            this.i = (CloudOpenDevicesEmptyErrorPreference) preferenceScreen.findPreference("key_empty_error_view");
            this.j = (COUIPreferenceCategory) preferenceScreen.findPreference("key_main_view");
            this.k = (COUIBottomPreference) preferenceScreen.findPreference("key_bottom_view");
            CloudOpenDevicesEmptyErrorPreference cloudOpenDevicesEmptyErrorPreference = this.i;
            if (cloudOpenDevicesEmptyErrorPreference != null) {
                cloudOpenDevicesEmptyErrorPreference.c = new ws3(this);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new xs3(this, null), 3, null);
    }
}
