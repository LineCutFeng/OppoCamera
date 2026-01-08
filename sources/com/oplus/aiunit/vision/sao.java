package com.oplus.aiunit.vision;

import java.io.File;
import java.util.Comparator;

/* compiled from: FileZipper.java */
/* loaded from: classes.dex */
public final class sao implements Comparator<File> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // java.util.Comparator
    public final int compare(File file, File file2) {
        if (file.lastModified() <= file2.lastModified()) {
            return 1;
        }
        return -1;
    }
}
