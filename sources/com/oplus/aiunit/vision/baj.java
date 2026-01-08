package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.jp7;
import com.oplus.aiunit.vision.v7l;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: SafeKeyGenerator.java */
/* loaded from: classes5.dex */
public final class baj {

    /* renamed from: a  reason: collision with root package name */
    public final f2c<heb, String> f2282a = new f2c<>(1000);
    public final jp7.c b = jp7.a(10, new a());

    /* compiled from: SafeKeyGenerator.java */
    /* loaded from: classes5.dex */
    public class a implements jp7.b<b> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.jp7.b
        public final b create() {
            try {
                return new b(MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* compiled from: SafeKeyGenerator.java */
    /* loaded from: classes5.dex */
    public static final class b implements jp7.d {

        /* renamed from: a  reason: collision with root package name */
        public final MessageDigest f2283a;
        public final v7l.a b = new v7l.a();

        public b(MessageDigest messageDigest) {
            this.f2283a = messageDigest;
        }

        @Override // com.oplus.aiunit.vision.jp7.d
        @NonNull
        public final v7l.a b() {
            return this.b;
        }
    }

    public final String a(heb heb) {
        String a2;
        synchronized (this.f2282a) {
            a2 = this.f2282a.a(heb);
        }
        if (a2 == null) {
            Object acquire = this.b.acquire();
            im5.b(acquire);
            b bVar = (b) acquire;
            try {
                heb.b(bVar.f2283a);
                byte[] digest = bVar.f2283a.digest();
                char[] cArr = l9n.b;
                synchronized (cArr) {
                    for (int i = 0; i < digest.length; i++) {
                        int i2 = digest[i] & 255;
                        int i3 = i * 2;
                        char[] cArr2 = l9n.f6675a;
                        cArr[i3] = cArr2[i2 >>> 4];
                        cArr[i3 + 1] = cArr2[i2 & 15];
                    }
                    a2 = new String(cArr);
                }
            } finally {
                this.b.release(bVar);
            }
        }
        synchronized (this.f2282a) {
            this.f2282a.d(heb, a2);
        }
        return a2;
    }
}
