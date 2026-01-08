package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import org.apache.commons.io.filefilter.HiddenFileFilter;
import org.apache.commons.io.function.IOSupplier;

/* loaded from: classes3.dex */
public class HiddenFileFilter extends AbstractFileFilter implements Serializable {
    public static final IOFileFilter HIDDEN;
    public static final IOFileFilter VISIBLE;
    private static final long serialVersionUID = 8930842316112759062L;

    static {
        HiddenFileFilter hiddenFileFilter = new HiddenFileFilter();
        HIDDEN = hiddenFileFilter;
        VISIBLE = hiddenFileFilter.negate();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ FileVisitResult lambda$accept$0(Path path) {
        boolean z;
        if (path == null || Files.isHidden(path)) {
            z = true;
        } else {
            z = false;
        }
        return toFileVisitResult(z);
    }

    @Override // org.apache.commons.io.filefilter.AbstractFileFilter, org.apache.commons.io.filefilter.IOFileFilter, java.io.FileFilter
    public boolean accept(File file) {
        return file == null || file.isHidden();
    }

    @Override // org.apache.commons.io.filefilter.IOFileFilter, org.apache.commons.io.file.PathFilter
    public FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes) {
        return get(new IOSupplier(path) { // from class: com.oplus.aiunit.vision.ty9
            public final /* synthetic */ Path b;

            {
                this.b = r2;
            }

            @Override // org.apache.commons.io.function.IOSupplier
            public final Object get() {
                return HiddenFileFilter.a(HiddenFileFilter.this, this.b);
            }
        });
    }
}
