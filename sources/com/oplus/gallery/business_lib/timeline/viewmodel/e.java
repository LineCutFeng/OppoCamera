package com.oplus.gallery.business_lib.timeline.viewmodel;

import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.c77;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.mtk;
import com.oplus.aiunit.vision.oam;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.t5o;
import com.oplus.aiunit.vision.to4;
import com.oplus.aiunit.vision.x4m;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: SlidingWindowManager.kt */
@SourceDebugExtension({"SMAP\nSlidingWindowManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingWindowManager.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/SlidingWindowManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,293:1\n1855#2,2:294\n1#3:296\n13374#4,3:297\n215#5,2:300\n215#5,2:302\n215#5,2:304\n*S KotlinDebug\n*F\n+ 1 SlidingWindowManager.kt\ncom/oplus/gallery/business_lib/timeline/viewmodel/SlidingWindowManager\n*L\n69#1:294,2\n110#1:297,3\n179#1:300,2\n190#1:302,2\n282#1:304,2\n*E\n"})
/* loaded from: classes8.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final mtk f13686a;
    public final sla<fue> b;
    public final x4m c;
    public final t5o d;
    public oam h;
    public a e = new c77();
    public a f = new c77();
    public final ConcurrentHashMap<String, a> g = new ConcurrentHashMap<>();
    public final Handler i = new Handler(Looper.getMainLooper());
    public final to4 j = new to4(this, 3);

    /* compiled from: SlidingWindowManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ IntRange $blockRange;
        final /* synthetic */ IntRange $itemRange;
        final /* synthetic */ IntRange $nodeRange;
        final /* synthetic */ String $type;
        final /* synthetic */ e this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(e eVar, String str, IntRange intRange, IntRange intRange2, IntRange intRange3) {
            super(0);
            this.this$0 = eVar;
            this.$type = str;
            this.$itemRange = intRange;
            this.$blockRange = intRange2;
            this.$nodeRange = intRange3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            a d = this.this$0.d(this.$type);
            if (d == null) {
                return null;
            }
            d.L(this.$itemRange, this.$blockRange, this.$nodeRange);
            return Unit.INSTANCE;
        }
    }

    public e(TimelineViewModel timelineViewModel, sla sla, x4m x4m, iwh iwh) {
        Intrinsics.checkNotNullParameter(timelineViewModel, "slidingDataListener");
        Intrinsics.checkNotNullParameter(x4m, "taskStrategy");
        Intrinsics.checkNotNullParameter(iwh, "decodeSession");
        this.f13686a = timelineViewModel;
        this.b = sla;
        this.c = x4m;
        this.d = iwh;
    }

    public final void a(Function1<? super a, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, TrackHelper.KEY_ACTION_NAME);
        a aVar = this.e;
        Intrinsics.checkNotNullParameter(aVar, "slidingWindow");
        ConcurrentHashMap<String, a> concurrentHashMap = this.g;
        if (concurrentHashMap.containsKey(aVar.f13679a.f12011a)) {
            function1.invoke(this.e);
        }
        a aVar2 = this.f;
        Intrinsics.checkNotNullParameter(aVar2, "slidingWindow");
        if (concurrentHashMap.containsKey(aVar2.f13679a.f12011a)) {
            function1.invoke(this.f);
        }
        for (Map.Entry<String, a> entry : concurrentHashMap.entrySet()) {
            a value = entry.getValue();
            if (!Intrinsics.areEqual(value, this.e) && !Intrinsics.areEqual(value, this.f)) {
                function1.invoke(value);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:68:0x004a A[EDGE_INSN: B:68:0x004a->B:17:0x004a ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(java.lang.String r18, java.util.List r19) {
        /*
        // Method dump skipped, instructions count: 408
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.viewmodel.e.b(java.lang.String, java.util.List):void");
    }

    public final void c(String str, IntRange intRange, IntRange intRange2, IntRange intRange3) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(intRange, "itemRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        Intrinsics.checkNotNullParameter(intRange3, "nodeRange");
        qi8.b("setVisibleRange#" + str, new a(this, str, intRange, intRange2, intRange3));
        oam oam = this.h;
        if (oam != null) {
            if (!oam.o) {
                oam.o = true;
                oam.c(0);
            }
            Handler handler = this.i;
            to4 to4 = this.j;
            handler.removeCallbacks(to4);
            handler.postDelayed(to4, 300);
        }
    }

    public final a d(String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        return this.g.get(str);
    }
}
