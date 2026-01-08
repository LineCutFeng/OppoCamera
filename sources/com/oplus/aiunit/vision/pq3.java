package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import androidx.preference.Preference;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.d;
import java.text.SimpleDateFormat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class pq3 implements Preference.OnPreferenceChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CloudSettingsActivity.CloudSettingFragment f8610a;

    public /* synthetic */ pq3(CloudSettingsActivity.CloudSettingFragment cloudSettingFragment) {
        this.f8610a = cloudSettingFragment;
    }

    @Override // androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        int i = CloudSettingsActivity.CloudSettingFragment.w;
        CloudSettingsActivity.CloudSettingFragment cloudSettingFragment = this.f8610a;
        Intrinsics.checkNotNullParameter(cloudSettingFragment, "this$0");
        Intrinsics.checkNotNullParameter(obj, "newValue");
        boolean booleanValue = ((Boolean) obj).booleanValue();
        SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
        Intrinsics.checkNotNullParameter("mobile_data_sync", MapController.ITEM_LAYER_TAG);
        do1.b("2006014027", new xu3("mobile_data_sync", booleanValue));
        FragmentActivity activity = cloudSettingFragment.getActivity();
        if (activity == null) {
            return false;
        }
        bt3.b(activity, new d(booleanValue), 6);
        return false;
    }
}
