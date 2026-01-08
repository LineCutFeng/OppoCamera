package com.oplus.aiunit.vision;

import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* compiled from: PhotoPagerAdapterObservable.kt */
@SourceDebugExtension({"SMAP\nPhotoPagerAdapterObservable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPagerAdapterObservable.kt\ncom/oplus/gallery/photopager/PhotoPagerAdapterObservable\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,62:1\n1855#2,2:63\n*S KotlinDebug\n*F\n+ 1 PhotoPagerAdapterObservable.kt\ncom/oplus/gallery/photopager/PhotoPagerAdapterObservable\n*L\n56#1:63,2\n*E\n"})
/* loaded from: classes10.dex */
public final class cng<Observer> {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f2912a = new ArrayList();

    /* compiled from: PhotoPagerAdapterObservable.kt */
    @DebugMetadata(c = "com.oplus.gallery.photopager.PhotoPagerAdapterObservable$fireEvent$1", f = "PhotoPagerAdapterObservable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Observer, Unit> $block;
        int label;
        final /* synthetic */ cng<Observer> this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super Observer, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(cng<Observer> cng, Function1<? super Observer, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = cng;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.b(this.$block);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void a(Function1<? super Observer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        if (Looper.getMainLooper().isCurrentThread()) {
            b(function1);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new a(this, function1, null), 2, null);
        }
    }

    public final void b(Function1<? super Observer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        synchronized (this.f2912a) {
            Iterator it = this.f2912a.iterator();
            while (it.hasNext()) {
                function1.invoke((Object) it.next());
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
