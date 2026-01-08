package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumAccountInviteViewModel;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.List;
import java.util.Map;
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

/* compiled from: SharedAlbumAccountInviteViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumAccountInviteViewModel$queryHistoryContacts$1", f = "SharedAlbumAccountInviteViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSharedAlbumAccountInviteViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumAccountInviteViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumAccountInviteViewModel$queryHistoryContacts$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,234:1\n1855#2,2:235\n*S KotlinDebug\n*F\n+ 1 SharedAlbumAccountInviteViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumAccountInviteViewModel$queryHistoryContacts$1\n*L\n149#1:235,2\n*E\n"})
/* loaded from: classes10.dex */
public final class xbk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SharedAlbumAccountInviteViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xbk(SharedAlbumAccountInviteViewModel sharedAlbumAccountInviteViewModel, Continuation<? super xbk> continuation) {
        super(2, continuation);
        this.this$0 = sharedAlbumAccountInviteViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xbk(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ((cck) this.this$0.c.getValue()).getClass();
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 30;
            aVar.f = new String[]{"_id", GalleryOpenProvider.COLUMN_DISPLAY_NAME};
            aVar.k = "update_time DESC";
            aVar.l = TrackHelper.VALUE_SOURCE_WHATSAPP;
            aVar.m = new wck();
            List<hz9> list = (List) loi.a(aVar, "exec(...)");
            this.this$0.f.postValue(list);
            for (hz9 hz9 : list) {
                String str = hz9.b;
                String str2 = hz9.f5287a;
                if (str != null && !Intrinsics.areEqual(str, str2)) {
                    Map<String, String> map = lxh.f6957a;
                    Intrinsics.checkNotNullParameter(str, "name");
                    nxh.f("name", str, ixh.INSTANCE);
                }
                Map<String, String> map2 = lxh.f6957a;
                Intrinsics.checkNotNullParameter(str2, "phoneNumber");
                nxh.f("tel_number", str2, jxh.INSTANCE);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xbk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
