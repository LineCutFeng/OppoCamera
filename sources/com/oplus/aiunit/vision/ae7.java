package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.meicam.sdk.NvsARFaceContext;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* compiled from: ExifTagParser.kt */
/* loaded from: classes9.dex */
public final class ae7 {

    /* renamed from: a  reason: collision with root package name */
    public static final ae7 f1894a = new ae7();

    /* compiled from: ExifTagParser.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Long $jsonTagFlags;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Long l) {
            super(0);
            this.$jsonTagFlags = l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<parseTagFlags> jsonTagFlags=" + this.$jsonTagFlags;
        }
    }

    /* compiled from: ExifTagParser.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $exifTagValue;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.$exifTagValue = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("parseTagFlags failed exifTagValue:"), this.$exifTagValue, " return INVALID!");
        }
    }

    @JvmStatic
    public static final String a(String str, String[] strArr) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "exifTagValue");
        Intrinsics.checkNotNullParameter(strArr, "tagflagsPrefixes");
        if (strArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        for (String str2 : strArr) {
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (StringsKt__StringsKt.contains$default(lowerCase, lowerCase2, false, 2, (Object) null)) {
                return str2;
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006c A[RETURN] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final long b(android.media.ExifInterface r3, java.io.FileDescriptor r4, java.lang.String[] r5) {
        /*
            java.lang.String r0 = "exifInterface"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "tagflagsPrefixes"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "UserComment"
            java.lang.String r3 = r3.getAttribute(r0)
            if (r3 == 0) goto L_0x0018
            long r3 = c(r3, r5)
            return r3
        L_0x0018:
            com.oplus.aiunit.vision.ae7 r3 = com.oplus.aiunit.vision.ae7.f1894a
            r3.getClass()
            r3 = 0
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: all -> 0x004d
            if (r4 == 0) goto L_0x0048
            int r0 = android.system.OsConstants.SEEK_SET     // Catch: all -> 0x004d
            r1 = 0
            android.system.Os.lseek(r4, r1, r0)     // Catch: all -> 0x004d
            java.io.BufferedInputStream r0 = new java.io.BufferedInputStream     // Catch: all -> 0x004d
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: all -> 0x004d
            r1.<init>(r4)     // Catch: all -> 0x004d
            r0.<init>(r1)     // Catch: all -> 0x004d
            com.oplus.aiunit.vision.ahe r4 = new com.oplus.aiunit.vision.ahe     // Catch: all -> 0x004d
            r4.<init>()     // Catch: all -> 0x004d
            r4.k(r0)     // Catch: all -> 0x004d
            int r0 = com.oplus.aiunit.vision.ahe.g0     // Catch: all -> 0x004d
            com.oplus.aiunit.vision.ehe r4 = r4.i(r0)     // Catch: all -> 0x004d
            if (r4 == 0) goto L_0x0065
            java.lang.String r3 = r4.f()     // Catch: all -> 0x004d
            goto L_0x0065
        L_0x0048:
            java.lang.Object r4 = kotlin.Result.m99constructorimpl(r3)     // Catch: all -> 0x004d
            goto L_0x0058
        L_0x004d:
            r4 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m99constructorimpl(r4)
        L_0x0058:
            java.lang.Throwable r4 = kotlin.Result.m102exceptionOrNullimpl(r4)
            if (r4 == 0) goto L_0x0065
            java.lang.String r0 = "ExifTagParser"
            java.lang.String r1 = "getUserCommentByOplusExifInterface, e:"
            com.oplus.aiunit.vision.kg8.K(r0, r1, r4)
        L_0x0065:
            if (r3 == 0) goto L_0x006c
            long r3 = c(r3, r5)
            return r3
        L_0x006c:
            r3 = -1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ae7.b(android.media.ExifInterface, java.io.FileDescriptor, java.lang.String[]):long");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r11v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v11, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final long c(String str, String[] strArr) {
        boolean z;
        Long l;
        Long l2;
        String str2;
        Intrinsics.checkNotNullParameter(strArr, "tagFlagsPrefixes");
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return -1;
        }
        String a2 = a(str, strArr);
        Long l3 = null;
        ae7 ae7 = f1894a;
        if (a2 != null) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Intrinsics.checkNotNullParameter(a2, TtmlNode.RUBY_DELIMITER);
            Intrinsics.checkNotNullParameter(str, "missingDelimiterValue");
            int i = StringsKt__StringsKt.indexOf$default((CharSequence) str, a2, 0, true, 2, (Object) null);
            int i2 = -1;
            if (i == -1) {
                str2 = str;
            } else {
                str2 = str.substring(a2.length() + i);
                Intrinsics.checkNotNullExpressionValue(str2, "substring(...)");
            }
            ae7.getClass();
            Intrinsics.checkNotNullParameter(str2, "exifTagWithoutPrefix");
            if (!TextUtils.isEmpty(str2)) {
                int length = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        break;
                    } else if (!Character.isDigit(str2.charAt(i3))) {
                        i2 = i3;
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i2 > 0) {
                    str2 = str2.substring(0, i2);
                    Intrinsics.checkNotNullExpressionValue(str2, "substring(...)");
                }
                try {
                    l3 = Long.valueOf(Long.parseLong(str2));
                } catch (NumberFormatException e) {
                    kg8.K("ExifTagParser", "subTagFlags failed! tagFlags: " + str2 + " error: " + e, null);
                }
            }
            if (l3 != null) {
                return l3.longValue();
            }
            kg8.H("ExifTagParser", 3, new b(str));
            return -1;
        }
        ae7.getClass();
        try {
            Result.Companion companion = Result.Companion;
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("oplustag")) {
                l2 = StringsKt.toLongOrNull(jSONObject.get("oplustag").toString());
            } else {
                kg8.H("ExifTagParser", 3, new yd7("oplustag"));
                l2 = null;
            }
            l = Result.m99constructorimpl(l2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            l = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(l) != null) {
            kg8.s("ExifTagParser", 3, null, zd7.INSTANCE, 4);
        }
        if (!Result.m105isFailureimpl(l)) {
            l3 = l;
        }
        Long l4 = l3;
        kg8.c("ExifTagParser", 5, new a(l4));
        if (l4 == null || l4.longValue() < 0) {
            return -1;
        }
        return l4.longValue() & NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS;
    }
}
