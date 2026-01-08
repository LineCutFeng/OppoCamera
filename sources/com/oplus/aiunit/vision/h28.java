package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Typography;

/* compiled from: FlatCShot.kt */
/* loaded from: classes9.dex */
public final class h28 {
    public static final String[] d = {"relative_path", "_data", "substr(_data, 0, instr(_data, _display_name) + 19) AS cshot_group", "cshot_id"};

    /* renamed from: a  reason: collision with root package name */
    public final String f4891a;
    public final String b;
    public final Lazy c = LazyKt.lazy(new a(this));

    /* compiled from: FlatCShot.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ h28 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(h28 h28) {
            super(0);
            this.this$0 = h28;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            String[] strArr = ir2.e;
            sb.append(ir2.f);
            sb.append(" AND " + this.this$0.f4891a);
            sb.append(" AND cshot_id = 0 ");
            return sb.toString();
        }
    }

    public h28() {
        StringBuilder sb = new StringBuilder("(");
        StringBuilder sb2 = new StringBuilder("_data REGEXP \"");
        Pattern pattern = m65.f;
        sb2.append(pattern);
        sb2.append(Typography.quote);
        sb.append(sb2.toString());
        sb.append(")");
        String sb3 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        this.f4891a = sb3;
        StringBuilder sb4 = new StringBuilder("(");
        sb4.append("_data NOT REGEXP \"" + pattern + Typography.quote);
        sb4.append(")");
        String sb5 = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(sb5, "toString(...)");
        this.b = sb5;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x00b2  */
    @android.annotation.SuppressLint({com.google.common.net.HttpHeaders.RANGE})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.h6n b(android.database.Cursor r7) {
        /*
            java.lang.String r0 = "cshot_group"
            int r0 = r7.getColumnIndex(r0)
            java.lang.String r0 = r7.getString(r0)
            java.lang.String r1 = "cshot_id"
            int r2 = r7.getColumnIndex(r1)
            int r2 = r7.getInt(r2)
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            r4 = 0
            if (r3 == 0) goto L_0x001c
            return r4
        L_0x001c:
            java.lang.String r3 = "_data"
            int r3 = r7.getColumnIndex(r3)
            java.lang.String r7 = r7.getString(r3)
            int r7 = com.oplus.aiunit.vision.m65.r(r7)
            long r5 = (long) r7
            boolean r3 = com.oplus.aiunit.vision.m65.I(r5)
            if (r3 == 0) goto L_0x00b8
            if (r2 != r7) goto L_0x0035
            goto L_0x00b8
        L_0x0035:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "updateCShotId, cshotGroup: "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r3 = ", newCShotId: "
            r2.append(r3)
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "FlatCShot"
            com.oplus.aiunit.vision.kg8.e(r3, r2, r4)
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x00a1
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch: all -> 0x00a1
            r2.<init>()     // Catch: all -> 0x00a1
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: all -> 0x00a1
            r2.put(r1, r7)     // Catch: all -> 0x00a1
            com.oplus.aiunit.vision.h6n$a r7 = new com.oplus.aiunit.vision.h6n$a     // Catch: all -> 0x00a1
            r7.<init>()     // Catch: all -> 0x00a1
            r1 = 0
            r7.f6623a = r1     // Catch: all -> 0x00a1
            r7.b = r1     // Catch: all -> 0x00a1
            java.lang.String r1 = "no-notify"
            java.lang.String r5 = "1"
            java.util.LinkedHashMap<java.lang.String, java.lang.String> r6 = r7.e     // Catch: all -> 0x00a1
            r6.put(r1, r5)     // Catch: all -> 0x00a1
            com.oplus.aiunit.vision.ut4 r1 = new com.oplus.aiunit.vision.ut4     // Catch: all -> 0x00a1
            r1.<init>(r2)     // Catch: all -> 0x00a1
            r7.f = r1     // Catch: all -> 0x00a1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: all -> 0x00a1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: all -> 0x00a1
            java.lang.String r2 = "instr(_data, '"
            r1.<init>(r2)     // Catch: all -> 0x00a1
            r1.append(r0)     // Catch: all -> 0x00a1
            java.lang.String r0 = "') > 0"
            r1.append(r0)     // Catch: all -> 0x00a1
            java.lang.String r0 = r1.toString()     // Catch: all -> 0x00a1
            r7.g = r0     // Catch: all -> 0x00a1
            com.oplus.aiunit.vision.h6n r0 = new com.oplus.aiunit.vision.h6n     // Catch: all -> 0x00a1
            r0.<init>(r7)     // Catch: all -> 0x00a1
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: all -> 0x009e
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)     // Catch: all -> 0x009e
            r4 = r0
            goto L_0x00ac
        L_0x009e:
            r7 = move-exception
            r4 = r0
            goto L_0x00a2
        L_0x00a1:
            r7 = move-exception
        L_0x00a2:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)
        L_0x00ac:
            java.lang.Throwable r7 = kotlin.Result.m102exceptionOrNullimpl(r7)
            if (r7 == 0) goto L_0x00b8
            java.lang.String r0 = "updateCShotId, error: "
            com.oplus.aiunit.vision.kg8.o(r3, r0, r7)
        L_0x00b8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.h28.b(android.database.Cursor):com.oplus.aiunit.vision.h6n");
    }

    public final Cursor a() {
        long currentTimeMillis = System.currentTimeMillis();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = d;
        Lazy lazy = this.c;
        aVar.g = (String) lazy.getValue();
        aVar.i = "cshot_group";
        aVar.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar);
        StringBuilder sb = new StringBuilder("queryCShotInfo query time: ");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(", where: ");
        zr2.e(sb, (String) lazy.getValue(), "FlatCShot", null);
        return cursor;
    }
}
