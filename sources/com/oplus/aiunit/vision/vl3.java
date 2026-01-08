package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.cloudkit.libsync.metadata.CloudMetaDataSyncMgr;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.core.callback.ConnectionCallback;
import com.oplus.aiunit.core.service.ServiceManager;
import com.oplus.aiunit.vision.gxc;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.framework.abilities.scan.manager.GalleryScanSyncTaskManager;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.AutoEndMarqueeTextView;
import com.oplus.gallery.photoeditor.CancelScanReceiver;
import com.oplus.gallery.photoeditor.editingvvm.aihd.ui.AihdGuidePagerAdapter;
import com.oplus.gallery.timelinepage.slotcarouse.SlotCarouselView;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class vl3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11313a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vl3(Object obj, int i) {
        this.f11313a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11313a;
        Object obj = this.b;
        switch (i) {
            case 0:
                CloudMetaDataSyncMgr.D((CloudDataType) obj);
                return;
            case 1:
                ServiceManager.init$lambda$2((ConnectionCallback) obj);
                return;
            case 2:
                ezi ezi = (ezi) obj;
                Intrinsics.checkNotNullParameter(ezi, "this$0");
                int i2 = ezi.j;
                if (i2 == 1) {
                    gxc.m(ezi, "result_success", MapsKt.mapOf(new Pair("result", Integer.valueOf(i2))), new gxc.c("success", null), false, 8);
                    return;
                } else {
                    gxc.m(ezi, "result_error_no_data", MapsKt.mapOf(new Pair("result", Integer.valueOf(i2))), new gxc.c("failed_unknown", null), false, 8);
                    return;
                }
            case 3:
                GalleryScanSyncTaskManager.a((GalleryScanSyncTaskManager) obj);
                return;
            case 4:
                AutoEndMarqueeTextView autoEndMarqueeTextView = (AutoEndMarqueeTextView) obj;
                int i3 = AutoEndMarqueeTextView.f;
                Intrinsics.checkNotNullParameter(autoEndMarqueeTextView, "this$0");
                autoEndMarqueeTextView.b++;
                t9c t9c = autoEndMarqueeTextView.f14382a;
                if (t9c != null) {
                    t9c.a();
                }
                if (autoEndMarqueeTextView.b < autoEndMarqueeTextView.c) {
                    float a2 = autoEndMarqueeTextView.a() + ((float) 1200);
                    vl3 vl3 = autoEndMarqueeTextView.e;
                    autoEndMarqueeTextView.removeCallbacks(vl3);
                    autoEndMarqueeTextView.postDelayed(vl3, (long) a2);
                    return;
                }
                t9c t9c2 = autoEndMarqueeTextView.f14382a;
                if (t9c2 != null) {
                    t9c2.b();
                }
                autoEndMarqueeTextView.setEllipsize(TextUtils.TruncateAt.END);
                return;
            case 5:
                Context context = (Context) obj;
                int i4 = CancelScanReceiver.f14679a;
                Intrinsics.checkNotNullParameter(context, "$context");
                cmd.a(context, 1001, "scan_notification_tag");
                Unit unit = Unit.INSTANCE;
                kg8.b("CancelScanReceiver", 3, "[cancelAiBestTakeScanNotification] NotificationHelper.cancelNotification");
                return;
            case 6:
                int i5 = AihdGuidePagerAdapter.ViewHolder.c;
                ((EffectiveAnimationView) obj).playAnimation();
                return;
            default:
                SlotCarouselView.a((SlotCarouselView) obj);
                return;
        }
    }
}
