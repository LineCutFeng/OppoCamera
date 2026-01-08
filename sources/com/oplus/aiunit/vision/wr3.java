package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.vision.jle;
import java.nio.file.Files;
import java.nio.file.Path;
import org.apache.commons.io.function.IOFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class wr3 implements haa, bkl, IOFunction {
    public static String a(long j, StringBuilder sb) {
        sb.append(System.currentTimeMillis() - j);
        return sb.toString();
    }

    public static String b(StringBuilder sb, Integer num, char c) {
        sb.append(num);
        sb.append(c);
        return sb.toString();
    }

    public static void f(Integer num, ContentValues contentValues, String str) {
        contentValues.put(str, Integer.valueOf(num.intValue()));
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        return Files.readAllLines((Path) obj);
    }

    @Override // com.oplus.aiunit.vision.haa
    public boolean check() {
        return jle.m0.b();
    }

    @Override // com.oplus.aiunit.vision.bkl
    public Object get() {
        return "onPause() called without context.";
    }
}
