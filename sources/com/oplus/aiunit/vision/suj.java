package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTimelineWithSortFragment;
import java.util.ArrayList;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: SelectionTimelineWithSortFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTimelineWithSortFragment$initImportedPaths$1", f = "SelectionTimelineWithSortFragment.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSelectionTimelineWithSortFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionTimelineWithSortFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionTimelineWithSortFragment$initImportedPaths$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1603#2,9:188\n1855#2:197\n1856#2:200\n1612#2:201\n29#3:198\n1#4:199\n1#4:202\n*S KotlinDebug\n*F\n+ 1 SelectionTimelineWithSortFragment.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionTimelineWithSortFragment$initImportedPaths$1\n*L\n75#1:188,9\n75#1:197\n75#1:200\n75#1:201\n75#1:198\n75#1:199\n*E\n"})
/* loaded from: classes8.dex */
public final class suj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ArrayList<String> $pathStrings;
    int label;
    final /* synthetic */ SelectionTimelineWithSortFragment this$0;

    /* compiled from: SelectionTimelineWithSortFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTimelineWithSortFragment$initImportedPaths$1$1", f = "SelectionTimelineWithSortFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<fue> $paths;
        int label;
        final /* synthetic */ SelectionTimelineWithSortFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SelectionTimelineWithSortFragment selectionTimelineWithSortFragment, List<fue> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = selectionTimelineWithSortFragment;
            this.$paths = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$paths, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SelectionTimelineWithSortFragment selectionTimelineWithSortFragment = this.this$0;
                int i = SelectionTimelineWithSortFragment.q1;
                selectionTimelineWithSortFragment.S4().f13430a = this.$paths;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public suj(ArrayList<String> arrayList, SelectionTimelineWithSortFragment selectionTimelineWithSortFragment, Continuation<? super suj> continuation) {
        super(2, continuation);
        this.$pathStrings = arrayList;
        this.this$0 = selectionTimelineWithSortFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new suj(this.$pathStrings, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList<String> arrayList = this.$pathStrings;
            ArrayList arrayList2 = new ArrayList();
            for (String str : arrayList) {
                Intrinsics.checkNotNull(str);
                fue c = j45.c(Uri.parse(str), null);
                if (c != null) {
                    arrayList2.add(c);
                }
            }
            if (!(!arrayList2.isEmpty())) {
                arrayList2 = null;
            }
            if (arrayList2 == null) {
                return Unit.INSTANCE;
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            a aVar = new a(this.this$0, arrayList2, null);
            this.label = 1;
            if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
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
        return ((suj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
