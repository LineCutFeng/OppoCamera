package com.oplus.aiunit.vision;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* compiled from: Throwables.java */
/* loaded from: classes3.dex */
public final class a1m {

    /* renamed from: a  reason: collision with root package name */
    public static final Method f1755a;
    public static final String[] b;
    public static final String[] c;
    public static final String[] d;

    /* compiled from: Throwables.java */
    /* loaded from: classes3.dex */
    public enum a {
        PROCESSING_OTHER_CODE {
            @Override // com.oplus.aiunit.vision.a1m.a
            public a processLine(String str) {
                if (a1m.a(str)) {
                    return a.PROCESSING_TEST_FRAMEWORK_CODE;
                }
                return this;
            }
        },
        PROCESSING_TEST_FRAMEWORK_CODE {
            @Override // com.oplus.aiunit.vision.a1m.a
            public a processLine(String str) {
                if (a1m.c(str, a1m.d)) {
                    return a.PROCESSING_REFLECTION_CODE;
                }
                if (a1m.a(str)) {
                    return this;
                }
                return a.PROCESSING_OTHER_CODE;
            }
        },
        PROCESSING_REFLECTION_CODE {
            @Override // com.oplus.aiunit.vision.a1m.a
            public a processLine(String str) {
                if (a1m.c(str, a1m.d)) {
                    return this;
                }
                if (a1m.a(str)) {
                    return a.PROCESSING_TEST_FRAMEWORK_CODE;
                }
                return a.DONE;
            }
        },
        DONE {
            @Override // com.oplus.aiunit.vision.a1m.a
            public a processLine(String str) {
                return this;
            }
        };

        public abstract a processLine(String str);

        public final a processStackTraceElement(StackTraceElement stackTraceElement) {
            return processLine(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + "()");
        }

        /* synthetic */ a(z0m z0m) {
            this();
        }
    }

    static {
        Method method;
        try {
            method = Throwable.class.getMethod("getSuppressed", new Class[0]);
        } catch (Throwable unused) {
            method = null;
        }
        f1755a = method;
        b = new String[]{"org.junit.runner.", "org.junit.runners.", "org.junit.experimental.runners.", "org.junit.internal.", "junit.extensions", "junit.framework", "junit.runner", "junit.textui"};
        c = new String[]{"org.junit.internal.StackTracesTest"};
        d = new String[]{"sun.reflect.", "java.lang.reflect.", "jdk.internal.reflect.", "org.junit.rules.RunRules.<init>(", "org.junit.rules.RunRules.applyAll(", "org.junit.runners.RuleContainer.apply(", "junit.framework.TestCase.runBare("};
    }

    public static boolean a(String str) {
        if (!c(str, b) || c(str, c)) {
            return false;
        }
        return true;
    }

    public static void b(StringBuilder sb, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb.append(String.format("%s%n", (String) it.next()));
        }
    }

    public static boolean c(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }
}
