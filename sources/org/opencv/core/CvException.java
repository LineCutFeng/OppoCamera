package org.opencv.core;

import com.oplus.aiunit.vision.vdo;

/* loaded from: classes3.dex */
public class CvException extends RuntimeException {
    private static final long serialVersionUID = 1;

    public CvException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable, java.lang.Object
    public String toString() {
        return vdo.a(new StringBuilder("CvException ["), super.toString(), "]");
    }
}
