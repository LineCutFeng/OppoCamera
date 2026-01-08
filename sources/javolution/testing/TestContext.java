package javolution.testing;

import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.br4;
import com.oplus.aiunit.vision.gsd;
import com.oplus.aiunit.vision.jvl;
import com.oplus.aiunit.vision.mvl;
import com.oplus.aiunit.vision.sgc;
import javolution.context.Context;
import javolution.context.LogContext;
import javolution.text.Text;
import javolution.text.TextBuilder;

/* loaded from: classes4.dex */
public abstract class TestContext extends LogContext {
    public static final br4<Class<? extends TestContext>> DEFAULT = new a();
    public static final Class<? extends LogContext> CONSOLE = e.class;
    public static final Class<? extends TestContext> REGRESSION = g.class;

    /* loaded from: classes4.dex */
    public static class a extends br4 {
        public a() {
            super(f.class);
        }
    }

    /* loaded from: classes4.dex */
    public static class b extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new f(null);
        }
    }

    /* loaded from: classes4.dex */
    public static class c extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new e(null);
        }
    }

    /* loaded from: classes4.dex */
    public static class d extends gsd {
        @Override // com.oplus.aiunit.vision.gsd
        public final Object b() {
            return new g(null);
        }
    }

    /* loaded from: classes4.dex */
    public static class e extends f {
        private e() {
            super(null);
        }

        public /* synthetic */ e(a aVar) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static class f extends TestContext {
        private int _failedCount;
        private int _ignoredCount;
        private boolean _isPassed;
        private int _passedCount;

        private f() {
        }

        @Override // javolution.testing.TestContext
        public boolean doAssert(boolean z, CharSequence charSequence) {
            if (z) {
                return z;
            }
            this._isPassed = false;
            return TestContext.super.doAssert(z, charSequence);
        }

        @Override // javolution.testing.TestContext
        public void doRun(mvl mvl) {
            logMessage("test", Text.valueOf((Object) "---------------------------------------------------"));
            Text.valueOf((Object) "Executes Test Suite: ");
            throw null;
        }

        @Override // javolution.context.LogContext, javolution.context.Context
        public void enterAction() {
            this._ignoredCount = 0;
            this._failedCount = 0;
            this._passedCount = 0;
        }

        @Override // javolution.context.LogContext, javolution.context.Context
        public void exitAction() {
            logMessage("test", Text.valueOf((Object) "---------------------------------------------------"));
            logMessage("test", Text.valueOf((Object) ("SUMMARY - PASSED: " + this._passedCount + ", FAILED: " + this._failedCount + ", IGNORED: " + this._ignoredCount)));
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

        public /* synthetic */ f(a aVar) {
            this();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0027, code lost:
            if (r2._isPassed == false) goto L_0x002f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0029, code lost:
            r2._passedCount++;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x002f, code lost:
            r2._failedCount++;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0034, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x001a, code lost:
            if (r2._isPassed != false) goto L_0x0029;
         */
        @Override // javolution.testing.TestContext
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void doRun(com.oplus.aiunit.vision.jvl r3) {
            /*
                r2 = this;
                r3.getClass()
                java.lang.Class<com.oplus.aiunit.vision.jvl> r0 = com.oplus.aiunit.vision.jvl.class
                java.lang.String r0 = r0.getName()
                javolution.text.Text r0 = javolution.text.Text.valueOf(r0)
                java.lang.String r1 = "test"
                r2.logMessage(r1, r0)
                r0 = 1
                r2._isPassed = r0
                javolution.testing.TestContext.super.doRun(r3)     // Catch: all -> 0x001d
                boolean r3 = r2._isPassed
                if (r3 == 0) goto L_0x002f
                goto L_0x0029
            L_0x001d:
                r3 = move-exception
                r1 = 0
                r2._isPassed = r1     // Catch: all -> 0x0035
                r1 = 0
                r2.logError(r3, r1)     // Catch: all -> 0x0035
                boolean r3 = r2._isPassed
                if (r3 == 0) goto L_0x002f
            L_0x0029:
                int r3 = r2._passedCount
                int r3 = r3 + r0
                r2._passedCount = r3
                goto L_0x0034
            L_0x002f:
                int r3 = r2._failedCount
                int r3 = r3 + r0
                r2._failedCount = r3
            L_0x0034:
                return
            L_0x0035:
                r3 = move-exception
                boolean r1 = r2._isPassed
                if (r1 == 0) goto L_0x0040
                int r1 = r2._passedCount
                int r1 = r1 + r0
                r2._passedCount = r1
                goto L_0x0045
            L_0x0040:
                int r1 = r2._failedCount
                int r1 = r1 + r0
                r2._failedCount = r1
            L_0x0045:
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: javolution.testing.TestContext.f.doRun(com.oplus.aiunit.vision.jvl):void");
        }
    }

    /* loaded from: classes4.dex */
    public static class g extends TestContext {
        private g() {
        }

        @Override // javolution.testing.TestContext
        public boolean doAssert(boolean z, CharSequence charSequence) {
            if (z) {
                return z;
            }
            throw new AssertionException(charSequence.toString());
        }

        @Override // javolution.context.LogContext
        public boolean isLogged(String str) {
            return false;
        }

        public /* synthetic */ g(a aVar) {
            this();
        }

        @Override // javolution.context.LogContext
        public void logMessage(String str, CharSequence charSequence) {
        }
    }

    static {
        gsd.f(new b(), f.class);
        gsd.f(new c(), e.class);
        gsd.f(new d(), g.class);
    }

    public static boolean assertArrayEquals(Object[] objArr, Object[] objArr2, CharSequence charSequence) {
        TestContext testContext = (TestContext) LogContext.getCurrentLogContext();
        if (objArr == objArr2) {
            return testContext.doAssert(true, charSequence);
        }
        if (objArr == null) {
            if (charSequence == null) {
                charSequence = Text.valueOf((Object) "Null array expected but found actual array not null");
            }
            return testContext.doAssert(false, charSequence);
        } else if (objArr2 == null) {
            if (charSequence == null) {
                charSequence = Text.valueOf((Object) "Not null array expected but found actual array null");
            }
            return testContext.doAssert(false, charSequence);
        } else if (objArr.length != objArr2.length) {
            if (charSequence == null) {
                charSequence = Text.valueOf((Object) ("Array of size " + objArr.length + " expected but found array of actual size " + objArr2.length));
            }
            return testContext.doAssert(false, charSequence);
        } else {
            for (int i = 0; i < objArr.length; i++) {
                Object obj = objArr[i];
                Object obj2 = objArr2[i];
                if ((obj != null && !obj.equals(obj2)) || obj != obj2) {
                    if (charSequence == null) {
                        charSequence = Text.valueOf((Object) ("Array element at " + i + ", expected " + obj + " but found " + obj2));
                    }
                    return testContext.doAssert(false, charSequence);
                }
            }
            return testContext.doAssert(true, charSequence);
        }
    }

    public static boolean assertEquals(Object obj, Object obj2, CharSequence charSequence) {
        boolean z = (obj == null && obj2 == null) || (obj != null && obj.equals(obj2));
        if (!z && charSequence == null) {
            charSequence = Text.valueOf(obj).plus(" expected but found ").plus(obj2);
        }
        return ((TestContext) LogContext.getCurrentLogContext()).doAssert(z, charSequence);
    }

    public static boolean assertException(Class cls, Runnable runnable, CharSequence charSequence) {
        Object th;
        try {
            runnable.run();
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        TestContext testContext = (TestContext) LogContext.getCurrentLogContext();
        if (th == null) {
            if (charSequence == null) {
                charSequence = Text.valueOf((Object) "Expected exception instance of ").plus(cls.getName()).plus(" but no exception has been raised");
            }
            return testContext.doAssert(false, charSequence);
        }
        boolean isInstance = cls.isInstance(th);
        if (!isInstance && charSequence == null) {
            charSequence = Text.valueOf((Object) "Expected instance of ").plus(cls.getName()).plus(" but actual exception is instance of ").plus(th.getClass().getName());
        }
        return testContext.doAssert(isInstance, charSequence);
    }

    public static boolean assertFalse(boolean z, CharSequence charSequence) {
        Boolean bool = Boolean.FALSE;
        return assertEquals(bool, z ? Boolean.TRUE : bool, charSequence);
    }

    public static boolean assertNotNull(Object obj, CharSequence charSequence) {
        boolean z = obj != null;
        if (!z && charSequence == null) {
            charSequence = Text.valueOf((Object) "Not null expected but found null");
        }
        return ((TestContext) LogContext.getCurrentLogContext()).doAssert(z, charSequence);
    }

    public static boolean assertNull(Object obj, CharSequence charSequence) {
        return assertEquals((Object) null, obj, charSequence);
    }

    public static boolean assertSame(Object obj, Object obj2, CharSequence charSequence) {
        boolean z = obj == obj2;
        if (!z && charSequence == null) {
            charSequence = Text.valueOf(obj).plus(" expected but found a different instance ").plus(obj2);
        }
        return ((TestContext) LogContext.getCurrentLogContext()).doAssert(z, charSequence);
    }

    public static boolean assertTrue(boolean z, CharSequence charSequence) {
        Boolean bool = Boolean.TRUE;
        return assertEquals(bool, z ? bool : Boolean.FALSE, charSequence);
    }

    public static void enter() {
        Context.enter(DEFAULT.f2475a);
    }

    public static void exit() {
        Context.exit(TestContext.class);
    }

    public static boolean fail(CharSequence charSequence) {
        return assertTrue(false, charSequence);
    }

    public static void run(mvl mvl) {
        ((TestContext) LogContext.getCurrentLogContext()).doRun(mvl);
    }

    /* JADX INFO: finally extract failed */
    public boolean doAssert(boolean z, CharSequence charSequence) {
        int i = 1;
        if (z) {
            return true;
        }
        StackTraceElement[] stackTrace = new Error().getStackTrace();
        TextBuilder newInstance = TextBuilder.newInstance();
        try {
            newInstance.append(charSequence);
            while (true) {
                if (i >= stackTrace.length) {
                    break;
                } else if (stackTrace[i].getMethodName().equals("validate")) {
                    newInstance.append("\n\tat ");
                    newInstance.append(stackTrace[i]);
                    break;
                } else {
                    i++;
                }
            }
            logError(null, newInstance);
            TextBuilder.recycle(newInstance);
            return false;
        } catch (Throwable th) {
            TextBuilder.recycle(newInstance);
            throw th;
        }
    }

    public void doRun(mvl mvl) {
        throw null;
    }

    public static boolean assertFalse(boolean z) {
        return assertFalse(z, null);
    }

    public static boolean assertNull(Object obj) {
        return assertNull(obj, null);
    }

    public static boolean assertTrue(boolean z) {
        return assertTrue(z, null);
    }

    public static boolean fail() {
        return fail(null);
    }

    public void doRun(jvl jvl) {
        jvl.getClass();
        jvl.a();
        jvl.b();
    }

    public static void run(jvl jvl) {
        ((TestContext) LogContext.getCurrentLogContext()).doRun(jvl);
    }

    public static boolean assertNotNull(Object obj) {
        return assertNotNull(obj, null);
    }

    public static boolean assertSame(Object obj, Object obj2) {
        return assertSame(obj, obj2, null);
    }

    public static boolean assertEquals(Object obj, Object obj2) {
        return assertEquals(obj, obj2, (CharSequence) null);
    }

    public static boolean assertEquals(int i, int i2, CharSequence charSequence) {
        boolean z = i == i2;
        if (!z && charSequence == null) {
            charSequence = Text.valueOf((Object) (i + " expected but found " + i2));
        }
        return ((TestContext) LogContext.getCurrentLogContext()).doAssert(z, charSequence);
    }

    public static boolean assertException(Class cls, Runnable runnable) {
        return assertException(cls, runnable, null);
    }

    public static boolean assertEquals(int i, int i2) {
        return assertEquals(i, i2, (CharSequence) null);
    }

    public static boolean assertEquals(long j, long j2, CharSequence charSequence) {
        boolean z = j == j2;
        if (!z && charSequence == null) {
            charSequence = Text.valueOf((Object) (j + " expected but found " + j2));
        }
        return ((TestContext) LogContext.getCurrentLogContext()).doAssert(z, charSequence);
    }

    public static boolean assertArrayEquals(Object[] objArr, Object[] objArr2) {
        return assertArrayEquals(objArr, objArr2, (CharSequence) null);
    }

    public static boolean assertEquals(long j, long j2) {
        return assertEquals(j, j2, (CharSequence) null);
    }

    public static boolean assertArrayEquals(boolean[] zArr, boolean[] zArr2, CharSequence charSequence) {
        TestContext testContext = (TestContext) LogContext.getCurrentLogContext();
        if (zArr == zArr2) {
            return testContext.doAssert(true, charSequence);
        }
        if (zArr == null) {
            if (charSequence == null) {
                charSequence = Text.valueOf((Object) "Null array expected but found actual array not null");
            }
            return testContext.doAssert(false, charSequence);
        } else if (zArr2 == null) {
            if (charSequence == null) {
                charSequence = Text.valueOf((Object) "Not null array expected but found actual array null");
            }
            return testContext.doAssert(false, charSequence);
        } else if (zArr.length != zArr2.length) {
            if (charSequence == null) {
                charSequence = Text.valueOf((Object) ("Array of size " + zArr.length + " expected but found array of actual size " + zArr2.length));
            }
            return testContext.doAssert(false, charSequence);
        } else {
            for (int i = 0; i < zArr.length; i++) {
                boolean z = zArr[i];
                boolean z2 = zArr2[i];
                if (z != z2) {
                    if (charSequence == null) {
                        charSequence = Text.valueOf((Object) ("Array element at " + i + ", expected " + z + " but found " + z2));
                    }
                    return testContext.doAssert(false, charSequence);
                }
            }
            return testContext.doAssert(true, charSequence);
        }
    }

    public static boolean assertEquals(double d2, double d3, CharSequence charSequence) {
        boolean z = d2 == d3 || (Double.isNaN(d2) && Double.isNaN(d3));
        if (!z && charSequence == null) {
            charSequence = Text.valueOf((Object) (d2 + " expected but found " + d3));
        }
        return ((TestContext) LogContext.getCurrentLogContext()).doAssert(z, charSequence);
    }

    public static boolean assertEquals(double d2, double d3) {
        return assertEquals(d2, d3, (CharSequence) null);
    }

    public static boolean assertEquals(double d2, double d3, double d4, CharSequence charSequence) {
        boolean z = d2 == d3 || (Double.isNaN(d2) && Double.isNaN(d3));
        if (!z && charSequence == null) {
            charSequence = Text.valueOf((Object) (d2 + " expected but found " + d3));
        }
        return ((TestContext) LogContext.getCurrentLogContext()).doAssert(z, charSequence);
    }

    public static boolean assertEquals(double d2, double d3, double d4) {
        return assertEquals(d2, d3, d4, null);
    }

    public static boolean assertArrayEquals(boolean[] zArr, boolean[] zArr2) {
        return assertArrayEquals(zArr, zArr2, (CharSequence) null);
    }

    public static boolean assertArrayEquals(int[] iArr, int[] iArr2, CharSequence charSequence) {
        TestContext testContext = (TestContext) LogContext.getCurrentLogContext();
        if (iArr == iArr2) {
            return testContext.doAssert(true, charSequence);
        }
        if (iArr == null) {
            if (charSequence == null) {
                charSequence = Text.valueOf((Object) "Null array expected but found actual array not null");
            }
            return testContext.doAssert(false, charSequence);
        } else if (iArr2 == null) {
            if (charSequence == null) {
                charSequence = Text.valueOf((Object) "Not null array expected but found actual array null");
            }
            return testContext.doAssert(false, charSequence);
        } else if (iArr.length != iArr2.length) {
            if (charSequence == null) {
                charSequence = Text.valueOf((Object) ("Array of size " + iArr.length + " expected but found array of actual size " + iArr2.length));
            }
            return testContext.doAssert(false, charSequence);
        } else {
            for (int i = 0; i < iArr.length; i++) {
                int i2 = iArr[i];
                int i3 = iArr2[i];
                if (i2 != i3) {
                    if (charSequence == null) {
                        StringBuilder a2 = bl2.a("Array element at ", i, ", expected ", i2, " but found ");
                        a2.append(i3);
                        charSequence = Text.valueOf((Object) a2.toString());
                    }
                    return testContext.doAssert(false, charSequence);
                }
            }
            return testContext.doAssert(true, charSequence);
        }
    }

    public static boolean assertArrayEquals(int[] iArr, int[] iArr2) {
        return assertArrayEquals(iArr, iArr2, (CharSequence) null);
    }

    public static boolean assertArrayEquals(long[] jArr, long[] jArr2, CharSequence charSequence) {
        TestContext testContext = (TestContext) LogContext.getCurrentLogContext();
        if (jArr == jArr2) {
            return testContext.doAssert(true, charSequence);
        }
        if (jArr == null) {
            if (charSequence == null) {
                charSequence = Text.valueOf((Object) "Null array expected but found actual array not null");
            }
            return testContext.doAssert(false, charSequence);
        } else if (jArr2 == null) {
            if (charSequence == null) {
                charSequence = Text.valueOf((Object) "Not null array expected but found actual array null");
            }
            return testContext.doAssert(false, charSequence);
        } else if (jArr.length != jArr2.length) {
            if (charSequence == null) {
                charSequence = Text.valueOf((Object) ("Array of size " + jArr.length + " expected but found array of actual size " + jArr2.length));
            }
            return testContext.doAssert(false, charSequence);
        } else {
            for (int i = 0; i < jArr.length; i++) {
                long j = jArr[i];
                long j2 = jArr2[i];
                if (j != j2) {
                    if (charSequence == null) {
                        charSequence = Text.valueOf((Object) ("Array element at " + i + ", expected " + j + " but found " + j2));
                    }
                    return testContext.doAssert(false, charSequence);
                }
            }
            return testContext.doAssert(true, charSequence);
        }
    }

    public static boolean assertArrayEquals(long[] jArr, long[] jArr2) {
        return assertArrayEquals(jArr, jArr2, (CharSequence) null);
    }

    public static boolean assertArrayEquals(double[] dArr, double[] dArr2, double d2, CharSequence charSequence) {
        CharSequence charSequence2;
        CharSequence charSequence3;
        CharSequence charSequence4;
        CharSequence charSequence5;
        TestContext testContext = (TestContext) LogContext.getCurrentLogContext();
        if (dArr == dArr2) {
            return testContext.doAssert(true, charSequence);
        }
        if (dArr == null) {
            if (charSequence != null) {
                charSequence5 = charSequence;
            } else {
                charSequence5 = Text.valueOf((Object) "Null array expected but found actual array not null");
            }
            return testContext.doAssert(false, charSequence5);
        } else if (dArr2 == null) {
            if (charSequence != null) {
                charSequence4 = charSequence;
            } else {
                charSequence4 = Text.valueOf((Object) "Not null array expected but found actual array null");
            }
            return testContext.doAssert(false, charSequence4);
        } else if (dArr.length != dArr2.length) {
            if (charSequence != null) {
                charSequence3 = charSequence;
            } else {
                charSequence3 = Text.valueOf((Object) ("Array of size " + dArr.length + " expected but found array of actual size " + dArr2.length));
            }
            return testContext.doAssert(false, charSequence3);
        } else {
            for (int i = 0; i < dArr.length; i++) {
                double d3 = dArr[i];
                double d4 = dArr2[i];
                double d5 = d3 - d4;
                byte[] bArr = sgc.f9919a;
                if (d5 < 0.0d) {
                    d5 = -d5;
                }
                if (d5 > d2) {
                    if (charSequence != null) {
                        charSequence2 = charSequence;
                    } else {
                        charSequence2 = Text.valueOf((Object) ("Array element at " + i + ", expected " + d3 + " but found " + d4));
                    }
                    return testContext.doAssert(false, charSequence2);
                }
            }
            return testContext.doAssert(true, charSequence);
        }
    }

    public static boolean assertArrayEquals(double[] dArr, double[] dArr2, double d2) {
        return assertArrayEquals(dArr, dArr2, d2, null);
    }
}
