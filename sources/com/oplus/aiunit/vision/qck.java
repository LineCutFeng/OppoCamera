package com.oplus.aiunit.vision;

import androidx.appcompat.app.AlertDialog;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.xck;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import com.oplus.sharealbum.bean.ChangeSharedAlbumAttributeRequest;
import com.oplus.sharealbum.bean.CreateSharedAlbumRequest;
import com.oplus.sharealbum.bean.CreateSharedAlbumResponse;
import com.oplus.sharealbum.net.ApiResponse;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumEditDialogHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.view.SharedAlbumEditDialogHelper$onDialogPositiveButtonClick$1", f = "SharedAlbumEditDialogHelper.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class qck extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AlertDialog $alertDialog;
    final /* synthetic */ Function1<SharedAlbumResponse, Unit> $callback;
    final /* synthetic */ String $content;
    final /* synthetic */ SharedAlbumResponse $res;
    final /* synthetic */ String $trackPageId;
    int label;

    /* compiled from: SharedAlbumEditDialogHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.view.SharedAlbumEditDialogHelper$onDialogPositiveButtonClick$1$1", f = "SharedAlbumEditDialogHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AlertDialog $alertDialog;
        final /* synthetic */ Function1<SharedAlbumResponse, Unit> $callback;
        final /* synthetic */ String $content;
        final /* synthetic */ SharedAlbumResponse $res;
        final /* synthetic */ String $trackPageId;
        int label;

        /* compiled from: SharedAlbumEditDialogHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.qck$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0412a extends Lambda implements Function1<ApiResponse<SharedAlbumResponse>, Unit> {
            final /* synthetic */ AlertDialog $alertDialog;
            final /* synthetic */ Function1<SharedAlbumResponse, Unit> $callback;
            final /* synthetic */ SharedAlbumResponse $res;
            final /* synthetic */ String $trackPageId;

            /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0412a(AlertDialog alertDialog, SharedAlbumResponse sharedAlbumResponse, String str, Function1<? super SharedAlbumResponse, Unit> function1) {
                super(1);
                this.$alertDialog = alertDialog;
                this.$res = sharedAlbumResponse;
                this.$trackPageId = str;
                this.$callback = function1;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ApiResponse<SharedAlbumResponse> apiResponse) {
                invoke(apiResponse);
                return Unit.INSTANCE;
            }

            public final void invoke(ApiResponse<SharedAlbumResponse> apiResponse) {
                Intrinsics.checkNotNullParameter(apiResponse, "it");
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new rck(apiResponse, this.$alertDialog, this.$res == null, this.$trackPageId, this.$callback, null), 2, null);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedAlbumResponse sharedAlbumResponse, String str, AlertDialog alertDialog, String str2, Function1<? super SharedAlbumResponse, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$res = sharedAlbumResponse;
            this.$content = str;
            this.$alertDialog = alertDialog;
            this.$trackPageId = str2;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$res, this.$content, this.$alertDialog, this.$trackPageId, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String albumId;
            SharedAlbumResponse sharedAlbumResponse;
            SharedAlbumResponse data;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                eck eck = new eck(new C0412a(this.$alertDialog, this.$res, this.$trackPageId, this.$callback));
                SharedAlbumResponse sharedAlbumResponse2 = this.$res;
                if (sharedAlbumResponse2 == null) {
                    String str = this.$content;
                    Intrinsics.checkNotNullParameter(str, "sharedAlbumTitle");
                    eck.b = false;
                    eck.c.sendEmptyMessageDelayed(3000, 3000);
                    String str2 = xck.b;
                    ApiResponse a2 = k2c.a(((cma) xck.b.a().a()).l(new CreateSharedAlbumRequest(str)));
                    if (!eck.b) {
                        eck.c.removeMessages(3000);
                        eck.b = true;
                        ApiResponse<SharedAlbumResponse> apiResponse = new ApiResponse<>();
                        apiResponse.setCode(a2.getCode());
                        CreateSharedAlbumResponse createSharedAlbumResponse = (CreateSharedAlbumResponse) a2.getData();
                        if (createSharedAlbumResponse != null) {
                            sharedAlbumResponse = createSharedAlbumResponse.getAlbum();
                        } else {
                            sharedAlbumResponse = null;
                        }
                        apiResponse.setData(sharedAlbumResponse);
                        apiResponse.setErrMsg(a2.getErrMsg());
                        if (apiResponse.isSuccess() && (data = apiResponse.getData()) != null) {
                            new ConcurrentLinkedQueue();
                            mdk.c(CollectionsKt.arrayListOf(data));
                        }
                        eck.f3636a.invoke(apiResponse);
                    }
                } else {
                    String str3 = this.$content;
                    Intrinsics.checkNotNullParameter(sharedAlbumResponse2, "res");
                    Intrinsics.checkNotNullParameter(str3, SmartOpenProvider.COLUMN_ALBUM_NAME);
                    eck.b = false;
                    eck.c.sendEmptyMessageDelayed(3000, 3000);
                    String albumId2 = sharedAlbumResponse2.getAlbumId();
                    if (albumId2 == null) {
                        albumId2 = "";
                    }
                    ChangeSharedAlbumAttributeRequest changeSharedAlbumAttributeRequest = new ChangeSharedAlbumAttributeRequest(albumId2, str3);
                    String str4 = xck.b;
                    ApiResponse a3 = k2c.a(((cma) xck.b.a().a()).i(changeSharedAlbumAttributeRequest));
                    if (!eck.b) {
                        eck.c.removeMessages(3000);
                        eck.b = true;
                        ApiResponse<SharedAlbumResponse> apiResponse2 = new ApiResponse<>();
                        apiResponse2.setCode(a3.getCode());
                        apiResponse2.setErrMsg(a3.getErrMsg());
                        sharedAlbumResponse2.setAlbumName(str3);
                        apiResponse2.setData(sharedAlbumResponse2);
                        if (!(!apiResponse2.isSuccess() || apiResponse2.getData() == null || (albumId = sharedAlbumResponse2.getAlbumId()) == null)) {
                            new ConcurrentLinkedQueue();
                            Intrinsics.checkNotNullParameter(albumId, "albumId");
                            Intrinsics.checkNotNullParameter(str3, "title");
                            h6n.a aVar = new h6n.a();
                            aVar.f6623a = 0;
                            aVar.b = 28;
                            aVar.f = new ts8(str3, 1);
                            aVar.g = gc7.a("_id = '", albumId, '\'');
                            new h6n(aVar).a();
                        }
                        eck.f3636a.invoke(apiResponse2);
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

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qck(SharedAlbumResponse sharedAlbumResponse, String str, AlertDialog alertDialog, String str2, Function1<? super SharedAlbumResponse, Unit> function1, Continuation<? super qck> continuation) {
        super(2, continuation);
        this.$res = sharedAlbumResponse;
        this.$content = str;
        this.$alertDialog = alertDialog;
        this.$trackPageId = str2;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new qck(this.$res, this.$content, this.$alertDialog, this.$trackPageId, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            a aVar = new a(this.$res, this.$content, this.$alertDialog, this.$trackPageId, this.$callback, null);
            this.label = 1;
            if (BuildersKt.withContext(io2, aVar, this) == coroutine_suspended) {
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
        return ((qck) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
