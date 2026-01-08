package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoDetectorConstant;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.vision.a3a;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: GroupPhotoConfigInterceptor.kt */
/* loaded from: classes8.dex */
public final class eb9 extends um1<Bundle> {
    public final Context e;
    public final Lazy f = LazyKt.lazy(b.INSTANCE);
    public final Lazy g = LazyKt.lazy(c.INSTANCE);
    public final Lazy h = LazyKt.lazy(new d(this));

    /* compiled from: GroupPhotoConfigInterceptor.kt */
    @DebugMetadata(c = "com.oplus.gallery.business.aiunitdownload.groupphoto.GroupPhotoConfigInterceptor$createAlert$1", f = "GroupPhotoConfigInterceptor.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ eb9 this$0;

        /* compiled from: GroupPhotoConfigInterceptor.kt */
        @DebugMetadata(c = "com.oplus.gallery.business.aiunitdownload.groupphoto.GroupPhotoConfigInterceptor$createAlert$1$1", f = "GroupPhotoConfigInterceptor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.eb9$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0164a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ long $startTime;
            int label;
            final /* synthetic */ eb9 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0164a(long j, eb9 eb9, Continuation<? super C0164a> continuation) {
                super(2, continuation);
                this.$startTime = j;
                this.this$0 = eb9;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0164a(this.$startTime, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    StringBuilder b = kj1.b(obj, "[createAlert] config is available, cost time:");
                    long j = this.$startTime;
                    kg8 kg8 = kg8.f6299a;
                    b.append(System.currentTimeMillis() - j);
                    b.append("ms, do next action");
                    kg8.K("GroupPhotoConfigInterceptor", b.toString(), null);
                    eb9 eb9 = this.this$0;
                    a3a.a<D> aVar = eb9.f10877a;
                    if (aVar != 0) {
                        aVar.a(eb9.b, eb9.d);
                    }
                    y2a y2a = this.this$0.c;
                    if (y2a == null) {
                        return null;
                    }
                    y2a.dismiss();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0164a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(eb9 eb9, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = eb9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable, kotlin.coroutines.Continuation, android.os.Bundle, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long currentTimeMillis = System.currentTimeMillis();
                th = 0;
                if (!((Boolean) this.this$0.f.getValue()).booleanValue()) {
                    Context context = this.this$0.e;
                    Intrinsics.checkNotNullParameter(context, "context");
                    long currentTimeMillis2 = System.currentTimeMillis();
                    int state = AISettings.getDetectData$default(context, GroupPhotoDetectorConstant.DETECT_NAME, th, 4, th).getState();
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = th;
                    }
                    if (galleryApplication != null) {
                        autoCloseable = galleryApplication.a(yla.class);
                    } else {
                        autoCloseable = th;
                    }
                    yla yla = (yla) autoCloseable;
                    if (yla != null) {
                        try {
                            yla.Q0(state);
                            Unit unit = Unit.INSTANCE;
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                    StringBuilder a2 = be8.a("[writeGroupPhotoDetectState] state:", state, ", cost time:");
                    kg8 kg8 = kg8.f6299a;
                    wy5.a(currentTimeMillis2, a2, "ms", "AIUnitFeatureConfigHelper", th);
                }
                if (!((Boolean) this.this$0.g.getValue()).booleanValue()) {
                    mh.c(this.this$0.e);
                }
                MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                C0164a aVar = new C0164a(currentTimeMillis, this.this$0, th);
                this.label = 1;
                if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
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
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GroupPhotoConfigInterceptor.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.a("ai_group_photo_detect_state"));
        }
    }

    /* compiled from: GroupPhotoConfigInterceptor.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.a("is_need_download_ai_group_photo"));
        }
    }

    /* compiled from: GroupPhotoConfigInterceptor.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<a> {
        final /* synthetic */ eb9 this$0;

        /* compiled from: GroupPhotoConfigInterceptor.kt */
        /* loaded from: classes8.dex */
        public static final class a implements y2a {

            /* renamed from: a  reason: collision with root package name */
            public final jkd f3615a;

            public a(eb9 eb9) {
                this.f3615a = new jkd(eb9.e, null, 0, 6);
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final void dismiss() {
                kg8.e("GroupPhotoConfigInterceptor", "[dismiss] hide loading dialog", null);
                this.f3615a.a(0);
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final void show() {
                kg8.e("GroupPhotoConfigInterceptor", "[show] show loading dialog", null);
                this.f3615a.e(0);
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final int type() {
                return -1;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(eb9 eb9) {
            super(0);
            this.this$0 = eb9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: GroupPhotoConfigInterceptor.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isIntercept;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z) {
            super(0);
            this.$isIntercept = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[shouldIntercept] isIntercept:" + this.$isIntercept;
        }
    }

    public eb9(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        boolean z;
        if (!((Boolean) this.f.getValue()).booleanValue() || !((Boolean) this.g.getValue()).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        kg8.i("GroupPhotoConfigInterceptor", new e(z2), 2);
        return z2;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(this, null), 2, null);
        return (d.a) this.h.getValue();
    }
}
