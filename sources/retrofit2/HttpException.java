package retrofit2;

import com.oplus.aiunit.vision.nyi;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.Objects;

/* loaded from: classes3.dex */
public class HttpException extends RuntimeException {
    private final int code;
    private final String message;
    private final transient nyi<?> response;

    public HttpException(nyi<?> nyi) {
        super(getMessage(nyi));
        this.code = nyi.a();
        this.message = nyi.c();
        this.response = nyi;
    }

    private static String getMessage(nyi<?> nyi) {
        Objects.requireNonNull(nyi, "response == null");
        return "HTTP " + nyi.a() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + nyi.c();
    }

    public int code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    public nyi<?> response() {
        return this.response;
    }
}
