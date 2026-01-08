package com.oplus.aiunit.vision;

import java.security.Key;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.GCMParameterSpec;

/* compiled from: ReeKeystoreUtil.java */
/* loaded from: classes.dex */
public final class smi {
    public static final /* synthetic */ int c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f9993a = new HashMap();
    public int b = 0;

    /* compiled from: ReeKeystoreUtil.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            smi.this.a();
        }
    }

    /* compiled from: ReeKeystoreUtil.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final smi f9995a = new smi();
    }

    public smi() {
        a();
        Executors.newSingleThreadScheduledExecutor().scheduleAtFixedRate(new a(), 6, 6, TimeUnit.HOURS);
    }

    public final synchronized void a() {
        try {
            KeyGenerator instance = KeyGenerator.getInstance("AES");
            instance.init(256);
            this.f9993a.put(Integer.valueOf(this.b % 4), instance.generateKey());
            this.b++;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final byte[] b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length <= 13) {
            xzb.a("smi", "decrypt", "input length is" + bArr.length);
            return null;
        }
        try {
            Key key = (Key) this.f9993a.get(Integer.valueOf(bArr[0]));
            if (key == null) {
                xzb.a("smi", "decrypt", "mk is null");
                return null;
            }
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 1, 13);
            byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 13, bArr.length);
            Cipher instance = Cipher.getInstance("AES/GCM/NoPadding");
            instance.init(2, key, new GCMParameterSpec(128, copyOfRange));
            return instance.doFinal(copyOfRange2);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
