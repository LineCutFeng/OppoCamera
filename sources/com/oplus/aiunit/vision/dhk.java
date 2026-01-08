package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.aiunit.vision.zhk;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedAlbumTimelineViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$onDelete$1", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSharedAlbumTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumTimelineViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumTimelineViewModel$onDelete$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1218:1\n1603#2,9:1219\n1855#2:1228\n1856#2:1230\n1612#2:1231\n1774#2,4:1232\n1855#2,2:1236\n1#3:1229\n*S KotlinDebug\n*F\n+ 1 SharedAlbumTimelineViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumTimelineViewModel$onDelete$1\n*L\n379#1:1219,9\n379#1:1228\n379#1:1230\n379#1:1231\n387#1:1232,4\n393#1:1236,2\n379#1:1229\n*E\n"})
/* loaded from: classes10.dex */
public final class dhk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Set<fue> $selected;
    int label;
    final /* synthetic */ SharedAlbumTimelineViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dhk(Set<fue> set, SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, Continuation<? super dhk> continuation) {
        super(2, continuation);
        this.$selected = set;
        this.this$0 = sharedAlbumTimelineViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new dhk(this.$selected, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        boolean z;
        boolean z2;
        nik nik;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            StringBuilder b = kj1.b(obj, "onDelete selected = ");
            b.append(this.$selected.size());
            kg8.e("SharedAlbumTimelineViewModel", b.toString(), null);
            if (this.$selected.isEmpty()) {
                return Unit.INSTANCE;
            }
            if (!NetworkMonitor.d) {
                SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel = this.this$0;
                sharedAlbumTimelineViewModel.T(sharedAlbumTimelineViewModel.j, sharedAlbumTimelineViewModel.getContext().getString(R$string.shared_album_no_network_connection_no_delete));
                return Unit.INSTANCE;
            }
            Set<fue> set = this.$selected;
            ArrayList arrayList = new ArrayList();
            for (fue fue : set) {
                MediaObject g = j45.g(fue);
                if (g instanceof nik) {
                    nik = (nik) g;
                } else {
                    nik = null;
                }
                if (nik != null) {
                    arrayList.add(nik);
                }
            }
            kg8.e("SharedAlbumTimelineViewModel", "onDelete deleteItems = " + arrayList.size(), null);
            if (arrayList.isEmpty()) {
                return Unit.INSTANCE;
            }
            String b2 = AccountManager.f14172a.c().b();
            int size = arrayList.size();
            SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel2 = this.this$0;
            int i = 0;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    nik nik2 = (nik) it.next();
                    SharedAlbumResponse J = sharedAlbumTimelineViewModel2.J();
                    if (J != null) {
                        z = J.getMaster();
                    } else {
                        z = false;
                    }
                    if (z || TextUtils.equals(nik2.X, b2)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2 && (i2 = i2 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
                i = i2;
            }
            int i3 = size - i;
            kg8.e("SharedAlbumTimelineViewModel", cfi.a("onDelete canDeleteCount = ", i, " ,notDeleteCount = ", i3), null);
            Ref.IntRef intRef = new Ref.IntRef();
            Ref.IntRef intRef2 = new Ref.IntRef();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                fue fue2 = ((nik) it2.next()).b;
                Intrinsics.checkNotNullExpressionValue(fue2, "getPath(...)");
                MediaObject g2 = j45.g(fue2);
                Intrinsics.checkNotNull(g2, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
                if (((qlc) g2).G() == 3) {
                    intRef.element++;
                } else {
                    intRef2.element++;
                }
            }
            if (i3 == size) {
                SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel3 = this.this$0;
                sharedAlbumTimelineViewModel3.T(sharedAlbumTimelineViewModel3.j, sharedAlbumTimelineViewModel3.getContext().getString(R$string.shared_album_not_upload_yourself_no_delete));
                return Unit.INSTANCE;
            }
            if (intRef.element == 0) {
                str = this.this$0.getContext().getResources().getQuantityString(R$plurals.base_delete_seleted_these_photo_title, i, Boxing.boxInt(i));
            } else if (intRef2.element == 0) {
                str = this.this$0.getContext().getResources().getQuantityString(R$plurals.base_delete_seleted_these_video_title, i, Boxing.boxInt(i));
            } else {
                str = this.this$0.getContext().getResources().getQuantityString(R$plurals.base_delete_seleted_these_project_title, i, Boxing.boxInt(i));
            }
            Intrinsics.checkNotNull(str);
            if (intRef.element == 0) {
                str2 = this.this$0.getContext().getResources().getQuantityString(R$plurals.base_share_album_selection_delete_photo, i, Boxing.boxInt(i), this.this$0.K());
            } else if (intRef2.element == 0) {
                str2 = this.this$0.getContext().getResources().getQuantityString(R$plurals.base_share_album_selection_delete_video, i, Boxing.boxInt(i), this.this$0.K());
            } else {
                str2 = this.this$0.getContext().getResources().getQuantityString(R$plurals.base_share_album_selection_delete_project, i, Boxing.boxInt(i), this.this$0.K());
            }
            Intrinsics.checkNotNull(str2);
            String string = this.this$0.getContext().getString(com.oplus.gallery.basebiz.R$string.base_comfirm_delete);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            zhk.a aVar = new zhk.a();
            SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel4 = this.this$0;
            aVar.d(str);
            aVar.a(str2);
            aVar.c(string);
            String string2 = sharedAlbumTimelineViewModel4.getContext().getString(com.oplus.gallery.basebiz.R$string.common_cancel);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            aVar.b(string2);
            SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel5 = this.this$0;
            sharedAlbumTimelineViewModel5.T(sharedAlbumTimelineViewModel5.h, aVar);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((dhk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
