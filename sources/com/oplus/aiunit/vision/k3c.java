package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.bsc;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import org.apache.commons.codec.language.bm.Rule;
import org.apache.commons.io.function.IOTriFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class k3c implements bsc.e, Rule.RPattern, IOTriFunction {
    public static void a(StringBuilder sb, boolean z, String str, Throwable th) {
        sb.append(z);
        kg8.e(str, sb.toString(), th);
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        return Files.createSymbolicLink((Path) obj, (Path) obj2, (FileAttribute[]) obj3);
    }

    @Override // org.apache.commons.codec.language.bm.Rule.RPattern
    public boolean isMatch(CharSequence charSequence) {
        return Rule.lambda$pattern$5(charSequence);
    }
}
