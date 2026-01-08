package javolution.testing;

import com.oplus.aiunit.vision.br4;
import com.oplus.aiunit.vision.gsd;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.jvl;
import com.oplus.aiunit.vision.mvl;
import com.oplus.aiunit.vision.sgc;
import javolution.context.Context;
import javolution.context.LogContext;
import javolution.text.Text;
import javolution.text.TextBuilder;

/* loaded from: classes4.dex */
public abstract class TimeContext extends TestContext {
    private long _averagePs;
    private long _maximumPs;
    private long _minimumPs;
    public static final Class<? extends TimeContext> REGRESSION = f.class;
    public static final br4<Integer> TEST_DURATION_MS = new a(new Integer(1000));
    public static final br4<Class<? extends TimeContext>> DEFAULT = new b();

    /* loaded from: classes4.dex */
    public static class a extends br4 {
        public a(Integer num) {
            super(num);
        }
    }

    /* loaded from: classes4.dex */
    public static class b extends br4 {
        public b() {
            super(e.class);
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
            return new f(null);
        }
    }

    /* loaded from: classes4.dex */
    public static final class e extends TimeContext {
        private int _failedCount;
        private int _ignoredCount;
        private boolean _isPassed;
        private int _passedCount;

        private e() {
        }

        private static TextBuilder appendTime(long j, TextBuilder textBuilder) {
            String str;
            long j2 = 1000000000000L;
            if (j > 1000000000000L) {
                str = " s";
            } else {
                j2 = 1000000000;
                if (j > 1000000000) {
                    str = " ms";
                } else {
                    j2 = 1000000;
                    if (j > 1000000) {
                        str = " us";
                    } else {
                        j2 = 1000;
                        if (j > 1000) {
                            str = " ns";
                        } else {
                            str = " ps";
                            j2 = 1;
                        }
                    }
                }
            }
            long j3 = j / j2;
            textBuilder.append(j3);
            int d = 3 - sgc.d(j3);
            if (d > 0) {
                textBuilder.append(".");
            }
            int i = 0;
            int i2 = 10;
            while (i < d) {
                textBuilder.append(((((long) i2) * j) / j2) % 10);
                i++;
                i2 *= 10;
            }
            return textBuilder.append(str);
        }

        @Override // javolution.testing.TestContext
        public boolean doAssert(boolean z, CharSequence charSequence) {
            if (z) {
                return z;
            }
            this._isPassed = false;
            return super.doAssert(z, charSequence);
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

        public /* synthetic */ e(a aVar) {
            this();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0018, code lost:
            if (r2._isPassed == false) goto L_0x0020;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x001a, code lost:
            r2._passedCount++;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0020, code lost:
            r2._failedCount++;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0025, code lost:
            r3 = javolution.text.TextBuilder.newInstance();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0029, code lost:
            r3.append(com.oplus.aiunit.vision.jvl.class.getName());
            r3.setLength(40, ' ');
            r3.append(" - Average: ");
            appendTime(getAverageTimeInPicoSeconds(), r3);
            r3.append(", Minimum: ");
            appendTime(getMinimumTimeInPicoSeconds(), r3);
            r3.append(", Maximum: ");
            appendTime(getMaximumTimeInPicoSeconds(), r3);
            logMessage("time", r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0062, code lost:
            javolution.text.TextBuilder.recycle(r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x0065, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0066, code lost:
            r2 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0067, code lost:
            javolution.text.TextBuilder.recycle(r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x006a, code lost:
            throw r2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x000b, code lost:
            if (r2._isPassed != false) goto L_0x001a;
         */
        @Override // javolution.testing.TimeContext, javolution.testing.TestContext
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void doRun(com.oplus.aiunit.vision.jvl r3) {
            /*
                r2 = this;
                r3.getClass()
                r0 = 1
                r2._isPassed = r0
                javolution.testing.TimeContext.super.doRun(r3)     // Catch: all -> 0x000e
                boolean r3 = r2._isPassed
                if (r3 == 0) goto L_0x0020
                goto L_0x001a
            L_0x000e:
                r3 = move-exception
                r1 = 0
                r2._isPassed = r1     // Catch: all -> 0x006b
                r1 = 0
                r2.logError(r3, r1)     // Catch: all -> 0x006b
                boolean r3 = r2._isPassed
                if (r3 == 0) goto L_0x0020
            L_0x001a:
                int r3 = r2._passedCount
                int r3 = r3 + r0
                r2._passedCount = r3
                goto L_0x0025
            L_0x0020:
                int r3 = r2._failedCount
                int r3 = r3 + r0
                r2._failedCount = r3
            L_0x0025:
                javolution.text.TextBuilder r3 = javolution.text.TextBuilder.newInstance()
                java.lang.Class<com.oplus.aiunit.vision.jvl> r0 = com.oplus.aiunit.vision.jvl.class
                java.lang.String r0 = r0.getName()     // Catch: all -> 0x0066
                r3.append(r0)     // Catch: all -> 0x0066
                r0 = 40
                r1 = 32
                r3.setLength(r0, r1)     // Catch: all -> 0x0066
                java.lang.String r0 = " - Average: "
                r3.append(r0)     // Catch: all -> 0x0066
                long r0 = r2.getAverageTimeInPicoSeconds()     // Catch: all -> 0x0066
                appendTime(r0, r3)     // Catch: all -> 0x0066
                java.lang.String r0 = ", Minimum: "
                r3.append(r0)     // Catch: all -> 0x0066
                long r0 = r2.getMinimumTimeInPicoSeconds()     // Catch: all -> 0x0066
                appendTime(r0, r3)     // Catch: all -> 0x0066
                java.lang.String r0 = ", Maximum: "
                r3.append(r0)     // Catch: all -> 0x0066
                long r0 = r2.getMaximumTimeInPicoSeconds()     // Catch: all -> 0x0066
                appendTime(r0, r3)     // Catch: all -> 0x0066
                java.lang.String r0 = "time"
                r2.logMessage(r0, r3)     // Catch: all -> 0x0066
                javolution.text.TextBuilder.recycle(r3)
                return
            L_0x0066:
                r2 = move-exception
                javolution.text.TextBuilder.recycle(r3)
                throw r2
            L_0x006b:
                r3 = move-exception
                boolean r1 = r2._isPassed
                if (r1 == 0) goto L_0x0076
                int r1 = r2._passedCount
                int r1 = r1 + r0
                r2._passedCount = r1
                goto L_0x007b
            L_0x0076:
                int r1 = r2._failedCount
                int r1 = r1 + r0
                r2._failedCount = r1
            L_0x007b:
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: javolution.testing.TimeContext.e.doRun(com.oplus.aiunit.vision.jvl):void");
        }
    }

    /* loaded from: classes4.dex */
    public static final class f extends TimeContext {
        private f() {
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

        public /* synthetic */ f(a aVar) {
            this();
        }

        @Override // javolution.context.LogContext
        public void logMessage(String str, CharSequence charSequence) {
        }
    }

    static {
        gsd.f(new c(), e.class);
        gsd.f(new d(), f.class);
    }

    public static void enter() {
        Context.enter(DEFAULT.f2475a);
    }

    public static void exit() {
        Context.exit(TimeContext.class);
    }

    public static long getAverageTime(String str) {
        LogContext currentLogContext = LogContext.getCurrentLogContext();
        if (currentLogContext instanceof TimeContext) {
            return picosecondTo(str, ((TimeContext) currentLogContext).getAverageTimeInPicoSeconds());
        }
        return -1;
    }

    public static long getMaximumTime(String str) {
        LogContext currentLogContext = LogContext.getCurrentLogContext();
        if (currentLogContext instanceof TimeContext) {
            return picosecondTo(str, ((TimeContext) currentLogContext).getMaximumTimeInPicoSeconds());
        }
        return -1;
    }

    public static long getMinimumTime(String str) {
        LogContext currentLogContext = LogContext.getCurrentLogContext();
        if (currentLogContext instanceof TimeContext) {
            return picosecondTo(str, ((TimeContext) currentLogContext).getMinimumTimeInPicoSeconds());
        }
        return -1;
    }

    private static long nanoTime() {
        return System.nanoTime();
    }

    private static long picosecondTo(String str, long j) {
        if (str.equals("ps")) {
            return j;
        }
        if (str.equals("ns")) {
            return j / 1000;
        }
        if (str.equals("us")) {
            return j / 1000000;
        }
        if (str.equals("ms")) {
            return j / 1000000000;
        }
        if (str.equals("s")) {
            return j / 1000000000000L;
        }
        throw new IllegalArgumentException(if3.a("Unit ", str, " not recognized"));
    }

    @Override // javolution.testing.TestContext
    public void doRun(jvl jvl) {
        jvl.getClass();
        System.gc();
        try {
            Thread.sleep(200);
        } catch (InterruptedException unused) {
        }
        this._minimumPs = Long.MAX_VALUE;
        long j = 0;
        this._maximumPs = 0;
        this._averagePs = 0;
        long intValue = ((long) TEST_DURATION_MS.f2475a.intValue()) * 1000000000;
        long j2 = 0;
        do {
            long nanoTime = nanoTime();
            jvl.a();
            long nanoTime2 = (nanoTime() - nanoTime) * 1000;
            long j3 = (long) 1;
            j += j3;
            j2 += nanoTime2;
            long j4 = nanoTime2 / j3;
            if (j4 < this._minimumPs) {
                this._minimumPs = j4;
            }
            if (j4 > this._maximumPs) {
                this._maximumPs = j4;
            }
        } while (j2 < intValue);
        this._averagePs = j2 / j;
        jvl.b();
    }

    public long getAverageTimeInPicoSeconds() {
        return this._averagePs;
    }

    public long getMaximumTimeInPicoSeconds() {
        return this._maximumPs;
    }

    public long getMinimumTimeInPicoSeconds() {
        return this._minimumPs;
    }
}
