package org.apache.commons.io;

import java.io.IOException;

/* loaded from: classes3.dex */
public class IOIndexedException extends IOException {
    private static final long serialVersionUID = 1;
    private final int index;

    public IOIndexedException(int i, Throwable th) {
        super(toMessage(i, th), th);
        this.index = i;
    }

    public static String toMessage(int i, Throwable th) {
        String str;
        String str2 = "Null";
        if (th == null) {
            str = str2;
        } else {
            str = th.getClass().getSimpleName();
        }
        if (th != null) {
            str2 = th.getMessage();
        }
        return String.format("%s #%,d: %s", str, Integer.valueOf(i), str2);
    }

    public int getIndex() {
        return this.index;
    }
}
