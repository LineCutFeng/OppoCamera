package com.oplus.aiunit.vision;

import android.os.Handler;
import androidx.annotation.NonNull;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.entity.NegotiationAlgorithmEnum;
import com.allawn.cryptography.exception.BizDataNotFoundException;
import com.allawn.cryptography.exception.InvalidAlgorithmException;
import com.allawn.cryptography.exception.SceneNotFoundException;
import com.allawn.cryptography.exception.SessionExpiredException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* compiled from: Session.java */
/* loaded from: classes.dex */
public final class mzj {

    /* renamed from: a  reason: collision with root package name */
    public final a05 f7391a;
    public String c;
    public Handler f;
    public lzj g;
    public boolean h;
    public final int j;
    public final Object k = new Object();
    public final s0k d = new s0k();
    public final HashMap e = new HashMap();
    public final HashMap i = new HashMap();
    public final HashMap b = new HashMap();

    /* compiled from: Session.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7392a;

        static {
            int[] iArr = new int[NegotiationAlgorithmEnum.values().length];
            f7392a = iArr;
            try {
                iArr[NegotiationAlgorithmEnum.RSA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7392a[NegotiationAlgorithmEnum.EC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7392a[NegotiationAlgorithmEnum.NOISE_NN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7392a[NegotiationAlgorithmEnum.NOISE_NK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7392a[NegotiationAlgorithmEnum.NOISE_KK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7392a[NegotiationAlgorithmEnum.NOISE_IK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7392a[NegotiationAlgorithmEnum.NOISE_IX.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public mzj(a05 a05, int i) {
        this.j = 60;
        this.f7391a = a05;
        this.j = i;
    }

    public final void a() {
        ki2 ki2 = (ki2) this.d.f9714a;
        synchronized (ki2.f6326a) {
            ((Map) ki2.b).clear();
        }
        this.e.clear();
        this.i.clear();
        synchronized (this.k) {
            this.b.clear();
        }
    }

    @NonNull
    public final String b(String str, String str2) {
        a05 a05 = this.f7391a;
        try {
            if (!this.h) {
                a05.k();
                ad8 d = d(str2);
                String str3 = this.c;
                a05.c(str3);
                return new String(d.b(str, str3, str2), StandardCharsets.UTF_8);
            }
            throw new SessionExpiredException();
        } catch (BizDataNotFoundException | InvalidAlgorithmException | SceneNotFoundException | SessionExpiredException e) {
            a0c.b("Session", "decrypt error. " + e);
            throw new EncryptException(e);
        }
    }

    @NonNull
    public final String c(String str, String str2) {
        a05 a05 = this.f7391a;
        try {
            if (!this.h) {
                a05.k();
                ad8 d = d(str2);
                byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                String str3 = this.c;
                a05.c(str3);
                return d.a(str3, str2, bytes);
            }
            throw new SessionExpiredException();
        } catch (BizDataNotFoundException | InvalidAlgorithmException | SceneNotFoundException | SessionExpiredException e) {
            a0c.b("Session", "encrypt error. " + e);
            throw new EncryptException(e);
        }
    }

    public final ad8 d(String str) {
        NegotiationAlgorithmEnum negotiationAlgorithmEnum = this.f7391a.d(str).c;
        synchronized (this.k) {
            switch (a.f7392a[negotiationAlgorithmEnum.ordinal()]) {
                case 1:
                    if (!this.b.containsKey("rsa")) {
                        this.b.put("rsa", new b7j(this.f7391a, this.d, this.e));
                    }
                    return (ad8) this.b.get("rsa");
                case 2:
                    if (!this.b.containsKey("ecc")) {
                        this.b.put("ecc", new q06(this.f7391a, this.i, this.d, this.e));
                    }
                    return (ad8) this.b.get("ecc");
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    if (!this.b.containsKey("noise")) {
                        this.b.put("noise", new tkd(this.f7391a, this.i, this.d, this.e));
                    }
                    return (ad8) this.b.get("noise");
                default:
                    throw new InvalidAlgorithmException(negotiationAlgorithmEnum.name());
            }
        }
    }

    @NonNull
    public final String e(@NonNull String... strArr) {
        List<String> asList = Arrays.asList(strArr);
        try {
            if (!this.h) {
                HashMap hashMap = new HashMap();
                for (String str : asList) {
                    rz4 rz4 = (rz4) this.e.get(str);
                    if (rz4 != null) {
                        hashMap.put(str, rz4);
                    } else {
                        throw new NullPointerException("scene(" + str + ") not found in cryptoConfigs.");
                    }
                }
                return sz4.a(hashMap);
            }
            throw new SessionExpiredException();
        } catch (SessionExpiredException | NullPointerException | JSONException e) {
            a0c.b("Session", "getHeader error. " + e);
            throw new EncryptException(e);
        }
    }
}
