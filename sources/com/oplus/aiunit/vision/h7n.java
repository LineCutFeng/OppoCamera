package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: UriExt.kt */
/* loaded from: classes8.dex */
public final class h7n {
    public static final long a(Context context, Uri uri) {
        Object obj;
        Long l;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Long l2 = null;
        try {
            Result.Companion companion = Result.Companion;
            ParcelFileDescriptor b = b(context, uri);
            if (b != null) {
                l = Long.valueOf(b.getStatSize());
                CloseableKt.closeFinally(b, null);
            } else {
                l = null;
            }
            obj = Result.m99constructorimpl(l);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 == null) {
            l2 = obj;
        } else {
            cj.c("UriExt", r1, new g7n(uri));
        }
        Long l3 = l2;
        if (l3 != null) {
            return l3.longValue();
        }
        return -1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002b, code lost:
        if (r0.equals("content") == false) goto L_0x009c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x006f, code lost:
        if (r0.equals(com.oplus.dmp.sdk.BusinessConstants.AI_RECALL_RESOURCE_FILE) == false) goto L_0x009c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0072, code lost:
        r3 = r3.getContentResolver().openFileDescriptor(r4, com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode.MODE_READ.getMode());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0080, code lost:
        if (r3 == null) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x009b, code lost:
        throw new java.lang.IllegalArgumentException("Unsupported path from uri: '" + r4 + "'");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        return r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.os.ParcelFileDescriptor b(android.content.Context r3, android.net.Uri r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = r4.getScheme()
            if (r0 == 0) goto L_0x009c
            int r1 = r0.hashCode()
            r2 = 3143036(0x2ff57c, float:4.404332E-39)
            if (r1 == r2) goto L_0x0069
            r2 = 93121264(0x58ceaf0, float:1.3251839E-35)
            if (r1 == r2) goto L_0x002e
            r2 = 951530617(0x38b73479, float:8.735894E-5)
            if (r1 == r2) goto L_0x0025
            goto L_0x009c
        L_0x0025:
            java.lang.String r1 = "content"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x009c
            goto L_0x0072
        L_0x002e:
            java.lang.String r1 = "asset"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0037
            goto L_0x009c
        L_0x0037:
            android.content.ContentResolver r3 = r3.getContentResolver()
            java.lang.String r0 = c(r4)
            android.net.Uri r0 = android.net.Uri.parse(r0)
            com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode r1 = com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode.MODE_READ
            java.lang.String r1 = r1.getMode()
            android.os.ParcelFileDescriptor r3 = r3.openFileDescriptor(r0, r1)
            if (r3 == 0) goto L_0x0050
            goto L_0x009d
        L_0x0050:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "The provider('"
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = "') is crashed recently"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
        L_0x0069:
            java.lang.String r1 = "file"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0072
            goto L_0x009c
        L_0x0072:
            android.content.ContentResolver r3 = r3.getContentResolver()
            com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode r0 = com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode.MODE_READ
            java.lang.String r0 = r0.getMode()
            android.os.ParcelFileDescriptor r3 = r3.openFileDescriptor(r4, r0)
            if (r3 == 0) goto L_0x0083
            goto L_0x009d
        L_0x0083:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported path from uri: '"
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = "'"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
        L_0x009c:
            r3 = 0
        L_0x009d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.h7n.b(android.content.Context, android.net.Uri):android.os.ParcelFileDescriptor");
    }

    public static final String c(Uri uri) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        String scheme = uri.getScheme();
        if (scheme == null || scheme.hashCode() != 93121264 || !scheme.equals("asset")) {
            str = uri.getPath();
        } else {
            String path = uri.getPath();
            if (path == null || (str2 = StringsKt__StringsJVMKt.replace$default(path, "asset", "", false, 4, (Object) null)) == null) {
                str = null;
            } else {
                String str3 = File.separator;
                Intrinsics.checkNotNullExpressionValue(str3, "separator");
                str = StringsKt.removePrefix(str2, (CharSequence) str3);
            }
        }
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("Unsupported path from uri: '" + uri + "'");
    }
}
