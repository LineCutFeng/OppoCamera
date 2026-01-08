package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: BaseAlbumSetSqlGenerator.kt */
@SourceDebugExtension({"SMAP\nBaseAlbumSetSqlGenerator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAlbumSetSqlGenerator.kt\ncom/oplus/gallery/foundation/database/album/query/generator/scene/group/BaseAlbumSetSqlGenerator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
/* loaded from: classes9.dex */
public abstract class mm1 {
    public static void a(ErrorCode errorCode, acb acb, ErrorCode errorCode2) {
        Intrinsics.checkNotNull(errorCode);
        acb.getClass();
        Intrinsics.checkNotNullParameter(errorCode2, "<set-?>");
    }

    public static Integer b(Uri uri, String str) {
        boolean z;
        String queryParameter = uri.getQueryParameter(str);
        if (queryParameter == null) {
            return null;
        }
        if (StringsKt.trim((CharSequence) queryParameter).toString().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            queryParameter = null;
        }
        if (queryParameter != null) {
            return Integer.valueOf(Integer.parseInt(queryParameter));
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00bb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String c(android.net.Uri r6, java.lang.String[] r7, android.os.Bundle r8) {
        /*
            r5 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x00a9
            java.lang.String r1 = "album_set_scene_condition"
            java.lang.String r1 = r6.getQueryParameter(r1)     // Catch: all -> 0x00a9
            if (r1 == 0) goto L_0x00a3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: all -> 0x00a9
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: all -> 0x00a9
            r2 = 0
            java.lang.String r3 = "exclude_album_flags"
            java.lang.Integer r3 = b(r6, r3)     // Catch: all -> 0x004c
            if (r3 == 0) goto L_0x002a
            int r3 = r3.intValue()     // Catch: all -> 0x004c
            java.lang.String r4 = "excludeAlbumFlag"
            r8.putInt(r4, r3)     // Catch: all -> 0x004c
        L_0x002a:
            java.lang.String r3 = "include_album_flags"
            java.lang.Integer r3 = b(r6, r3)     // Catch: all -> 0x004c
            if (r3 == 0) goto L_0x003b
            int r3 = r3.intValue()     // Catch: all -> 0x004c
            java.lang.String r4 = "includeAlbumFlag"
            r8.putInt(r4, r3)     // Catch: all -> 0x004c
        L_0x003b:
            java.lang.String r3 = "AlbumDistinct"
            java.lang.String r4 = "distinct"
            boolean r4 = r6.getBooleanQueryParameter(r4, r2)     // Catch: all -> 0x004c
            r8.putBoolean(r3, r4)     // Catch: all -> 0x004c
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: all -> 0x004c
            kotlin.Result.m99constructorimpl(r3)     // Catch: all -> 0x004c
            goto L_0x0056
        L_0x004c:
            r3 = move-exception
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x00a9
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)     // Catch: all -> 0x00a9
            kotlin.Result.m99constructorimpl(r3)     // Catch: all -> 0x00a9
        L_0x0056:
            com.oplus.aiunit.vision.vka r5 = r5.d(r1)     // Catch: all -> 0x00a9
            if (r5 == 0) goto L_0x00a3
            java.lang.String r1 = "queryOperation"
            java.lang.String r6 = r6.getQueryParameter(r1)     // Catch: all -> 0x008e
            if (r6 == 0) goto L_0x0085
            int r6 = java.lang.Integer.parseInt(r6)     // Catch: all -> 0x008e
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: all -> 0x008e
            int r1 = r6.intValue()     // Catch: all -> 0x008e
            r3 = 2
            if (r1 != r3) goto L_0x0075
            r2 = 1
        L_0x0075:
            if (r2 == 0) goto L_0x0078
            goto L_0x0079
        L_0x0078:
            r6 = r0
        L_0x0079:
            if (r6 == 0) goto L_0x0085
            r6.intValue()     // Catch: all -> 0x008e
            java.lang.String r6 = r5.a(r8)     // Catch: all -> 0x008e
            if (r6 == 0) goto L_0x0085
            goto L_0x0089
        L_0x0085:
            java.lang.String r6 = r5.b(r8, r7)     // Catch: all -> 0x008e
        L_0x0089:
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r6)     // Catch: all -> 0x008e
            goto L_0x0099
        L_0x008e:
            r5 = move-exception
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch: all -> 0x00a9
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)     // Catch: all -> 0x00a9
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x00a9
        L_0x0099:
            boolean r6 = kotlin.Result.m105isFailureimpl(r5)     // Catch: all -> 0x00a9
            if (r6 == 0) goto L_0x00a0
            r5 = r0
        L_0x00a0:
            java.lang.String r5 = (java.lang.String) r5     // Catch: all -> 0x00a9
            goto L_0x00a4
        L_0x00a3:
            r5 = r0
        L_0x00a4:
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x00a9
            goto L_0x00b4
        L_0x00a9:
            r5 = move-exception
            kotlin.Result$Companion r6 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)
        L_0x00b4:
            boolean r6 = kotlin.Result.m105isFailureimpl(r5)
            if (r6 == 0) goto L_0x00bb
            goto L_0x00bc
        L_0x00bb:
            r0 = r5
        L_0x00bc:
            java.lang.String r0 = (java.lang.String) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mm1.c(android.net.Uri, java.lang.String[], android.os.Bundle):java.lang.String");
    }

    public abstract vka d(int i);
}
