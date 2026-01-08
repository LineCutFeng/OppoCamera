package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.state.Interpolator;
import androidx.constraintlayout.core.state.Transition;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.uzl;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import org.apache.commons.io.function.IOQuadFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class bdj implements Interpolator, haa, uzl.a, IOQuadFunction {
    public static String b(String str, Class cls) {
        return str + cls;
    }

    @Override // org.apache.commons.io.function.IOQuadFunction
    public Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
        return Files.write((Path) obj, (Iterable) obj2, (Charset) obj3, (OpenOption[]) obj4);
    }

    @Override // com.oplus.aiunit.vision.haa
    public boolean check() {
        return jle.o.b();
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f) {
        return Transition.e(f);
    }

    @Override // com.oplus.aiunit.vision.uzl.a
    public void onResult(int i) {
        sum.a("autoDownloadThemeInWifi, onResult: success = false, msg = ", i, "VideoEditorModuleDM", null);
    }
}
