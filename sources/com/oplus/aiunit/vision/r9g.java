package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoMenuGetVideoFrameActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuGetVideoFrameActionRule$doGetVideoFrameAction$1", f = "PhotoMenuGetVideoFrameActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class r9g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ qlc $parentMediaItem;
    final /* synthetic */ PhotoItemViewData $viewData;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ q9g this$0;

    /* compiled from: PhotoMenuGetVideoFrameActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Bitmap, Unit> {
        final /* synthetic */ CoroutineScope $$this$launch;
        final /* synthetic */ Function0<Unit> $onDone;
        final /* synthetic */ qlc $parentMediaItem;
        final /* synthetic */ q9g this$0;

        /* compiled from: PhotoMenuGetVideoFrameActionRule.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuGetVideoFrameActionRule$doGetVideoFrameAction$1$1$1$1$1", f = "PhotoMenuGetVideoFrameActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.r9g$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0423a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Bitmap $frame;
            final /* synthetic */ fue $previewPath;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ q9g this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0423a(fue fue, q9g q9g, Bitmap bitmap, Continuation<? super C0423a> continuation) {
                super(2, continuation);
                this.$previewPath = fue;
                this.this$0 = q9g;
                this.$frame = bitmap;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0423a aVar = new C0423a(this.$previewPath, this.this$0, this.$frame, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Unit unit;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    fue e = j45.e(this.$previewPath);
                    if (e != null) {
                        q9g q9g = this.this$0;
                        Bitmap bitmap = this.$frame;
                        fue fue = this.$previewPath;
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(q9g.c.getContext().getResources(), bitmap);
                        Intrinsics.checkNotNullParameter(bitmapDrawable, "preview");
                        Intrinsics.checkNotNullParameter(e, "previewAlbumPath");
                        Intrinsics.checkNotNullParameter(fue, "previewItemPath");
                        Bundle bundle = new Bundle();
                        bundle.putString(GalleryOpenProvider.SET_PATH, e.toString());
                        bundle.putString("item_path", fue.toString());
                        ag2 ag2 = new ag2(bitmapDrawable, bundle, new v9g(q9g));
                        PhotoMenuControlViewModel L = q9g.c.L();
                        L.getClass();
                        Intrinsics.checkNotNullParameter(ag2, TrackHelper.KEY_ACTION_NAME);
                        L.t.postValue(new bg2(System.currentTimeMillis(), System.currentTimeMillis(), ag2));
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        kg8.o("PhotoMenuGetVideoFrameActionRule", "[execute] Capture image cannot toast bubble because set path cannot found", null);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0423a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CoroutineScope coroutineScope, Function0<Unit> function0, q9g q9g, qlc qlc) {
            super(1);
            this.$$this$launch = coroutineScope;
            this.$onDone = function0;
            this.this$0 = q9g;
            this.$parentMediaItem = qlc;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
            invoke(bitmap);
            return Unit.INSTANCE;
        }

        /* JADX INFO: finally extract failed */
        /* JADX WARNING: Code restructure failed: missing block: B:141:0x04c8, code lost:
            if (r0 == null) goto L_0x04ca;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:179:0x059d, code lost:
            if (kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(r10.c, com.oplus.aiunit.vision.tfj.i(kotlinx.coroutines.Dispatchers.INSTANCE), null, new com.oplus.aiunit.vision.r9g.a.C0423a(r0, r10, r24, r3), 2, null) == null) goto L_0x059f;
         */
        /* JADX WARNING: Removed duplicated region for block: B:155:0x0503  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(android.graphics.Bitmap r24) {
            /*
            // Method dump skipped, instructions count: 1460
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r9g.a.invoke(android.graphics.Bitmap):void");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r9g(q9g q9g, PhotoItemViewData photoItemViewData, Function0<Unit> function0, qlc qlc, Continuation<? super r9g> continuation) {
        super(2, continuation);
        this.this$0 = q9g;
        this.$viewData = photoItemViewData;
        this.$onDone = function0;
        this.$parentMediaItem = qlc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        r9g r9g = new r9g(this.this$0, this.$viewData, this.$onDone, this.$parentMediaItem, continuation);
        r9g.L$0 = obj;
        return r9g;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x00af A[Catch: all -> 0x00cd, TryCatch #0 {all -> 0x00cd, blocks: (B:5:0x0035, B:8:0x004d, B:10:0x005d, B:12:0x0067, B:14:0x0095, B:16:0x0099, B:18:0x00a6, B:21:0x00af, B:22:0x00c6), top: B:32:0x0035 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00de  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
        // Method dump skipped, instructions count: 244
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r9g.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((r9g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
