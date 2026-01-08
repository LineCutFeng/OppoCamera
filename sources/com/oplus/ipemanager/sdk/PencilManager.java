package com.oplus.ipemanager.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.aiunit.vision.zr2;
import com.oplus.ipemanager.sdk.ISDKAidlCallback;
import com.oplus.ipemanager.sdk.ISdkAidlInterface;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class PencilManager {
    public static final PencilManager h = new PencilManager();

    /* renamed from: a  reason: collision with root package name */
    public d f15930a;
    public ISdkAidlInterface b;
    public Context d;
    public final a c = new a();
    public boolean e = false;
    public final b f = new b();
    public final ISDKAidlCallback g = new ISDKAidlCallback.Stub() { // from class: com.oplus.ipemanager.sdk.PencilManager.3
        @Override // com.oplus.ipemanager.sdk.ISDKAidlCallback
        public void onConnectionChanged(int i) {
            zr2.c("onConnectionChanged  state = ", i, "PencilManager");
            d dVar = PencilManager.this.f15930a;
            if (dVar != null) {
                dVar.onConnectionChanged(i);
            }
        }

        @Override // com.oplus.ipemanager.sdk.ISDKAidlCallback
        public void onDemoModeEnableChange(boolean z) {
            Log.d("PencilManager", "onDemoModeEnableChange, enable = " + z);
            d dVar = PencilManager.this.f15930a;
            if (dVar != null) {
                dVar.a();
            }
        }

        @Override // com.oplus.ipemanager.sdk.ISDKAidlCallback
        public void onFunctionFeedbackStateChange(boolean z) {
            Log.d("PencilManager", "onFunctionFeedbackStateChange, enable = " + z);
            d dVar = PencilManager.this.f15930a;
            if (dVar != null) {
                dVar.onFunctionFeedbackStateChange(z);
            }
        }

        @Override // com.oplus.ipemanager.sdk.ISDKAidlCallback
        public void onVibrationSwitchStateChange(boolean z) {
            Log.d("PencilManager", "onVibrationSwitchStateChange  isOpen = " + z);
            d dVar = PencilManager.this.f15930a;
            if (dVar != null) {
                dVar.onVibrationSwitchStateChange(z);
            }
        }
    };

    /* loaded from: classes11.dex */
    public class a implements IBinder.DeathRecipient {
        public a() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            Log.e("PencilManager", "ISdkAidlInterface dead!!!");
            PencilManager.this.b = null;
        }
    }

    /* loaded from: classes11.dex */
    public class b implements ServiceConnection {
        public b() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.d("PencilManager", "onServiceConnected");
            PencilManager pencilManager = PencilManager.this;
            pencilManager.e = true;
            ISdkAidlInterface asInterface = ISdkAidlInterface.Stub.asInterface(iBinder);
            pencilManager.b = asInterface;
            try {
                asInterface.asBinder().linkToDeath(pencilManager.c, 0);
                pencilManager.b.setISdkAidlCallback(pencilManager.g);
            } catch (RemoteException e) {
                Log.e("PencilManager", "onServiceConnected, setISdkAidlCallback error = " + e);
            }
            d dVar = pencilManager.f15930a;
            if (dVar != null) {
                dVar.onInitSuccess();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Log.e("PencilManager", "onServiceDisconnected");
            PencilManager pencilManager = PencilManager.this;
            pencilManager.e = false;
            pencilManager.b = null;
            d dVar = pencilManager.f15930a;
            if (dVar != null) {
                dVar.onReleased();
            }
        }
    }

    /* loaded from: classes11.dex */
    public static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15933a;

        static {
            int[] iArr = new int[Vibration.values().length];
            f15933a = iArr;
            try {
                iArr[Vibration.PENCIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15933a[Vibration.ERASER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15933a[Vibration.BALLPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15933a[Vibration.PEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15933a[Vibration.FUNCTION_VIBRATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: classes11.dex */
    public interface d {
        void a();

        void onConnectionChanged(int i);

        void onFunctionFeedbackStateChange(boolean z);

        void onInitSuccess();

        void onReleased();

        void onVibrationSwitchStateChange(boolean z);
    }

    public final List<IpeFeature> a() {
        ISdkAidlInterface iSdkAidlInterface = this.b;
        if (iSdkAidlInterface == null) {
            Log.e("PencilManager", "getSupportFeatures error, interface is null");
            return new ArrayList();
        }
        try {
            return iSdkAidlInterface.getSupportFeatures();
        } catch (RemoteException e) {
            Log.e("PencilManager", "getSupportFeatures error = " + e);
            return null;
        }
    }

    public final void b(Vibration vibration) {
        Log.d("PencilManager", "setVibrationType " + vibration);
        if (this.b != null) {
            try {
                int i = c.f15933a[vibration.ordinal()];
                if (i == 1) {
                    this.b.setVibrationType(0);
                } else if (i == 2) {
                    this.b.setVibrationType(1);
                } else if (i == 3) {
                    this.b.setVibrationType(2);
                } else if (i == 4) {
                    this.b.setVibrationType(3);
                }
            } catch (RemoteException e) {
                while (true) {
                    Log.e("PencilManager", "setVibrationType, error = " + e);
                    return;
                }
            }
        }
    }
}
