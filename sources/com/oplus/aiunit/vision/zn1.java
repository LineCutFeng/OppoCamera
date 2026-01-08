package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Configuration;
import android.os.HandlerThread;
import android.view.View;
import android.widget.ImageView;
import com.coui.appcompat.chip.COUIChip;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import com.oplus.gallery.business_lib.timeline.view.BaseCloudSyncTipsContainer;
import com.oplus.gallery.business_lib.timeline.view.a;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.R$style;
import com.oplus.gallery.photoeditor.editingvvm.watermarkCamera.WatermarkCameraSection;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class zn1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13063a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zn1(int i, Object obj, Object obj2) {
        this.f13063a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Unit unit;
        int i = this.f13063a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                BaseCloudSyncTipsContainer baseCloudSyncTipsContainer = (BaseCloudSyncTipsContainer) obj2;
                SyncStateInfo.b bVar = (SyncStateInfo.b) obj;
                KProperty<Object>[] kPropertyArr = BaseCloudSyncTipsContainer.e;
                Intrinsics.checkNotNullParameter(baseCloudSyncTipsContainer, "this$0");
                Intrinsics.checkNotNullParameter(bVar, "$this_apply");
                baseCloudSyncTipsContainer.e(true);
                Lazy<HandlerThread> lazy = a.f;
                Context context = baseCloudSyncTipsContainer.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                a.d.a(bVar, context);
                return;
            default:
                WatermarkCameraSection watermarkCameraSection = (WatermarkCameraSection) obj2;
                ImageView imageView = (ImageView) obj;
                int i2 = WatermarkCameraSection.a1;
                Intrinsics.checkNotNullParameter(watermarkCameraSection, "this$0");
                COUIToolTips cOUIToolTips = watermarkCameraSection.A;
                if (cOUIToolTips != null) {
                    cOUIToolTips.showWithDirection(view, 128);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    Configuration configuration = new Configuration(imageView.getContext().getResources().getConfiguration());
                    configuration.uiMode = (configuration.uiMode & -49) | 32;
                    Context createConfigurationContext = imageView.getContext().createConfigurationContext(configuration);
                    createConfigurationContext.setTheme(R$style.WatermarkCameraCOUITipsTheme);
                    COUIToolTips cOUIToolTips2 = new COUIToolTips(createConfigurationContext, 1);
                    cOUIToolTips2.setDismissOnTouchOutside(true);
                    COUIChip cOUIChip = watermarkCameraSection.s;
                    if (cOUIChip != null && cOUIChip.isChecked()) {
                        cOUIToolTips2.setContent(imageView.getResources().getString(R$string.picture3d_editor_personalise_not_support_watermark_hdr_60_frames_and_above));
                    }
                    COUIChip cOUIChip2 = watermarkCameraSection.r;
                    if (cOUIChip2 != null && cOUIChip2.isChecked()) {
                        if (bq4.d("is_region_cn", false, false)) {
                            cOUIToolTips2.setContent(imageView.getContext().getResources().getString(R$string.picture3d_editor_personalise_not_support_watermark));
                        } else {
                            cOUIToolTips2.setContent(imageView.getContext().getResources().getString(R$string.picture3d_editor_personalise_not_support_watermark_not_domestic));
                        }
                    }
                    cOUIToolTips2.showWithDirection(view, 128);
                    watermarkCameraSection.A = cOUIToolTips2;
                    return;
                }
                return;
        }
    }
}
