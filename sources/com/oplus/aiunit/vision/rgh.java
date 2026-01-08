package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.ogh;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PoiUpdateJob.kt */
@SourceDebugExtension({"SMAP\nPoiUpdateJob.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PoiUpdateJob.kt\ncom/oplus/gallery/business_lib/model/data/location/service/PoiUpdateJob\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,479:1\n1#2:480\n1194#3,2:481\n1222#3,4:483\n766#3:487\n857#3,2:488\n1549#3:490\n1620#3,3:491\n1855#3,2:494\n1855#3,2:498\n1855#3:500\n1855#3,2:501\n1856#3:503\n2310#3,14:504\n1855#3,2:518\n1855#3,2:520\n1855#3,2:523\n215#4,2:496\n215#4:522\n216#4:525\n*S KotlinDebug\n*F\n+ 1 PoiUpdateJob.kt\ncom/oplus/gallery/business_lib/model/data/location/service/PoiUpdateJob\n*L\n152#1:481,2\n152#1:483,4\n156#1:487\n156#1:488,2\n159#1:490\n159#1:491,3\n160#1:494,2\n241#1:498,2\n246#1:500\n247#1:501,2\n246#1:503\n263#1:504,14\n351#1:518,2\n373#1:520,2\n398#1:523,2\n165#1:496,2\n396#1:522\n396#1:525\n*E\n"})
/* loaded from: classes8.dex */
public final class rgh {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9474a;
    public final b b;
    public ifh e;
    public final Handler f;
    public int g;
    public a j;
    public int k;
    public int l;
    public final mfh d = mfh.f7163a;
    public final HashMap<Double, List<mgh>> h = new HashMap<>();
    public final LinkedList i = new LinkedList();
    public final efh c = efh.f3663a;

    /* compiled from: PoiUpdateJob.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a();

        boolean b();
    }

    /* compiled from: PoiUpdateJob.kt */
    /* loaded from: classes8.dex */
    public interface b {
        void a();

        List<File> b();
    }

    /* compiled from: PoiUpdateJob.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "sleep";
        }
    }

    /* compiled from: PoiUpdateJob.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ long $gpsKey;
        final /* synthetic */ int $id;
        final /* synthetic */ double $lat;
        final /* synthetic */ double $lng;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, double d, double d2, long j) {
            super(0);
            this.$id = i;
            this.$lat = d;
            this.$lng = d2;
            this.$gpsKey = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[PoiUpdateJob] id=" + this.$id + ",lat=" + this.$lat + ",lng=" + this.$lng + ",gpsKey=" + this.$gpsKey;
        }
    }

    public rgh(Context context, ogh.d dVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dVar, "poiFileCallback");
        this.f9474a = context;
        this.b = dVar;
        long currentTimeMillis = System.currentTimeMillis();
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            this.f = new Handler(myLooper);
        }
        kg8.c("PoiUpdateJob", 3, new qgh(currentTimeMillis));
    }

    public final void a() {
        boolean z = false;
        int i = (this.k + 0) % 50;
        if (i == 0) {
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                kg8.m("PoiUpdateJob", 3, e, c.INSTANCE);
            }
        }
        if (i == 0) {
            a aVar = this.j;
            if (aVar != null && aVar.b()) {
                z = true;
            }
            if (!z) {
                a aVar2 = this.j;
                if (aVar2 != null) {
                    aVar2.a();
                    return;
                }
                return;
            }
        }
        Handler handler = this.f;
        if (handler != null) {
            handler.post(new dnj(this, 2));
        }
    }
}
