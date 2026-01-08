package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.x2b;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumAccountInviteViewModel;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedAlbumAccountInviteViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumAccountInviteViewModel$saveInvitationRecord$1", f = "SharedAlbumAccountInviteViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ybk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<hz9> $contacts;
    int label;
    final /* synthetic */ SharedAlbumAccountInviteViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ybk(SharedAlbumAccountInviteViewModel sharedAlbumAccountInviteViewModel, List<hz9> list, Continuation<? super ybk> continuation) {
        super(2, continuation);
        this.this$0 = sharedAlbumAccountInviteViewModel;
        this.$contacts = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ybk(this.this$0, this.$contacts, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            cck cck = (cck) this.this$0.c.getValue();
            List<hz9> list = this.$contacts;
            cck.getClass();
            Intrinsics.checkNotNullParameter(list, "contacts");
            Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = System.currentTimeMillis();
            List<hz9> subList = list.subList(0, RangesKt.coerceAtMost(10, list.size()));
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(subList, 10));
            for (hz9 hz9 : subList) {
                String a2 = vik.a(hz9.f5287a);
                if (a2 == null) {
                    a2 = "";
                }
                arrayList.add(a2);
            }
            ld5.a aVar = new ld5.a();
            aVar.f6623a = 0;
            aVar.b = 30;
            aVar.e.put("no-notify", "1");
            aVar.f = m65.G(arrayList.size(), "_id");
            aVar.g = (String[]) arrayList.toArray(new String[0]);
            new ld5(aVar).a();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(subList, 10));
            for (hz9 hz92 : subList) {
                x2b.a aVar2 = new x2b.a();
                aVar2.f6623a = 0;
                aVar2.b = 30;
                aVar2.e.put("no-notify", "1");
                aVar2.f = new s7a(hz92, longRef) { // from class: com.oplus.aiunit.vision.bck
                    public final /* synthetic */ hz9 b;
                    public final /* synthetic */ Ref.LongRef c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // com.oplus.aiunit.vision.s7a
                    public final Object convert(Object obj2) {
                        Void r6 = (Void) obj2;
                        cck cck2 = cck.this;
                        Intrinsics.checkNotNullParameter(cck2, "this$0");
                        hz9 hz93 = this.b;
                        Intrinsics.checkNotNullParameter(hz93, "$item");
                        Ref.LongRef longRef2 = this.c;
                        Intrinsics.checkNotNullParameter(longRef2, "$updateTime");
                        long j = longRef2.element;
                        longRef2.element = 1 + j;
                        cck2.getClass();
                        ContentValues contentValues = new ContentValues();
                        String a3 = vik.a(hz93.f5287a);
                        if (a3 == null) {
                            a3 = "";
                        }
                        contentValues.put("_id", a3);
                        contentValues.put(GalleryOpenProvider.COLUMN_DISPLAY_NAME, hz93.b);
                        contentValues.put(AppIds.UPDATE_TIME, Long.valueOf(j));
                        return contentValues;
                    }
                };
                arrayList2.add(new x2b(aVar2));
            }
            nz1.a aVar3 = new nz1.a();
            aVar3.b(arrayList2);
            oz1[] a3 = new nz1(aVar3).a();
            Intrinsics.checkNotNull(a3);
            if (a3.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                u7n.b(null, 30, 0);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ybk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
