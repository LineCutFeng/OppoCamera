package com.oplus.gallery.photo_page.ui.section.castingsection;

import androidx.media3.common.C;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.t5a;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.u5a;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoCastingDeviceListDialog.kt */
@SourceDebugExtension({"SMAP\nPhotoCastingDeviceListDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoCastingDeviceListDialog.kt\ncom/oplus/gallery/photo_page/ui/section/castingsection/PhotoCastingDeviceListDialog$onDeviceSearchedListener$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,681:1\n1855#2,2:682\n*S KotlinDebug\n*F\n+ 1 PhotoCastingDeviceListDialog.kt\ncom/oplus/gallery/photo_page/ui/section/castingsection/PhotoCastingDeviceListDialog$onDeviceSearchedListener$1\n*L\n110#1:682,2\n*E\n"})
/* loaded from: classes9.dex */
public final class b implements u5a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoCastingDeviceListDialog f14350a;

    /* compiled from: PhotoCastingDeviceListDialog.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog$onDeviceSearchedListener$1$onDeviceSearched$2", f = "PhotoCastingDeviceListDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PhotoCastingDeviceListDialog this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoCastingDeviceListDialog photoCastingDeviceListDialog, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = photoCastingDeviceListDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PhotoCastingDeviceListDialog photoCastingDeviceListDialog = this.this$0;
                PhotoCastingDeviceListDialog.g(photoCastingDeviceListDialog, photoCastingDeviceListDialog.e, null, null, 6);
                this.this$0.h(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public b(PhotoCastingDeviceListDialog photoCastingDeviceListDialog) {
        this.f14350a = photoCastingDeviceListDialog;
    }

    @Override // com.oplus.aiunit.vision.u5a
    public final void c(List<t5a> list) {
        boolean z;
        Intrinsics.checkNotNullParameter(list, "castDevices");
        long currentTimeMillis = System.currentTimeMillis();
        PhotoCastingDeviceListDialog photoCastingDeviceListDialog = this.f14350a;
        long j = currentTimeMillis - photoCastingDeviceListDialog.l;
        if (j <= C.DEFAULT_SEEK_FORWARD_INCREMENT_MS) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (t5a t5a : list) {
                arrayList2.add(t5a);
                arrayList.add(new PhotoCastingDeviceListAdapter.c(t5a.getName(), t5a));
            }
            ArrayList arrayList3 = photoCastingDeviceListDialog.f;
            int size = arrayList3.size();
            if (size == 0 || arrayList2.size() != size || !arrayList3.containsAll(arrayList2)) {
                z = false;
            } else {
                z = true;
            }
            if (j <= 2000 || !z) {
                StringBuilder a2 = be8.a("onDeviceSearchedListener size=", size, " tempList=");
                a2.append(arrayList.hashCode());
                a2.append(" isSame=");
                a2.append(z);
                kg8.e("CastListDialog", a2.toString(), null);
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                ArrayList arrayList4 = photoCastingDeviceListDialog.e;
                arrayList4.clear();
                arrayList4.addAll(arrayList);
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new a(photoCastingDeviceListDialog, null), 2, null);
                return;
            }
            StringBuilder a3 = be8.a("onDeviceSearchedListener searchedList.retainAll(tempList) is true size=", size, " tempList=");
            a3.append(arrayList.hashCode());
            a3.append(" isSame=");
            a3.append(z);
            kg8.e("CastListDialog", a3.toString(), null);
        }
    }
}
