package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import com.oplus.aiunit.vision.bv4;
import com.oplus.tblplayer.processor.HomoMatrixTransformation;
import java.io.InputStream;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import org.apache.commons.io.function.IOTriFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class ms implements bv4.b, HomoMatrixTransformation.SamplerTextureMatrixProvider, IOTriFunction {
    public static /* synthetic */ void a(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        return Long.valueOf(Files.copy((InputStream) obj, (Path) obj2, (CopyOption[]) obj3));
    }

    @Override // com.oplus.tblplayer.processor.HomoMatrixTransformation.SamplerTextureMatrixProvider
    public Matrix getMatrix(long j) {
        return HomoMatrixTransformation.lambda$static$0(j);
    }

    @Override // com.oplus.aiunit.vision.bv4.b
    public void b(Long l) {
    }
}
