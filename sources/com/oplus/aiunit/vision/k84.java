package com.oplus.aiunit.vision;

import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.cobox.solutions.SolutionType;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: CollageEditFinishTrackViewModel.kt */
@SourceDebugExtension({"SMAP\nCollageEditFinishTrackViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageEditFinishTrackViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/track/CollageEditFinishTrackViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,397:1\n1774#2,4:398\n*S KotlinDebug\n*F\n+ 1 CollageEditFinishTrackViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/track/CollageEditFinishTrackViewModel\n*L\n230#1:398,4\n*E\n"})
/* loaded from: classes8.dex */
public final class k84 {

    /* renamed from: a  reason: collision with root package name */
    public final CollageViewModel f6206a;
    public long c;
    public long e;
    public long g;
    public szk h;
    public int i;
    public long b = Long.MAX_VALUE;
    public long d = Long.MAX_VALUE;
    public long f = Long.MAX_VALUE;

    /* compiled from: CollageEditFinishTrackViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.track.CollageEditFinishTrackViewModel$1", f = "CollageEditFinishTrackViewModel.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ k84 this$0;

        /* compiled from: CollageEditFinishTrackViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.k84$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0288a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ k84 f6207a;

            public C0288a(k84 k84) {
                this.f6207a = k84;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object withContext = BuildersKt.withContext(Dispatchers.getMain(), new j84(this.f6207a, (List) obj, null), continuation);
                if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return withContext;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(k84 k84, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = k84;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<List<qg4>> flow = this.this$0.f6206a.N().f;
                C0288a aVar = new C0288a(this.this$0);
                this.label = 1;
                if (flow.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CollageEditFinishTrackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f6208a;
        public final int b;
        public final String c;
        public final String d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;
        public final int k;
        public final int l;
        public final Integer m;

        public b(int i, int i2, String str, String str2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, Integer num) {
            Intrinsics.checkNotNullParameter(str, "solution");
            this.f6208a = i;
            this.b = i2;
            this.c = str;
            this.d = str2;
            this.e = i3;
            this.f = i4;
            this.g = i5;
            this.h = i6;
            this.i = i7;
            this.j = i8;
            this.k = i9;
            this.l = i10;
            this.m = num;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f6208a == (bVar = (b) obj).f6208a && this.b == bVar.b && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d) && this.e == bVar.e && this.f == bVar.f && this.g == bVar.g && this.h == bVar.h && this.i == bVar.i && this.j == bVar.j && this.k == bVar.k && this.l == bVar.l && Intrinsics.areEqual(this.m, bVar.m)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int b = nl.b(this.c, l65.a(this.b, Integer.hashCode(this.f6208a) * 31, 31), 31);
            int i2 = 0;
            String str = this.d;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int a2 = l65.a(this.l, l65.a(this.k, l65.a(this.j, l65.a(this.i, l65.a(this.h, l65.a(this.g, l65.a(this.f, l65.a(this.e, (b + i) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
            Integer num = this.m;
            if (num != null) {
                i2 = num.hashCode();
            }
            return a2 + i2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("EditFinishTrackEntry(entranceType=");
            sb.append(this.f6208a);
            sb.append(", solutionType=");
            sb.append(this.b);
            sb.append(", solution=");
            sb.append(this.c);
            sb.append(", ratio=");
            sb.append(this.d);
            sb.append(", exitType=");
            sb.append(this.e);
            sb.append(", popoutCount=");
            sb.append(this.f);
            sb.append(", enablePopoutCount=");
            sb.append(this.g);
            sb.append(", importDuration=");
            sb.append(this.h);
            sb.append(", exportDuration=");
            sb.append(this.i);
            sb.append(", collageDuration=");
            sb.append(this.j);
            sb.append(", assetCount=");
            sb.append(this.k);
            sb.append(", borderType=");
            sb.append(this.l);
            sb.append(", playbackMode=");
            return wr3.b(sb, this.m, ')');
        }
    }

    /* compiled from: CollageEditFinishTrackViewModel.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6209a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[CollageInputArgumentViewModel.CollageType.values().length];
            try {
                iArr[CollageInputArgumentViewModel.CollageType.LivePhoto.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CollageInputArgumentViewModel.CollageType.Image.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f6209a = iArr;
            int[] iArr2 = new int[SolutionType.values().length];
            try {
                iArr2[SolutionType.Join.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[SolutionType.Template.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SolutionType.Poster.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            b = iArr2;
        }
    }

    public k84(CollageViewModel collageViewModel) {
        Intrinsics.checkNotNullParameter(collageViewModel, "collageViewModel");
        this.f6206a = collageViewModel;
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(collageViewModel), null, null, new a(this, null), 3, null);
    }

    public final void a() {
        this.g = RangesKt.coerceAtLeast(System.currentTimeMillis() - this.f, 0L);
    }

    public final void b() {
        if (this.c == 0) {
            this.c = RangesKt.coerceAtLeast(System.currentTimeMillis() - this.b, 0L);
        }
        if (this.f == Long.MAX_VALUE) {
            this.f = System.currentTimeMillis();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0118  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0132  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x014d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(int r26) {
        /*
        // Method dump skipped, instructions count: 384
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k84.c(int):void");
    }
}
