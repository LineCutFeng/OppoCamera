package com.oplus.aiunit.vision;

import android.content.Context;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Random;
import java.util.UUID;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: IDGennerator.java */
/* loaded from: classes11.dex */
public final class v7a {

    /* renamed from: a  reason: collision with root package name */
    public long f11125a = -1;
    public final long b = -1 ^ (-1 << ((int) 12));

    public final synchronized long a(Context context) {
        long j;
        long j2;
        int hashCode = UUID.randomUUID().toString().replace("-", "").hashCode();
        if (hashCode < 0) {
            hashCode = -hashCode;
        }
        j = (long) hashCode;
        long j3 = context.getSharedPreferences("data", 0).getLong("sequence", -1);
        this.f11125a = j3;
        if (j3 == -1) {
            this.f11125a = (long) new Random().nextInt((int) this.b);
        }
        long j4 = this.b;
        j2 = (this.f11125a + 1) & j4;
        this.f11125a = j2;
        if (j2 > j4 || j2 < 0) {
            throw new IllegalArgumentException(String.format("sequence Id can't be greater than %d or less than 0", Long.valueOf(this.f11125a)));
        }
        return (j << ((int) 12)) | j2;
    }

    public final synchronized long b(Context context) {
        long j;
        long j2;
        int hashCode = UUID.randomUUID().toString().replace("-", "").hashCode();
        if (hashCode < 0) {
            hashCode = -hashCode;
        }
        j = (long) hashCode;
        long j3 = context.getSharedPreferences("data", 0).getLong("sequence", -1);
        this.f11125a = j3;
        if (j3 == -1) {
            this.f11125a = (long) new Random().nextInt((int) this.b);
        }
        long j4 = this.b;
        j2 = (this.f11125a + 1) & j4;
        this.f11125a = j2;
        if (j2 > j4 || j2 < 0) {
            throw new IllegalArgumentException(String.format("sequence Id can't be greater than %d or less than 0", Long.valueOf(this.f11125a)));
        }
        return (j << ((int) 12)) | j2;
    }

    public final synchronized String c(Context context) {
        String str;
        String valueOf = String.valueOf(b(context) + a(context));
        try {
            MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            instance.update(valueOf.getBytes());
            str = new BigInteger(1, instance.digest()).toString(16);
        } catch (Exception e) {
            e.printStackTrace();
            str = null;
        }
        return str;
    }
}
