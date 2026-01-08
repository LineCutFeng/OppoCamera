package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: CollageViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.CollageViewModel$collectData$1", f = "CollageViewModel.kt", i = {}, l = {752}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class oh4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CollageViewModel this$0;

    /* compiled from: CollageViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.CollageViewModel$collectData$1$1", f = "CollageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function3<CollageInputArgumentViewModel.CollageType, List<? extends fue>, Continuation<? super Pair<? extends List<? extends fue>, ? extends Boolean>>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public a(Continuation<? super a> continuation) {
            super(3, continuation);
        }

        public final Object invoke(CollageInputArgumentViewModel.CollageType collageType, List<fue> list, Continuation<? super Pair<? extends List<fue>, Boolean>> continuation) {
            a aVar = new a(continuation);
            aVar.L$0 = collageType;
            aVar.L$1 = list;
            return aVar.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            boolean z2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CollageInputArgumentViewModel.CollageType collageType = (CollageInputArgumentViewModel.CollageType) this.L$0;
                List list = (List) this.L$1;
                boolean z3 = false;
                if (collageType == CollageInputArgumentViewModel.CollageType.LivePhoto) {
                    Intrinsics.checkNotNullParameter(list, "userAssetPaths");
                    List<fue> list2 = list;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        for (fue fue : list2) {
                            qlc h = fwb.h(fue);
                            if (!(h instanceof qlc)) {
                                h = null;
                            }
                            if (h != null) {
                                z2 = vlc.r(h);
                                continue;
                            } else {
                                z2 = false;
                                continue;
                            }
                            if (z2) {
                                z = true;
                                break;
                            }
                        }
                    }
                    z = false;
                    if (z) {
                        z3 = true;
                    }
                }
                return new Pair(list, Boxing.boxBoolean(z3));
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(CollageInputArgumentViewModel.CollageType collageType, List<? extends fue> list, Continuation<? super Pair<? extends List<? extends fue>, ? extends Boolean>> continuation) {
            return invoke(collageType, (List<fue>) list, (Continuation<? super Pair<? extends List<fue>, Boolean>>) continuation);
        }
    }

    /* compiled from: CollageViewModel.kt */
    @SourceDebugExtension({"SMAP\nCollageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/CollageViewModel$collectData$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1369:1\n1559#2:1370\n1590#2,4:1371\n*S KotlinDebug\n*F\n+ 1 CollageViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/CollageViewModel$collectData$1$2\n*L\n753#1:1370\n753#1:1371,4\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CollageViewModel f8052a;

        public b(CollageViewModel collageViewModel) {
            this.f8052a = collageViewModel;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Uri e;
            boolean z;
            boolean z2;
            Pair pair = (Pair) obj;
            boolean booleanValue = ((Boolean) pair.component2()).booleanValue();
            List list = (List) pair.component1();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (T t : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                fue fue = (fue) t;
                qlc i3 = fwb.i(fue, false, false);
                if (i3 == null || (e = i3.e()) == null) {
                    return Unit.INSTANCE;
                }
                Intrinsics.checkNotNull(e);
                List listOf = CollectionsKt.listOf(fue);
                Intrinsics.checkNotNullParameter(listOf, "userAssetPaths");
                List<fue> list2 = listOf;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (fue fue2 : list2) {
                        qlc i4 = fwb.i(fue2, false, false);
                        if (!(i4 instanceof qlc)) {
                            i4 = null;
                        }
                        if (i4 != null) {
                            z2 = vlc.r(i4);
                            continue;
                        } else {
                            z2 = false;
                            continue;
                        }
                        if (z2) {
                            z = true;
                            break;
                        }
                    }
                }
                z = false;
                arrayList.add(new u74(e, i, z));
                i = i2;
            }
            Object withContext = BuildersKt.withContext(Dispatchers.getMain(), new ph4(this.f8052a, arrayList, booleanValue, null), continuation);
            if (withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return withContext;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oh4(CollageViewModel collageViewModel, Continuation<? super oh4> continuation) {
        super(2, continuation);
        this.this$0 = collageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new oh4(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow combine = FlowKt.combine(this.this$0.I().b, this.this$0.I().c, new a(null));
            b bVar = new b(this.this$0);
            this.label = 1;
            if (combine.collect(bVar, this) == coroutine_suspended) {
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
        return ((oh4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
