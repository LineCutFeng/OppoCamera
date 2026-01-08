package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Typography;

/* compiled from: FolderCShot.kt */
/* loaded from: classes9.dex */
public final class e48 {
    public static final String[] d = {"relative_path", "bucket_id", "cshot_id"};
    public static final int e = 1;
    public static final int f = 1 + 1;

    /* renamed from: a  reason: collision with root package name */
    public final String f3534a;
    public final String b;
    public final Lazy c = LazyKt.lazy(new a(this));

    /* compiled from: FolderCShot.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ e48 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(e48 e48) {
            super(0);
            this.this$0 = e48;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            String[] strArr = ir2.e;
            sb.append(ir2.f);
            sb.append(" AND " + this.this$0.f3534a);
            sb.append(" AND (bucket_id != cshot_id)");
            return sb.toString();
        }
    }

    static {
        Pattern pattern = m65.f7057a;
    }

    public e48() {
        StringBuilder sb = new StringBuilder("(");
        StringBuilder sb2 = new StringBuilder("relative_path REGEXP \"");
        Pattern pattern = m65.d;
        sb2.append(pattern);
        sb2.append(Typography.quote);
        sb.append(sb2.toString());
        sb.append(")");
        String sb3 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        this.f3534a = sb3;
        StringBuilder sb4 = new StringBuilder("(");
        sb4.append("relative_path NOT REGEXP \"" + pattern + Typography.quote);
        sb4.append(")");
        String sb5 = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(sb5, "toString(...)");
        this.b = sb5;
    }

    public static h6n b(Cursor cursor) {
        int i;
        String string = cursor.getString(0);
        int i2 = cursor.getInt(e);
        int i3 = cursor.getInt(f);
        Intrinsics.checkNotNull(string);
        if (m65.L(string) && (!m65.I((long) i3) || i3 != i2)) {
            i = i2;
        } else {
            i = -1;
        }
        if (!(i == -1 || i == i3)) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("cshot_id", Integer.valueOf(i));
                h6n.a aVar = new h6n.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.e.put("no-notify", "1");
                aVar.f = new ut4(contentValues);
                aVar.g = "bucket_id = " + i2;
                return new h6n(aVar);
            } catch (Exception e2) {
                kg8.o("FolderCShot", "updateCShotId, error: ", e2);
            }
        }
        return null;
    }

    public final Cursor a() {
        long currentTimeMillis = System.currentTimeMillis();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = d;
        Lazy lazy = this.c;
        aVar.g = (String) lazy.getValue();
        aVar.i = "bucket_id";
        aVar.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar);
        StringBuilder sb = new StringBuilder("queryCShotInfo query time: ");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(", where: ");
        zr2.e(sb, (String) lazy.getValue(), "FolderCShot", null);
        return cursor;
    }
}
