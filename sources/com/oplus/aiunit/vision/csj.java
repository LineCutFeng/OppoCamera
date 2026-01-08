package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.android.providers.downloads.Downloads;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: SelectionAlbumSetFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.albums.ui.SelectionAlbumSetFragment$setThumbnaiByInternalPath$1", f = "SelectionAlbumSetFragment.kt", i = {}, l = {Downloads.Impl.STATUS_PAUSED_BY_APP}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSelectionAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/selection/albums/ui/SelectionAlbumSetFragment$setThumbnaiByInternalPath$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,525:1\n1#2:526\n*E\n"})
/* loaded from: classes8.dex */
public final class csj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ArrayList<String> $moveToPathList;
    int label;
    final /* synthetic */ SelectionAlbumSetFragment this$0;

    /* compiled from: SelectionAlbumSetFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.albums.ui.SelectionAlbumSetFragment$setThumbnaiByInternalPath$1$1", f = "SelectionAlbumSetFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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
    public csj(ArrayList<String> arrayList, SelectionAlbumSetFragment selectionAlbumSetFragment, Continuation<? super csj> continuation) {
        super(2, continuation);
        this.$moveToPathList = arrayList;
        this.this$0 = selectionAlbumSetFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new csj(this.$moveToPathList, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) CollectionsKt.getOrNull(this.$moveToPathList, 0);
            Bitmap bitmap3 = null;
            if (str != null) {
                SelectionAlbumSetFragment selectionAlbumSetFragment = this.this$0;
                fue b = fue.b(str);
                Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                bitmap = SelectionAlbumSetFragment.G4(selectionAlbumSetFragment, b);
            } else {
                bitmap = null;
            }
            String str2 = (String) CollectionsKt.getOrNull(this.$moveToPathList, 1);
            if (str2 != null) {
                SelectionAlbumSetFragment selectionAlbumSetFragment2 = this.this$0;
                fue b2 = fue.b(str2);
                Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
                bitmap2 = SelectionAlbumSetFragment.G4(selectionAlbumSetFragment2, b2);
            } else {
                bitmap2 = null;
            }
            String str3 = (String) CollectionsKt.getOrNull(this.$moveToPathList, 2);
            if (str3 != null) {
                SelectionAlbumSetFragment selectionAlbumSetFragment3 = this.this$0;
                fue b3 = fue.b(str3);
                Intrinsics.checkNotNullExpressionValue(b3, "fromString(...)");
                bitmap3 = SelectionAlbumSetFragment.G4(selectionAlbumSetFragment3, b3);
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
        return ((csj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
