package com.oplus.aiunit.vision;

import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: ServerHostResponse.kt */
/* loaded from: classes6.dex */
public final class xyj {

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, String> f12327a;
    public final boolean b;
    public final String c;
    public final String d;

    /* compiled from: ServerHostResponse.kt */
    /* loaded from: classes6.dex */
    public static final class a {
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Map, java.lang.String] */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v3 */
        /* JADX WARNING: Removed duplicated region for block: B:42:0x0109  */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static com.oplus.aiunit.vision.xyj a(java.lang.String r18, java.lang.String r19, com.oplus.aiunit.vision.eka r20, boolean r21, com.oplus.aiunit.vision.wb7 r22, com.oplus.aiunit.vision.j0c r23) {
            /*
            // Method dump skipped, instructions count: 606
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xyj.a.a(java.lang.String, java.lang.String, com.oplus.aiunit.vision.eka, boolean, com.oplus.aiunit.vision.wb7, com.oplus.aiunit.vision.j0c):com.oplus.aiunit.vision.xyj");
        }
    }

    public xyj(Map<String, String> map, boolean z, String str, String str2) {
        this.f12327a = map;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public final String toString() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.US;
        return dob.a(new Object[0], 0, locale, "success:" + this.b + ", msg:" + this.d + ". body:\n" + this.c, "java.lang.String.format(locale, format, *args)");
    }
}
