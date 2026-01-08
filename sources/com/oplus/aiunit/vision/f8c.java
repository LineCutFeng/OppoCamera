package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.widget.FrameLayout;
import com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment;
import com.oplus.gallery.albumsetpage.travel.utils.ScreenStateHelper;
import com.oplus.gallery.albumsetpage.travel.utils.d;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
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

/* compiled from: MapTravelTabFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment$initAnimationMaskIfNeed$1$1$1", f = "MapTravelTabFragment.kt", i = {}, l = {619}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class f8c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ ScreenStateHelper.ScreenState $currentScreenState;
    final /* synthetic */ FrameLayout $mask;
    int label;
    final /* synthetic */ MapTravelTabFragment this$0;

    /* compiled from: MapTravelTabFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment$initAnimationMaskIfNeed$1$1$1$1", f = "MapTravelTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMapTravelTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapTravelTabFragment.kt\ncom/oplus/gallery/albumsetpage/maptravel/ui/MapTravelTabFragment$initAnimationMaskIfNeed$1$1$1$1\n+ 2 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n*L\n1#1,1098:1\n28#2:1099\n*S KotlinDebug\n*F\n+ 1 MapTravelTabFragment.kt\ncom/oplus/gallery/albumsetpage/maptravel/ui/MapTravelTabFragment$initAnimationMaskIfNeed$1$1$1$1\n*L\n623#1:1099\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FrameLayout $mask;
        final /* synthetic */ Bitmap $savedBitmap;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MapTravelTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MapTravelTabFragment mapTravelTabFragment, FrameLayout frameLayout, Bitmap bitmap, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = mapTravelTabFragment;
            this.$mask = frameLayout;
            this.$savedBitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.this$0, this.$mask, this.$savedBitmap, continuation);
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
                if (!this.this$0.isAdded() || this.this$0.isDetached() || !this.$mask.isAttachedToWindow()) {
                    kg8.G(3, "MapTravelTabFragment", "initAnimationMaskIfNeed, Fragment or View is invalid, skip setting background");
                    Bitmap bitmap = this.$savedBitmap;
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                } else {
                    Bitmap bitmap2 = this.$savedBitmap;
                    if (bitmap2 != null) {
                        MapTravelTabFragment mapTravelTabFragment = this.this$0;
                        FrameLayout frameLayout = this.$mask;
                        Resources resources = mapTravelTabFragment.getResources();
                        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                        frameLayout.setBackground(new BitmapDrawable(resources, bitmap2));
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        kg8.b("MapTravelTabFragment", 3, "initAnimationMaskIfNeed, no saved map mask found");
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f8c(Context context, ScreenStateHelper.ScreenState screenState, MapTravelTabFragment mapTravelTabFragment, FrameLayout frameLayout, Continuation<? super f8c> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.$currentScreenState = screenState;
        this.this$0 = mapTravelTabFragment;
        this.$mask = frameLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new f8c(this.$ctx, this.$currentScreenState, this.this$0, this.$mask, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Bitmap bitmap;
        Bitmap bitmap2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            d dVar = d.f13450a;
            Context context = this.$ctx;
            Intrinsics.checkNotNullExpressionValue(context, "$ctx");
            ScreenStateHelper.ScreenState screenState = this.$currentScreenState;
            dVar.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(screenState, "screenState");
            if (screenState == ScreenStateHelper.ScreenState.MULTI_WINDOW) {
                kg8.b("MapMaskFilesHelper", 3, "loadMapMaskBitmap, MULTI_WINDOW state, no need to load mask");
                bitmap = null;
            } else {
                try {
                    Result.Companion companion = Result.Companion;
                    File a2 = d.a(context, screenState);
                    if (a2.exists()) {
                        bitmap2 = BitmapFactory.decodeFile(a2.getAbsolutePath());
                        kg8.b("MapMaskFilesHelper", 3, "loadMapMaskBitmap, bitmap loaded successfully from: " + a2.getAbsolutePath());
                    } else {
                        kg8.b("MapMaskFilesHelper", 3, "loadMapMaskBitmap, file does not exist: " + a2.getAbsolutePath());
                        bitmap2 = null;
                    }
                    obj2 = Result.m99constructorimpl(bitmap2);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r1 = Result.m102exceptionOrNullimpl(obj2);
                if (r1 != null) {
                    kg8.l("MapMaskFilesHelper", 3, "loadMapMaskBitmap, failed to load bitmap: " + r1.getMessage(), null);
                }
                if (Result.m105isFailureimpl(obj2)) {
                    obj2 = null;
                }
                bitmap = (Bitmap) obj2;
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            a aVar = new a(this.this$0, this.$mask, bitmap, null);
            this.label = 1;
            if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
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
        return ((f8c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
