package com.oplus.aiunit.vision;

import androidx.annotation.IntRange;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ClipRatio;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.PlayOrder;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;

/* compiled from: GifSynthesisPreviewOperator.kt */
/* loaded from: classes10.dex */
public final class l39<ResData> implements hba<ResData> {
    public static final ClipRatio q = ClipRatio.RATIO_ORIGINAL;
    public static final PlayOrder r = PlayOrder.ORDER_POSITIVE;

    /* renamed from: a  reason: collision with root package name */
    public final CoroutineScope f6599a;
    public final int b;
    public float c;
    public ClipRatio d;
    public List<? extends ResData> e;
    public PlayOrder f;
    public final HashMap<OperateMode, Float> g;
    public final HashMap<OperateMode, ClipRatio> h;
    public final HashMap<OperateMode, List<ResData>> i;
    public final HashMap<OperateMode, PlayOrder> j;
    public boolean k;
    public Job l;
    public ReceiveChannel<Integer> m;
    public int n;
    public a o;
    public Function2<? super ResData, ? super Integer, Unit> p;

    /* compiled from: GifSynthesisPreviewOperator.kt */
    @VisibleForTesting(otherwise = 2)
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f6600a;
        public final Integer b;
        public final int c;
        public final int d;
        public int e;

        /* compiled from: GifSynthesisPreviewOperator.kt */
        /* renamed from: com.oplus.aiunit.vision.l39$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0298a extends Lambda implements Function0<String> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0298a(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "OrderIndexProvider.init turning=from or to :turning=" + this.this$0.b + " from=" + this.this$0.f6600a + " to=" + this.this$0.c;
            }
        }

        /* compiled from: GifSynthesisPreviewOperator.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return cic.a(new StringBuilder("OrderIndexProvider.init turning is null, from==to ="), this.this$0.c, ", this is a invalid provider.");
            }
        }

        public a(@IntRange(from = 0) int i, Integer num, @IntRange(from = 0) int i2, int i3) {
            this.f6600a = i;
            this.b = num;
            this.c = i2;
            this.d = i3;
            this.e = i3;
            if ((num != null && num.intValue() == i) || (num != null && num.intValue() == i2)) {
                kg8.P("GifSynthesisPreviewOperator", null, new C0298a(this), 2);
                this.b = null;
            }
            if (this.b == null) {
                if (i == i2) {
                    kg8.u("GifSynthesisPreviewOperator", null, new b(this), 2);
                }
                Unit unit = Unit.INSTANCE;
            }
        }

        public final int a() {
            Unit unit;
            int i;
            int i2;
            int i3 = this.e;
            int i4 = this.f6600a;
            int i5 = this.c;
            Integer num = this.b;
            if (num != null) {
                int intValue = num.intValue();
                if (i4 < intValue) {
                    i2 = this.e;
                    int i6 = i2 + 1;
                    this.e = i6;
                    if (i6 > intValue && (i2 = (intValue * 2) - i2) < i5) {
                        this.e = i4 + 1;
                        i2 = i4;
                    }
                    i3 = i2;
                    unit = Unit.INSTANCE;
                } else {
                    i2 = this.e;
                    int i7 = i2 - 1;
                    this.e = i7;
                    if (i7 < intValue && (i2 = (intValue * 2) - i2) > i5) {
                        this.e = i4 - 1;
                        i2 = i4;
                    }
                    i3 = i2;
                    unit = Unit.INSTANCE;
                }
            } else {
                unit = null;
            }
            if (unit != null) {
                return i3;
            }
            if (i4 < i5) {
                i = this.e;
                this.e = i + 1;
                if (i > i5) {
                    this.e = i4 + 1;
                    return i4;
                }
                i4 = i;
                return i4;
            } else if (i4 <= i5) {
                return i3;
            } else {
                i = this.e;
                this.e = i - 1;
                if (i < i5) {
                    this.e = i4 - 1;
                    return i4;
                }
                i4 = i;
                return i4;
            }
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f6600a == (aVar = (a) obj).f6600a && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = Integer.hashCode(this.f6600a) * 31;
            Integer num = this.b;
            if (num == null) {
                i = 0;
            } else {
                i = num.hashCode();
            }
            return Integer.hashCode(this.d) + l65.a(this.c, (hashCode + i) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("IndexOrder(from=");
            sb.append(this.f6600a);
            sb.append(", to=");
            sb.append(this.c);
            sb.append(", turning=");
            sb.append(this.b);
            sb.append(", startForwardIndex=");
            sb.append(this.d);
            sb.append(" curForward=");
            return kj1.a(sb, this.e, ')');
        }
    }

    /* compiled from: GifSynthesisPreviewOperator.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6601a;

        static {
            int[] iArr = new int[PlayOrder.values().length];
            try {
                iArr[PlayOrder.ORDER_REVERSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayOrder.ORDER_FETCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayOrder.ORDER_POSITIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f6601a = iArr;
        }
    }

    /* compiled from: GifSynthesisPreviewOperator.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $msg;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.$msg = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.$msg;
        }
    }

    /* compiled from: GifSynthesisPreviewOperator.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $resSize;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i) {
            super(0);
            this.$resSize = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return kj1.a(new StringBuilder("resetIndexOrder resSize < 2 (was "), this.$resSize, ')');
        }
    }

    /* compiled from: GifSynthesisPreviewOperator.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ l39<ResData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(l39<ResData> l39) {
            super(0);
            this.this$0 = l39;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "resetIndexOrder indexOrder=" + this.this$0.o;
        }
    }

    /* compiled from: GifSynthesisPreviewOperator.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ OperateMode $mode;
        final /* synthetic */ List<ResData> $resource;
        final /* synthetic */ l39<ResData> this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends ResData> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(OperateMode operateMode, List<? extends ResData> list, l39<ResData> l39) {
            super(0);
            this.$mode = operateMode;
            this.$resource = list;
            this.this$0 = l39;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("updateResData mode=");
            sb.append(this.$mode);
            sb.append(" resource=");
            nd5.a(this.$resource, sb, " playResource=");
            return dic.a(this.this$0.e, sb);
        }
    }

    /* compiled from: GifSynthesisPreviewOperator.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<List<? extends ResData>, Unit> $callback;
        final /* synthetic */ l39<ResData> this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<? extends ResData>, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function1<? super List<? extends ResData>, Unit> function1, l39<ResData> l39) {
            super(0);
            this.$callback = function1;
            this.this$0 = l39;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Function1<List<? extends ResData>, Unit> function1 = this.$callback;
            if (function1 != null) {
                function1.invoke(this.this$0.e);
            }
        }
    }

    public l39(int i, GifSynthesisViewModel gifSynthesisViewModel) {
        float f2;
        Intrinsics.checkNotNullParameter(gifSynthesisViewModel, "coroutineScope");
        this.f6599a = gifSynthesisViewModel;
        this.b = i;
        if (i == 2) {
            f2 = 0.2f;
        } else {
            f2 = 0.5f;
        }
        this.c = f2;
        this.d = q;
        this.e = new ArrayList();
        this.f = r;
        this.g = new HashMap<>();
        this.h = new HashMap<>();
        this.i = new HashMap<>();
        this.j = new HashMap<>();
        this.k = true;
        this.o = new a(0, null, 0, 0);
    }

    public static void f(String str) {
        if (bi8.y()) {
            kg8.i("GifSynthesisPreviewOperator", new c(str), 2);
        }
    }

    public static void g(OperateMode operateMode, HashMap hashMap) {
        if (operateMode == OperateMode.APPLY) {
            hashMap.remove(OperateMode.CANCEL);
            hashMap.remove(OperateMode.EDIT);
        }
    }

    @Override // com.oplus.aiunit.vision.hba
    public final void a(Function1 function1, boolean z) {
        kg8.i("GifSynthesisPreviewOperator", new t39(z, this), 2);
        v39 v39 = new v39(function1, this);
        if (this.k == z) {
            kg8.P("GifSynthesisPreviewOperator", null, new u39(z), 2);
            v39.invoke();
            return;
        }
        this.k = z;
        if (z) {
            if (this.m == null) {
                this.m = ProduceKt.produce$default(this.f6599a, null, 0, new m39(this, null), 1, null);
                Unit unit = Unit.INSTANCE;
            }
            if (this.l == null) {
                this.l = BuildersKt__Builders_commonKt.launch$default(this.f6599a, Dispatchers.getIO(), null, new n39(this, null), 2, null);
                Unit unit2 = Unit.INSTANCE;
            }
        } else {
            Job job = this.l;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.l = null;
            ReceiveChannel<Integer> receiveChannel = this.m;
            if (receiveChannel != null) {
                ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) receiveChannel, (CancellationException) null, 1, (Object) null);
            }
            this.m = null;
        }
        v39.invoke();
    }

    @Override // com.oplus.aiunit.vision.hba
    public final void b(OperateMode operateMode, List<? extends ResData> list, Integer num, Function1<? super List<? extends ResData>, Unit> function1) {
        Intrinsics.checkNotNullParameter(operateMode, RequestParamConstant.RSP_KEY_MODE);
        Intrinsics.checkNotNullParameter(list, "resource");
        kg8.i("GifSynthesisPreviewOperator", new f(operateMode, list, this), 2);
        HashMap<OperateMode, List<ResData>> hashMap = this.i;
        hashMap.put(operateMode, list);
        if (operateMode == OperateMode.CANCEL && (list = hashMap.get(OperateMode.APPLY)) == null) {
            list = CollectionsKt.emptyList();
        }
        g gVar = new g(function1, this);
        int i = 0;
        a(null, false);
        if (operateMode != OperateMode.EDIT) {
            this.e = list;
            if (operateMode != OperateMode.APPLY) {
                i = this.n;
            } else if (num != null) {
                i = num.intValue();
            }
            h(Integer.valueOf(i));
            a(null, true);
        }
        gVar.invoke();
        g(operateMode, hashMap);
    }

    @Override // com.oplus.aiunit.vision.hba
    public final void c(OperateMode operateMode, PlayOrder playOrder, GifSynthesisViewModel.t tVar) {
        int i;
        Intrinsics.checkNotNullParameter(operateMode, RequestParamConstant.RSP_KEY_MODE);
        Intrinsics.checkNotNullParameter(playOrder, "order");
        kg8.i("GifSynthesisPreviewOperator", new q39(operateMode, playOrder, this), 2);
        HashMap<OperateMode, PlayOrder> hashMap = this.j;
        hashMap.put(operateMode, playOrder);
        PlayOrder playOrder2 = this.f;
        if (operateMode == OperateMode.CANCEL && (playOrder = hashMap.get(OperateMode.APPLY)) == null) {
            playOrder = r;
        }
        Intrinsics.checkNotNull(playOrder);
        s39 s39 = new s39(tVar, this);
        if (this.f == playOrder) {
            kg8.P("GifSynthesisPreviewOperator", null, new r39(this), 2);
            s39.invoke();
            return;
        }
        this.f = playOrder;
        int[] iArr = b.f6601a;
        int i2 = iArr[playOrder2.ordinal()];
        if (i2 == 1) {
            int i3 = iArr[playOrder.ordinal()];
            if (i3 == 2) {
                i = ((this.e.size() - 1) * 2) - this.o.e;
            } else if (i3 != 3) {
                i = this.n;
            } else {
                i = this.n;
            }
        } else if (i2 != 3) {
            int i4 = iArr[playOrder.ordinal()];
            if (i4 == 1 || i4 == 3) {
                i = this.o.a();
            } else {
                i = this.n;
            }
        } else {
            int i5 = iArr[playOrder.ordinal()];
            if (i5 == 1) {
                i = this.n;
            } else if (i5 != 2) {
                i = this.n;
            } else {
                i = this.o.a();
            }
        }
        f("getTargetForwardIndex index=" + i);
        h(Integer.valueOf(i));
        s39.invoke();
        g(operateMode, hashMap);
    }

    @Override // com.oplus.aiunit.vision.hba
    public final void clear() {
        ArrayList arrayList;
        List<? extends ResData> list = this.e;
        if (list instanceof ArrayList) {
            arrayList = (ArrayList) list;
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            arrayList.clear();
        }
        this.g.clear();
        this.h.clear();
        this.i.clear();
        this.j.clear();
    }

    @Override // com.oplus.aiunit.vision.hba
    public final void d(OperateMode operateMode, ClipRatio clipRatio, GifSynthesisViewModel.r rVar) {
        Intrinsics.checkNotNullParameter(operateMode, RequestParamConstant.RSP_KEY_MODE);
        Intrinsics.checkNotNullParameter(clipRatio, "clipRatio");
        kg8.i("GifSynthesisPreviewOperator", new o39(operateMode, clipRatio, this), 2);
        HashMap<OperateMode, ClipRatio> hashMap = this.h;
        hashMap.put(operateMode, clipRatio);
        if (operateMode == OperateMode.CANCEL) {
            clipRatio = hashMap.get(OperateMode.APPLY);
            if (clipRatio == null) {
                clipRatio = q;
            }
            Intrinsics.checkNotNull(clipRatio);
        }
        this.d = clipRatio;
        rVar.invoke((GifSynthesisViewModel.r) clipRatio);
        g(operateMode, hashMap);
    }

    @Override // com.oplus.aiunit.vision.hba
    public final void e(OperateMode operateMode, float f2, GifSynthesisViewModel.s sVar) {
        float f3;
        Intrinsics.checkNotNullParameter(operateMode, RequestParamConstant.RSP_KEY_MODE);
        kg8.i("GifSynthesisPreviewOperator", new p39(operateMode, f2, this), 2);
        Float valueOf = Float.valueOf(f2);
        HashMap<OperateMode, Float> hashMap = this.g;
        hashMap.put(operateMode, valueOf);
        if (operateMode == OperateMode.CANCEL) {
            Float f4 = hashMap.get(OperateMode.APPLY);
            if (f4 == null) {
                if (this.b == 2) {
                    f3 = 0.2f;
                } else {
                    f3 = 0.5f;
                }
                f4 = Float.valueOf(f3);
            }
            f2 = f4.floatValue();
        }
        this.c = f2;
        sVar.invoke((GifSynthesisViewModel.s) Float.valueOf(f2));
        g(operateMode, hashMap);
    }

    @VisibleForTesting(otherwise = 2)
    public final void h(Integer num) {
        int i;
        int size = this.e.size();
        Integer num2 = null;
        if (size < 2) {
            kg8.u("GifSynthesisPreviewOperator", null, new d(size), 2);
            return;
        }
        int i2 = b.f6601a[this.f.ordinal()];
        int i3 = 1;
        int i4 = 0;
        if (i2 == 1) {
            int i5 = size - 1;
            if (num != null) {
                i = num.intValue();
            } else {
                i = i5;
            }
            i3 = 0;
            i4 = i5;
        } else if (i2 == 2) {
            if (num != null) {
                i = num.intValue();
            } else {
                i = 0;
            }
            num2 = Integer.valueOf(size - 1);
        } else if (i2 != 3) {
            i = 0;
            i3 = 0;
        } else {
            int i6 = size - 1;
            if (num != null) {
                i = num.intValue();
                i3 = i6;
            } else {
                i3 = i6;
                i = 0;
            }
        }
        this.o = new a(i4, num2, i3, i);
        kg8.i("GifSynthesisPreviewOperator", new e(this), 2);
    }
}
