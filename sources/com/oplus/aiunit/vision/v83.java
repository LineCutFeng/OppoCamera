package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.bv4;
import com.oplus.tbl.exoplayer2.Bundleable;
import com.oplus.tbl.exoplayer2.util.VideoSize;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import org.apache.commons.io.function.IOTriFunction;
import org.apache.commons.io.function.IOUnaryOperator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class v83 implements bv4.b, bkl, Bundleable.Creator, IOTriFunction, IOUnaryOperator {
    public static String a(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static void f(String str, Throwable th, String str2, int i, Throwable th2) {
        kg8.l(str2, i, str + th, th2);
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        return IOUnaryOperator.e(obj);
    }

    @Override // com.oplus.aiunit.vision.bv4.b
    public void b(Long l) {
        uci uci = uci.f10755a;
    }

    @Override // com.oplus.tbl.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        return VideoSize.fromBundle(bundle);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public Object get() {
        return "appId is empty";
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        return Files.write((Path) obj, (byte[]) obj2, (OpenOption[]) obj3);
    }
}
