package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.mtb;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.p5c;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: ManualCreateMemoryOperation.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.ManualCreateMemoryOperation$onSelectionFinished$3", f = "ManualCreateMemoryOperation.kt", i = {0}, l = {185}, m = "invokeSuspend", n = {"dialog"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class s5c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FragmentActivity $activity;
    final /* synthetic */ Ref.ObjectRef<p5c.a> $resultEntry;
    Object L$0;
    int label;
    final /* synthetic */ p5c this$0;

    /* compiled from: ManualCreateMemoryOperation.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.ManualCreateMemoryOperation$onSelectionFinished$3$1", f = "ManualCreateMemoryOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ Ref.ObjectRef<p5c.a> $resultEntry;
        int label;
        final /* synthetic */ p5c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.ObjectRef<p5c.a> objectRef, p5c p5c, FragmentActivity fragmentActivity, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$resultEntry = objectRef;
            this.this$0 = p5c;
            this.$activity = fragmentActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$resultEntry, this.this$0, this.$activity, continuation);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r0v13, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            T t;
            String str;
            int i;
            int i2;
            int i3;
            Exception e;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef<p5c.a> objectRef = this.$resultEntry;
                p5c p5c = this.this$0;
                ArrayList<fue> arrayList = p5c.j;
                FragmentActivity fragmentActivity = this.$activity;
                Intrinsics.checkNotNullParameter(arrayList, "paths");
                Intrinsics.checkNotNullParameter(fragmentActivity, "context");
                System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        pnn.a(fragmentActivity, "ManualCreateMemoryOperation");
                        Iterator<fue> it = arrayList.iterator();
                        while (it.hasNext()) {
                            fue next = it.next();
                            wn2.f11773a.getClass();
                            if (wn2.b(next) == 0) {
                                arrayList2.add(next);
                            }
                        }
                        i3 = arrayList.size() - arrayList2.size();
                    } catch (Exception e2) {
                        e = e2;
                        i3 = 0;
                    }
                    try {
                    } catch (Exception e3) {
                        e = e3;
                        kg8.o("ManualCreateMemoryOperation", "onRun, exception:" + e, null);
                        String message = e.getMessage();
                        pnn.b();
                        str = message;
                        i = 0;
                        i2 = i3;
                        System.currentTimeMillis();
                        t = new p5c.a(i2, i, 0, str);
                        objectRef.element = t;
                        return Unit.INSTANCE;
                    }
                    if (arrayList2.size() < 20) {
                        p5c.a aVar = new p5c.a(0, 0, 0, "size less than memories photo min");
                        pnn.b();
                        t = aVar;
                        objectRef.element = t;
                        return Unit.INSTANCE;
                    }
                    ovc.b d = ovc.d(arrayList2);
                    Intrinsics.checkNotNullExpressionValue(d, "getDateRangeOfPathList(...)");
                    int k = utc.k(fragmentActivity, arrayList2, p5c.i, d);
                    pnn.b();
                    i = k;
                    i2 = i3;
                    str = null;
                    System.currentTimeMillis();
                    t = new p5c.a(i2, i, 0, str);
                    objectRef.element = t;
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    pnn.b();
                    throw th;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s5c(FragmentActivity fragmentActivity, p5c p5c, Ref.ObjectRef<p5c.a> objectRef, Continuation<? super s5c> continuation) {
        super(2, continuation);
        this.$activity = fragmentActivity;
        this.this$0 = p5c;
        this.$resultEntry = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new s5c(this.$activity, this.this$0, this.$resultEntry, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        di5 di5;
        FragmentActivity activity;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        WeakReference<Fragment> weakReference = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lazy<Integer> lazy = BottomMenuHelper.o;
            FragmentActivity fragmentActivity = this.$activity;
            int i2 = R$string.base_album_memories_creating;
            Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
            mtb.a aVar = new mtb.a((Context) fragmentActivity, false);
            COUIThemeOverlay.getInstance().applyThemeOverlays(aVar.c());
            aVar.k(i2);
            aVar.e(false);
            di5 di52 = new di5(fragmentActivity, aVar);
            di52.c();
            CoroutineDispatcher b = tfj.b(Dispatchers.INSTANCE);
            a aVar2 = new a(this.$resultEntry, this.this$0, this.$activity, null);
            this.L$0 = di52;
            this.label = 1;
            if (BuildersKt.withContext(b, aVar2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            di5 = di52;
        } else if (i == 1) {
            di5 = (di5) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        di5.b();
        p5c p5c = this.this$0;
        p5c.a aVar3 = this.$resultEntry.element;
        int i3 = aVar3.b;
        int i4 = aVar3.f8350a;
        long j = aVar3.c;
        WeakReference<Fragment> weakReference2 = p5c.k;
        if (weakReference2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentFragmentRef");
        } else {
            weakReference = weakReference2;
        }
        Fragment fragment = weakReference.get();
        if (!(fragment == null || (activity = fragment.getActivity()) == null)) {
            if (i3 > 0) {
                if (i4 != 0) {
                    kim.h(activity.getResources().getQuantityString(R$plurals.base_append_image_filter_failed_tip, i4, Integer.valueOf(i4)));
                }
            } else if (i4 == 0) {
                kim.g(R$string.base_album_memories_create_fail);
            } else {
                kim.h(activity.getResources().getQuantityString(R$plurals.base_memories_image_filter_failed_tip, i4, Integer.valueOf(i4)));
            }
        }
        p5c.a aVar4 = this.$resultEntry.element;
        String str = "";
        if (aVar4.b == 0) {
            gxc.c cVar = new gxc.c("failed_unknown", aVar4.d);
            HashMap hashMap = new HashMap();
            p5c p5c2 = this.this$0;
            Ref.ObjectRef<p5c.a> objectRef = this.$resultEntry;
            String str2 = p5c2.i;
            if (str2 != null) {
                str = str2;
            }
            hashMap.put("album_name", str);
            hashMap.put("create_memory_image_count", Boxing.boxInt(objectRef.element.b));
            gxc.m(this.this$0, "result_failed", hashMap, cVar, false, 8);
        } else {
            p5c p5c3 = this.this$0;
            HashMap hashMap2 = new HashMap();
            p5c p5c4 = this.this$0;
            Ref.ObjectRef<p5c.a> objectRef2 = this.$resultEntry;
            String str3 = p5c4.i;
            if (str3 != null) {
                str = str3;
            }
            hashMap2.put("album_name", str);
            hashMap2.put("create_memory_image_count", Boxing.boxInt(objectRef2.element.b));
            Unit unit = Unit.INSTANCE;
            gxc.m(p5c3, null, hashMap2, null, false, 13);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((s5c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
