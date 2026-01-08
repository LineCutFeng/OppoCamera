package com.oplus.aiunit.vision;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: CPUInfoUtils.kt */
@SourceDebugExtension({"SMAP\nCPUInfoUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CPUInfoUtils.kt\ncom/oplus/gallery/foundation/util/cpu/CPUInfoUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1#2:213\n*E\n"})
/* loaded from: classes9.dex */
public final class an2 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f1996a = LazyKt.lazy(e.INSTANCE);
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);
    public static final Lazy c = LazyKt.lazy(f.INSTANCE);
    public static final Lazy d = LazyKt.lazy(g.INSTANCE);
    public static final Lazy e = LazyKt.lazy(c.INSTANCE);
    public static final Lazy f = LazyKt.lazy(d.INSTANCE);
    public static final Lazy g = LazyKt.lazy(a.INSTANCE);

    /* compiled from: CPUInfoUtils.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Pattern> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Pattern invoke() {
            return Pattern.compile("KONA");
        }
    }

    /* compiled from: CPUInfoUtils.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Pattern> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Pattern invoke() {
            return Pattern.compile("MSM\\s*\\w+");
        }
    }

    /* compiled from: CPUInfoUtils.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Pattern> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Pattern invoke() {
            return Pattern.compile("MT\\s*\\w+\\s*\\W+\\s*\\w+");
        }
    }

    /* compiled from: CPUInfoUtils.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Pattern> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Pattern invoke() {
            return Pattern.compile("MT\\s*\\w+");
        }
    }

    /* compiled from: CPUInfoUtils.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Pattern> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Pattern invoke() {
            return Pattern.compile("^D[a-zA-Z0-9\\s+-]+$");
        }
    }

    /* compiled from: CPUInfoUtils.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Pattern> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Pattern invoke() {
            return Pattern.compile("SDM\\w*\\s*\\w+");
        }
    }

    /* compiled from: CPUInfoUtils.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Pattern> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Pattern invoke() {
            return Pattern.compile("SM\\s*\\w+");
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:10:0x0021 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:12:0x0025 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:74:0x00f8 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x004b */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x0129 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x013f  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String a(kotlin.jvm.functions.Function0<java.lang.String>... r11) {
        /*
        // Method dump skipped, instructions count: 379
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.an2.a(kotlin.jvm.functions.Function0[]):java.lang.String");
    }

    @JvmStatic
    public static final String b(String str) {
        boolean z;
        boolean z2 = true;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        if (!(StringsKt__StringsKt.contains$default(str, "MSM", false, 2, (Object) null)) && !(StringsKt__StringsKt.contains$default(str, "SDM", false, 2, (Object) null)) && !(StringsKt__StringsKt.contains$default(str, "SM", false, 2, (Object) null)) && !(StringsKt__StringsKt.contains$default(str, "MT", false, 2, (Object) null)) && !(StringsKt__StringsKt.contains$default(str, "KONA", false, 2, (Object) null)) && !(StringsKt__StringsJVMKt.startsWith$default(str, "D", false, 2, null))) {
            z2 = false;
        }
        if (z2) {
            Object value = b.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Matcher matcher = ((Pattern) value).matcher(str);
            if (matcher.find()) {
                String group = matcher.group(0);
                if (group != null) {
                    return new Regex("\\s*").replace(group, "");
                }
                return null;
            }
            Object value2 = c.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            Matcher matcher2 = ((Pattern) value2).matcher(str);
            if (matcher2.find()) {
                String group2 = matcher2.group(0);
                if (group2 != null) {
                    return StringsKt.trim((CharSequence) group2).toString();
                }
                return null;
            }
            Object value3 = d.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            Matcher matcher3 = ((Pattern) value3).matcher(str);
            if (matcher3.find()) {
                String group3 = matcher3.group(0);
                if (group3 != null) {
                    return new Regex("\\s*").replace(group3, "");
                }
                return null;
            }
            Object value4 = e.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            Matcher matcher4 = ((Pattern) value4).matcher(str);
            if (matcher4.find()) {
                String group4 = matcher4.group(0);
                if (group4 != null) {
                    return new Regex("\\s*").replace(group4, "");
                }
                return null;
            }
            Object value5 = f.getValue();
            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
            Matcher matcher5 = ((Pattern) value5).matcher(str);
            if (matcher5.find()) {
                String group5 = matcher5.group(0);
                if (group5 != null) {
                    return new Regex("\\s*").replace(group5, "");
                }
                return null;
            }
            Object value6 = f1996a.getValue();
            Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
            Matcher matcher6 = ((Pattern) value6).matcher(str);
            if (matcher6.find()) {
                return matcher6.group(0);
            }
            Object value7 = g.getValue();
            Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
            if (((Pattern) value7).matcher(str).find()) {
                kg8.e("CPUInfoUtils", "getCpuPartNumber, partNumber: KONA", null);
                return "KONA";
            }
        }
        return null;
    }
}
