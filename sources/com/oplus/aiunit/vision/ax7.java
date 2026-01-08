package com.oplus.aiunit.vision;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.io.IOUtils;

/* compiled from: FileUtils.kt */
/* loaded from: classes4.dex */
public final class ax7 {

    /* renamed from: a  reason: collision with root package name */
    public static final Pattern f2129a = Pattern.compile("(?i)^/storage/(?:emulated/[0-9]+/|[^/]+/)");

    public static String a(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = f2129a.matcher(str);
        Intrinsics.checkNotNullExpressionValue(matcher, "PATTERN_RELATIVE_PATH.matcher(data)");
        if (!matcher.find()) {
            return null;
        }
        int i = StringsKt__StringsKt.lastIndexOf$default(str, (char) IOUtils.DIR_SEPARATOR_UNIX, 0, false, 6, (Object) null);
        if (i == -1 || i < matcher.end()) {
            return "/";
        }
        String substring = str.substring(matcher.end(), i + 1);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }
}
