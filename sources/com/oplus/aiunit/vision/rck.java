package com.oplus.aiunit.vision;

import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.edittext.COUIInputView;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$plurals;
import com.oplus.sharealbum.bean.SharedAlbumConfigResponse;
import com.oplus.sharealbum.net.ApiResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedAlbumEditDialogHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.view.SharedAlbumEditDialogHelper$onResult$1", f = "SharedAlbumEditDialogHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSharedAlbumEditDialogHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumEditDialogHelper.kt\ncom/oplus/gallery/sharedalbumpage/view/SharedAlbumEditDialogHelper$onResult$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,263:1\n1#2:264\n*E\n"})
/* loaded from: classes10.dex */
public final class rck extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<SharedAlbumResponse, Unit> $callback;
    final /* synthetic */ AlertDialog $dialog;
    final /* synthetic */ boolean $isCreated;
    final /* synthetic */ ApiResponse<SharedAlbumResponse> $result;
    final /* synthetic */ String $trackPageId;
    int label;

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rck(ApiResponse<SharedAlbumResponse> apiResponse, AlertDialog alertDialog, boolean z, String str, Function1<? super SharedAlbumResponse, Unit> function1, Continuation<? super rck> continuation) {
        super(2, continuation);
        this.$result = apiResponse;
        this.$dialog = alertDialog;
        this.$isCreated = z;
        this.$trackPageId = str;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new rck(this.$result, this.$dialog, this.$isCreated, this.$trackPageId, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            StringBuilder b = kj1.b(obj, "onResult code = ");
            b.append(this.$result.getCode());
            kg8.e("SharedAlbumEditDialogHelper", b.toString(), null);
            boolean z = true;
            if (!this.$result.isSuccess()) {
                AlertDialog alertDialog = this.$dialog;
                boolean z2 = this.$isCreated;
                Button button = alertDialog.getButton(-1);
                if (button != null) {
                    button.setEnabled(true);
                    if (z2) {
                        i = R$string.base_album_selection_next;
                    } else {
                        i = R$string.common_save;
                    }
                    button.setText(i);
                }
                Button button2 = alertDialog.getButton(-2);
                if (button2 != null) {
                    button2.setEnabled(true);
                }
            }
            String str2 = this.$trackPageId;
            if (!(str2 == null || str2.length() == 0)) {
                z = false;
            }
            if (!z) {
                if (this.$result.isSuccess()) {
                    str = "success";
                } else {
                    str = String.valueOf(this.$result.getCode());
                }
                tt0.h("2006021004", new mhk(this.$trackPageId, "save", str));
            }
            switch (this.$result.getCode()) {
                case -99999:
                    if (!this.$isCreated) {
                        kim.g(com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_network_error_save);
                        break;
                    } else {
                        kim.g(com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_network_error_next);
                        break;
                    }
                case -888:
                    kim.g(com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_submission_timed_out_retry);
                    break;
                case 100000:
                    SharedAlbumResponse data = this.$result.getData();
                    if (data != null) {
                        this.$callback.invoke(data);
                    }
                    this.$dialog.dismiss();
                    break;
                case 360102:
                    COUIInputView cOUIInputView = (COUIInputView) this.$dialog.findViewById(R$id.input_first);
                    if (cOUIInputView != null) {
                        cOUIInputView.showError(this.$dialog.getContext().getString(com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_name_violation_re_enter));
                        break;
                    }
                    break;
                case 360105:
                    SharedAlbumConfigResponse sharedAlbumConfigResponse = ack.f1866a;
                    if (sharedAlbumConfigResponse == null) {
                        sharedAlbumConfigResponse = new SharedAlbumConfigResponse(0, 0, 0, 0, 0, 0, 0, 127, null);
                        ack.f1866a = sharedAlbumConfigResponse;
                    }
                    int maxAlbumCount = sharedAlbumConfigResponse.getMaxAlbumCount();
                    String quantityString = this.$dialog.getContext().getResources().getQuantityString(R$plurals.shared_album_album_is_full, maxAlbumCount, Boxing.boxInt(maxAlbumCount));
                    Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                    kim.h(quantityString);
                    break;
                default:
                    kim.g(com.oplus.gallery.cloudsyncpage.sharedalbum.R$string.shared_album_error_retry);
                    break;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((rck) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
