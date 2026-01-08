package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.SystemClock;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SyncLinkTrackEntity.kt */
@SourceDebugExtension({"SMAP\nSyncLinkTrackEntity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncLinkTrackEntity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/statistics/details/SyncLinkTrackEntity\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,222:1\n453#2:223\n403#2:224\n1238#3,4:225\n*S KotlinDebug\n*F\n+ 1 SyncLinkTrackEntity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/statistics/details/SyncLinkTrackEntity\n*L\n173#1:223\n173#1:224\n173#1:225,4\n*E\n"})
/* loaded from: classes9.dex */
public final class tml {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, String> f10423a = new HashMap<>();
    public final HashMap<String, HashMap<Integer, Integer>> b = new HashMap<>();
    public final Lazy c = LazyKt.lazy(a.INSTANCE);
    public final HashMap<String, long[]> d = new HashMap<>();

    /* compiled from: SyncLinkTrackEntity.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<List<String>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<String> invoke() {
            return new ArrayList();
        }
    }

    /* compiled from: SyncLinkTrackEntity.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $stage;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.$stage = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("saveEndTimeForStage, stage=");
            Lazy lazy = sml.f9996a;
            sb.append(sml.a(this.$stage));
            sb.append(", time:");
            sb.append(SystemClock.elapsedRealtime());
            return sb.toString();
        }
    }

    /* compiled from: SyncLinkTrackEntity.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function1<String, long[]> {
        public static final c INSTANCE = new c();

        public c() {
            super(1);
        }

        public final long[] invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            return new long[]{0, 0};
        }
    }

    /* compiled from: SyncLinkTrackEntity.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ String $stage;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.$stage = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("saveStartTimeForStage, stage=");
            Lazy lazy = sml.f9996a;
            sb.append(sml.a(this.$stage));
            sb.append(", time:");
            sb.append(SystemClock.elapsedRealtime());
            return sb.toString();
        }
    }

    public final int a(String str) {
        String str2 = this.f10423a.get(str);
        if (str2 != null) {
            return e8k.j(str2);
        }
        return 0;
    }

    public final void b(String str) {
        Unit unit;
        Intrinsics.checkNotNullParameter(str, "stage");
        long[] jArr = this.d.get(str);
        if (jArr != null) {
            jArr[1] = (SystemClock.elapsedRealtime() - jArr[0]) + jArr[1];
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.o("SyncLinkTrackEntity", "saveEndTimeForStage stage:" + str + " invalid!", null);
        }
        if (sml.c()) {
            kg8.i("SyncLinkTrackEntity", new b(str), 2);
        }
    }

    public final void c(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "stageKey");
        SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
        int a2 = do1.a(i);
        if (sml.c()) {
            kg8.i("SyncLinkTrackEntity", new yml(str, a2), 2);
        }
        HashMap<String, HashMap<Integer, Integer>> hashMap = this.b;
        HashMap<Integer, Integer> hashMap2 = hashMap.get(str);
        if (hashMap2 == null) {
            hashMap2 = new HashMap<>();
        }
        Integer num = hashMap2.get(Integer.valueOf(a2));
        if (num == null) {
            num = 0;
        }
        hashMap2.put(Integer.valueOf(a2), Integer.valueOf(num.intValue() + 1));
        hashMap.put(str, hashMap2);
    }

    public final void d(String str) {
        Intrinsics.checkNotNullParameter(str, "stage");
        this.d.computeIfAbsent(str, new pfi(c.INSTANCE, 1))[0] = SystemClock.elapsedRealtime();
        if (sml.c()) {
            kg8.i("SyncLinkTrackEntity", new d(str), 2);
        }
    }

    public final void e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        kg8.e("SyncLinkTrackEntity", "saveSyncStartState", null);
        HashMap<String, String> hashMap = this.f10423a;
        hashMap.put("tems", String.valueOf(uul.a()));
        hashMap.put("bats", String.valueOf(qz1.a(context)));
        hashMap.put("at", String.valueOf(System.currentTimeMillis()));
    }
}
