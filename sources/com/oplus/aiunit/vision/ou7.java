package com.oplus.aiunit.vision;

import android.net.Uri;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FileDownloadNotifier.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.basecloudability.sync.FileDownloadNotifier$notifyDownloadFinish$1", f = "FileDownloadNotifier.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nFileDownloadNotifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileDownloadNotifier.kt\ncom/oplus/gallery/framework/abilities/basecloudability/sync/FileDownloadNotifier$notifyDownloadFinish$1\n+ 2 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,75:1\n32#2,2:76\n*S KotlinDebug\n*F\n+ 1 FileDownloadNotifier.kt\ncom/oplus/gallery/framework/abilities/basecloudability/sync/FileDownloadNotifier$notifyDownloadFinish$1\n*L\n70#1:76,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ou7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $galleryId;
    final /* synthetic */ boolean $isOrigin;
    final /* synthetic */ int $state;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ou7(int i, int i2, boolean z, Uri uri, Continuation<? super ou7> continuation) {
        super(2, continuation);
        this.$galleryId = i;
        this.$state = i2;
        this.$isOrigin = z;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ou7(this.$galleryId, this.$state, this.$isOrigin, this.$uri, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Iterator<nu7> it = qu7.f9171a.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            int i = this.$galleryId;
            int i2 = this.$state;
            boolean z = this.$isOrigin;
            Uri uri = this.$uri;
            while (it.hasNext()) {
                it.next().a(i, i2, z, uri);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ou7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
