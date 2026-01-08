package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.local.set.c;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardCaseConstants.kt */
/* loaded from: classes8.dex */
public final class x53 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f11975a;
    public static final String b;
    public static final Pattern c;
    public static final Pattern d;

    static {
        StringBuilder sb = new StringBuilder();
        oj5 oj5 = c.O;
        sb.append(oj5.f());
        sb.append('%');
        f11975a = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        oj5 oj52 = c.P;
        sb2.append(oj52.f());
        sb2.append('%');
        b = sb2.toString();
        Pattern compile = Pattern.compile("(?i)(" + oj5.f() + ")([1-9][0-9]*)/", 2);
        Intrinsics.checkNotNullExpressionValue(compile, "compile(...)");
        c = compile;
        Pattern compile2 = Pattern.compile("(?i)(" + oj52.f() + ")([1-9][0-9]*)/", 2);
        Intrinsics.checkNotNullExpressionValue(compile2, "compile(...)");
        d = compile2;
    }
}
