package org.apache.commons.io.file;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.util.Objects;
import org.apache.commons.io.file.SimplePathVisitor;
import org.apache.commons.io.function.IOBiFunction;

/* loaded from: classes3.dex */
public abstract class SimplePathVisitor extends SimpleFileVisitor<Path> implements PathVisitor {
    private final IOBiFunction<Path, IOException, FileVisitResult> visitFileFailedFunction;

    public SimplePathVisitor() {
        this.visitFileFailedFunction = new IOBiFunction() { // from class: com.oplus.aiunit.vision.qqk
            @Override // org.apache.commons.io.function.IOBiFunction
            public final Object apply(Object obj, Object obj2) {
                return SimplePathVisitor.this.lambda$new$0((Path) obj, (IOException) obj2);
            }
        };
    }

    /* access modifiers changed from: private */
    public /* synthetic */ FileVisitResult lambda$new$0(Object obj, IOException iOException) {
        return super.visitFileFailed((SimplePathVisitor) obj, iOException);
    }

    public FileVisitResult visitFileFailed(Path path, IOException iOException) {
        return this.visitFileFailedFunction.apply(path, iOException);
    }

    public SimplePathVisitor(IOBiFunction<Path, IOException, FileVisitResult> iOBiFunction) {
        Objects.requireNonNull(iOBiFunction, "visitFileFailed");
        this.visitFileFailedFunction = iOBiFunction;
    }
}
