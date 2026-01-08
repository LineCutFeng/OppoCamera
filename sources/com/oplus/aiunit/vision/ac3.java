package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.ld5;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ClearRedundantDataRunnable.kt */
/* loaded from: classes9.dex */
public final class ac3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy<String> f1859a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: ClearRedundantDataRunnable.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            String p = m65.p("invalid", CollectionsKt.arrayListOf(1, 6));
            Intrinsics.checkNotNullExpressionValue(p, "getExternalWhereIn(...)");
            sb.append(w07.d(p));
            sb.append(" OR ");
            sb.append(w07.d("media_id <= 0 AND (_global_id IS NULL OR _global_id IS '' OR _file_upload_status != 2) AND is_trashed = 0"));
            return w07.d(sb.toString());
        }
    }

    /* compiled from: ClearRedundantDataRunnable.kt */
    /* loaded from: classes9.dex */
    public static final class b {
    }

    /* compiled from: ClearRedundantDataRunnable.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.mediadbsync.sync.ClearRedundantDataRunnable$run$1", f = "ClearRedundantDataRunnable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ac3 this$0;

        /* compiled from: ClearRedundantDataRunnable.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ ac3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ac3 ac3) {
                super(0);
                this.this$0 = ac3;
            }

            /* JADX INFO: finally extract failed */
            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                ac3 ac3 = this.this$0;
                Lazy<String> lazy = ac3.f1859a;
                ac3.getClass();
                Object obj = LongBgTaskQuotaManager.f13303a;
                Context context = zt4.f13129a;
                Context context2 = null;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                LongBgTaskQuotaManager.a(context, "ClearRedundantDataRunnable.clearRedundantData");
                ArrayList arrayList = new ArrayList();
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.e.put("no-notify", "1");
                aVar.f = new String[]{"_id", "_data"};
                aVar.g = ac3.f1859a.getValue();
                aVar.m = new e93();
                Closeable closeable = (Closeable) qci.a(aVar);
                try {
                    Cursor cursor = (Cursor) closeable;
                    if (cursor != null && cursor.getCount() > 0) {
                        while (cursor.moveToNext()) {
                            int i = cursor.getInt(0);
                            String string = cursor.getString(1);
                            if (!TextUtils.isEmpty(string) && new tt7(string).t() > 0) {
                                arrayList.add(Integer.valueOf(i));
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(closeable, null);
                    int size = arrayList.size();
                    if (size > 0) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("invalid", (Integer) 3);
                        h6n.a aVar2 = new h6n.a();
                        aVar2.f6623a = 0;
                        aVar2.b = 0;
                        aVar2.e.put("no-notify", "1");
                        aVar2.f = new ut4(contentValues);
                        aVar2.g = m65.G(size, "_id");
                        aVar2.h = m65.C(arrayList);
                        Integer a2 = new h6n(aVar2).a();
                        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
                        size = a2.intValue();
                    }
                    ld5.a aVar3 = new ld5.a();
                    aVar3.f6623a = 0;
                    aVar3.b = 0;
                    aVar3.e.put("no-notify", "1");
                    Pattern pattern = m65.f7057a;
                    aVar3.f = ac3.f1859a.getValue() + " AND (_global_id IS NULL OR _global_id IS '' OR _file_upload_status != 2)";
                    Integer a3 = new ld5(aVar3).a();
                    Intrinsics.checkNotNullExpressionValue(a3, "exec(...)");
                    int intValue = a3.intValue();
                    if (size > 0 || intValue > 0) {
                        u7n.b(null, 0, 0);
                    }
                    kg8.e("ClearRedundantDataRunnable", cfi.a("[clearRedundantData] updateCount:", size, " deleteCount:", intValue), null);
                    Object obj2 = LongBgTaskQuotaManager.f13303a;
                    Context context3 = zt4.f13129a;
                    if (context3 != null) {
                        context2 = context3;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    LongBgTaskQuotaManager.d(context2, "ClearRedundantDataRunnable.clearRedundantData");
                } finally {
                    try {
                        throw th;
                    } catch (Throwable th) {
                    }
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ac3 ac3, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = ac3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                qi8.b("MediaDbSync.ClearRedundantData", new a(this.this$0));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        new b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new c(this, null), 2, null);
    }
}
