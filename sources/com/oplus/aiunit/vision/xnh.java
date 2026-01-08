package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.os.IBinder;
import com.oplus.gallery.collagepage.ui.AbsPermissionActivity;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.stdmpp.pixelatesdk.cmm.CmmHelper;
import com.oplus.stdmpp.pixelatesdk.util.LogUtil;
import com.oplus.stdmpp.pixelateservice.IPixelate;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class xnh implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12201a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xnh(int i, Object obj, Object obj2) {
        this.f12201a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12201a) {
            case 0:
                PhotoPager photoPager = (PhotoPager) this.b;
                ynh ynh = (ynh) this.c;
                Intrinsics.checkNotNullParameter(photoPager, "$it");
                Intrinsics.checkNotNullParameter(ynh, "this$0");
                photoPager.post(new zb2(1, ynh, photoPager));
                return;
            case 1:
                AbsPermissionActivity.a aVar = (AbsPermissionActivity.a) this.b;
                DialogInterface dialogInterface = (DialogInterface) this.c;
                if (dialogInterface != null) {
                    aVar.getClass();
                    dialogInterface.dismiss();
                }
                AbsPermissionActivity.this.finish();
                return;
            case 2:
                c4e.a((r52) this.b, (r52) this.c);
                return;
            default:
                CmmHelper.b bVar = (CmmHelper.b) this.b;
                IBinder iBinder = (IBinder) this.c;
                synchronized (CmmHelper.this.lock) {
                    LogUtil.i("CmmHelper", "onServiceConnected() start 2");
                    CmmHelper.this.mRemoteService = IPixelate.Stub.asInterface(iBinder);
                    CmmHelper.this.lock.notifyAll();
                }
                return;
        }
    }
}
