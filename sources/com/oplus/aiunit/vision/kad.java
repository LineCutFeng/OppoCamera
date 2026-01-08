package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.mtp.MtpDevice;
import androidx.annotation.WorkerThread;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: MtpClient.java */
/* loaded from: classes8.dex */
public final class kad {

    /* renamed from: a  reason: collision with root package name */
    public final UsbManager f6247a;
    public final PendingIntent f;
    public final ArrayList<b> b = new ArrayList<>();
    public final HashMap<String, MtpDevice> c = new HashMap<>();
    public final ArrayList<String> d = new ArrayList<>();
    public final ArrayList<String> e = new ArrayList<>();
    public final a g = new a();

    /* compiled from: MtpClient.java */
    /* loaded from: classes8.dex */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            MtpDevice mtpDevice;
            String action = intent.getAction();
            UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra("device");
            if (usbDevice == null || action == null) {
                kg8.n("MtpClient", "onReceive() usbDevice is null");
                return;
            }
            String deviceName = usbDevice.getDeviceName();
            synchronized (kad.this.c) {
                mtpDevice = kad.this.c.get(deviceName);
            }
            char c = 65535;
            switch (action.hashCode()) {
                case -2114103349:
                    if (action.equals("android.hardware.usb.action.USB_DEVICE_ATTACHED")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1608292967:
                    if (action.equals("android.hardware.usb.action.USB_DEVICE_DETACHED")) {
                        c = 1;
                        break;
                    }
                    break;
                case 214857284:
                    if (action.equals("android.mtp.MtpClient.action.USB_PERMISSION")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    kad.a(kad.this, mtpDevice, usbDevice);
                    return;
                case 1:
                    if (mtpDevice != null) {
                        synchronized (kad.this.c) {
                            kad.this.c.remove(deviceName);
                            kad.this.d.remove(deviceName);
                            kad.this.e.remove(deviceName);
                        }
                        synchronized (kad.this.b) {
                            Iterator<b> it = kad.this.b.iterator();
                            while (it.hasNext()) {
                                it.next().b();
                            }
                        }
                        return;
                    }
                    return;
                case 2:
                    kad.this.d.remove(deviceName);
                    if (intent.getBooleanExtra("permission", false)) {
                        kad.a(kad.this, mtpDevice, usbDevice);
                        return;
                    } else {
                        kad.this.e.add(deviceName);
                        return;
                    }
                default:
                    return;
            }
        }
    }

    /* compiled from: MtpClient.java */
    /* loaded from: classes8.dex */
    public interface b {
        void a();

        void b();
    }

    @SuppressLint({"InlinedApi"})
    public kad(Context context) {
        this.f6247a = (UsbManager) context.getSystemService("usb");
        Intent intent = new Intent("android.mtp.MtpClient.action.USB_PERMISSION");
        intent.setPackage(zt4.f13129a.getPackageName());
        this.f = PendingIntent.getBroadcast(context, 0, intent, CastModeFlagInfo.MODE_SINGLE_APP_CAST);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
        intentFilter.addAction("android.mtp.MtpClient.action.USB_PERMISSION");
        BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2(context, intentFilter) { // from class: com.oplus.aiunit.vision.iad
            public final /* synthetic */ Context b;
            public final /* synthetic */ IntentFilter c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CoroutineScope coroutineScope = (CoroutineScope) obj;
                Continuation continuation = (Continuation) obj2;
                kad kad = kad.this;
                kad.getClass();
                nf2.f7573a.getClass();
                nf2.e(this.b, kad.g, this.c);
                return null;
            }
        });
    }

    public static void a(kad kad, MtpDevice mtpDevice, UsbDevice usbDevice) {
        if (mtpDevice != null) {
            synchronized (kad.b) {
                Iterator<b> it = kad.b.iterator();
                while (it.hasNext()) {
                    it.next().a();
                }
            }
            return;
        }
        kad.getClass();
        BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new yl9(1, kad, usbDevice));
    }

    public final MtpDevice b(String str) {
        MtpDevice mtpDevice;
        synchronized (this.c) {
            mtpDevice = this.c.get(str);
        }
        return mtpDevice;
    }

    @WorkerThread
    public final MtpDevice c(UsbDevice usbDevice) {
        String deviceName = usbDevice.getDeviceName();
        int interfaceCount = usbDevice.getInterfaceCount();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= interfaceCount) {
                break;
            }
            UsbInterface usbInterface = usbDevice.getInterface(i);
            if (usbInterface.getInterfaceClass() == 6 && usbInterface.getInterfaceSubclass() == 1 && usbInterface.getInterfaceProtocol() == 1) {
                z = true;
                break;
            }
            i++;
        }
        if (!z) {
            return null;
        }
        ArrayList<String> arrayList = this.e;
        if (arrayList.contains(deviceName)) {
            return null;
        }
        ArrayList<String> arrayList2 = this.d;
        if (arrayList2.contains(deviceName)) {
            return null;
        }
        UsbManager usbManager = this.f6247a;
        if (!usbManager.hasPermission(usbDevice)) {
            usbManager.requestPermission(usbDevice, this.f);
            arrayList2.add(deviceName);
            return null;
        }
        UsbDeviceConnection openDevice = usbManager.openDevice(usbDevice);
        if (openDevice != null) {
            MtpDevice mtpDevice = new MtpDevice(usbDevice);
            if (mtpDevice.open(openDevice)) {
                this.c.put(usbDevice.getDeviceName(), mtpDevice);
                return mtpDevice;
            }
            arrayList.add(deviceName);
            return null;
        }
        arrayList.add(deviceName);
        return null;
    }
}
