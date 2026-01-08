package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.ContentValues;
import android.net.Uri;
import com.oplus.aiunit.vision.q84;
import com.oplus.aiunit.vision.z84;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageExportViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.export.CollageExportViewModel$launchSaveToMediaStoreJob$1$1", f = "CollageExportViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class g94 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ bw7 $exportFileResponse;
    final /* synthetic */ long $exportSession;
    final /* synthetic */ Uri $path;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ z84 this$0;

    /* compiled from: CollageExportViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $path;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Uri uri) {
            super(0);
            this.$path = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[launchSaveToMediaStoreJob] Success, path=" + this.$path;
        }
    }

    /* compiled from: CollageExportViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $path;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Uri uri) {
            super(0);
            this.$path = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[launchSaveToMediaStoreJob] fail, path=" + this.$path;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g94(z84 z84, Uri uri, bw7 bw7, long j, Continuation<? super g94> continuation) {
        super(2, continuation);
        this.this$0 = z84;
        this.$path = uri;
        this.$exportFileResponse = bw7;
        this.$exportSession = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        g94 g94 = new g94(this.this$0, this.$path, this.$exportFileResponse, this.$exportSession, continuation);
        g94.L$0 = obj;
        return g94;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            qi8.d("launchSaveToMediaStoreJob");
            Application application = this.this$0.f12881a.getApplication();
            Uri uri = this.$path;
            bw7 bw7 = this.$exportFileResponse;
            Unit unit = null;
            try {
                Result.Companion companion = Result.Companion;
                tt7 tt7 = bw7.e;
                ContentValues contentValues = new ContentValues();
                if (t0d.j("image/jpeg")) {
                    contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(tt7.t()));
                    contentValues.put("is_pending", (Integer) 0);
                } else {
                    contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(tt7.t()));
                    contentValues.put("is_pending", (Integer) 0);
                }
                long currentTimeMillis = System.currentTimeMillis() / ((long) 1000);
                contentValues.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, Long.valueOf(currentTimeMillis));
                contentValues.put(GalleryOpenProvider.COLUMN_DATE_ADD, Long.valueOf(currentTimeMillis));
                application.getContentResolver().update(uri, contentValues, null, null);
                MediaStoreScannerHelper.h(application, tt7.f(), true, null);
                z84.f(uri, contentValues);
                z84.a(contentValues, uri, tt7);
                qwb n = fwb.n(uri);
                if (n != null) {
                    z84.e(application, n);
                } else {
                    n = null;
                }
                obj2 = Result.m99constructorimpl(n);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
            if (r0 != null) {
                kg8.u("CollageExportViewModel", null, new u94(r0), 2);
            }
            if (Result.m105isFailureimpl(obj2)) {
                obj2 = null;
            }
            qlc qlc = (qlc) obj2;
            z84 z84 = this.this$0;
            Uri uri2 = this.$path;
            long j = this.$exportSession;
            bw7 bw72 = this.$exportFileResponse;
            if (qlc != null) {
                kg8.c("CollageExportViewModel", 3, new a(uri2));
                z84.c.setValue(new z84.a.e(uri2, qlc, j));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                kg8.c("CollageExportViewModel", 3, new b(uri2));
                z84.c(bw72);
                z84.c.setValue(new z84.a.b(q84.k.f8857a));
            }
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((g94) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
