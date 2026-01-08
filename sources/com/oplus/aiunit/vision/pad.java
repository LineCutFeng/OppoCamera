package com.oplus.aiunit.vision;

import android.content.Context;
import android.hardware.usb.UsbDevice;
import android.icu.text.DateFormat;
import android.mtp.MtpDevice;
import android.mtp.MtpObjectInfo;
import android.net.Uri;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.lad;
import com.oplus.aiunit.vision.uam;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.Date;

/* compiled from: MtpItem.java */
/* loaded from: classes8.dex */
public final class pad extends qlc {
    public static Uri f0;
    public final int V;
    public final lad W;
    public volatile boolean X;
    public MtpObjectInfo Y;
    public long Z;
    public int a0;
    public int b0;
    public int c0;
    public int d0;
    public String e0;

    public pad(fue fue, int i, lad lad) {
        super(MediaObject.k());
        this.V = i;
        this.W = lad;
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int G() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final String H() {
        return "image/jpeg";
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int R() {
        return this.b0;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final boolean S() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final boolean W() {
        if (this.Y != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final Uri e() {
        fue fue = this.b;
        if (f0 == null) {
            f0 = Uri.parse("content://content://com.oplus.gallery.database.provider.gallery.provider");
        }
        Uri build = f0.buildUpon().appendEncodedPath(fue.toString().substring(1)).build();
        kg8.I("MtpItem", "getUriFor, uri: " + build);
        return build;
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final vjc f(Context context) {
        String str;
        context.getApplicationContext();
        vjc vjc = new vjc();
        vjc.b(1, this.e0);
        Date date = new Date(this.Z);
        uam.k kVar = uam.f10726a;
        String format = DateFormat.getDateInstance(3).format(date);
        if (android.text.format.DateFormat.is24HourFormat(context)) {
            str = "Hms";
        } else {
            str = "hms";
        }
        String format2 = DateFormat.getInstanceForSkeleton(str).format(date);
        vjc.b(3, format + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + format2);
        vjc.b(10, this.b0 + " * " + this.c0);
        vjc.b(12, Long.valueOf((long) this.d0));
        return vjc;
    }

    @WorkerThread
    public final byte[] g0() {
        kad c = this.W.c();
        String deviceName = UsbDevice.getDeviceName(this.V);
        int i = this.a0;
        int i2 = this.d0;
        MtpDevice b = c.b(deviceName);
        if (b == null) {
            return null;
        }
        return b.getObject(i, i2);
    }

    @Override // com.oplus.aiunit.vision.qlc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return 2112;
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    @WorkerThread
    public final boolean j(MediaObject.ImportPosition importPosition) {
        boolean z;
        boolean z2 = true;
        this.X = true;
        lad lad = this.W;
        String deviceName = UsbDevice.getDeviceName(this.V);
        MtpObjectInfo mtpObjectInfo = this.Y;
        lad.getClass();
        if (OplusEnvironment.k((long) mtpObjectInfo.getCompressedSize())) {
            tt7 tt7 = new tt7(OplusEnvironment.h().b, oj5.f.f8082a);
            pv7.r(tt7);
            String f = new tt7(tt7.b, mtpObjectInfo.getName()).f();
            int objectHandle = mtpObjectInfo.getObjectHandle();
            MtpDevice b = lad.c().b(deviceName);
            if (b == null) {
                z = false;
            } else {
                z = b.importFile(objectHandle, f);
            }
            if (z) {
                lad.b bVar = lad.f6682a;
                synchronized (bVar.d) {
                    if (bVar.c) {
                        bVar.b.scanFile(f, null);
                    } else {
                        bVar.f6684a.add(f);
                        bVar.b.connect();
                    }
                    int i = lad.a.f6683a[importPosition.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            bVar.e = false;
                            try {
                                bVar.d.wait(100);
                            } catch (InterruptedException unused) {
                                kg8.e("MtpContext", "scanPath ONLY_ONE, InterruptedException!", null);
                            }
                        } else if (i == 3 && !bVar.e) {
                            try {
                                bVar.d.wait(100);
                            } catch (InterruptedException unused2) {
                                kg8.e("MtpContext", "scanPath END, InterruptedException!", null);
                            }
                        }
                    }
                    bVar.e = false;
                }
                this.X = false;
                return z2;
            }
        } else {
            kg8.K("MtpContext", "No space to import " + mtpObjectInfo.getName() + " whose size = " + mtpObjectInfo.getCompressedSize(), null);
        }
        z2 = false;
        this.X = false;
        return z2;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final long q() {
        return this.Z;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final long x() {
        return (long) this.d0;
    }

    @Override // com.oplus.aiunit.vision.qlc
    public final int y() {
        return this.c0;
    }
}
