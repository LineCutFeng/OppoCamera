package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.BusinessConstants;
import com.videoeditor.requestconverter.utils.UriUtils;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: HomedPath.kt */
/* loaded from: classes8.dex */
public final class rz9 {

    /* renamed from: a  reason: collision with root package name */
    public final String f9702a;
    public final String b;
    public final String c;

    /* compiled from: HomedPath.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x0018, code lost:
            if (r0 == null) goto L_0x001a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static com.oplus.aiunit.vision.rz9 a(android.net.Uri r7) {
            /*
                java.lang.String r0 = "uri"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                java.lang.String r0 = r7.getScheme()
                if (r0 == 0) goto L_0x001a
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.String r0 = r0.toLowerCase(r1)
                java.lang.String r1 = "toLowerCase(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                if (r0 != 0) goto L_0x001c
            L_0x001a:
                java.lang.String r0 = "file"
            L_0x001c:
                java.lang.String r7 = r7.getPath()
                if (r7 == 0) goto L_0x008b
                java.lang.String r7 = c(r7)
                if (r7 == 0) goto L_0x008b
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
                java.lang.CharSequence r2 = kotlin.text.StringsKt.trim(r7)
                java.lang.String r2 = r2.toString()
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
                java.lang.CharSequence r7 = kotlin.text.StringsKt.trim(r7)
                java.lang.String r7 = r7.toString()
                java.lang.String r1 = "/"
                int r3 = kotlin.text.StringsKt.q(r7, r1)
                r4 = 0
                int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r4)
                java.lang.String r5 = "."
                int r5 = kotlin.text.StringsKt.q(r7, r5)
                r6 = 1
                if (r5 <= r3) goto L_0x005b
                int r7 = kotlin.text.StringsKt.getLastIndex(r7)
                if (r5 >= r7) goto L_0x005b
                r4 = r6
            L_0x005b:
                if (r4 == 0) goto L_0x0076
                int r7 = kotlin.text.StringsKt.q(r2, r1)
                if (r7 < 0) goto L_0x0076
                int r1 = kotlin.text.StringsKt.getLastIndex(r2)
                if (r7 >= r1) goto L_0x0076
                int r7 = r7 + r6
                int r1 = r2.length()
                java.lang.CharSequence r7 = kotlin.text.StringsKt.v(r2, r7, r1)
                java.lang.String r2 = r7.toString()
            L_0x0076:
                if (r2 == 0) goto L_0x008b
                java.lang.String r7 = "scheme"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r7)
                java.lang.String r7 = "home"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r7)
                com.oplus.aiunit.vision.rz9 r7 = new com.oplus.aiunit.vision.rz9
                java.lang.String r1 = ""
                r7.<init>(r0, r2, r1)
                return r7
            L_0x008b:
                java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "The path of Uri MUST NOT be empty"
                r7.<init>(r0)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rz9.a.a(android.net.Uri):com.oplus.aiunit.vision.rz9");
        }

        public static boolean b(String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            String lowerCase = StringsKt.trim((CharSequence) str).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if ((StringsKt__StringsJVMKt.startsWith$default(lowerCase, UriUtils.CONTENT_PREFIX, false, 2, null)) || (StringsKt__StringsJVMKt.startsWith$default(lowerCase, "asset://", false, 2, null)) || (StringsKt__StringsJVMKt.startsWith$default(lowerCase, "file://", false, 2, null))) {
                return true;
            }
            return false;
        }

        public static String c(String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            String lowerCase = StringsKt.trim((CharSequence) str).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.removePrefix(lowerCase, (CharSequence) UriUtils.CONTENT_PREFIX), (CharSequence) "asset://"), (CharSequence) "file://");
        }
    }

    public rz9(String str, String str2, String str3) {
        boolean z;
        boolean z2;
        boolean z3;
        String obj = StringsKt.trim((CharSequence) str).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        boolean z4 = true;
        if (Intrinsics.areEqual(lowerCase, "asset")) {
            z = true;
        } else {
            z = Intrinsics.areEqual(lowerCase, "content");
        }
        if (z) {
            z2 = true;
        } else {
            z2 = Intrinsics.areEqual(lowerCase, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        }
        if (z2) {
            this.f9702a = lowerCase;
            String lowerCase2 = StringsKt.trim((CharSequence) str2).toString().toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (lowerCase2.length() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                throw new IllegalArgumentException("Home MUST be specified");
            } else if (a.b(lowerCase2)) {
                throw new IllegalArgumentException("Home MUST NOT starts with a scheme");
            } else if (!Intrinsics.areEqual(lowerCase, "content") || !(StringsKt__StringsJVMKt.startsWith$default(lowerCase2, "/", false, 2, null))) {
                Intrinsics.checkNotNullParameter(lowerCase2, "<this>");
                String obj2 = StringsKt.trim((CharSequence) lowerCase2).toString();
                int coerceAtLeast = RangesKt.coerceAtLeast(StringsKt__StringsKt.lastIndexOf$default(obj2, "/", 0, false, 6, (Object) null), 0);
                int i = StringsKt__StringsKt.lastIndexOf$default(obj2, ".", 0, false, 6, (Object) null);
                if (!((i <= coerceAtLeast || i >= StringsKt.getLastIndex(obj2)) ? false : z4)) {
                    Intrinsics.checkNotNullParameter(lowerCase2, "<this>");
                    if (!(StringsKt__StringsKt.contains$default(StringsKt.trim((CharSequence) lowerCase2).toString(), "~", false, 2, (Object) null))) {
                        String lowerCase3 = StringsKt.trim((CharSequence) lowerCase2).toString().toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                        String c = a.c(lowerCase3);
                        Intrinsics.checkNotNullParameter(c, "<this>");
                        String obj3 = StringsKt.trim((CharSequence) c).toString();
                        int coerceAtLeast2 = RangesKt.coerceAtLeast(StringsKt__StringsKt.lastIndexOf$default(obj3, "/", 0, false, 6, (Object) null), 0);
                        int i2 = StringsKt__StringsKt.lastIndexOf$default(obj3, ".", 0, false, 6, (Object) null);
                        if (i2 > coerceAtLeast2 && i2 < StringsKt.getLastIndex(obj3)) {
                            obj3 = StringsKt__StringsKt.removeRange((CharSequence) obj3, i2, obj3.length()).toString();
                        }
                        this.b = Intrinsics.areEqual(lowerCase, "content") ? StringsKt.removePrefix(obj3, (CharSequence) "/") : obj3;
                        this.c = a(str3);
                        return;
                    }
                    throw new IllegalArgumentException("Home MUST NOT contains '~'");
                }
                throw new IllegalArgumentException(vdo.a(new StringBuilder("Home MUST be a directory, but '"), this.b, "'"));
            } else {
                throw new IllegalArgumentException("Home MUST NOT starts with '/' when Scheme is 'content'");
            }
        } else if (Intrinsics.areEqual(lowerCase, "")) {
            throw new IllegalArgumentException("Scheme MUST be specified");
        } else {
            throw new IllegalArgumentException(vdo.a(new StringBuilder("Scheme '"), this.f9702a, "' isn't support"));
        }
    }

    public final String a(String str) {
        boolean z;
        String lowerCase = StringsKt.trim((CharSequence) str).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!a.b(lowerCase)) {
            boolean z2 = true;
            if (this.f9702a.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z || !(StringsKt__StringsJVMKt.startsWith$default(lowerCase, "/", false, 2, null))) {
                if (this.b.length() != 0) {
                    z2 = false;
                }
                if (!z2 || !(StringsKt__StringsJVMKt.startsWith$default(a.c(lowerCase), "~/", false, 2, null))) {
                    return c(lowerCase);
                }
                throw new IllegalArgumentException("Path MUST NOT starts with '~' when Home isn't specified");
            }
            throw new IllegalArgumentException("Path MUST NOT starts with '/' when Home is specified");
        }
        throw new IllegalArgumentException("Home MUST NOT starts with a scheme");
    }

    public final rz9 b(String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        return new rz9(this.f9702a, this.b, c(a(str)));
    }

    public final String c(String str) {
        boolean z;
        String lowerCase = StringsKt.trim((CharSequence) str).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String c = a.c(lowerCase);
        if (this.b.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return c;
        }
        StringsKt.removePrefix(c, (CharSequence) "/");
        return StringsKt.removePrefix(c, (CharSequence) "~/");
    }

    public final String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9702a);
        sb.append("://");
        sb.append(this.b);
        String str = this.c;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (!(StringsKt__StringsKt.endsWith$default((CharSequence) sb, (CharSequence) "/", false, 2, (Object) null))) {
                sb.append("/");
            }
            sb.append(str);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "let(...)");
        return sb2;
    }
}
