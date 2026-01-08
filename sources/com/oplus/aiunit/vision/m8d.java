package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Binder;
import android.os.Handler;
import com.oplus.aiunit.vision.l9j;
import com.oplus.encryption.EncryptionFolderInfo;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MoveAlbumToSafeBoxOperation.kt */
/* loaded from: classes8.dex */
public final class m8d extends mz1<List<? extends EncryptionFolderInfo>> {
    public final int d;
    public final int e;
    public int f;
    public int g;
    public int h;
    public final /* synthetic */ n8d i;

    /* compiled from: MoveAlbumToSafeBoxOperation.kt */
    @SourceDebugExtension({"SMAP\nMoveAlbumToSafeBoxOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoveAlbumToSafeBoxOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/MoveAlbumToSafeBoxOperation$safeBoxBatch$batchProcess$1$processOneBatch$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,409:1\n1855#2,2:410\n*S KotlinDebug\n*F\n+ 1 MoveAlbumToSafeBoxOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/MoveAlbumToSafeBoxOperation$safeBoxBatch$batchProcess$1$processOneBatch$1\n*L\n264#1:410,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements rka {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ List<EncryptionFolderInfo> f7079a;
        public final /* synthetic */ m8d b;
        public final /* synthetic */ n8d c;
        public final /* synthetic */ Ref.IntRef d;
        public final /* synthetic */ CountDownLatch e;

        /* compiled from: MoveAlbumToSafeBoxOperation.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.MoveAlbumToSafeBoxOperation$safeBoxBatch$batchProcess$1$processOneBatch$1$onFinished$2", f = "MoveAlbumToSafeBoxOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.m8d$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0325a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ int $count;
            final /* synthetic */ l9j.a $taskInfo;
            int label;
            final /* synthetic */ n8d this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0325a(n8d n8d, l9j.a aVar, int i, Continuation<? super C0325a> continuation) {
                super(2, continuation);
                this.this$0 = n8d;
                this.$taskInfo = aVar;
                this.$count = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0325a(this.this$0, this.$taskInfo, this.$count, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                long j;
                Throwable th;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    n8d n8d = this.this$0;
                    l9j.a aVar = this.$taskInfo;
                    int i = this.$count;
                    Handler handler = n8d.e;
                    l9j.a aVar2 = n8d.l;
                    try {
                        j = Binder.clearCallingIdentity();
                    } catch (Throwable th2) {
                        th = th2;
                        j = 0;
                    }
                    try {
                        if (i == 0) {
                            l9j l9j = l9j.f6673a;
                            List<Integer> list = aVar.e;
                            l9j.getClass();
                            l9j.c(list);
                            l9j.d(aVar.f6674a);
                        } else {
                            e01.f().v();
                        }
                        e01.c().t("sync_incr", "sync_type_move_to_safe_box");
                        e01.o().v(aVar.f6674a);
                        Context context = zt4.f13129a;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = null;
                        }
                        ov7.a(context, "menu_move_to_encrypt", aVar.f6674a);
                        HashMap hashMap = new HashMap();
                        hashMap.put("failed_count", Integer.valueOf(i));
                        hashMap.put("filtered_count", Integer.valueOf(aVar2.c));
                        handler.post(new k8d(0, n8d, hashMap));
                        Binder.restoreCallingIdentity(j);
                        aaj.d();
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th = th3;
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put("failed_count", Integer.valueOf(i));
                        hashMap2.put("filtered_count", Integer.valueOf(aVar2.c));
                        handler.post(new l8d(0, n8d, hashMap2));
                        Binder.restoreCallingIdentity(j);
                        aaj.d();
                        throw th;
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0325a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public a(List<EncryptionFolderInfo> list, m8d m8d, n8d n8d, Ref.IntRef intRef, CountDownLatch countDownLatch) {
            this.f7079a = list;
            this.b = m8d;
            this.c = n8d;
            this.d = intRef;
            this.e = countDownLatch;
        }

        @Override // com.oplus.aiunit.vision.rka
        public final void a() {
            this.c.o = false;
        }

        @Override // com.oplus.aiunit.vision.rka
        public final void onFinished(int i, int i2) {
            n8d n8d = this.c;
            boolean z = n8d.n;
            m8d m8d = this.b;
            if (z) {
                int i3 = m8d.d;
                n8d.m = i3 - (RangesKt.coerceAtMost(m8d.f * 500, i3) - i2);
            } else {
                n8d.m += i2;
            }
            if (i == 0) {
                sum.a("printSafeBoxResultLog, result = SUCCESS, failedCount = ", i2, "MoveAlbumToSafeBoxOperation", null);
            } else if (i == 1) {
                sum.a("printSafeBoxResultLog, result = FAILED_PERMISSION_DENIED, failedCount = ", i2, "MoveAlbumToSafeBoxOperation", null);
            } else if (i == 2) {
                sum.a("printSafeBoxResultLog, result = FAILED_OTHER_REASON, failedCount = ", i2, "MoveAlbumToSafeBoxOperation", null);
            } else if (i == 3) {
                sum.a("printSafeBoxResultLog, result = MOVE_RESULT_FAILED_GUIDE, failedCount = ", i2, "MoveAlbumToSafeBoxOperation", null);
            }
            CountDownLatch countDownLatch = this.e;
            if (i == 3) {
                n8d.e.post(new sye(n8d, 2));
                n8d.m = 0;
                n8d.n = false;
                n8d.o = false;
                countDownLatch.countDown();
                m8d.c = true;
                return;
            }
            if (m8d.f == m8d.e || n8d.n) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO().plus(tfj.f10336a), null, new C0325a(n8d, n8d.l.a(), n8d.m, null), 2, null);
                n8d.m = 0;
                n8d.n = false;
                n8d.o = false;
                m8d.c = true;
            }
            n8d.o = false;
            countDownLatch.countDown();
        }

        @Override // com.oplus.aiunit.vision.rka
        public final void onProgress(int i) {
            m8d m8d = this.b;
            int i2 = m8d.e;
            n8d n8d = this.c;
            if (i2 > 1) {
                m8d.h = i;
                int i3 = m8d.g + (((i - m8d.h) * this.d.element) / 100);
                m8d.g = i3;
                int i4 = (i3 * 100) / m8d.d;
                Function1<Integer, Unit> function1 = n8d.d;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(i4));
                    return;
                }
                return;
            }
            Function1<Integer, Unit> function12 = n8d.d;
            if (function12 != null) {
                function12.invoke(Integer.valueOf(i));
            }
        }

        @Override // com.oplus.aiunit.vision.rka
        public final void onStarted() {
            Integer num;
            for (EncryptionFolderInfo encryptionFolderInfo : this.f7079a) {
                List<String> imageList = encryptionFolderInfo.getImageList();
                if (imageList != null) {
                    num = Integer.valueOf(imageList.size());
                } else {
                    num = null;
                }
                if (num != null) {
                    Ref.IntRef intRef = this.d;
                    intRef.element = num.intValue() + intRef.element;
                }
            }
            this.b.h = 0;
            this.c.o = true;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m8d(n8d n8d, List<? extends List<EncryptionFolderInfo>> list) {
        super(list, 1);
        this.i = n8d;
        this.d = n8d.l.f6674a.size();
        this.e = n8d.k.size();
    }

    /* Return type fixed from 'java.util.List<java.util.List<com.oplus.encryption.EncryptionFolderInfo>>' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<? extends java.util.List<com.oplus.encryption.EncryptionFolderInfo>>] */
    @Override // com.oplus.aiunit.vision.mz1
    public final List<List<? extends EncryptionFolderInfo>> b(List<? extends List<? extends EncryptionFolderInfo>> list) {
        Intrinsics.checkNotNullParameter(list, "items");
        if (list.isEmpty()) {
            this.c = true;
            return CollectionsKt.emptyList();
        }
        this.f++;
        List list2 = (List) list.get(0);
        Ref.IntRef intRef = new Ref.IntRef();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Lazy lazy = aaj.f1841a;
        a aVar = new a(list2, this, this.i, intRef, countDownLatch);
        Intrinsics.checkNotNullParameter(list2, "albumInfoList");
        aaj.b().c(list2, aVar);
        countDownLatch.await();
        return CollectionsKt.emptyList();
    }
}
