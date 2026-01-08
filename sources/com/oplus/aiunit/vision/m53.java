package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.gfi;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: CardCaseAlbumViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.cardcase.viewmodel.CardCaseAlbumViewModel$loadMovablePathsForSelecting$1", f = "CardCaseAlbumViewModel.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class m53 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<List<fue>, Unit> $function;
    int label;

    /* compiled from: CardCaseAlbumViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.cardcase.viewmodel.CardCaseAlbumViewModel$loadMovablePathsForSelecting$1$1", f = "CardCaseAlbumViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<List<fue>, Unit> $function;
        final /* synthetic */ List<fue> $movablePaths;
        int label;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<com.oplus.aiunit.vision.fue>, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super List<fue>, Unit> function1, List<fue> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$function = function1;
            this.$movablePaths = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$function, this.$movablePaths, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$function.invoke(this.$movablePaths);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<com.oplus.aiunit.vision.fue>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m53(Function1<? super List<fue>, Unit> function1, Continuation<? super m53> continuation) {
        super(2, continuation);
        this.$function = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m53(this.$function, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object obj2;
        Closeable closeable;
        Cursor cursor;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            b63.f2224a.getClass();
            s6o.b();
            HashSet hashSet = new HashSet();
            hashSet.addAll(w63.c("card_case_card_type_certificates"));
            hashSet.addAll(w63.c("card_case_card_type_bank_card"));
            hashSet.addAll(w63.c("card_case_card_type_bill"));
            String h = y63.h(hashSet);
            ArrayList arrayList = new ArrayList();
            if (h == null || h.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                try {
                    Result.Companion companion = Result.Companion;
                    gfi.a aVar = new gfi.a();
                    aVar.f6623a = 0;
                    aVar.b = 20;
                    aVar.f = h;
                    aVar.h = new e93();
                    closeable = (Closeable) new gfi(aVar).a();
                    cursor = (Cursor) closeable;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                if (cursor.getCount() <= 0) {
                    kg8.e("CardCaseDataOperationApi", "getMovablePaths it.count <= 0 ", null);
                    CloseableKt.closeFinally(closeable, null);
                } else {
                    int columnIndex = cursor.getColumnIndex("_id");
                    int columnIndex2 = cursor.getColumnIndex("media_type");
                    while (cursor.moveToNext()) {
                        int i2 = cursor.getInt(columnIndex);
                        if (cursor.getInt(columnIndex2) == 1) {
                            arrayList.add(uvb.q0.c(i2));
                        } else {
                            arrayList.add(lxb.n0.c(i2));
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(closeable, null);
                    obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                    Throwable r1 = Result.m102exceptionOrNullimpl(obj2);
                    if (r1 != null) {
                        kg8.o("CardCaseDataOperationApi", "getMovablePaths", r1);
                    }
                }
            }
            MainCoroutineDispatcher i3 = tfj.i(Dispatchers.INSTANCE);
            a aVar2 = new a(this.$function, arrayList, null);
            this.label = 1;
            if (BuildersKt.withContext(i3, aVar2, this) == coroutine_suspended) {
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
        return ((m53) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
