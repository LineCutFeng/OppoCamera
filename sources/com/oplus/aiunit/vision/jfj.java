package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SceneDispatcher.kt */
@SourceDebugExtension({"SMAP\nSceneDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SceneDispatcher.kt\ncom/oplus/gallery/standard_lib/scene/limit/SceneDispatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1855#2:60\n1856#2:62\n1#3:61\n*S KotlinDebug\n*F\n+ 1 SceneDispatcher.kt\ncom/oplus/gallery/standard_lib/scene/limit/SceneDispatcher\n*L\n54#1:60\n54#1:62\n*E\n"})
/* loaded from: classes10.dex */
public final class jfj {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f5878a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: SceneDispatcher.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<HashSet<uka>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashSet<uka> invoke() {
            return new HashSet<>();
        }
    }

    /* compiled from: SceneDispatcher.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $scene;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$scene = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "sendScene: scene=" + this.$scene;
        }
    }

    /* compiled from: SceneDispatcher.kt */
    @DebugMetadata(c = "com.oplus.gallery.standard_lib.scene.limit.SceneDispatcher$sendScene$2", f = "SceneDispatcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $scene;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$scene = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$scene, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Lazy lazy = jfj.f5878a;
                int i = this.$scene;
                ArrayList arrayList = new ArrayList((HashSet) jfj.f5878a.getValue());
                kg8.i("SceneDispatcher", new ifj(i, arrayList), 2);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    uka uka = (uka) it.next();
                    Integer valueOf = Integer.valueOf(uka.a());
                    int intValue = valueOf.intValue();
                    if ((intValue & i) == i || intValue == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        valueOf = null;
                    }
                    if (valueOf != null) {
                        valueOf.intValue();
                        uka.b(i);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static void a(int i) {
        kg8.i("SceneDispatcher", new b(i), 2);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new c(i, null), 2, null);
    }
}
