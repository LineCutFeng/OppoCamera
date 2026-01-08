package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.gallery.photoeditor.editingvvm.sticker.StickerUiEventId;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.photoeditor.editingvvm.sticker.ui.StickerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: StickerVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.StickerVM$notifyInitData$1", f = "StickerVM.kt", i = {}, l = {778, 786}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class tbl extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ibl this$0;

    /* compiled from: StickerVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.StickerVM$notifyInitData$1$2", f = "StickerVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ hbl $bean;
        int label;
        final /* synthetic */ ibl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ibl ibl, hbl hbl, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = ibl;
            this.$bean = hbl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$bean, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                k8i<hbl> k8i = this.this$0.o;
                if (k8i != null) {
                    k8i.a(this.$bean);
                }
                this.this$0.g = true;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tbl(ibl ibl, Continuation<? super tbl> continuation) {
        super(2, continuation);
        this.this$0 = ibl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new tbl(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        hbl hbl;
        hbl hbl2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ibl ibl = this.this$0;
            this.label = 1;
            obj2 = ibl.o(ibl, this);
            if (obj2 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
            obj2 = obj;
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj2;
        ArrayList g = this.this$0.f.b.g();
        xpa xpa = this.this$0.c;
        if (xpa == null || (hbl2 = (hbl) han.b(xpa, "StickerVM/UiState")) == null) {
            hbl = new hbl(null, 0, null, null, false, 511);
        } else {
            StickerUiEventId stickerUiEventId = hbl2.f5008a;
            List<List<StickerItem>> list2 = hbl2.b;
            List<o9l> list3 = hbl2.c;
            int i2 = hbl2.d;
            Map<Integer, ? extends List<StickerItem>> map = hbl2.e;
            StickerItem stickerItem = hbl2.f;
            Drawable drawable = hbl2.g;
            StickerView stickerView = hbl2.h;
            boolean z = hbl2.i;
            Intrinsics.checkNotNullParameter(stickerUiEventId, "id");
            hbl = new hbl(stickerUiEventId, list2, list3, i2, map, stickerItem, drawable, stickerView, z);
        }
        ibl ibl2 = this.this$0;
        StickerUiEventId stickerUiEventId2 = StickerUiEventId.INIT;
        Intrinsics.checkNotNullParameter(stickerUiEventId2, "<set-?>");
        hbl.f5008a = stickerUiEventId2;
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.collections.MutableList<com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem>>");
        hbl.b = TypeIntrinsics.asMutableList(list);
        ibl2.getClass();
        hbl.c = CollectionsKt.toMutableList((Collection) g);
        MainCoroutineDispatcher main = Dispatchers.getMain();
        a aVar = new a(this.this$0, hbl, null);
        this.label = 2;
        if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((tbl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
