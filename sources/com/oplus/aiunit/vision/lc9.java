package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.a3a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoModelDownloadInterceptor.kt */
/* loaded from: classes8.dex */
public final class lc9 extends um1<Bundle> {
    public final Context e;
    public boolean f;
    public final Lazy g = LazyKt.lazy(new a(this));

    /* compiled from: GroupPhotoModelDownloadInterceptor.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<C0305a> {
        final /* synthetic */ lc9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(lc9 lc9) {
            super(0);
            this.this$0 = lc9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0305a invoke() {
            return new C0305a(this.this$0);
        }

        /* compiled from: GroupPhotoModelDownloadInterceptor.kt */
        /* renamed from: com.oplus.aiunit.vision.lc9$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0305a implements y2a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ lc9 f6706a;

            /* compiled from: GroupPhotoModelDownloadInterceptor.kt */
            /* renamed from: com.oplus.aiunit.vision.lc9$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0306a extends Lambda implements Function0<Unit> {
                final /* synthetic */ lc9 this$0;

                /* compiled from: GroupPhotoModelDownloadInterceptor.kt */
                /* renamed from: com.oplus.aiunit.vision.lc9$a$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes8.dex */
                public static final class C0307a extends Lambda implements Function0<Unit> {
                    final /* synthetic */ lc9 this$0;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0307a(lc9 lc9) {
                        super(0);
                        this.this$0 = lc9;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final void invoke() {
                        lc9 lc9 = this.this$0;
                        z2a z2a = lc9.b;
                        if (z2a != null) {
                            y2a y2a = lc9.c;
                            z2a.a(y2a != null ? y2a.type() : -1);
                        }
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0306a(lc9 lc9) {
                    super(0);
                    this.this$0 = lc9;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    fw4.b(y41.f12395a, new C0307a(this.this$0));
                }
            }

            /* compiled from: GroupPhotoModelDownloadInterceptor.kt */
            /* renamed from: com.oplus.aiunit.vision.lc9$a$a$b */
            /* loaded from: classes8.dex */
            public static final class b extends Lambda implements Function1<Integer, Unit> {
                final /* synthetic */ lc9 this$0;

                /* compiled from: GroupPhotoModelDownloadInterceptor.kt */
                /* renamed from: com.oplus.aiunit.vision.lc9$a$a$b$a  reason: collision with other inner class name */
                /* loaded from: classes8.dex */
                public static final class C0308a extends Lambda implements Function0<Unit> {
                    final /* synthetic */ lc9 this$0;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0308a(lc9 lc9) {
                        super(0);
                        this.this$0 = lc9;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final void invoke() {
                        lc9 lc9 = this.this$0;
                        a3a.a<D> aVar = lc9.f10877a;
                        if (aVar != 0) {
                            aVar.a(lc9.b, lc9.d);
                        }
                    }
                }

                /* compiled from: GroupPhotoModelDownloadInterceptor.kt */
                /* renamed from: com.oplus.aiunit.vision.lc9$a$a$b$b  reason: collision with other inner class name */
                /* loaded from: classes8.dex */
                public static final class C0309b extends Lambda implements Function0<Unit> {
                    final /* synthetic */ lc9 this$0;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0309b(lc9 lc9) {
                        super(0);
                        this.this$0 = lc9;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final void invoke() {
                        lc9 lc9 = this.this$0;
                        z2a z2a = lc9.b;
                        if (z2a != null) {
                            y2a y2a = lc9.c;
                            z2a.a(y2a != null ? y2a.type() : -1);
                        }
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(lc9 lc9) {
                    super(1);
                    this.this$0 = lc9;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i) {
                    if (i == 1) {
                        fw4.b(y41.f12395a, new C0308a(this.this$0));
                    }
                    if (i == 0) {
                        lc9 lc9 = this.this$0;
                        if (!lc9.f) {
                            fw4.b(y41.f12395a, new C0309b(lc9));
                        }
                    }
                }
            }

            public C0305a(lc9 lc9) {
                this.f6706a = lc9;
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final void show() {
                mc9 mc9 = mc9.g;
                lc9 lc9 = this.f6706a;
                mc9.e(lc9.e, false, new C0306a(lc9), new b(lc9));
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final int type() {
                return 15;
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final void dismiss() {
            }
        }
    }

    public lc9(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        boolean e = bq4.e("feature_is_support_expression_opt", false, 6);
        boolean e2 = bq4.e("is_need_download_ai_group_photo", false, 6);
        kg8.e("GroupPhotoModelDownloadInterceptor", "[shouldIntercept] isSupportExpression:" + e + ", isNeedDownloadGroupPhoto:" + e2 + ' ', null);
        if (!e || !e2) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        return (a.C0305a) this.g.getValue();
    }

    @Override // com.oplus.aiunit.vision.um1, com.oplus.aiunit.vision.a3a
    public final void destroy() {
        this.f = true;
    }
}
