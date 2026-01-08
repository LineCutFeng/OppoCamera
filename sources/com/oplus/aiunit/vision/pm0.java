package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gxc;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumShowOnTimeLinePageOperation.kt */
/* loaded from: classes8.dex */
public final class pm0 extends gxc<Unit> {
    public Integer i;
    public List<Integer> j;

    /* compiled from: AlbumShowOnTimeLinePageOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCheckAndPrepare, albumViewData = null";
        }
    }

    /* compiled from: AlbumShowOnTimeLinePageOperation.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCheckAndPrepare, albumIdList = null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pm0(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "album_show_on_time_line_page";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        Integer num;
        boolean z;
        Unit unit;
        List<Integer> list;
        Unit unit2;
        Map<String, Object> map = this.b;
        Object obj = map.get("album_id");
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        boolean z2 = true;
        if (num != null) {
            this.i = Integer.valueOf(num.intValue());
            unit = Unit.INSTANCE;
            z = true;
        } else {
            z = false;
            unit = null;
        }
        if (unit == null) {
            kg8.c("AlbumShowOnTimeLinePageOperation", 3, a.INSTANCE);
        }
        Object obj2 = map.get("album_ids");
        if (obj2 instanceof List) {
            list = (List) obj2;
        } else {
            list = null;
        }
        if (list != null) {
            this.j = list;
            unit2 = Unit.INSTANCE;
        } else {
            unit2 = null;
            z2 = z;
        }
        if (unit2 == null) {
            kg8.c("AlbumShowOnTimeLinePageOperation", 3, b.INSTANCE);
        }
        if (!z2) {
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_data", null), false, 10);
        }
        return z2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00ed  */
    @Override // com.oplus.aiunit.vision.gxc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Unit j() {
        /*
        // Method dump skipped, instructions count: 252
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pm0.j():java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
