package com.oplus.aiunit.vision;

import java.io.IOException;
import java.lang.reflect.Array;
import kotlin.text.Typography;

/* compiled from: StringDescription.java */
/* loaded from: classes3.dex */
public final class cel implements pd5 {

    /* renamed from: a  reason: collision with root package name */
    public final Appendable f2764a = new StringBuilder();

    public static String d(Object obj) {
        try {
            return String.valueOf(obj);
        } catch (Exception unused) {
            return obj.getClass().getName() + "@" + Integer.toHexString(obj.hashCode());
        }
    }

    public static String f(bvj bvj) {
        cel cel = new cel();
        bvj.describeTo(cel);
        return cel.toString();
    }

    public final void a(char c) {
        try {
            this.f2764a.append(c);
        } catch (IOException e) {
            throw new RuntimeException("Could not write description", e);
        }
    }

    public final void b(String str) {
        try {
            this.f2764a.append(str);
        } catch (IOException e) {
            throw new RuntimeException("Could not write description", e);
        }
    }

    public final cel c(Object obj) {
        boolean z;
        if (obj == null) {
            b("null");
        } else {
            if (obj instanceof String) {
                String str = (String) obj;
                a(Typography.quote);
                for (int i = 0; i < str.length(); i++) {
                    e(str.charAt(i));
                }
                a(Typography.quote);
            } else if (obj instanceof Character) {
                a(Typography.quote);
                e(((Character) obj).charValue());
                a(Typography.quote);
            } else if (obj instanceof Short) {
                a(Typography.less);
                b(d(obj));
                b("s>");
            } else if (obj instanceof Long) {
                a(Typography.less);
                b(d(obj));
                b("L>");
            } else if (obj instanceof Float) {
                a(Typography.less);
                b(d(obj));
                b("F>");
            } else if (!obj.getClass().isArray()) {
                a(Typography.less);
                b(d(obj));
                a(Typography.greater);
            } else if (obj.getClass().isArray()) {
                b("[");
                int i2 = 0;
                boolean z2 = false;
                while (true) {
                    if (i2 < Array.getLength(obj)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        break;
                    }
                    if (z2) {
                        b(", ");
                    }
                    c(Array.get(obj, i2));
                    i2++;
                    z2 = true;
                }
                b("]");
            } else {
                throw new IllegalArgumentException("not an array");
            }
        }
        return this;
    }

    public final void e(char c) {
        if (c == '\t') {
            b("\\t");
        } else if (c == '\n') {
            b("\\n");
        } else if (c == '\r') {
            b("\\r");
        } else if (c != '\"') {
            a(c);
        } else {
            b("\\\"");
        }
    }

    public final String toString() {
        return this.f2764a.toString();
    }
}
