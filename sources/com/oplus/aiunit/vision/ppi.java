package com.oplus.aiunit.vision;

import com.heytap.nearx.cloudconfig.observable.Scheduler;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.GlobalConfigEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RemoteGlobalConfigManager.kt */
/* loaded from: classes11.dex */
public final class ppi {

    /* renamed from: a  reason: collision with root package name */
    public static String f8603a = "";
    public static String b = "";
    public static String c = "";
    public static f79 d;
    public static final List<GlobalConfigEntity> e = CollectionsKt.emptyList();
    public static mpi f;

    /* compiled from: RemoteGlobalConfigManager.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function1<List<? extends GlobalConfigEntity>, Unit> {
        final /* synthetic */ boolean $isTest$inlined;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(1);
            this.$isTest$inlined = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends GlobalConfigEntity> list) {
            invoke((List<GlobalConfigEntity>) list);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:63:0x0241, code lost:
            if (r1.opt(r0) == null) goto L_0x0243;
         */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x0164  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x0166 A[Catch: JSONException -> 0x018c, TryCatch #0 {JSONException -> 0x018c, blocks: (B:23:0x0138, B:26:0x0159, B:32:0x0166, B:36:0x016e), top: B:77:0x0138 }] */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x016c  */
        /* JADX WARNING: Removed duplicated region for block: B:35:0x016d  */
        /* JADX WARNING: Removed duplicated region for block: B:49:0x01d6  */
        /* JADX WARNING: Removed duplicated region for block: B:50:0x01d8 A[Catch: JSONException -> 0x01fe, TryCatch #2 {JSONException -> 0x01fe, blocks: (B:41:0x01aa, B:44:0x01cb, B:50:0x01d8, B:54:0x01e0), top: B:81:0x01aa }] */
        /* JADX WARNING: Removed duplicated region for block: B:52:0x01de  */
        /* JADX WARNING: Removed duplicated region for block: B:53:0x01df  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(java.util.List<com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.GlobalConfigEntity> r15) {
            /*
            // Method dump skipped, instructions count: 678
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ppi.a.invoke(java.util.List):void");
        }
    }

    public static void a(boolean z) {
        i0c i0c = tmm.f10424a;
        i0c.b(i0c, "RemoteGlobalConfigManager", "init globalConfig starting... isTestDevice=[" + z + ']', null, 12);
        f79 f79 = new f79(z);
        a aVar = new a(z);
        Intrinsics.checkParameterIsNotNull(aVar, "subscriber");
        f79.f = f79.d().from(f79.g).defaultValue(CollectionsKt.emptyList()).observableList(GlobalConfigEntity.class).subscribeOn(Scheduler.Companion.io()).subscribe(aVar, g79.INSTANCE);
        d = f79;
    }

    public static boolean b(String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || Intrinsics.areEqual(str, "\"\"") || Intrinsics.areEqual(str, "null")) {
            return true;
        }
        return false;
    }
}
