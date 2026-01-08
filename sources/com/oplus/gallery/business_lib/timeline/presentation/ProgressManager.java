package com.oplus.gallery.business_lib.timeline.presentation;

import android.content.Context;
import android.view.animation.Interpolator;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ozk;
import com.oplus.aiunit.vision.vae;
import com.oplus.aiunit.vision.w6i;
import com.oplus.aiunit.vision.xr4;
import com.oplus.gallery.business_lib.timeline.presentation.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;

/* compiled from: ProgressManager.kt */
@SourceDebugExtension({"SMAP\nProgressManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressManager.kt\ncom/oplus/gallery/business_lib/timeline/presentation/ProgressManager\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,497:1\n37#2,2:498\n37#2,2:500\n37#2,2:517\n1#3:502\n2333#4,14:503\n1855#4,2:519\n*S KotlinDebug\n*F\n+ 1 ProgressManager.kt\ncom/oplus/gallery/business_lib/timeline/presentation/ProgressManager\n*L\n101#1:498,2\n106#1:500,2\n393#1:517,2\n353#1:503,14\n417#1:519,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ProgressManager {

    /* renamed from: a  reason: collision with root package name */
    public final vae f13651a;
    public a b;
    public int c;
    public String d = "INVALID_FLAG";
    public String e = "INVALID_FLAG";
    public ZoomState f = ZoomState.NORMAL;
    public final ArrayList g = new ArrayList();
    public final Lazy h;
    public a i;

    /* compiled from: ProgressManager.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/business_lib/timeline/presentation/ProgressManager$ZoomState;", "", "(Ljava/lang/String;I)V", "NORMAL", "OVER_MIN", "OVER_MAX", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class ZoomState extends Enum<ZoomState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ZoomState[] $VALUES;
        public static final ZoomState NORMAL = new ZoomState("NORMAL", 0);
        public static final ZoomState OVER_MIN = new ZoomState("OVER_MIN", 1);
        public static final ZoomState OVER_MAX = new ZoomState("OVER_MAX", 2);

        private static final /* synthetic */ ZoomState[] $values() {
            return new ZoomState[]{NORMAL, OVER_MIN, OVER_MAX};
        }

        static {
            ZoomState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ZoomState(String str, int i) {
        }

        public static EnumEntries<ZoomState> getEntries() {
            return $ENTRIES;
        }

        public static ZoomState valueOf(String str) {
            return (ZoomState) Enum.valueOf(ZoomState.class, str);
        }

        public static ZoomState[] values() {
            return (ZoomState[]) $VALUES.clone();
        }
    }

    /* compiled from: ProgressManager.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a(String str, boolean z);

        void b(String str, String str2);
    }

    /* compiled from: ProgressManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "animateTo. No change. skip.";
        }
    }

    /* compiled from: ProgressManager.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $flag;
        final /* synthetic */ ProgressManager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ProgressManager progressManager, String str) {
            super(0);
            this.this$0 = progressManager;
            this.$flag = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "flagPosition error flagList:" + this.this$0.g + " don't contains flag:" + this.$flag;
        }
    }

    public ProgressManager(Context context, b.a aVar, a aVar2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "progressListener");
        Intrinsics.checkNotNullParameter(aVar2, "config");
        this.f13651a = aVar;
        this.b = aVar2;
        this.h = LazyKt.lazy(new w6i(context));
    }

    public static int h(int i, IntRange intRange) {
        boolean z;
        int first = intRange.getFirst();
        if (i > intRange.getLast() || first > i) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return 0;
        }
        int first2 = i - intRange.getFirst();
        int last = i - intRange.getLast();
        if (Math.abs(first2) < Math.abs(last)) {
            return first2;
        }
        return last;
    }

    public final void a(String str, long j, Interpolator interpolator) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "targetFlag");
        ozk f = f();
        if (interpolator == null) {
            interpolator = this.b.f;
        }
        f.setInterpolator(interpolator);
        ozk f2 = f();
        if (f2.a() || f2.b.c != e(str)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            f2 = null;
        }
        if (f2 != null) {
            kg8.c("ProgressManager", 3, b.INSTANCE);
            return;
        }
        int e = e(str);
        int i = e - this.c;
        StringBuilder b2 = xr4.b("animateTo. flag=", str, " endPosition:", e, " duration=");
        b2.append(j);
        b2.append(" dx:");
        b2.append(i);
        kg8.b("ProgressManager", 3, b2.toString());
        g();
        j(MathKt.getSign(i) + this.c);
        f().startScroll(this.c, 0, i - MathKt.getSign(i), 0, (int) j);
        this.f13651a.onUpdate();
    }

    public final Pair b(int i, String str, boolean z) {
        IntRange intRange;
        int e = e(str);
        if (z) {
            intRange = new IntRange((e - 10000) + 1, e - 1);
        } else {
            intRange = new IntRange(e + 1, (e + 10000) - 1);
        }
        return new Pair(Integer.valueOf(MathKt.getSign(h(this.c, intRange))), Integer.valueOf(MathKt.getSign(h(i, intRange))));
    }

    public final float c(int i) {
        int i2;
        float e;
        ZoomState zoomState = ZoomState.OVER_MIN;
        ZoomState zoomState2 = this.f;
        if (zoomState == zoomState2) {
            e = (float) (e(this.e) - i);
        } else if (ZoomState.OVER_MAX == zoomState2) {
            e = (float) (i - e(this.e));
        } else if (Intrinsics.areEqual(this.e, this.d)) {
            return 0.0f;
        } else {
            int e2 = e(this.e);
            if (e2 > i) {
                i2 = i % 10000;
            } else {
                i2 = (e2 + 10000) - i;
            }
            return ((float) i2) * 1.0E-4f;
        }
        return e / 10000.0f;
    }

    public final String d() {
        StringBuilder sb = new StringBuilder("flags=");
        String arrays = Arrays.toString(this.g.toArray(new String[0]));
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
        sb.append(arrays);
        sb.append(", current=");
        sb.append(this.e);
        return sb.toString();
    }

    public final int e(String str) {
        ArrayList arrayList = this.g;
        if (arrayList.contains(str)) {
            return arrayList.indexOf(str) * 10000;
        }
        kg8.s("ProgressManager", 3, null, new c(this, str), 4);
        return -1;
    }

    public final ozk f() {
        return (ozk) this.h.getValue();
    }

    public final void g() {
        ozk f = f();
        if (!(!f().a())) {
            f = null;
        }
        if (f != null) {
            f.abortAnimation();
        }
    }

    public final void i(String str, List list) {
        Intrinsics.checkNotNullParameter(list, Downloads.Impl.COLUMN_FLAGS);
        Intrinsics.checkNotNullParameter(str, "startFlag");
        boolean contains = list.contains(str);
        ArrayList arrayList = this.g;
        if (!contains) {
            arrayList.clear();
            StringBuilder sb = new StringBuilder("setFlagList. invalid flags. flags=");
            String arrays = Arrays.toString(list.toArray(new String[0]));
            Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
            sb.append(arrays);
            sb.append(", startFlag=");
            sb.append(str);
            kg8.l("ProgressManager", 3, sb.toString(), null);
            return;
        }
        StringBuilder sb2 = new StringBuilder("setFlagList. flags=");
        List list2 = list;
        String arrays2 = Arrays.toString(list2.toArray(new String[0]));
        Intrinsics.checkNotNullExpressionValue(arrays2, "toString(...)");
        sb2.append(arrays2);
        sb2.append(", startFlag=");
        sb2.append(str);
        sb2.append(" currentFlag:");
        sb2.append(this.e);
        sb2.append(" lastFlag:");
        sb2.append(this.d);
        kg8.b("ProgressManager", 3, sb2.toString());
        if (!Intrinsics.areEqual(list, arrayList)) {
            g();
            arrayList.clear();
            arrayList.addAll(list2);
            this.c = list.indexOf(str) * 10000;
            this.e = str;
            this.d = str;
        }
        ozk f = f();
        float f2 = this.b.c;
        f.b.m = f2;
        f.c.m = f2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0066 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x001e A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(int r11) {
        /*
        // Method dump skipped, instructions count: 234
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.presentation.ProgressManager.j(int):void");
    }
}
