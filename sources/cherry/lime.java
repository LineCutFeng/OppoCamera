package cherry;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import com.oplus.interconnect.service.IInterConnIpcCallback;
import com.oplus.interconnect.service.IInterConnIpcInterface;
import kotlin.Unit;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FilenameUtils;
import watermelon.b;
import watermelon.cherry;

/* compiled from: ServiceConnectivityImpl.kt */
/* loaded from: classes.dex */
public final class lime implements grapefruit {
    public volatile IInterConnIpcInterface c;
    public long d;
    public volatile carambola b = carambola.f382cherry;
    public final Object e = new Object();
    public final b f = b.a.a("ServiceConnectivityImpl");
    public final a g = new a(this);

    /* compiled from: ServiceConnectivityImpl.kt */
    /* loaded from: classes.dex */
    public static final class a implements ServiceConnection {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ lime f380a;

        public a(lime lime) {
            this.f380a = lime;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Object obj;
            String str;
            lime lime = this.f380a;
            synchronized (lime.e) {
                try {
                    b bVar = lime.f;
                    StringBuilder sb = new StringBuilder("onServiceConnected, ");
                    if (componentName != null) {
                        str = componentName.getClassName();
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    String sb2 = sb.toString();
                    bVar.getClass();
                    bVar.a(sb2, cherry.carambola.f16404cherry);
                    lime.c = IInterConnIpcInterface.Stub.asInterface(iBinder);
                    lime.b = carambola.f381carambola;
                    obj = lime.e;
                } catch (RemoteException e) {
                    b bVar2 = lime.f;
                    bVar2.getClass();
                    bVar2.a("link to server death exception, message: " + e.getMessage(), cherry.carambola.grapefruit);
                    obj = lime.e;
                }
                obj.notifyAll();
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            String str;
            lime lime = this.f380a;
            synchronized (lime.e) {
                b bVar = lime.f;
                StringBuilder sb = new StringBuilder("onServiceDisconnected!, ");
                if (componentName != null) {
                    str = componentName.getClassName();
                } else {
                    str = null;
                }
                sb.append(str);
                String sb2 = sb.toString();
                bVar.getClass();
                bVar.a(sb2, cherry.carambola.f16404cherry);
                lime.c = null;
                lime.b = carambola.f382cherry;
                lime.e.notifyAll();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* compiled from: ServiceConnectivityImpl.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes.dex */
    public static final class carambola extends Enum<carambola> {

        /* renamed from: carambola  reason: collision with root package name */
        public static final carambola f381carambola;

        /* renamed from: cherry  reason: collision with root package name */
        public static final carambola f382cherry;
        public static final /* synthetic */ carambola[] grapefruit;

        /* renamed from: watermelon  reason: collision with root package name */
        public static final carambola f383watermelon;

        static {
            carambola carambola2 = new carambola(0, "CONNECTED");
            f381carambola = carambola2;
            carambola carambola3 = new carambola(1, "DISCONNECTED");
            f382cherry = carambola3;
            carambola carambola4 = new carambola(2, "CONNECTING");
            f383watermelon = carambola4;
            carambola[] carambolaArr = {carambola2, carambola3, carambola4};
            grapefruit = carambolaArr;
            EnumEntriesKt.enumEntries(carambolaArr);
        }

        public carambola(int i, String str) {
        }

        public static carambola valueOf(String str) {
            return (carambola) Enum.valueOf(carambola.class, str);
        }

        public static carambola[] values() {
            return (carambola[]) grapefruit.clone();
        }
    }

    /* compiled from: ServiceConnectivityImpl.kt */
    /* loaded from: classes.dex */
    public static final class cherry extends IInterConnIpcCallback.Stub {

        /* renamed from: carambola  reason: collision with root package name */
        public final Function3<String, byte[], Bundle, Boolean> f384carambola;

        public cherry(carambola carambola2) {
            this.f384carambola = carambola2;
        }

        @Override // com.oplus.interconnect.service.IInterConnIpcCallback
        public final boolean callback(String str, byte[] bArr, Bundle bundle) {
            Function3<String, byte[], Bundle, Boolean> function3 = this.f384carambola;
            if (str == null) {
                str = "";
            }
            if (bArr == null) {
                bArr = new byte[0];
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            return function3.invoke(str, bArr, bundle).booleanValue();
        }
    }

    public final void a(Context context) {
        b bVar = this.f;
        bVar.getClass();
        cherry.carambola carambola2 = cherry.carambola.f16403carambola;
        bVar.a("bind service if need", carambola2);
        carambola carambola3 = this.b;
        carambola carambola4 = carambola.f381carambola;
        if (carambola3 == carambola4) {
            b bVar2 = this.f;
            bVar2.getClass();
            bVar2.a("current service is running.", cherry.carambola.f16404cherry);
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        carambola carambola5 = this.b;
        carambola carambola6 = carambola.f383watermelon;
        if (carambola5 != carambola6 || Math.abs(currentTimeMillis - this.d) >= 2000) {
            synchronized (this.e) {
                if (!(this.b == carambola4 || this.b == carambola6)) {
                    b bVar3 = this.f;
                    bVar3.getClass();
                    bVar3.a("bind service in locked", carambola2);
                    this.d = System.currentTimeMillis();
                    this.b = carambola6;
                    Intent intent = new Intent();
                    intent.setClassName("com.heytap.accessory", "com.oplus.interconnect.service.InterconnectService");
                    if (!context.bindService(intent, this.g, 33)) {
                        b bVar4 = this.f;
                        bVar4.getClass();
                        bVar4.a("bind ptc failed.", cherry.carambola.f16405watermelon);
                    }
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                b bVar5 = this.f;
                bVar5.getClass();
                bVar5.a("current service is running or binding, connectState: " + this.b, cherry.carambola.f16404cherry);
                return;
            }
        }
        b bVar6 = this.f;
        bVar6.getClass();
        bVar6.a("current service is binding, time interval in 2s", cherry.carambola.f16404cherry);
    }

    public final IInterConnIpcInterface b(Context context) {
        if (this.c != null) {
            return this.c;
        }
        b bVar = this.f;
        bVar.getClass();
        bVar.a("getIpcInterfaceInternal, connectState -> " + this.b + FilenameUtils.EXTENSION_SEPARATOR, cherry.carambola.f16404cherry);
        a(context);
        if (!Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            synchronized (this.e) {
                int i = 0;
                while (true) {
                    carambola carambola2 = this.b;
                    carambola carambola3 = carambola.f383watermelon;
                    if (carambola2 != carambola3 || i > 2) {
                        break;
                    }
                    this.e.wait(2000);
                    b bVar2 = this.f;
                    bVar2.getClass();
                    bVar2.a("wait finished, connectState=" + this.b + ", retryTimes=" + i, cherry.carambola.f16403carambola);
                    if (this.b == carambola3) {
                        i++;
                        this.b = carambola.f382cherry;
                        a(context);
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
            return this.c;
        }
        b bVar3 = this.f;
        bVar3.getClass();
        bVar3.a("can not bind and wait in main thread!", cherry.carambola.f16405watermelon);
        return this.c;
    }

    public final void c(Context context) {
        carambola carambola2 = this.b;
        carambola carambola3 = carambola.f382cherry;
        if (carambola2 == carambola3) {
            b bVar = this.f;
            bVar.getClass();
            bVar.a("unbindService: service has unbound", cherry.carambola.f16403carambola);
            return;
        }
        synchronized (this.e) {
            if (this.b == carambola3) {
                b bVar2 = this.f;
                bVar2.getClass();
                bVar2.a("unbindService: service has unbound", cherry.carambola.f16403carambola);
                return;
            }
            b bVar3 = this.f;
            bVar3.getClass();
            bVar3.a("unbindService", cherry.carambola.f16404cherry);
            this.b = carambola3;
            this.c = null;
            try {
                context.unbindService(this.g);
            } catch (Exception e) {
                b bVar4 = this.f;
                bVar4.getClass();
                bVar4.a("link to server death exception, message: " + e.getMessage(), cherry.carambola.grapefruit);
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
