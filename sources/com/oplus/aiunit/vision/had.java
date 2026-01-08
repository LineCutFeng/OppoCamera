package com.oplus.aiunit.vision;

import android.content.Context;
import android.hardware.usb.UsbDevice;
import android.mtp.MtpDevice;
import android.mtp.MtpDeviceInfo;
import android.os.Handler;
import com.oplus.aiunit.vision.r0m;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.framework.datatmp.R$string;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* compiled from: MtpAlbumSet.java */
/* loaded from: classes8.dex */
public final class had extends uhc implements vd8<List<wmc>>, qs4 {
    public final lad r;
    public final String s;
    public Deferred<List<wmc>> u;
    public List<wmc> w;
    public boolean x;
    public List<wmc> v = new ArrayList();
    public final Handler t = new Handler(this.c.getMainLooper());

    /* compiled from: MtpAlbumSet.java */
    /* loaded from: classes8.dex */
    public class a implements r0m.b<List<wmc>> {
        public a() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final List<wmc> a(r0m.c cVar) {
            ArrayList arrayList;
            String str;
            ArrayList arrayList2 = new ArrayList();
            kad c = had.this.r.c();
            synchronized (c.c) {
                for (UsbDevice usbDevice : c.f6247a.getDeviceList().values()) {
                    if (c.c.get(usbDevice.getDeviceName()) == null) {
                        c.c(usbDevice);
                    }
                }
                arrayList = new ArrayList(c.c.values());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                MtpDevice mtpDevice = (MtpDevice) it.next();
                int deviceId = mtpDevice.getDeviceId();
                gad gad = (gad) j45.g(u1l.b.c(deviceId));
                if (gad != null) {
                    gad.Y(had.this);
                    if (gad.C == null) {
                        gad.B = UsbDevice.getDeviceName(deviceId);
                        MtpDeviceInfo deviceInfo = mtpDevice.getDeviceInfo();
                        if (deviceInfo == null) {
                            str = "";
                        } else {
                            str = fq.a(deviceInfo.getManufacturer().trim(), SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, deviceInfo.getModel().trim());
                        }
                        gad.C = str;
                    }
                    arrayList2.add(gad);
                }
            }
            Collections.sort(arrayList2, MediaSetUtils.f13575a);
            return arrayList2;
        }
    }

    public had(fue fue, Context context, lad lad) {
        super(MediaObject.k());
        this.c = context;
        this.r = lad;
        this.s = context.getResources().getString(R$string.model_set_label_mtp_devices);
        fue.j(this);
        this.b = fue;
        this.o = new u93(this, lad.f);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final wmc N(int i) {
        if (i < this.v.size()) {
            return this.v.get(i);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<wmc> O(int i, int i2) {
        int i3;
        int size = this.v.size();
        if (i >= 0 && i2 >= 1 && (i3 = i + i2) <= size) {
            return new ArrayList(this.v.subList(i, i3));
        }
        kg8.I("MtpDeviceSet", "getSubMediaSet exception, start:" + i + "count:" + i2);
        return null;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int P() {
        return this.v.size();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "MtpDeviceSet";
    }

    @Override // com.oplus.aiunit.vision.uhc, com.oplus.aiunit.vision.wmc
    public final synchronized long a0() {
        if (S()) {
            Deferred<List<wmc>> deferred = this.u;
            if (deferred != null) {
                deferred.cancel((CancellationException) null);
            }
            this.x = true;
            this.u = ew4.a(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new a(), this);
        }
        List<wmc> list = this.w;
        if (list != null) {
            this.v = list;
            this.w = null;
            for (wmc wmc : list) {
                wmc.a0();
            }
            this.f13572a = MediaObject.k();
        } else if (!this.x) {
            long j = this.f13572a;
            for (wmc wmc2 : this.v) {
                j = Math.max(wmc2.a0(), j);
            }
            if (j > this.f13572a) {
                this.f13572a = MediaObject.k();
            }
        }
        return this.f13572a;
    }

    @Override // com.oplus.aiunit.vision.vd8
    public final synchronized void c(qd8<List<wmc>> qd8) {
        if (qd8.b() != this.u) {
            kg8.n("MtpDeviceSet", "onFutureDone ! mLoadTask=" + this.u + " future.getJob()=" + qd8.b());
            return;
        }
        List<wmc> list = qd8.get();
        this.w = list;
        this.x = false;
        if (list == null) {
            this.w = new ArrayList();
        }
        this.t.post(new to4(this, 2));
    }
}
