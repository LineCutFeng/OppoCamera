package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.ale;
import com.oplus.aiunit.vision.i4a;
import com.oplus.backup.sdk.component.plugin.AbstractPlugin;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OtherAlbumSetBRComponent.kt */
/* loaded from: classes9.dex */
public final class xke implements i4a {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f12161a = {"bucket_id", "attribute"};

    /* compiled from: OtherAlbumSetBRComponent.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        @SerializedName("otherAlbumSetTable")

        /* renamed from: a  reason: collision with root package name */
        private List<ale.a> f12162a;

        public final List<ale.a> a() {
            return this.f12162a;
        }

        public final void b(ArrayList arrayList) {
            this.f12162a = arrayList;
        }
    }

    public static void e(List list) {
        if (list.isEmpty()) {
            kg8.b("OtherAlbumSetBRComponent", 3, "otherAlbumSetItems is empty.");
            return;
        }
        synchronized (ale.f1978a) {
            Intrinsics.checkNotNullParameter(list, "albumSetItems");
            if (ale.c.isEmpty()) {
                ale.c = CollectionsKt.toMutableList((Collection) pdb.a(ale.a[].class, ale.b));
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ale.a aVar = (ale.a) it.next();
                if (!ale.c.contains(aVar)) {
                    ale.c.add(aVar);
                }
            }
            pdb.b(ale.b, ale.c);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x00dc A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00e0 A[ORIG_RETURN, RETURN] */
    @Override // com.oplus.aiunit.vision.i4a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a(android.content.Context r10, com.oplus.backup.sdk.component.plugin.AbstractPlugin r11, java.lang.String r12) {
        /*
            r9 = this;
            java.lang.String r9 = "OtherAlbumSetBRComponent"
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r10 = "rootPath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r10)
            java.lang.String r10 = "plugin"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r10)
            com.oplus.aiunit.vision.xke$a r10 = new com.oplus.aiunit.vision.xke$a
            r10.<init>()
            java.lang.String r0 = "getBackupOtherAlbumSetItems, count: "
            r1 = 0
            r2 = 3
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch: all -> 0x0096
            com.oplus.aiunit.vision.ebi$a r3 = new com.oplus.aiunit.vision.ebi$a     // Catch: all -> 0x0096
            r3.<init>()     // Catch: all -> 0x0096
            r3.f6623a = r1     // Catch: all -> 0x0096
            r4 = 16
            r3.b = r4     // Catch: all -> 0x0096
            java.lang.String[] r4 = com.oplus.aiunit.vision.xke.f12161a     // Catch: all -> 0x0096
            r3.f = r4     // Catch: all -> 0x0096
            com.oplus.aiunit.vision.e93 r4 = new com.oplus.aiunit.vision.e93     // Catch: all -> 0x0096
            r4.<init>()     // Catch: all -> 0x0096
            r3.m = r4     // Catch: all -> 0x0096
            com.oplus.aiunit.vision.ebi r4 = new com.oplus.aiunit.vision.ebi     // Catch: all -> 0x0096
            r4.<init>(r3)     // Catch: all -> 0x0096
            java.lang.Object r3 = r4.a()     // Catch: all -> 0x0096
            android.database.Cursor r3 = (android.database.Cursor) r3     // Catch: all -> 0x0096
            r4 = 0
            if (r3 == 0) goto L_0x0091
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: all -> 0x0096
            java.io.Closeable r3 = (java.io.Closeable) r3     // Catch: all -> 0x0096
            r5 = r3
            android.database.Cursor r5 = (android.database.Cursor) r5     // Catch: all -> 0x008a
            int r6 = r5.getCount()     // Catch: all -> 0x008a
            if (r6 > 0) goto L_0x0056
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: all -> 0x008a
            r0.<init>()     // Catch: all -> 0x008a
            goto L_0x0086
        L_0x0056:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x008a
            r6.<init>(r0)     // Catch: all -> 0x008a
            int r0 = r5.getCount()     // Catch: all -> 0x008a
            r6.append(r0)     // Catch: all -> 0x008a
            java.lang.String r0 = r6.toString()     // Catch: all -> 0x008a
            com.oplus.aiunit.vision.kg8.b(r9, r2, r0)     // Catch: all -> 0x008a
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: all -> 0x008a
            r0.<init>()     // Catch: all -> 0x008a
        L_0x006e:
            boolean r6 = r5.moveToNext()     // Catch: all -> 0x008a
            if (r6 == 0) goto L_0x0086
            com.oplus.aiunit.vision.ale$a r6 = new com.oplus.aiunit.vision.ale$a     // Catch: all -> 0x008a
            int r7 = r5.getInt(r1)     // Catch: all -> 0x008a
            r8 = 1
            int r8 = r5.getInt(r8)     // Catch: all -> 0x008a
            r6.<init>(r7, r8)     // Catch: all -> 0x008a
            r0.add(r6)     // Catch: all -> 0x008a
            goto L_0x006e
        L_0x0086:
            kotlin.io.CloseableKt.closeFinally(r3, r4)     // Catch: all -> 0x0096
            goto L_0x00b1
        L_0x008a:
            r0 = move-exception
            throw r0     // Catch: all -> 0x008c
        L_0x008c:
            r4 = move-exception
            kotlin.io.CloseableKt.closeFinally(r3, r0)     // Catch: all -> 0x0096
            throw r4     // Catch: all -> 0x0096
        L_0x0091:
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r4)     // Catch: all -> 0x0096
            goto L_0x00a1
        L_0x0096:
            r0 = move-exception
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
        L_0x00a1:
            java.lang.Throwable r0 = kotlin.Result.m102exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x00ac
            java.lang.String r3 = "getBackupOtherAlbumSetItems, error:"
            com.oplus.aiunit.vision.kg8.l(r9, r2, r3, r0)
        L_0x00ac:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L_0x00b1:
            r10.b(r0)
            java.lang.String r10 = com.oplus.aiunit.vision.ydb.h(r10)
            java.lang.String r10 = r10.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r12)
            java.lang.String r12 = "/Gallery/Albums/OtherSetTable.json"
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            java.io.FileDescriptor r11 = r11.getFileDescriptor(r12)
            boolean r11 = com.oplus.aiunit.vision.ehc.o(r11, r10)
            com.oplus.aiunit.vision.v8n r12 = com.oplus.aiunit.vision.v8n.f11143a
            r12.C(r1, r9, r10, r11)
            if (r11 == 0) goto L_0x00e0
            java.lang.String r9 = "success"
            goto L_0x00e2
        L_0x00e0:
            java.lang.String r9 = "io_exception"
        L_0x00e2:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xke.a(android.content.Context, com.oplus.backup.sdk.component.plugin.AbstractPlugin, java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x007b A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.i4a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String b(android.content.Context r2, com.oplus.backup.sdk.component.plugin.AbstractPlugin r3, java.lang.String r4) {
        /*
            r1 = this;
            java.lang.String r1 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            java.lang.String r1 = "rootPath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            java.lang.String r1 = "plugin"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r4)
            java.lang.String r2 = com.oplus.aiunit.vision.tt7.c
            r1.append(r2)
            java.lang.String r2 = "/Gallery/Albums/OtherSetTable.json"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.io.FileDescriptor r1 = r3.getFileDescriptor(r1)
            java.lang.String r1 = com.oplus.aiunit.vision.ehc.j(r1)
            if (r1 == 0) goto L_0x007f
            java.lang.String r2 = "OtherAlbumSetBRComponent"
            r3 = 1
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x0059
            java.lang.Class<com.oplus.aiunit.vision.xke$a> r4 = com.oplus.aiunit.vision.xke.a.class
            java.lang.Object r4 = com.oplus.aiunit.vision.ydb.c(r1, r4)     // Catch: all -> 0x0059
            com.oplus.aiunit.vision.xke$a r4 = (com.oplus.aiunit.vision.xke.a) r4     // Catch: all -> 0x0059
            if (r4 != 0) goto L_0x0041
            goto L_0x0079
        L_0x0041:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: all -> 0x0059
            java.util.List r4 = r4.a()     // Catch: all -> 0x0059
            if (r4 == 0) goto L_0x004d
            e(r4)     // Catch: all -> 0x0059
        L_0x004d:
            com.oplus.aiunit.vision.v8n r4 = com.oplus.aiunit.vision.v8n.f11143a     // Catch: all -> 0x0059
            r4.C(r3, r2, r1, r3)     // Catch: all -> 0x0059
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0059
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)     // Catch: all -> 0x0059
            goto L_0x0064
        L_0x0059:
            r1 = move-exception
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)
        L_0x0064:
            java.lang.Throwable r1 = kotlin.Result.m102exceptionOrNullimpl(r1)
            if (r1 == 0) goto L_0x0079
            r4 = 3
            java.lang.String r0 = "getBackupOtherAlbumSetItems, error:"
            com.oplus.aiunit.vision.kg8.l(r2, r4, r0, r1)
            com.oplus.aiunit.vision.v8n r1 = com.oplus.aiunit.vision.v8n.f11143a
            java.lang.String r4 = "cause is fail"
            r0 = 0
            r1.C(r3, r2, r4, r0)
            r3 = r0
        L_0x0079:
            if (r3 == 0) goto L_0x007f
            java.lang.String r1 = "success"
            return r1
        L_0x007f:
            java.lang.String r1 = "io_exception"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xke.b(android.content.Context, com.oplus.backup.sdk.component.plugin.AbstractPlugin, java.lang.String):java.lang.String");
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final aj1 c(AbstractPlugin abstractPlugin, String str) {
        return i4a.a.b(str, abstractPlugin);
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final aj1 d() {
        return i4a.a.a();
    }

    @Override // com.oplus.aiunit.vision.i4a
    public final void onCancel() {
    }
}
