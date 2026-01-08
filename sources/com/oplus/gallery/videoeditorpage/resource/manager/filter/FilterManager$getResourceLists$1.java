package com.oplus.gallery.videoeditorpage.resource.manager.filter;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.vp1;
import com.oplus.gallery.videoeditorpage.resource.room.entity.FilterEntity;
import java.util.List;
import kotlin.Metadata;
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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FilterManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.resource.manager.filter.FilterManager$getResourceLists$1", f = "FilterManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nFilterManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterManager.kt\ncom/oplus/gallery/videoeditorpage/resource/manager/filter/FilterManager$getResourceLists$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,138:1\n17#2,6:139\n*S KotlinDebug\n*F\n+ 1 FilterManager.kt\ncom/oplus/gallery/videoeditorpage/resource/manager/filter/FilterManager$getResourceLists$1\n*L\n75#1:139,6\n*E\n"})
/* loaded from: classes11.dex */
public final class FilterManager$getResourceLists$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<List<? extends FilterEntity>, Unit> $callback;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<? extends com.oplus.gallery.videoeditorpage.resource.room.entity.FilterEntity>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FilterManager$getResourceLists$1(Function1<? super List<? extends FilterEntity>, Unit> function1, Continuation<? super FilterManager$getResourceLists$1> continuation) {
        super(2, continuation);
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FilterManager$getResourceLists$1 filterManager$getResourceLists$1 = new FilterManager$getResourceLists$1(this.$callback, continuation);
        filterManager$getResourceLists$1.L$0 = obj;
        return filterManager$getResourceLists$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Function1<List<? extends FilterEntity>, Unit> function1 = this.$callback;
            long currentTimeMillis = System.currentTimeMillis();
            FilterManager.INSTANCE.getFilterProcessor().loadFilterEntityList(new Function1<List<FilterEntity>, Unit>((CoroutineScope) this.L$0, function1) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.filter.FilterManager$getResourceLists$1$duration$1$1
                final /* synthetic */ CoroutineScope $$this$launch;
                final /* synthetic */ Function1<List<? extends FilterEntity>, Unit> $callback;

                /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<? extends com.oplus.gallery.videoeditorpage.resource.room.entity.FilterEntity>, kotlin.Unit> */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.$$this$launch = r1;
                    this.$callback = r2;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<FilterEntity> list) {
                    invoke(list);
                    return Unit.INSTANCE;
                }

                public final void invoke(List<FilterEntity> list) {
                    Intrinsics.checkNotNullParameter(list, "list");
                    CoroutineScope coroutineScope = this.$$this$launch;
                    Function1<List<? extends FilterEntity>, Unit> function12 = this.$callback;
                    synchronized (coroutineScope) {
                        if (FilterManager.filterCaches.isEmpty()) {
                            FilterManager.filterCaches.add(FilterManager.INSTANCE.createNoneFilter());
                            FilterManager.filterCaches.addAll(list);
                            kg8.b("FilterManager", 3, "[getResourceLists] addAll size: " + FilterManager.filterCaches.size());
                        }
                        function12.invoke(FilterManager.filterCaches);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            });
            vp1.d("[getResourceLists] loadFilterEntityList cost: ", System.currentTimeMillis() - currentTimeMillis, "FilterManager", 3);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FilterManager$getResourceLists$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
