package com.oplus.aiunit.vision;

import android.view.SurfaceView;
import com.oplus.tbl.exoplayer2.DebugViewProvider;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import org.apache.commons.io.function.IOTriFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class k85 implements DebugViewProvider, IOTriFunction {
    public static void b(String str, Exception exc, String str2) {
        kg8.n(str2, str + exc);
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        return Files.move((Path) obj, (Path) obj2, (CopyOption[]) obj3);
    }

    @Override // com.oplus.tbl.exoplayer2.DebugViewProvider
    public SurfaceView getDebugPreviewSurfaceView(int i, int i2) {
        return DebugViewProvider.a(i, i2);
    }
}
