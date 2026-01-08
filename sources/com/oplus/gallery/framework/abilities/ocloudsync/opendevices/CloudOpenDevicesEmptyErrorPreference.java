package com.oplus.gallery.framework.abilities.ocloudsync.opendevices;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.coui.appcompat.preference.COUIPreference;
import com.oplus.aiunit.vision.enj;
import com.oplus.gallery.framework.abilities.ocloudsync.R$layout;
import com.oplus.gallery.framework.abilities.ocloudsync.opendevices.CloudSyncOpenDevicesUiBean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudOpenDevicesEmptyErrorPreference.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/opendevices/CloudOpenDevicesEmptyErrorPreference;", "Lcom/coui/appcompat/preference/COUIPreference;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class CloudOpenDevicesEmptyErrorPreference extends COUIPreference {

    /* renamed from: a  reason: collision with root package name */
    public COUIEmptyStateView f14193a;
    public CloudSyncOpenDevicesUiBean.CloudSyncEmptyErrorUiBean b;
    public Function2<? super View, ? super CloudSyncOpenDevicesUiBean.CloudSyncEmptyErrorUiBean, Unit> c;

    public CloudOpenDevicesEmptyErrorPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setLayoutResource(R$layout.ocloudsyncability_open_devices_empty_layout);
    }

    public final String a(int i) {
        if (i == -1) {
            return "";
        }
        String string = getContext().getString(i);
        Intrinsics.checkNotNull(string);
        return string;
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        COUIEmptyStateView cOUIEmptyStateView;
        super.onBindViewHolder(preferenceViewHolder);
        if (preferenceViewHolder != null) {
            preferenceViewHolder.itemView.setClickable(false);
            View view = preferenceViewHolder.itemView;
            if (view instanceof COUIEmptyStateView) {
                cOUIEmptyStateView = (COUIEmptyStateView) view;
            } else {
                cOUIEmptyStateView = null;
            }
            this.f14193a = cOUIEmptyStateView;
            if (cOUIEmptyStateView != null) {
                cOUIEmptyStateView.setOnButtonClickListener(new enj(this, 2));
            }
            CloudSyncOpenDevicesUiBean.CloudSyncEmptyErrorUiBean cloudSyncEmptyErrorUiBean = this.b;
            if (cloudSyncEmptyErrorUiBean != null) {
                COUIEmptyStateView cOUIEmptyStateView2 = this.f14193a;
                if (cOUIEmptyStateView2 != null) {
                    cOUIEmptyStateView2.setActionText(a(cloudSyncEmptyErrorUiBean.getButtonTextId()));
                }
                COUIEmptyStateView cOUIEmptyStateView3 = this.f14193a;
                if (cOUIEmptyStateView3 != null) {
                    cOUIEmptyStateView3.setTitleText(a(cloudSyncEmptyErrorUiBean.getTitleId()));
                }
                COUIEmptyStateView cOUIEmptyStateView4 = this.f14193a;
                if (cOUIEmptyStateView4 != null) {
                    cOUIEmptyStateView4.setSubtitleText(a(cloudSyncEmptyErrorUiBean.getSummaryId()));
                }
                COUIEmptyStateView cOUIEmptyStateView5 = this.f14193a;
                if (cOUIEmptyStateView5 != null) {
                    cOUIEmptyStateView5.setAnimRes(cloudSyncEmptyErrorUiBean.getEmptyPageIconAnimRes());
                }
                COUIEmptyStateView cOUIEmptyStateView6 = this.f14193a;
                if (cOUIEmptyStateView6 != null) {
                    cOUIEmptyStateView6.playAnimation();
                }
            }
        }
    }
}
