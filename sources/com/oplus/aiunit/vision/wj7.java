package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.os.Message;
import androidx.appcompat.app.AppCompatActivity;
import com.oplus.aiunit.vision.tj7;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: ExportVideoOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.ExportVideoOperation$exportTo$2", f = "ExportVideoOperation.kt", i = {}, l = {391}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class wj7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    int label;
    final /* synthetic */ tj7 this$0;

    /* compiled from: ExportVideoOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a implements tj7.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ tj7 f11716a;

        public a(tj7 tj7) {
            this.f11716a = tj7;
        }

        @Override // com.oplus.aiunit.vision.tj7.a
        public final void a(int i, int i2) {
            tj7 tj7 = this.f11716a;
            if (!tj7.B && tj7.A != 0) {
                tj7.C.set(i2, Integer.valueOf(i));
                int coerceIn = RangesKt.coerceIn(CollectionsKt.sumOfInt(tj7.C) / tj7.A, 0, 100);
                wtb wtb = tj7.E;
                if (wtb != null) {
                    Message obtain = Message.obtain();
                    obtain.what = 1;
                    obtain.arg1 = coerceIn;
                    wtb.b.sendMessage(obtain);
                }
            }
        }
    }

    /* compiled from: ExportVideoOperation.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.ExportVideoOperation$exportTo$2$resultEntry$1", f = "ExportVideoOperation.kt", i = {}, l = {393}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super z3j>, Object> {
        final /* synthetic */ AppCompatActivity $activity;
        final /* synthetic */ a $callback;
        int label;
        final /* synthetic */ tj7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(tj7 tj7, AppCompatActivity appCompatActivity, a aVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = tj7;
            this.$activity = appCompatActivity;
            this.$callback = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$activity, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                tj7 tj7 = this.this$0;
                List<fue> list = tj7.s;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemPathList");
                    list = null;
                }
                int size = list.size();
                tj7.A = size;
                ArrayList arrayList = new ArrayList(size);
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList.add(0);
                }
                tj7.C = arrayList;
                tj7 tj72 = this.this$0;
                AppCompatActivity appCompatActivity = this.$activity;
                a aVar = this.$callback;
                this.label = 1;
                obj = tj7.z(tj72, appCompatActivity, aVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super z3j> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wj7(tj7 tj7, AppCompatActivity appCompatActivity, Continuation<? super wj7> continuation) {
        super(2, continuation);
        this.this$0 = tj7;
        this.$activity = appCompatActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wj7(this.this$0, this.$activity, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Resources resources;
        Resources resources2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String str2 = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            a aVar = new a(this.this$0);
            CoroutineContext plus = Dispatchers.getIO().plus(new CoroutineName("ExportVideoOperation"));
            b bVar = new b(this.this$0, this.$activity, aVar, null);
            this.label = 1;
            obj = BuildersKt.withContext(plus, bVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z3j z3j = (z3j) obj;
        tj7 tj7 = this.this$0;
        tj7.getClass();
        List<fue> list = tj7.s;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemPathList");
            list = null;
        }
        if (list.size() == 1) {
            wtb wtb = tj7.E;
            if (wtb != null) {
                wtb.c(true);
            }
        } else {
            wtb wtb2 = tj7.E;
            if (wtb2 != null) {
                wtb2.c(false);
            }
        }
        if (!tj7.B) {
            int i2 = z3j.b;
            if (i2 != 0) {
                int i3 = tj7.A;
                if (i2 < i3) {
                    AppCompatActivity H = tj7.H();
                    if (!(H == null || (resources2 = H.getResources()) == null)) {
                        int i4 = R$plurals.base_saved_video_part_failed_toast;
                        int i5 = tj7.A - i2;
                        str2 = resources2.getQuantityString(i4, i5, Integer.valueOf(i5));
                    }
                    kim.h(str2);
                } else {
                    if (i2 >= i3) {
                        Object obj2 = tj7.b.get("is_from_photo_page");
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                        if (!((Boolean) obj2).booleanValue()) {
                            AppCompatActivity H2 = tj7.H();
                            if (!(H2 == null || (resources = H2.getResources()) == null)) {
                                str2 = resources.getQuantityString(R$plurals.base_saved_video_toast, i2, Integer.valueOf(i2));
                            }
                            kim.h(str2);
                        }
                    }
                    str = "result_success";
                    tj7.D(str);
                }
            } else if (tj7.A == 1) {
                kim.g(R$string.base_export_video_failed);
            } else {
                kim.g(R$string.base_saved_video_failed_toast);
            }
            str = "result_failed";
            tj7.D(str);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wj7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
