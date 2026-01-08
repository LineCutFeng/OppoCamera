package com.oplus.aiunit.vision;

import java.io.PrintWriter;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Dispatcher.java */
/* loaded from: classes5.dex */
public final class ql5 implements ty5 {
    public static volatile ql5 c;

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f9042a = new ConcurrentHashMap();
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public static ql5 b() {
        if (c == null) {
            synchronized (ql5.class) {
                if (c == null) {
                    c = new ql5();
                }
            }
        }
        return c;
    }

    @Override // com.oplus.aiunit.vision.ty5
    public final void a(PrintWriter printWriter) {
        boolean z;
        printWriter.println("--- dump package register components info ---");
        for (Map.Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                printWriter.println(str);
                List<String> list = (List) entry.getValue();
                if (list != null) {
                    for (String str2 : list) {
                        if (str2 == null || str2.isEmpty()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            printWriter.println("    -> " + str2);
                        }
                    }
                }
            }
        }
        printWriter.println("------------------- end ---------------------");
    }
}
