package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.qug;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.ArrayList;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoSharedMediaProxy.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.sharedmedia.PhotoSharedMediaProxy$startDeleteSharedOriginFiles$1", f = "PhotoSharedMediaProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ytg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Set<fue> $selected;
    final /* synthetic */ int $selectedItemId;
    int label;
    final /* synthetic */ vtg this$0;

    /* compiled from: PhotoSharedMediaProxy.kt */
    @SourceDebugExtension({"SMAP\nPhotoSharedMediaProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSharedMediaProxy.kt\ncom/oplus/gallery/photo_page/viewmodel/sharedmedia/PhotoSharedMediaProxy$startDeleteSharedOriginFiles$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,466:1\n1603#2,9:467\n1855#2:476\n1856#2:478\n1612#2:479\n1#3:477\n*S KotlinDebug\n*F\n+ 1 PhotoSharedMediaProxy.kt\ncom/oplus/gallery/photo_page/viewmodel/sharedmedia/PhotoSharedMediaProxy$startDeleteSharedOriginFiles$1$1\n*L\n107#1:467,9\n107#1:476\n107#1:478\n107#1:479\n107#1:477\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Set<fue> $selected;
        final /* synthetic */ int $selectedItemId;
        final /* synthetic */ vtg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Set<fue> set, vtg vtg, int i) {
            super(0);
            this.$selected = set;
            this.this$0 = vtg;
            this.$selectedItemId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            String str = null;
            if (this.$selected.isEmpty()) {
                kg8.e("PhotoShareAlbumProxy", "doOnDelete deleteItems is Empty", null);
            } else if (!NetworkMonitor.d) {
                String string = this.this$0.f11412a.getString(R$string.base_shared_album_no_network_connection_no_delete);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                vtg vtg = this.this$0;
                vtg.b(vtg.e, string);
            } else {
                Set<fue> set = this.$selected;
                ArrayList arrayList = new ArrayList();
                for (fue fue : set) {
                    MediaObject g = j45.g(fue);
                    nik nik = g instanceof nik ? (nik) g : null;
                    if (nik != null) {
                        arrayList.add(nik);
                    }
                }
                kg8.e("PhotoShareAlbumProxy", "doOnDelete deleteItems = " + arrayList.size(), null);
                if (!arrayList.isEmpty()) {
                    qug.a aVar = new qug.a();
                    vtg vtg2 = this.this$0;
                    if (((nik) arrayList.get(0)).w == 3) {
                        String string2 = vtg2.f11412a.getString(R$string.base_delete_seleted_this_video_title);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        aVar.c(string2);
                        Context context = vtg2.f11412a;
                        int i = R$string.base_share_album_selected_this_video;
                        Object[] objArr = new Object[1];
                        SharedAlbumResponse a2 = vtg2.a();
                        if (a2 != null) {
                            str = a2.getAlbumName();
                        }
                        objArr[0] = str;
                        String string3 = context.getString(i, objArr);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        Intrinsics.checkNotNullParameter(string3, "<set-?>");
                        aVar.b = string3;
                    } else {
                        String string4 = vtg2.f11412a.getString(R$string.base_delete_seleted_this_photo_title);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        aVar.c(string4);
                        Context context2 = vtg2.f11412a;
                        int i2 = R$string.base_share_album_selected_this_photo;
                        Object[] objArr2 = new Object[1];
                        SharedAlbumResponse a3 = vtg2.a();
                        if (a3 != null) {
                            str = a3.getAlbumName();
                        }
                        objArr2[0] = str;
                        String string5 = context2.getString(i2, objArr2);
                        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                        Intrinsics.checkNotNullParameter(string5, "<set-?>");
                        aVar.b = string5;
                    }
                    String string6 = vtg2.f11412a.getString(R$string.base_comfirm_delete);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    aVar.b(string6);
                    String string7 = vtg2.f11412a.getString(R$string.common_cancel);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    aVar.a(string7);
                    vtg vtg3 = this.this$0;
                    vtg3.b(vtg3.d, aVar);
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ytg(Set<fue> set, vtg vtg, int i, Continuation<? super ytg> continuation) {
        super(2, continuation);
        this.$selected = set;
        this.this$0 = vtg;
        this.$selectedItemId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ytg(this.$selected, this.this$0, this.$selectedItemId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.b("PhotoShareAlbumProxy.startDeleteSharedOriginFiles", new a(this.$selected, this.this$0, this.$selectedItemId));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ytg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
