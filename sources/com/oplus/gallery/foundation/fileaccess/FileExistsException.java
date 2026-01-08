package com.oplus.gallery.foundation.fileaccess;

import com.oplus.aiunit.vision.tt7;
import java.io.IOException;

/* loaded from: classes9.dex */
public class FileExistsException extends IOException {
    private static final long serialVersionUID = 1;

    public FileExistsException() {
    }

    public FileExistsException(String str) {
        super(str);
    }

    public FileExistsException(tt7 tt7) {
        super("File " + tt7 + " exists");
    }
}
