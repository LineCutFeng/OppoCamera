package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.un1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BaseCast.kt */
@SourceDebugExtension({"SMAP\nBaseCast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCast.kt\ncom/oplus/gallery/framework/abilities/cast/protocol/BaseCast\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"})
/* loaded from: classes9.dex */
public abstract class tn1 implements p5a, u5a, ica {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10426a;
    public final String b;
    public t5a c;
    public boolean d;
    public boolean e;
    public boolean f;
    public y5a g;
    public final ArrayList<t5a> h;
    public u5a i;
    public w5a j;
    public ica k;
    public final Lazy l;

    /* compiled from: BaseCast.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<h99> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final h99 invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new h99(context);
        }
    }

    /* compiled from: BaseCast.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.protocol.BaseCast$onDeviceSearched$1", f = "BaseCast.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<t5a> $castDevices;
        int label;
        final /* synthetic */ tn1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(tn1 tn1, List<t5a> list, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = tn1;
            this.$castDevices = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$castDevices, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                u5a u5a = this.this$0.i;
                if (u5a != null) {
                    u5a.c(this.$castDevices);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public tn1() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        this.f10426a = context;
        this.b = "BaseCast";
        this.h = new ArrayList<>();
        this.l = LazyKt.lazy(a.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.p5a
    public void B(y5a y5a) {
        this.g = y5a;
    }

    @Override // com.oplus.aiunit.vision.ica
    public final void a(int i, t5a t5a, int i2) {
        Intrinsics.checkNotNullParameter(t5a, "device");
        ica ica = this.k;
        if (ica != null) {
            ica.a(i, t5a, i2);
        }
    }

    @Override // com.oplus.aiunit.vision.u5a
    public final void c(List<t5a> list) {
        Intrinsics.checkNotNullParameter(list, "castDevices");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new b(this, list, null), 2, null);
    }

    public final void d(String str) {
        Unit unit;
        Intrinsics.checkNotNullParameter(str, "dirPath");
        tt7 tt7 = new tt7(str);
        if (!tt7.e()) {
            tt7 = null;
        }
        if (tt7 != null) {
            pv7.k(tt7);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.e(this.b, "clearCache cache dir does not exist", null);
        }
    }

    public final void e(Uri uri, String... strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(strArr, "toPackageList");
        ((h99) this.l.getValue()).a(uri, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final void f() {
        h99 h99 = (h99) this.l.getValue();
        synchronized (h99.c) {
            Iterator<Pair<String, Uri>> it = h99.c.iterator();
            while (it.hasNext()) {
                Pair<String, Uri> next = it.next();
                h99.f4978a.revokeUriPermission(next.getFirst(), next.getSecond(), 1);
            }
            h99.c.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.p5a
    public boolean p(int i) {
        y5a y5a = this.g;
        if (y5a != null) {
            return y5a.h(i);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.p5a
    public boolean r(t5a t5a, t5a t5a2) {
        Intrinsics.checkNotNullParameter(t5a, "targetDevice");
        Intrinsics.checkNotNullParameter(t5a2, "castingDevice");
        return Intrinsics.areEqual(t5a.b(), t5a2.b());
    }

    @Override // com.oplus.aiunit.vision.p5a
    public void s(un1.d dVar) {
        this.j = dVar;
    }

    @Override // com.oplus.aiunit.vision.p5a
    public final boolean u() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.p5a
    public boolean v() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.p5a
    public final void x(un1.b bVar) {
        this.k = bVar;
    }

    @Override // com.oplus.aiunit.vision.p5a
    public Object y(Continuation<? super Unit> continuation) {
        StringBuilder sb = new StringBuilder("release, this=");
        sb.append(this);
        sb.append(" isDeviceOpened=");
        k3c.a(sb, this.f, "BaseCast", null);
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.p5a
    public Unit z(Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.z5a
    public final void b(int i) {
    }
}
