package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.utils.AILog;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class it1 {
    public static KMutableProperty1 a(Class cls, String str, String str2, int i) {
        return Reflection.mutableProperty1(new MutablePropertyReference1Impl(cls, str, str2, i));
    }

    public static void b(Exception exc, StringBuilder sb, String str) {
        sb.append(exc.getMessage());
        AILog.e(str, sb.toString());
    }
}
