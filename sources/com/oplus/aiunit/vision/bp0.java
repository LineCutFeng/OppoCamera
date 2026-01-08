package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.ui.g;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AllAlbumSetViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel$loadFootVirtualAlbumSet$1$1", f = "AllAlbumSetViewModel.kt", i = {}, l = {450}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAllAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AllAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/AllAlbumSetViewModel$loadFootVirtualAlbumSet$1$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,812:1\n215#2,2:813\n*S KotlinDebug\n*F\n+ 1 AllAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/AllAlbumSetViewModel$loadFootVirtualAlbumSet$1$1\n*L\n447#1:813,2\n*E\n"})
/* loaded from: classes8.dex */
public final class bp0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ g $virtualBuilder;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AllAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bp0(g gVar, AllAlbumSetViewModel allAlbumSetViewModel, Continuation<? super bp0> continuation) {
        super(2, continuation);
        this.$virtualBuilder = gVar;
        this.this$0 = allAlbumSetViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new bp0(this.$virtualBuilder, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AllAlbumSetViewModel allAlbumSetViewModel;
        g gVar;
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            allAlbumSetViewModel = this.this$0;
            gVar = this.$virtualBuilder;
            it = ((Map) this.$virtualBuilder.c.getValue()).entrySet().iterator();
        } else if (i == 1) {
            it = (Iterator) this.L$2;
            gVar = (g) this.L$1;
            allAlbumSetViewModel = (AllAlbumSetViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            this.L$0 = allAlbumSetViewModel;
            this.L$1 = gVar;
            this.L$2 = it;
            this.label = 1;
            if (AllAlbumSetViewModel.C(allAlbumSetViewModel, gVar, ((Number) entry.getKey()).intValue(), (a) entry.getValue(), "loadFootVirtualAlbumSet") == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((bp0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
