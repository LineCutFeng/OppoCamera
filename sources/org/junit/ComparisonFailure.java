package org.junit;

import com.oplus.aiunit.vision.w83;
import com.oplus.aiunit.vision.wdo;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;

/* loaded from: classes3.dex */
public class ComparisonFailure extends AssertionError {
    private static final int MAX_CONTEXT_LENGTH = 20;
    private static final long serialVersionUID = 1;
    private String fActual;
    private String fExpected;

    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f16378a;
        public final String b;

        /* renamed from: org.junit.ComparisonFailure$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public class C1076a {

            /* renamed from: a  reason: collision with root package name */
            public final String f16379a;
            public final String b;

            public C1076a(a aVar) {
                String substring;
                String str = aVar.f16378a;
                int length = str.length();
                String str2 = aVar.b;
                int min = Math.min(length, str2.length());
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= min) {
                        substring = str.substring(0, min);
                        break;
                    } else if (str.charAt(i2) != str2.charAt(i2)) {
                        substring = str.substring(0, i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                this.f16379a = substring;
                int min2 = Math.min(str.length() - substring.length(), str2.length() - substring.length()) - 1;
                while (i <= min2 && str.charAt((str.length() - 1) - i) == str2.charAt((str2.length() - 1) - i)) {
                    i++;
                }
                this.b = str.substring(str.length() - i);
            }

            public final String a(String str) {
                return "[" + str.substring(this.f16379a.length(), str.length() - this.b.length()) + "]";
            }
        }

        public a(String str, String str2) {
            this.f16378a = str;
            this.b = str2;
        }
    }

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
        a aVar = new a(str, str2);
        String message = super.getMessage();
        if (str == null || str2 == null || str.equals(str2)) {
            return w83.f(str, str2, message);
        }
        a.C1076a aVar2 = new a.C1076a(aVar);
        String str3 = aVar2.f16379a;
        if (str3.length() > 20) {
            str3 = BaseDrawConfig.ELLIPSIS + str3.substring(str3.length() - 20);
        }
        String str4 = aVar2.b;
        if (str4.length() > 20) {
            str4 = str4.substring(0, 20) + BaseDrawConfig.ELLIPSIS;
        }
        StringBuilder a2 = wdo.a(str3);
        a2.append(aVar2.a(str));
        a2.append(str4);
        String sb = a2.toString();
        StringBuilder a3 = wdo.a(str3);
        a3.append(aVar2.a(str2));
        a3.append(str4);
        return w83.f(sb, a3.toString(), message);
    }
}
