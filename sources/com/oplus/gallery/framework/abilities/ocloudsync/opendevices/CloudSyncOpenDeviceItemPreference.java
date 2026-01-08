package com.oplus.gallery.framework.abilities.ocloudsync.opendevices;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.preference.COUIPreference;
import com.heytap.cloudkit.libsync.bean.CloudDeviceType;
import com.heytap.cloudkit.libsync.cloudswitch.bean.SyncSwitchOpenDeviceInfo;
import com.oplus.gallery.framework.abilities.ocloudsync.R$drawable;
import com.oplus.gallery.framework.abilities.ocloudsync.R$id;
import com.oplus.gallery.framework.abilities.ocloudsync.R$layout;
import com.oplus.gallery.framework.abilities.ocloudsync.R$string;
import kotlin.Metadata;

/* compiled from: CloudSyncOpenDeviceItemPreference.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/opendevices/CloudSyncOpenDeviceItemPreference;", "Lcom/coui/appcompat/preference/COUIPreference;", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class CloudSyncOpenDeviceItemPreference extends COUIPreference {

    /* renamed from: a  reason: collision with root package name */
    public SyncSwitchOpenDeviceInfo f14194a;

    /* compiled from: CloudSyncOpenDeviceItemPreference.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14195a;

        static {
            int[] iArr = new int[CloudDeviceType.values().length];
            try {
                iArr[CloudDeviceType.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CloudDeviceType.PAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CloudDeviceType.LARGE_FOLD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CloudDeviceType.SMALL_FOLD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14195a = iArr;
        }
    }

    public CloudSyncOpenDeviceItemPreference(Context context) {
        super(context);
        setLayoutResource(R$layout.ocloudsyncability_open_devices_item_layout);
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        View view;
        AppCompatImageView appCompatImageView;
        View view2;
        AppCompatTextView appCompatTextView;
        String str;
        int i;
        int i2;
        super.onBindViewHolder(preferenceViewHolder);
        CloudDeviceType cloudDeviceType = null;
        if (preferenceViewHolder != null) {
            view = preferenceViewHolder.findViewById(R$id.iv_device_type);
        } else {
            view = null;
        }
        if (view instanceof AppCompatImageView) {
            appCompatImageView = (AppCompatImageView) view;
        } else {
            appCompatImageView = null;
        }
        if (preferenceViewHolder != null) {
            view2 = preferenceViewHolder.findViewById(R$id.tv_device_name);
        } else {
            view2 = null;
        }
        if (view2 instanceof AppCompatTextView) {
            appCompatTextView = (AppCompatTextView) view2;
        } else {
            appCompatTextView = null;
        }
        SyncSwitchOpenDeviceInfo syncSwitchOpenDeviceInfo = this.f14194a;
        if (syncSwitchOpenDeviceInfo != null) {
            if (appCompatImageView != null) {
                if (syncSwitchOpenDeviceInfo != null) {
                    cloudDeviceType = syncSwitchOpenDeviceInfo.getCloudDeviceType();
                }
                if (cloudDeviceType == null) {
                    i = -1;
                } else {
                    i = a.f14195a[cloudDeviceType.ordinal()];
                }
                if (i == 1) {
                    i2 = R$drawable.device_icon_phone_circle;
                } else if (i == 2) {
                    i2 = R$drawable.device_icon_pad_circle;
                } else if (i == 3) {
                    i2 = R$drawable.device_icon_big_fold;
                } else if (i != 4) {
                    i2 = R$drawable.device_icon_phone_circle;
                } else {
                    i2 = R$drawable.device_icon_small_fold;
                }
                appCompatImageView.setImageResource(i2);
            }
            if (syncSwitchOpenDeviceInfo.isCurrentDevice()) {
                str = syncSwitchOpenDeviceInfo.getDeviceModel() + ' ' + getContext().getString(R$string.cloud_sync_setting_local_device);
            } else {
                str = syncSwitchOpenDeviceInfo.getDeviceModel();
            }
            if (appCompatTextView != null) {
                appCompatTextView.setText(str);
            }
        }
    }
}
