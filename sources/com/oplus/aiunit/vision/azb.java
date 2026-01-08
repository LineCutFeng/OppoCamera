package com.oplus.aiunit.vision;

import com.oplus.gallery.searchpage.locationsuggestion.LocationSuggestionViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LocationSuggestionViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.searchpage.locationsuggestion.LocationSuggestionViewModel$updateSearchKeyword$1", f = "LocationSuggestionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class azb extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $keyword;
    int label;
    final /* synthetic */ LocationSuggestionViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public azb(LocationSuggestionViewModel locationSuggestionViewModel, String str, Continuation<? super azb> continuation) {
        super(2, continuation);
        this.this$0 = locationSuggestionViewModel;
        this.$keyword = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new azb(this.this$0, this.$keyword, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x015d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
        // Method dump skipped, instructions count: 461
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.azb.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((azb) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
