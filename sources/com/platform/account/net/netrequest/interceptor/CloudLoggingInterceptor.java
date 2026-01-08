package com.platform.account.net.netrequest.interceptor;

import com.oplus.aiunit.vision.dq1;
import java.io.EOFException;
import java.nio.charset.Charset;
import okio.Buffer;

/* loaded from: classes4.dex */
public final class CloudLoggingInterceptor extends dq1 {
    public static final Charset d = Charset.forName("UTF-8");

    /* renamed from: a  reason: collision with root package name */
    public final a f16308a;
    public volatile Level b = Level.NONE;
    public volatile LevelBody c = LevelBody.ALL;

    /* loaded from: classes4.dex */
    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    /* loaded from: classes4.dex */
    public enum LevelBody {
        ALL,
        REQUEST,
        RESPONSE
    }

    /* loaded from: classes4.dex */
    public interface a {
        void log(String str);
    }

    public CloudLoggingInterceptor(a aVar) {
        this.f16308a = aVar;
    }

    public static boolean c(Buffer buffer) {
        long j;
        try {
            Buffer buffer2 = new Buffer();
            if (buffer.size() < 64) {
                j = buffer.size();
            } else {
                j = 64;
            }
            buffer.copyTo(buffer2, 0, j);
            for (int i = 0; i < 16; i++) {
                if (buffer2.exhausted()) {
                    return true;
                }
                int readUtf8CodePoint = buffer2.readUtf8CodePoint();
                if (Character.isISOControl(readUtf8CodePoint) && !Character.isWhitespace(readUtf8CodePoint)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void d(Level level) {
        if (level != null) {
            this.b = level;
            return;
        }
        throw new NullPointerException("level == null. Use Level.NONE instead.");
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x0104  */
    @Override // okhttp3.Interceptor
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final okhttp3.Response intercept(okhttp3.Interceptor.Chain r24) {
        /*
        // Method dump skipped, instructions count: 947
        */
        throw new UnsupportedOperationException("Method not decompiled: com.platform.account.net.netrequest.interceptor.CloudLoggingInterceptor.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
