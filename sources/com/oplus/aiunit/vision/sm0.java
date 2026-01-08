package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumTableManager.kt */
@SourceDebugExtension({"SMAP\nAlbumTableManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumTableManager.kt\ncom/oplus/gallery/foundation/database/album/AlbumTableManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,66:1\n1#2:67\n*E\n"})
/* loaded from: classes9.dex */
public final class sm0 {

    /* renamed from: a  reason: collision with root package name */
    public static final sm0 f9984a = new sm0();

    /* compiled from: AlbumTableManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $time;
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Uri uri, long j) {
            super(0);
            this.$uri = uri;
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("query:scene=");
            sb.append(this.$uri.getQueryParameter("album_set_scene_condition"));
            sb.append(" cost=");
            long j = this.$time;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: AlbumTableManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Uri uri) {
            super(0);
            this.$uri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "query: rawSql is empty " + this.$uri;
        }
    }

    /* compiled from: AlbumTableManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;
        final /* synthetic */ Ref.ObjectRef<String> $rawSql;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Throwable th, Ref.ObjectRef<String> objectRef) {
            super(0);
            this.$it = th;
            this.$rawSql = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "query: fail " + this.$it + ' ' + this.$rawSql.element;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r5v5. Raw type applied. Possible types: T */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v2, types: [T, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0065 A[Catch: all -> 0x008c, TryCatch #0 {all -> 0x008c, blocks: (B:3:0x0019, B:5:0x0023, B:9:0x0030, B:10:0x003c, B:11:0x0042, B:12:0x0048, B:14:0x004f, B:16:0x0055, B:18:0x0059, B:24:0x0065, B:26:0x006f, B:28:0x0075, B:29:0x007e, B:31:0x0087), top: B:42:0x0019 }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x007e A[Catch: all -> 0x008c, TryCatch #0 {all -> 0x008c, blocks: (B:3:0x0019, B:5:0x0023, B:9:0x0030, B:10:0x003c, B:11:0x0042, B:12:0x0048, B:14:0x004f, B:16:0x0055, B:18:0x0059, B:24:0x0065, B:26:0x006f, B:28:0x0075, B:29:0x007e, B:31:0x0087), top: B:42:0x0019 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00ac  */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.database.Cursor a(android.net.Uri r8, android.database.sqlite.SQLiteDatabase r9, java.lang.String[] r10, android.os.Bundle r11, android.os.CancellationSignal r12) {
        /*
            java.lang.String r0 = "AlbumTableManager"
            java.lang.String r1 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            java.lang.String r1 = "db"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            java.lang.String r2 = ""
            r1.element = r2
            r2 = 4
            r3 = 3
            r4 = 0
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch: all -> 0x008c
            java.lang.String r5 = "album_set_scene"
            java.lang.String r5 = r8.getQueryParameter(r5)     // Catch: all -> 0x008c
            if (r5 == 0) goto L_0x0086
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: all -> 0x008c
            int r5 = java.lang.Integer.parseInt(r5)     // Catch: all -> 0x008c
            if (r5 == 0) goto L_0x0048
            if (r5 == r3) goto L_0x0042
            if (r5 == r2) goto L_0x003c
            java.lang.String r6 = "AlbumTableQueryFactory"
            com.oplus.aiunit.vision.tm0 r7 = new com.oplus.aiunit.vision.tm0     // Catch: all -> 0x008c
            r7.<init>(r5)     // Catch: all -> 0x008c
            com.oplus.aiunit.vision.kg8.s(r6, r3, r4, r7, r2)     // Catch: all -> 0x008c
            r5 = r4
            goto L_0x004d
        L_0x003c:
            com.oplus.aiunit.vision.mkk r5 = new com.oplus.aiunit.vision.mkk     // Catch: all -> 0x008c
            r5.<init>()     // Catch: all -> 0x008c
            goto L_0x004d
        L_0x0042:
            com.oplus.aiunit.vision.cpc r5 = new com.oplus.aiunit.vision.cpc     // Catch: all -> 0x008c
            r5.<init>()     // Catch: all -> 0x008c
            goto L_0x004d
        L_0x0048:
            com.oplus.aiunit.vision.ufd r5 = new com.oplus.aiunit.vision.ufd     // Catch: all -> 0x008c
            r5.<init>()     // Catch: all -> 0x008c
        L_0x004d:
            if (r5 == 0) goto L_0x0054
            java.lang.String r10 = r5.c(r8, r10, r11)     // Catch: all -> 0x008c
            goto L_0x0055
        L_0x0054:
            r10 = r4
        L_0x0055:
            r1.element = r10     // Catch: all -> 0x008c
            if (r10 == 0) goto L_0x0062
            int r10 = r10.length()     // Catch: all -> 0x008c
            if (r10 != 0) goto L_0x0060
            goto L_0x0062
        L_0x0060:
            r10 = 0
            goto L_0x0063
        L_0x0062:
            r10 = 1
        L_0x0063:
            if (r10 != 0) goto L_0x007e
            long r10 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x008c
            T r5 = r1.element     // Catch: all -> 0x008c
            java.lang.String r5 = (java.lang.String) r5     // Catch: all -> 0x008c
            if (r5 == 0) goto L_0x0074
            android.database.Cursor r9 = r9.rawQuery(r5, r4, r12)     // Catch: all -> 0x008c
            goto L_0x0075
        L_0x0074:
            r9 = r4
        L_0x0075:
            com.oplus.aiunit.vision.sm0$a r12 = new com.oplus.aiunit.vision.sm0$a     // Catch: all -> 0x008c
            r12.<init>(r8, r10)     // Catch: all -> 0x008c
            com.oplus.aiunit.vision.kg8.c(r0, r3, r12)     // Catch: all -> 0x008c
            goto L_0x0087
        L_0x007e:
            com.oplus.aiunit.vision.sm0$b r9 = new com.oplus.aiunit.vision.sm0$b     // Catch: all -> 0x008c
            r9.<init>(r8)     // Catch: all -> 0x008c
            com.oplus.aiunit.vision.kg8.H(r0, r3, r9)     // Catch: all -> 0x008c
        L_0x0086:
            r9 = r4
        L_0x0087:
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r9)     // Catch: all -> 0x008c
            goto L_0x0097
        L_0x008c:
            r8 = move-exception
            kotlin.Result$Companion r9 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r8)
        L_0x0097:
            java.lang.Throwable r9 = kotlin.Result.m102exceptionOrNullimpl(r8)
            if (r9 == 0) goto L_0x00a5
            com.oplus.aiunit.vision.sm0$c r10 = new com.oplus.aiunit.vision.sm0$c
            r10.<init>(r9, r1)
            com.oplus.aiunit.vision.kg8.s(r0, r3, r4, r10, r2)
        L_0x00a5:
            boolean r9 = kotlin.Result.m105isFailureimpl(r8)
            if (r9 == 0) goto L_0x00ac
            goto L_0x00ad
        L_0x00ac:
            r4 = r8
        L_0x00ad:
            android.database.Cursor r4 = (android.database.Cursor) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sm0.a(android.net.Uri, android.database.sqlite.SQLiteDatabase, java.lang.String[], android.os.Bundle, android.os.CancellationSignal):android.database.Cursor");
    }
}
