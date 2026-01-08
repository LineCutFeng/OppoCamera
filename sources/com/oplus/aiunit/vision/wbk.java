package com.oplus.aiunit.vision;

import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumAccountInviteViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedAlbumAccountInviteViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumAccountInviteViewModel$queryContacts$1", f = "SharedAlbumAccountInviteViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class wbk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $query;
    int label;
    final /* synthetic */ SharedAlbumAccountInviteViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wbk(SharedAlbumAccountInviteViewModel sharedAlbumAccountInviteViewModel, String str, Continuation<? super wbk> continuation) {
        super(2, continuation);
        this.this$0 = sharedAlbumAccountInviteViewModel;
        this.$query = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wbk(this.this$0, this.$query, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a1  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            if (r0 != 0) goto L_0x00b3
            kotlin.ResultKt.throwOnFailure(r9)
            com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumAccountInviteViewModel r9 = r8.this$0
            kotlin.Lazy r9 = r9.c
            java.lang.Object r9 = r9.getValue()
            com.oplus.aiunit.vision.cck r9 = (com.oplus.aiunit.vision.cck) r9
            java.lang.String r0 = r8.$query
            r9.getClass()
            java.lang.String r9 = "query"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r9)
            int r9 = r0.length()
            if (r9 != 0) goto L_0x0026
            r9 = 1
            goto L_0x0027
        L_0x0026:
            r9 = 0
        L_0x0027:
            if (r9 == 0) goto L_0x002f
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
            goto L_0x00a2
        L_0x002f:
            android.net.Uri r9 = android.provider.ContactsContract.CommonDataKinds.Phone.CONTENT_FILTER_URI
            android.net.Uri$Builder r9 = r9.buildUpon()
            r9.appendPath(r0)
            java.lang.String r0 = "oppo_query"
            java.lang.String r1 = "true"
            r9.appendQueryParameter(r0, r1)
            android.net.Uri r3 = r9.build()
            android.content.Context r9 = com.oplus.aiunit.vision.zt4.f13129a
            r0 = 0
            if (r9 == 0) goto L_0x004a
            goto L_0x0050
        L_0x004a:
            java.lang.String r9 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r9)
            r9 = r0
        L_0x0050:
            android.content.ContentResolver r2 = r9.getContentResolver()
            java.lang.String[] r4 = com.oplus.aiunit.vision.cck.f2725a
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r9 = r2.query(r3, r4, r5, r6, r7)
            java.io.Closeable r9 = (java.io.Closeable) r9
            r1 = r9
            android.database.Cursor r1 = (android.database.Cursor) r1     // Catch: all -> 0x00ac
            if (r1 == 0) goto L_0x0096
            int r2 = r1.getCount()     // Catch: all -> 0x00ac
            if (r2 > 0) goto L_0x006b
            goto L_0x0096
        L_0x006b:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: all -> 0x00ac
            r2.<init>()     // Catch: all -> 0x00ac
            java.lang.String r3 = "display_name"
            int r3 = r1.getColumnIndex(r3)     // Catch: all -> 0x00ac
            java.lang.String r4 = "data1"
            int r4 = r1.getColumnIndex(r4)     // Catch: all -> 0x00ac
        L_0x007c:
            boolean r5 = r1.moveToNext()     // Catch: all -> 0x00ac
            if (r5 == 0) goto L_0x0097
            java.lang.String r5 = r1.getString(r3)     // Catch: all -> 0x00ac
            java.lang.String r6 = r1.getString(r4)     // Catch: all -> 0x00ac
            com.oplus.aiunit.vision.hz9 r7 = new com.oplus.aiunit.vision.hz9     // Catch: all -> 0x00ac
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)     // Catch: all -> 0x00ac
            r7.<init>(r6, r5)     // Catch: all -> 0x00ac
            r2.add(r7)     // Catch: all -> 0x00ac
            goto L_0x007c
        L_0x0096:
            r2 = r0
        L_0x0097:
            kotlin.io.CloseableKt.closeFinally(r9, r0)
            if (r2 != 0) goto L_0x00a1
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
            goto L_0x00a2
        L_0x00a1:
            r9 = r2
        L_0x00a2:
            com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumAccountInviteViewModel r8 = r8.this$0
            androidx.lifecycle.MutableLiveData<java.util.List<com.oplus.aiunit.vision.hz9>> r8 = r8.g
            r8.postValue(r9)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x00ac:
            r8 = move-exception
            throw r8     // Catch: all -> 0x00ae
        L_0x00ae:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r9, r8)
            throw r0
        L_0x00b3:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wbk.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wbk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
