package com.oplus.aiunit.vision;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;

/* compiled from: CrashCollect.java */
/* loaded from: classes.dex */
public final class hco implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    public Thread.UncaughtExceptionHandler f5021a;
    public final tco b;

    public hco(tco tco) {
        this.b = tco;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        tco tco = this.b;
        if (tco != null) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            printWriter.close();
            String stringWriter2 = stringWriter.toString();
            cco cco = new cco("crash_info", stringWriter2, (byte) 5, thread.getName(), null);
            ado ado = ((jco) tco).f5843a;
            if (ado != null && (stringWriter2 instanceof String)) {
                ((ndo) ado).b("crash_info", jco.b(cco), (byte) 5, 104);
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f5021a;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }
    }
}
