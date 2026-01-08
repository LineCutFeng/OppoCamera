package com.heytap.cloudkit.libcommon.netrequest.interceptor;

import com.oplus.aiunit.vision.nn3;
import java.io.EOFException;
import java.nio.charset.Charset;
import okhttp3.Interceptor;
import okio.Buffer;

/* loaded from: classes6.dex */
public final class CloudLoggingInterceptor implements Interceptor {
    public static final Charset d = Charset.forName("UTF-8");

    /* renamed from: a  reason: collision with root package name */
    public final a f1510a;
    public volatile Level b = Level.NONE;
    public volatile LevelBody c = LevelBody.ALL;

    /* loaded from: classes6.dex */
    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    /* loaded from: classes6.dex */
    public enum LevelBody {
        ALL,
        REQUEST,
        RESPONSE
    }

    /* loaded from: classes6.dex */
    public interface a {
    }

    public CloudLoggingInterceptor(nn3 nn3) {
        this.f1510a = nn3;
    }

    public static boolean a(Buffer buffer) {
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

    public final void b(Level level) {
        if (level != null) {
            this.b = level;
            return;
        }
        throw new NullPointerException("level == null. Use Level.NONE instead.");
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x00f8  */
    @Override // okhttp3.Interceptor
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final okhttp3.Response intercept(okhttp3.Interceptor.Chain r24) {
        /*
        // Method dump skipped, instructions count: 949
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudLoggingInterceptor.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
