package com.oplus.aiunit.vision;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.net.Uri;
import com.customer.feedback.sdk.util.LogUtil;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudBizError;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSwitchState;
import com.heytap.cloudkit.libsync.cloudswitch.report.CloudSwitchReportManager;
import com.oplus.cloudkitlib.metadata.b;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import com.oplus.tbl.exoplayer2.decoder.DecoderCounters;
import com.oplus.tbl.exoplayer2.video.VideoRendererEventListener;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class xr3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12235a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xr3(int i, Object obj, Object obj2) {
        this.f12235a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f12235a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((CloudSwitchReportManager) obj2).lambda$report$0((CloudSwitchState) obj);
                return;
            case 1:
                b bVar = (b) obj2;
                jnl jnl = (jnl) obj;
                Intrinsics.checkNotNullParameter(bVar, "$metaDataListener");
                Intrinsics.checkNotNullParameter(jnl, "$syncLock");
                kg8.e("CloudDebugUtil", "recoveryMetaData debug on RECOVERY_REQUEST_TOO_FREQUENT", null);
                CloudKitError cloudKitError = new CloudKitError(-1, "debug error", CloudBizError.FAIL);
                cloudKitError.setSubServerErrorCode(CloudHttpStatusCode.BizFocusServerCode.HTTP_REQUEST_TOO_FREQUENT);
                bVar.e(cloudKitError);
                jnl.a(new lnl(cloudKitError));
                return;
            case 2:
                k6f k6f = (k6f) obj2;
                PhotoPlaybackSection photoPlaybackSection = (PhotoPlaybackSection) obj;
                int i2 = PhotoPlaybackSection.B;
                Intrinsics.checkNotNullParameter(k6f, "$animation");
                Intrinsics.checkNotNullParameter(photoPlaybackSection, "this$0");
                k6f.h(k6f, 0.0f, 0.3f, new eqg(photoPlaybackSection), new fqg(photoPlaybackSection), new gqg(photoPlaybackSection), 0.0f, 32);
                return;
            case 3:
                Bitmap bitmap = (Bitmap) obj2;
                pg pgVar = (pg) obj;
                Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
                Intrinsics.checkNotNullParameter(pgVar, "this$0");
                ColorSpace[] colorSpaceArr = {bitmap.getColorSpace()};
                Bitmap.Config[] configArr = {a42.f(bitmap)};
                r52 r52 = new r52(bitmap, true);
                r52.load();
                r52.i();
                s96.g(pgVar, new jxa(Integer.valueOf(r52.getTextureId()), null, new int[]{bitmap.getWidth()}, new int[]{bitmap.getHeight()}, colorSpaceArr, configArr, null, false, 450), null, false, null, 10);
                return;
            case 4:
                ((VideoRendererEventListener.EventDispatcher) obj2).lambda$enabled$0((DecoderCounters) obj);
                return;
            default:
                veo veo = (veo) obj2;
                String str = (String) obj;
                veo.getClass();
                try {
                    Uri parse = Uri.parse("tel:" + str);
                    Intent intent = new Intent("android.intent.action.DIAL");
                    intent.addFlags(268435456);
                    intent.addCategory("android.intent.category.DEFAULT");
                    intent.setData(parse);
                    veo.f11214a.startActivity(intent);
                    return;
                } catch (Exception e) {
                    LogUtil.e("HeaderInterface", "callDialer error: " + e.getMessage());
                    return;
                }
        }
    }
}
