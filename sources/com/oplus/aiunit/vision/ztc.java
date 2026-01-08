package com.oplus.aiunit.vision;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Handler;
import com.oplus.gallery.videoeditorpage.memories.base.VideoBaseActivity;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class ztc implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13132a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ztc(Object obj, int i) {
        this.f13132a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f13132a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                muc muc = (muc) obj;
                muc.getClass();
                if (e8k.g()) {
                    kg8.K("MemoriesManager", "createProgressDialog.onClick() isFastDoubleClick", null);
                    return;
                } else if ((dialogInterface instanceof Dialog) && ((Dialog) dialogInterface).isShowing()) {
                    zr2.e(new StringBuilder("createProgressDialog onClick cancel, mVideoFileName = "), muc.g, "MemoriesManager", null);
                    Handler handler = muc.j;
                    if (handler == null) {
                        kg8.I("MemoriesManager", "onCanceExportVideo sWorker = null");
                    } else {
                        handler.post(new buc(muc, false));
                    }
                    mu8 mu8 = muc.f7337a;
                    if (mu8 != null) {
                        mu8.M3();
                        return;
                    }
                    return;
                } else {
                    return;
                }
            default:
                VideoBaseActivity.this.finish();
                return;
        }
    }
}
