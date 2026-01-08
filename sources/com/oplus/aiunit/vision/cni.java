package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.aiask.AIAskManager;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* compiled from: RegexUtil.kt */
/* loaded from: classes7.dex */
public final class cni {

    /* renamed from: a  reason: collision with root package name */
    public static final List<String> f2913a = CollectionsKt.listOf((Object[]) new String[]{"天安门", "之旅", "之行", "万圣节"});

    @JvmStatic
    public static final boolean a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "rawQuery");
        Intrinsics.checkNotNullParameter(str2, "completedQuery");
        return new Regex(eq.a(str, "(年|月|日|节)?")).matches(str2);
    }

    @JvmStatic
    public static final boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        return new Regex("^[a-zA-Z0-9\\p{Punct}]+$").matches(str);
    }
}
