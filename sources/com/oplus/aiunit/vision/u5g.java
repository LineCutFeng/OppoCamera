package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.ywc;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoMenuControlViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel$subscribeSelfFlow$2", f = "PhotoMenuControlViewModel.kt", i = {}, l = {799}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class u5g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoMenuControlViewModel f10652a;

        public a(PhotoMenuControlViewModel photoMenuControlViewModel) {
            this.f10652a = photoMenuControlViewModel;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Integer num;
            boolean z;
            String str;
            bim bim = (bim) obj;
            kg8.c("PhotoMenuControlViewModel", 3, new t5g(bim));
            PhotoMenuControlViewModel photoMenuControlViewModel = this.f10652a;
            photoMenuControlViewModel.getClass();
            if (!Intrinsics.areEqual(bim.f2382a, ywc.b.f12747a)) {
                boolean t = photoMenuControlViewModel.t();
                MutableStateFlow<xeg> mutableStateFlow = photoMenuControlViewModel.u;
                String str2 = "";
                ywc ywc = bim.f2382a;
                if (!t) {
                    mutableStateFlow.tryEmit(new xeg(ywc, str2, str2, str2));
                } else {
                    String str3 = bim.d;
                    if (Intrinsics.areEqual(str3, str2)) {
                        mutableStateFlow.tryEmit(new xeg(ywc, str2, str2, str2));
                    } else {
                        PhotoViewModel photoViewModel = photoMenuControlViewModel.c;
                        PhotoInputArgumentsViewModel.c value = photoViewModel.J().n.getValue();
                        if (value != null) {
                            num = Integer.valueOf(value.D);
                        } else {
                            num = null;
                        }
                        boolean z2 = true;
                        if (num != null && num.intValue() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            atg V = photoViewModel.V();
                            int b = sla.a.b(V.i(), 0, false, 3);
                            PhotoViewModel photoViewModel2 = V.c;
                            if (b > 0) {
                                str = photoViewModel2.getContext().getResources().getQuantityString(R$plurals.base_title_has_select, b, Integer.valueOf(b));
                                Intrinsics.checkNotNullExpressionValue(str, "getQuantityString(...)");
                            } else if (b == 0) {
                                str = photoViewModel2.getContext().getResources().getString(R$string.base_title_select_image);
                                Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
                            } else {
                                kg8.u("PhotoPreviewViewModel", null, new btg(b), 2);
                                str = photoViewModel2.getContext().getResources().getString(R$string.base_title_select_image);
                                Intrinsics.checkNotNull(str);
                            }
                            mutableStateFlow.tryEmit(new xeg(ywc, str3, str, str2));
                        } else {
                            String str4 = bim.b;
                            if (str4 != null) {
                                mutableStateFlow.tryEmit(new xeg(ywc, str3, str4, str2));
                            } else {
                                String str5 = bim.e;
                                if (str5 == null) {
                                    str5 = str2;
                                }
                                String str6 = bim.f;
                                if (str6 == null) {
                                    str6 = str2;
                                }
                                String str7 = bim.g;
                                if (str7 == null) {
                                    str7 = str2;
                                }
                                String str8 = bim.h;
                                if (str8 != null) {
                                    str2 = str8;
                                }
                                if (str2.length() <= 0) {
                                    z2 = false;
                                }
                                if (z2) {
                                    str5 = str2;
                                }
                                if (z2) {
                                    str6 = str7;
                                }
                                mutableStateFlow.tryEmit(new xeg(ywc, str3, str5, str6));
                            }
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u5g(PhotoMenuControlViewModel photoMenuControlViewModel, Continuation<? super u5g> continuation) {
        super(2, continuation);
        this.this$0 = photoMenuControlViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new u5g(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PhotoMenuControlViewModel photoMenuControlViewModel = this.this$0;
            MutableStateFlow<bim> mutableStateFlow = photoMenuControlViewModel.R;
            a aVar = new a(photoMenuControlViewModel);
            this.label = 1;
            if (mutableStateFlow.collect(aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((u5g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
