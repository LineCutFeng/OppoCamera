package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoPageManagementViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$subscribeLiveDataFromViewModel$8", f = "PhotoPageManagementViewModel.kt", i = {}, l = {1691}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class lkg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoPageManagementViewModel f6815a;

        public a(PhotoPageManagementViewModel photoPageManagementViewModel) {
            this.f6815a = photoPageManagementViewModel;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            boolean z;
            boolean z2;
            PhotoItemViewData photoItemViewData;
            int i;
            PhotoItemViewData.ContentQuality contentQuality;
            PhotoItemViewData photoItemViewData2;
            PhotoItemViewData.ContentQuality contentQuality2;
            boolean z3;
            PhotoItemViewData photoItemViewData3;
            PhotoItemViewData photoItemViewData4;
            boolean z4;
            jj5 jj5 = (jj5) obj;
            qi8.d("PhotoPageManagementViewModel.focusSlotViewDataDiff");
            PhotoPageManagementViewModel photoPageManagementViewModel = this.f6815a;
            if (photoPageManagementViewModel.q()) {
                if (jj5 == null || !jj5.a()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3 && (photoItemViewData3 = jj5.f5920a) != null && (photoItemViewData4 = jj5.b) != null && Intrinsics.areEqual(photoItemViewData3.c, photoItemViewData4.c)) {
                    if (photoItemViewData3.e() != photoItemViewData4.e()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        kg8.c("PhotoPageManagementViewModel", 3, new tjg(photoItemViewData4, photoItemViewData3));
                        Job unused = BuildersKt__Builders_commonKt.launch$default(photoPageManagementViewModel, tfj.h(Dispatchers.INSTANCE), null, new ujg(photoPageManagementViewModel, photoItemViewData4, null), 2, null);
                    }
                }
            }
            PhotoPageManagementViewModel.i(this.f6815a, "focusSlotViewDataDiff");
            PhotoPageManagementViewModel photoPageManagementViewModel2 = this.f6815a;
            synchronized (photoPageManagementViewModel2) {
                if (!photoPageManagementViewModel2.y()) {
                    kg8.c("PhotoPageManagementViewModel", 3, pjg.INSTANCE);
                } else {
                    if (jj5 == null || !jj5.a()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        PhotoItemViewData photoItemViewData5 = jj5.f5920a;
                        PhotoItemViewData photoItemViewData6 = jj5.b;
                        if (photoItemViewData6 != null) {
                            if (photoItemViewData5 == null || photoItemViewData6.d != photoItemViewData5.d) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (!z2) {
                                photoPageManagementViewModel2.n0 = null;
                            }
                            ArrayList arrayList = new ArrayList();
                            int i2 = photoItemViewData6.d;
                            int c = uci.c(i2);
                            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            booleanRef.element = true;
                            PhotoItemViewData.ContentQuality a2 = photoItemViewData6.a();
                            PhotoItemViewData.ContentQuality contentQuality3 = PhotoItemViewData.ContentQuality.HIGH;
                            if (!(a2 == contentQuality3 && c == i2)) {
                                booleanRef.element = false;
                                photoPageManagementViewModel2.n0 = Integer.valueOf(c);
                                photoPageManagementViewModel2.o0 = true;
                            }
                            v2h i3 = e7j.i(photoPageManagementViewModel2.c.H());
                            if (i3 != null) {
                                photoItemViewData = i3.a(photoItemViewData6.b - 1);
                            } else {
                                photoItemViewData = null;
                            }
                            int i4 = -1;
                            if (photoItemViewData != null) {
                                i = photoItemViewData.d;
                            } else {
                                i = -1;
                            }
                            int c2 = uci.c(i);
                            if (photoItemViewData != null) {
                                contentQuality = photoItemViewData.a();
                            } else {
                                contentQuality = null;
                            }
                            if (!((contentQuality == contentQuality3 && c2 == i) || photoItemViewData == null)) {
                                arrayList.add(Integer.valueOf(photoItemViewData.d));
                            }
                            v2h i5 = e7j.i(photoPageManagementViewModel2.c.H());
                            if (i5 != null) {
                                photoItemViewData2 = i5.a(photoItemViewData6.b + 1);
                            } else {
                                photoItemViewData2 = null;
                            }
                            if (photoItemViewData2 != null) {
                                i4 = photoItemViewData2.d;
                            }
                            int c3 = uci.c(i4);
                            if (photoItemViewData2 != null) {
                                contentQuality2 = photoItemViewData2.a();
                            } else {
                                contentQuality2 = null;
                            }
                            if (!((contentQuality2 == contentQuality3 && c3 == i4) || photoItemViewData2 == null)) {
                                arrayList.add(Integer.valueOf(photoItemViewData2.d));
                            }
                            long currentTimeMillis = System.currentTimeMillis();
                            photoPageManagementViewModel2.c.H().getClass();
                            qlc u = j.u(photoItemViewData6);
                            if (u != null) {
                                Ref.LongRef longRef = new Ref.LongRef();
                                long j = -1;
                                longRef.element = -1;
                                if (m65.I(u.n())) {
                                    String w = u.w();
                                    Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
                                    String l = new tt7(w).l();
                                    Intrinsics.checkNotNullExpressionValue(l, "getParent(...)");
                                    String substring = l.substring(StringsKt__StringsKt.lastIndexOf$default(l, "/", 0, false, 6, (Object) null) + 1);
                                    Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                                    Long longOrNull = StringsKt.toLongOrNull(substring);
                                    if (longOrNull != null) {
                                        j = longOrNull.longValue();
                                    }
                                    longRef.element = j;
                                }
                                if (vlc.l(u) && c == i2) {
                                    Job unused2 = BuildersKt__Builders_commonKt.launch$default(photoPageManagementViewModel2, tfj.c(Dispatchers.INSTANCE), null, new qjg(u, null), 2, null);
                                }
                                Job unused3 = BuildersKt__Builders_commonKt.launch$default(photoPageManagementViewModel2, tfj.h(Dispatchers.INSTANCE), null, new rjg(photoPageManagementViewModel2, c, longRef, booleanRef, arrayList, currentTimeMillis, null), 2, null);
                                photoPageManagementViewModel2.l0 = true;
                            }
                        }
                    }
                }
            }
            qi8.g();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lkg(PhotoPageManagementViewModel photoPageManagementViewModel, Continuation<? super lkg> continuation) {
        super(2, continuation);
        this.this$0 = photoPageManagementViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new lkg(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<jj5> mutableStateFlow = this.this$0.c.H().f;
            a aVar = new a(this.this$0);
            this.label = 1;
            if (u38.b(mutableStateFlow, aVar, this) == coroutine_suspended) {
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
        return ((lkg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
