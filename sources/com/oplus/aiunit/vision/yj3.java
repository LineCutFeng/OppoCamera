package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.text.Regex;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class yj3 {
    public static Long a(long j) {
        return Long.valueOf(System.currentTimeMillis() - j);
    }

    public static List b(String str, String str2, int i) {
        return new Regex(str).split(str2, i);
    }
}
