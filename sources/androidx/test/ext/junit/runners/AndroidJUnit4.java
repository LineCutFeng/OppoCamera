package androidx.test.ext.junit.runners;

import com.oplus.aiunit.vision.ly7;
import com.oplus.aiunit.vision.m1l;
import com.oplus.aiunit.vision.n1l;
import com.oplus.aiunit.vision.r7j;
import com.oplus.aiunit.vision.s7j;
import com.oplus.aiunit.vision.v18;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runners.model.InitializationError;

/* loaded from: classes.dex */
public final class AndroidJUnit4 extends s7j implements v18, m1l {
    private static final String TAG = "AndroidJUnit4";
    private final s7j delegate;

    public AndroidJUnit4(Class<?> cls) {
        this.delegate = loadRunner(cls);
    }

    private static String getInitializationErrorDetails(Throwable th, Class<?> cls) {
        StringBuilder sb = new StringBuilder();
        Throwable cause = th.getCause();
        if (cause == null) {
            return "";
        }
        if (cause.getClass() == InitializationError.class) {
            List<Throwable> causes = ((InitializationError) cause).getCauses();
            sb.append(String.format("Test class %s is malformed. (%s problems):\n", cls, Integer.valueOf(causes.size())));
            for (Throwable th2 : causes) {
                sb.append(th2);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    private static String getRunnerClassName() {
        String property = System.getProperty("android.junit.runner", null);
        if (property != null) {
            return property;
        }
        if (System.getProperty("java.runtime.name").toLowerCase().contains("android") || !hasClass("org.robolectric.RobolectricTestRunner")) {
            return "androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner";
        }
        return "org.robolectric.RobolectricTestRunner";
    }

    private static boolean hasClass(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private static s7j loadRunner(Class<?> cls) {
        return loadRunner(cls, getRunnerClassName());
    }

    private static void throwInitializationError(String str, Throwable th) {
        throw new InitializationError(new RuntimeException(str, th));
    }

    @Override // com.oplus.aiunit.vision.v18
    public void filter(ly7 ly7) {
        ((v18) this.delegate).filter(ly7);
    }

    @Override // com.oplus.aiunit.vision.s7j
    public Description getDescription() {
        return this.delegate.getDescription();
    }

    @Override // com.oplus.aiunit.vision.s7j
    public void run(r7j r7j) {
        this.delegate.run(r7j);
    }

    @Override // com.oplus.aiunit.vision.m1l
    public void sort(n1l n1l) {
        ((m1l) this.delegate).sort(n1l);
    }

    private static s7j loadRunner(Class<?> cls, String str) {
        Class<?> cls2;
        Constructor<?> constructor = null;
        try {
            cls2 = Class.forName(str);
        } catch (ClassNotFoundException e) {
            throwInitializationError(String.format("Delegate runner %s for AndroidJUnit4 could not be found.\n", str), e);
            cls2 = null;
        }
        try {
            constructor = cls2.getConstructor(Class.class);
        } catch (NoSuchMethodException e2) {
            throwInitializationError(String.format("Delegate runner %s for AndroidJUnit4 requires a public constructor that takes a Class<?>.\n", str), e2);
        }
        try {
            return (s7j) constructor.newInstance(cls);
        } catch (IllegalAccessException e3) {
            throwInitializationError(String.format("Illegal constructor access for test runner %s\n", str), e3);
            throw new IllegalStateException("Should never reach here");
        } catch (InstantiationException e4) {
            throwInitializationError(String.format("Failed to instantiate test runner %s\n", str), e4);
            throw new IllegalStateException("Should never reach here");
        } catch (InvocationTargetException e5) {
            throwInitializationError(String.format("Failed to instantiate test runner %s\n%s\n", cls2, getInitializationErrorDetails(e5, cls)), e5);
            throw new IllegalStateException("Should never reach here");
        }
    }
}
