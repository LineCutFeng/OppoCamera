package com.oplus.aiunit.vision;

import android.graphics.RectF;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.oplus.gallery.framework.abilities.cloudsync.CloudStorageSpaceInfo;
import com.oplus.gallery.settingpage.CloudStorageSpacePreference;
import com.oplus.gallery.settingpage.SettingsActivity;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class v2k implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11077a;
    public final /* synthetic */ LifecycleOwner b;

    public /* synthetic */ v2k(LifecycleOwner lifecycleOwner, int i) {
        this.f11077a = i;
        this.b = lifecycleOwner;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.f11077a;
        LifecycleOwner lifecycleOwner = this.b;
        switch (i) {
            case 0:
                SettingsActivity.SettingFragment settingFragment = (SettingsActivity.SettingFragment) lifecycleOwner;
                CloudStorageSpaceInfo cloudStorageSpaceInfo = (CloudStorageSpaceInfo) obj;
                int i2 = SettingsActivity.SettingFragment.R;
                CloudStorageSpacePreference cloudStorageSpacePreference = (CloudStorageSpacePreference) settingFragment.findPreference("pref_key_cloud_storage_space");
                if (cloudStorageSpacePreference != null && cloudStorageSpaceInfo != null) {
                    long usageStorage = cloudStorageSpaceInfo.getUsageStorage();
                    long allStorage = cloudStorageSpaceInfo.getAllStorage();
                    if (!(usageStorage == cloudStorageSpacePreference.b && allStorage == cloudStorageSpacePreference.c)) {
                        if (allStorage != 0) {
                            int ceil = (int) Math.ceil((((double) usageStorage) * 100.0d) / ((double) allStorage));
                            cloudStorageSpacePreference.f15392a = ceil;
                            if (ceil != 0) {
                                cloudStorageSpacePreference.f15392a = RangesKt.coerceIn(ceil, 6, 100);
                            }
                        } else {
                            cloudStorageSpacePreference.f15392a = 0;
                        }
                        cloudStorageSpacePreference.b = usageStorage;
                        cloudStorageSpacePreference.c = allStorage;
                        cloudStorageSpacePreference.notifyChanged();
                    }
                    CloudStorageSpacePreference.FunctionType functionType = CloudStorageSpacePreference.FunctionType.STORAGE_SPACE_UPGRADE;
                    if (cloudStorageSpaceInfo.getPageType() == 2) {
                        functionType = CloudStorageSpacePreference.FunctionType.STORAGE_SPACE_MANAGER;
                    }
                    Intrinsics.checkNotNullParameter(functionType, "function");
                    if (cloudStorageSpacePreference.d != functionType) {
                        cloudStorageSpacePreference.d = functionType;
                        cloudStorageSpacePreference.notifyChanged();
                    }
                    nm9 nm9 = new nm9(settingFragment, 1);
                    Intrinsics.checkNotNullParameter(nm9, "listener");
                    cloudStorageSpacePreference.e = nm9;
                    return;
                }
                return;
            default:
                boolean z = EditorPreviewView.A;
                ((EditorPreviewView) lifecycleOwner).h((RectF) obj);
                return;
        }
    }
}
