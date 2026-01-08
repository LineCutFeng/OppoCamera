package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.RandomAccessFile;
import java.util.concurrent.FutureTask;
import okhttp3.Headers;
import okhttp3.Response;
import okio.BufferedSource;

/* compiled from: RandomAccessFileResponseConvert.java */
/* loaded from: classes9.dex */
public final class sei extends vvd<Void> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9877a;
    public final long b;
    public final s6i c;
    public final ct5 d;
    public final fa3 e;

    public sei(Context context, long j, ct5 ct5, st5 st5, tt5 tt5) {
        this.b = j;
        this.c = st5;
        this.d = ct5;
        this.e = tt5;
        this.f9877a = context.getApplicationContext();
    }

    @Override // com.oplus.aiunit.vision.fka
    public final Object a(Response response) {
        Throwable th;
        boolean z;
        Headers headers = response.headers();
        RandomAccessFile randomAccessFile = null;
        kg8.e("RandomAccessFileResponseConvert", "convert : headers:" + headers.toString(), null);
        if (response.body() != null) {
            BufferedSource source = new ryi(response.body(), this.c).source();
            ct5 ct5 = this.d;
            tt7 tt7 = new tt7(ct5.b);
            long j = this.b;
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(tt7.b, "rwd");
                try {
                    randomAccessFile2.seek(j);
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int read = source.read(bArr);
                        if (read <= 0) {
                            break;
                        }
                        fa3 fa3 = this.e;
                        if (fa3 != null) {
                            FutureTask<T> futureTask = ((tt5) fa3).f10514a.f10968a.c;
                            if (futureTask != 0) {
                                z = futureTask.isCancelled();
                            } else {
                                z = false;
                            }
                            if (z) {
                                break;
                            }
                        }
                        randomAccessFile2.write(bArr, 0, read);
                        long j2 = ct5.f + ((long) read);
                        ct5.f = j2;
                        if (j2 == (ct5.e - ct5.d) + 1) {
                            ct5.g = true;
                        }
                        ss5.a(this.f9877a).f10053a.c().b(ct5);
                    }
                    yfa.a(randomAccessFile2);
                } catch (Throwable th2) {
                    th = th2;
                    randomAccessFile = randomAccessFile2;
                    yfa.a(randomAccessFile);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return null;
    }
}
