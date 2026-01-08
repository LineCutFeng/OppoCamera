package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.ld5;
import java.util.regex.Pattern;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: IRecycleOperation.kt */
/* loaded from: classes10.dex */
public final class pja {

    /* compiled from: IRecycleOperation.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $delCnt;
        final /* synthetic */ String $methodTag;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Integer num, String str) {
            super(0);
            this.$delCnt = num;
            this.$methodTag = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "deleteOrUpdateRecord delCnt = " + this.$delCnt + ", method = " + this.$methodTag;
        }
    }

    /* compiled from: IRecycleOperation.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $delCnt;
        final /* synthetic */ String $methodTag;
        final /* synthetic */ Integer $updateCount;
        final /* synthetic */ String $whereClause;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Integer num, Integer num2, String str, String str2) {
            super(0);
            this.$delCnt = num;
            this.$updateCount = num2;
            this.$methodTag = str;
            this.$whereClause = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "deleteOrUpdateRecord delCnt=" + this.$delCnt + " updateCnt=" + this.$updateCount + " method=" + this.$methodTag + " whereClause=" + this.$whereClause;
        }
    }

    @JvmStatic
    public static int a(String str, String[] strArr, String str2, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(str, "whereClause");
        if (z) {
            ld5.a aVar = new ld5.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.e.put("no-notify", "1");
            aVar.f = str;
            aVar.g = strArr;
            Integer a2 = new ld5(aVar).a();
            kg8.H("IRecycleOperation", 3, new a(a2, str2));
            Intrinsics.checkNotNull(a2);
            return a2.intValue();
        }
        h6n.a aVar2 = new h6n.a();
        aVar2.f6623a = 0;
        aVar2.b = 0;
        aVar2.e.put("no-notify", "1");
        ContentValues contentValues = new ContentValues();
        contentValues.put("invalid", (Integer) 1);
        aVar2.f = new ut4(contentValues);
        StringBuilder b2 = zm7.b(str, " AND (local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2)");
        Pattern pattern = m65.f7057a;
        aVar2.g = b2.toString();
        aVar2.h = strArr;
        Integer a3 = new h6n(aVar2).a();
        Intrinsics.checkNotNull(a3);
        if (a3.intValue() > 0) {
            i = a3.intValue() + 0;
        } else {
            e01.c().X0(a3.intValue(), str);
            i = 0;
        }
        ld5.a aVar3 = new ld5.a();
        aVar3.f6623a = 0;
        aVar3.b = 0;
        aVar3.e.put("no-notify", "1");
        aVar3.f = str + " AND (_global_id IS NULL OR _global_id IS '' OR _file_upload_status != 2)";
        aVar3.g = strArr;
        Integer a4 = new ld5(aVar3).a();
        Intrinsics.checkNotNull(a4);
        if (a4.intValue() > 0) {
            i += a4.intValue();
        }
        kg8.H("IRecycleOperation", 3, new b(a4, a3, str2, str));
        return i;
    }
}
