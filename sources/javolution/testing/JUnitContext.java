package javolution.testing;

import com.oplus.aiunit.vision.jvl;
import com.oplus.aiunit.vision.mvl;
import com.oplus.aiunit.vision.wmi;
import javolution.context.Context;
import javolution.context.LogContext;
import javolution.text.Text;

/* loaded from: classes4.dex */
public class JUnitContext extends TestContext {
    private static wmi.b JUNIT_ERROR_CONSTRUCTOR;

    static {
        wmi.c.C0539c cVar;
        Class<?>[] d;
        wmi.c cVar2 = wmi.f11764a;
        cVar2.getClass();
        Class b = cVar2.b("junit.framework.AssertionFailedError");
        if (!(b == null || (d = cVar2.d("String")) == null)) {
            try {
                cVar = new wmi.c.C0539c(b.getConstructor(d));
            } catch (NoSuchMethodException unused) {
                LogContext.warning((CharSequence) "Reflection not supported (Reflection.getConstructor(String)");
            }
            JUNIT_ERROR_CONSTRUCTOR = cVar;
        }
        cVar = null;
        JUNIT_ERROR_CONSTRUCTOR = cVar;
    }

    public static void enter() {
        Context.enter(JUnitContext.class);
    }

    public static void exit() {
        Context.exit(JUnitContext.class);
    }

    @Override // javolution.testing.TestContext
    public boolean doAssert(boolean z, CharSequence charSequence) {
        if (z) {
            return true;
        }
        super.doAssert(z, charSequence);
        wmi.b bVar = JUNIT_ERROR_CONSTRUCTOR;
        if (bVar != null) {
            String obj = charSequence.toString();
            wmi.c.a aVar = (wmi.c.a) bVar;
            Class[] clsArr = aVar.f11765a;
            if (clsArr.length == 1) {
                throw ((RuntimeException) aVar.a(new Object[]{obj}));
            }
            throw new IllegalArgumentException("Expected number of parameters is " + clsArr.length);
        }
        throw new AssertionException(charSequence.toString());
    }

    @Override // javolution.testing.TestContext
    public void doRun(mvl mvl) {
        logMessage("test", Text.valueOf((Object) "---------------------------------------------------"));
        Text.valueOf((Object) "Executes Test Suite: ");
        throw null;
    }

    @Override // javolution.context.LogContext
    public void logMessage(String str, CharSequence charSequence) {
        if (str.equals("error")) {
            System.err.print("[");
            System.err.print(str);
            System.err.print("] ");
            System.err.println(charSequence);
            System.err.flush();
            return;
        }
        System.out.print("[");
        System.out.print(str);
        System.out.print("] ");
        System.out.println(charSequence);
        System.out.flush();
    }

    @Override // javolution.testing.TestContext
    public void doRun(jvl jvl) {
        jvl.getClass();
        logMessage("test", Text.valueOf((Object) jvl.class.getName()));
        super.doRun(jvl);
    }
}
