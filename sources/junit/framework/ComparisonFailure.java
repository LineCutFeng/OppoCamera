package junit.framework;

import com.oplus.aiunit.vision.a71;
import com.oplus.aiunit.vision.zm4;

/* loaded from: classes4.dex */
public class ComparisonFailure extends AssertionFailedError {
    private static final int MAX_CONTEXT_LENGTH = 20;
    private static final long serialVersionUID = 1;
    private String fActual;
    private String fExpected;

    public ComparisonFailure(String str, String str2, String str3) {
        super(str);
        this.fExpected = str2;
        this.fActual = str3;
    }

    public String getActual() {
        return this.fActual;
    }

    public String getExpected() {
        return this.fExpected;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str = this.fExpected;
        String str2 = this.fActual;
        zm4 zm4 = new zm4(str, str2);
        String message = super.getMessage();
        if (str == null || str2 == null || str.equals(str2)) {
            return a71.a(str, str2, message);
        }
        zm4.b = 0;
        int min = Math.min(str.length(), str2.length());
        while (true) {
            int i = zm4.b;
            if (i >= min || str.charAt(i) != str2.charAt(zm4.b)) {
                break;
            }
            zm4.b++;
        }
        int length = str.length() - 1;
        int length2 = str2.length() - 1;
        while (true) {
            int i2 = zm4.b;
            if (length2 < i2 || length < i2 || str.charAt(length) != str2.charAt(length2)) {
                break;
            }
            length2--;
            length--;
        }
        zm4.c = str.length() - length;
        return a71.a(zm4.a(str), zm4.a(str2), message);
    }
}
