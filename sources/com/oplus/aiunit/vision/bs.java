package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;

/* compiled from: AcRsaUtils.java */
/* loaded from: classes6.dex */
public final class bs {

    /* renamed from: a  reason: collision with root package name */
    public static volatile String f2489a = "30819f300d06092a864886f70d010101050003818d0030818902818100e98125b956467aff1be1fb03177b3acea2435d8aea6ebee323e11549cb8e1bc960eea65e07dfbcfdd3b036e9155d17331ec8b510078aec0c869777108e0e5963596fbf2bdeae17932c0ed385501c3b56539c9488dc613bff603404ba5f09a17a0ebb2d587f76f9b1b4e94ee553725f7bb40b8b27c3e819ed8aecddc1d5e510a90203010001";
    public static volatile boolean b = false;

    public static synchronized String a(Context context) {
        synchronized (bs.class) {
            if (b) {
                s58.E("AcIntercept.Rsa", "getNetRequestRsaPublicKey from memory:" + Thread.currentThread());
                return f2489a;
            }
            String string = sr.a(context).f10043a.getString("key_rsa_pubkey", "");
            if (!TextUtils.isEmpty(string)) {
                s58.E("AcIntercept.Rsa", "refresh rsa public key:" + Thread.currentThread());
                f2489a = string;
            }
            b = true;
            s58.E("AcIntercept.Rsa", "getNetRequestRsaPublicKey at last  " + Thread.currentThread());
            return f2489a;
        }
    }
}
