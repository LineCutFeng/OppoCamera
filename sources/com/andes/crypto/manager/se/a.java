package com.andes.crypto.manager.se;

import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.ServiceSpecificException;
import android.util.Log;
import com.andes.crypto.manager.se.ISecureElement;
import com.oplus.aiunit.vision.n8j;

/* compiled from: OplusSEManager.java */
/* loaded from: classes.dex */
public final class a implements IBinder.DeathRecipient {

    /* renamed from: a  reason: collision with root package name */
    public ISecureElement f477a;

    public final n8j a(byte[] bArr, byte[] bArr2) {
        ISecureElement c = c();
        if (c == null) {
            return new n8j(-10001);
        }
        try {
            return new n8j(c.symmetric_crypto(bArr, bArr2, 23612, 2));
        } catch (RemoteException e) {
            Log.e("SECryptoManager", "decrypt: ", e);
            return new n8j(-1);
        } catch (ServiceSpecificException e2) {
            Log.e("SECryptoManager", "decrypt: ", e2);
            return new n8j(e2.errorCode);
        } catch (Throwable th) {
            Log.e("SECryptoManager", "decrypt: ", th);
            return new n8j(-1);
        }
    }

    public final n8j b(byte[] bArr, byte[] bArr2) {
        ISecureElement c = c();
        if (c == null) {
            return new n8j(-10001);
        }
        try {
            return new n8j(c.symmetric_crypto(bArr, bArr2, 23612, 1));
        } catch (RemoteException e) {
            Log.e("SECryptoManager", "encrypt: ", e);
            return new n8j(-1);
        } catch (ServiceSpecificException e2) {
            Log.e("SECryptoManager", "encrypt: ", e2);
            return new n8j(e2.errorCode);
        } catch (Throwable th) {
            Log.e("SECryptoManager", "encrypt: ", th);
            return new n8j(-1);
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.f477a = null;
    }

    public final ISecureElement c() {
        ISecureElement iSecureElement = this.f477a;
        if (iSecureElement != null) {
            return iSecureElement;
        }
        IBinder service = ServiceManager.getService("vendor.oplus.hardware.secure_element.ISecureElement/default");
        if (service == null) {
            Log.w("SECryptoManager", "OplusSEManager: getService return null");
            this.f477a = null;
        } else {
            this.f477a = ISecureElement.Stub.asInterface(service);
        }
        if (service != null) {
            try {
                service.linkToDeath(this, 0);
            } catch (RemoteException unused) {
            }
        }
        return this.f477a;
    }

    public final int d() {
        ISecureElement c = c();
        if (c == null) {
            Log.e("SECryptoManager", "isSEBroken: secure Element is null");
            return -10001;
        }
        try {
            return c.is_se_broken();
        } catch (RemoteException e) {
            Log.e("SECryptoManager", "isSEBroken: ", e);
            return -1;
        } catch (ServiceSpecificException e2) {
            Log.e("SECryptoManager", "isSEBroken: ", e2);
            return e2.errorCode;
        } catch (Throwable th) {
            Log.e("SECryptoManager", "isSEBroken: ", th);
            return -1;
        }
    }
}
