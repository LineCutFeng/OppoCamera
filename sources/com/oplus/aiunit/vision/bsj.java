package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.albumsetpage.selection.albums.ui.SelectionAlbumSetFragment;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: SelectionAlbumSetFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.albums.ui.SelectionAlbumSetFragment$setThumbnaiByExternalUri$1", f = "SelectionAlbumSetFragment.kt", i = {}, l = {EventType.SCENE_MODE_LEARNING}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class bsj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ArrayList<Uri> $moveToUriList;
    int label;
    final /* synthetic */ SelectionAlbumSetFragment this$0;

    /* compiled from: SelectionAlbumSetFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.albums.ui.SelectionAlbumSetFragment$setThumbnaiByExternalUri$1$1", f = "SelectionAlbumSetFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $bmpBottom;
        final /* synthetic */ Bitmap $bmpMiddle;
        final /* synthetic */ Bitmap $bmpTop;
        int label;
        final /* synthetic */ SelectionAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SelectionAlbumSetFragment selectionAlbumSetFragment, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = selectionAlbumSetFragment;
            this.$bmpTop = bitmap;
            this.$bmpMiddle = bitmap2;
            this.$bmpBottom = bitmap3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$bmpTop, this.$bmpMiddle, this.$bmpBottom, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SelectionAlbumSetFragment.I4(this.this$0, this.$bmpTop, this.$bmpMiddle, this.$bmpBottom);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bsj(ArrayList<Uri> arrayList, SelectionAlbumSetFragment selectionAlbumSetFragment, Continuation<? super bsj> continuation) {
        super(2, continuation);
        this.$moveToUriList = arrayList;
        this.this$0 = selectionAlbumSetFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new bsj(this.$moveToUriList, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Uri uri = (Uri) CollectionsKt.getOrNull(this.$moveToUriList, 0);
            Bitmap bitmap3 = null;
            if (uri != null) {
                bitmap = SelectionAlbumSetFragment.H4(this.this$0, uri);
            } else {
                bitmap = null;
            }
            Uri uri2 = (Uri) CollectionsKt.getOrNull(this.$moveToUriList, 1);
            if (uri2 != null) {
                bitmap2 = SelectionAlbumSetFragment.H4(this.this$0, uri2);
            } else {
                bitmap2 = null;
            }
            Uri uri3 = (Uri) CollectionsKt.getOrNull(this.$moveToUriList, 2);
            if (uri3 != null) {
                bitmap3 = SelectionAlbumSetFragment.H4(this.this$0, uri3);
            }
            MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(this.this$0, bitmap, bitmap2, bitmap3, null);
            this.label = 1;
            if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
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
        return ((bsj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
