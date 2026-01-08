package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumDataCacheManager.kt */
/* loaded from: classes8.dex */
public abstract class pub implements w2a {

    /* renamed from: a  reason: collision with root package name */
    public final String[] f8690a;

    public pub(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "projection");
        this.f8690a = strArr;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.qwb] */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00ab, code lost:
        if (r8 == null) goto L_0x00b5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.w2a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.qwb a(android.content.ContentValues r9) {
        /*
            r8 = this;
            java.lang.String r0 = "values"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "media_type"
            java.lang.Integer r0 = r9.getAsInteger(r0)
            r1 = 3
            r2 = 0
            if (r0 != 0) goto L_0x0014
            goto L_0x002a
        L_0x0014:
            int r0 = r0.intValue()
            java.lang.String r3 = "_id"
            java.lang.Integer r3 = r9.getAsInteger(r3)
            if (r3 != 0) goto L_0x0021
            goto L_0x002a
        L_0x0021:
            int r3 = r3.intValue()
            r4 = 1
            if (r0 == r4) goto L_0x0033
            if (r0 == r1) goto L_0x002c
        L_0x002a:
            r0 = r2
            goto L_0x0039
        L_0x002c:
            com.oplus.aiunit.vision.fue r0 = com.oplus.aiunit.vision.lxb.n0
            com.oplus.aiunit.vision.fue r0 = r0.c(r3)
            goto L_0x0039
        L_0x0033:
            com.oplus.aiunit.vision.fue r0 = com.oplus.aiunit.vision.uvb.q0
            com.oplus.aiunit.vision.fue r0 = r0.c(r3)
        L_0x0039:
            java.lang.String r3 = "LocalAlbumDataSyncStrategy"
            if (r0 == 0) goto L_0x00bf
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r4)
            java.lang.String[] r8 = r8.f8690a
            java.lang.String r4 = "projection"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r4)
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x006a
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: all -> 0x006a
            r4.<init>()     // Catch: all -> 0x006a
            int r5 = r8.length     // Catch: all -> 0x006a
            r6 = 0
        L_0x0053:
            if (r6 >= r5) goto L_0x0061
            r7 = r8[r6]     // Catch: all -> 0x006a
            java.lang.Object r7 = r9.get(r7)     // Catch: all -> 0x006a
            r4.add(r7)     // Catch: all -> 0x006a
            int r6 = r6 + 1
            goto L_0x0053
        L_0x0061:
            android.database.MatrixCursor r9 = new android.database.MatrixCursor     // Catch: all -> 0x006a
            r9.<init>(r8)     // Catch: all -> 0x006a
            r9.addRow(r4)     // Catch: all -> 0x006a
            goto L_0x0090
        L_0x006a:
            r8 = move-exception
            kotlin.Result$Companion r9 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r8)
            java.lang.Throwable r9 = kotlin.Result.m102exceptionOrNullimpl(r8)
            if (r9 == 0) goto L_0x0086
            com.oplus.aiunit.vision.vt4 r4 = new com.oplus.aiunit.vision.vt4
            r4.<init>(r9)
            r9 = 4
            java.lang.String r5 = "ContentValuesExt"
            com.oplus.aiunit.vision.kg8.s(r5, r1, r2, r4, r9)
        L_0x0086:
            boolean r9 = kotlin.Result.m105isFailureimpl(r8)
            if (r9 == 0) goto L_0x008d
            r8 = r2
        L_0x008d:
            r9 = r8
            android.database.Cursor r9 = (android.database.Cursor) r9
        L_0x0090:
            if (r9 == 0) goto L_0x00b5
            java.io.Closeable r9 = (java.io.Closeable) r9
            r8 = r9
            android.database.Cursor r8 = (android.database.Cursor) r8     // Catch: all -> 0x00ae
            boolean r4 = r8.moveToFirst()     // Catch: all -> 0x00ae
            if (r4 == 0) goto L_0x00a2
            com.oplus.aiunit.vision.qwb r8 = com.oplus.aiunit.vision.qwb.j0(r0, r8)     // Catch: all -> 0x00ae
            goto L_0x00a8
        L_0x00a2:
            com.oplus.aiunit.vision.mub r8 = com.oplus.aiunit.vision.mub.INSTANCE     // Catch: all -> 0x00ae
            com.oplus.aiunit.vision.kg8.H(r3, r1, r8)     // Catch: all -> 0x00ae
            r8 = r2
        L_0x00a8:
            kotlin.io.CloseableKt.closeFinally(r9, r2)
            if (r8 != 0) goto L_0x00bb
            goto L_0x00b5
        L_0x00ae:
            r8 = move-exception
            throw r8     // Catch: all -> 0x00b0
        L_0x00b0:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r9, r8)
            throw r0
        L_0x00b5:
            com.oplus.aiunit.vision.nub r8 = com.oplus.aiunit.vision.nub.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r3, r1, r8)
            r8 = r2
        L_0x00bb:
            if (r8 == 0) goto L_0x00bf
            r2 = r8
            goto L_0x00c4
        L_0x00bf:
            com.oplus.aiunit.vision.oub r8 = com.oplus.aiunit.vision.oub.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r3, r1, r8)
        L_0x00c4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pub.a(android.content.ContentValues):com.oplus.aiunit.vision.qwb");
    }

    @Override // com.oplus.aiunit.vision.w2a
    public final OperationType c(OperationType operationType, Pair<ContentValues, ContentValues> pair) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        Intrinsics.checkNotNullParameter(pair, "valueChangedPair");
        boolean b = wt4.b(pair.getFirst());
        ContentValues second = pair.getSecond();
        boolean z12 = true;
        if (second == null || !wt4.b(second)) {
            z = false;
        } else {
            z = true;
        }
        if (b || !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!b || z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!b && !z) {
            return null;
        }
        boolean a2 = wt4.a(pair.getFirst());
        ContentValues second2 = pair.getSecond();
        if (second2 != null) {
            z4 = wt4.a(second2);
        } else {
            z4 = a2;
        }
        if (!a2 || z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (a2 || !z4) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (a2 && z4) {
            return null;
        }
        boolean e = e(pair.getFirst());
        boolean e2 = e(pair.getSecond());
        if (e || !e2) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (!e || e2) {
            z8 = false;
        } else {
            z8 = true;
        }
        if (!e && !e2) {
            return null;
        }
        OperationType operationType2 = OperationType.INSERT_LOCAL;
        if (operationType == operationType2) {
            z9 = true;
        } else {
            z9 = false;
        }
        OperationType operationType3 = OperationType.DELETE_LOCAL;
        if (operationType == operationType3) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z9 || (!z10 && (z3 || z6 || z8))) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            return operationType2;
        }
        if (!z10 && !z2 && !z5 && !z7) {
            z12 = false;
        }
        if (z12) {
            return operationType3;
        }
        return OperationType.UPDATE_LOCAL;
    }

    public abstract boolean e(ContentValues contentValues);
}
