package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.b85;
import com.oplus.aiunit.vision.e85;
import com.oplus.aiunit.vision.f85;
import com.oplus.aiunit.vision.g85;
import com.oplus.channel.client.utils.Constants;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DeToolkitLassoMenuHelper.kt */
/* loaded from: classes4.dex */
public final class c85 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2678a;
    public final PaintView b;
    public final Lazy c = LazyKt.lazy(new b(this));
    public final Lazy d = LazyKt.lazy(new c(this));
    public final Lazy e = LazyKt.lazy(new e(this));
    public final Lazy f = LazyKt.lazy(new d(this));

    /* compiled from: DeToolkitLassoMenuHelper.kt */
    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2679a;

        static {
            int[] iArr = new int[PaintView.MenuType.values().length];
            try {
                iArr[PaintView.MenuType.Delete_Copy_Cut.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaintView.MenuType.Paste.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaintView.MenuType.Rotate_Value.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaintView.MenuType.Scale_Value.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PaintView.MenuType.Cancel.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f2679a = iArr;
        }
    }

    /* compiled from: DeToolkitLassoMenuHelper.kt */
    /* loaded from: classes4.dex */
    public static final class b extends Lambda implements Function0<b85> {
        final /* synthetic */ c85 this$0;

        /* compiled from: DeToolkitLassoMenuHelper.kt */
        /* loaded from: classes4.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ c85 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(c85 c85) {
                super(0);
                this.this$0 = c85;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.b.setLassoOperation(PaintView.LassoOperation.Cut);
            }
        }

        /* compiled from: DeToolkitLassoMenuHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.c85$b$b  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0127b extends Lambda implements Function0<Unit> {
            final /* synthetic */ c85 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0127b(c85 c85) {
                super(0);
                this.this$0 = c85;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.b.setLassoOperation(PaintView.LassoOperation.Copy);
            }
        }

        /* compiled from: DeToolkitLassoMenuHelper.kt */
        /* loaded from: classes4.dex */
        public static final class c extends Lambda implements Function0<Unit> {
            final /* synthetic */ c85 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(c85 c85) {
                super(0);
                this.this$0 = c85;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.b.setLassoOperation(PaintView.LassoOperation.Save);
            }
        }

        /* compiled from: DeToolkitLassoMenuHelper.kt */
        /* loaded from: classes4.dex */
        public static final class d extends Lambda implements Function0<Unit> {
            final /* synthetic */ c85 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(c85 c85) {
                super(0);
                this.this$0 = c85;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.b.setLassoOperation(PaintView.LassoOperation.Delete);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(c85 c85) {
            super(0);
            this.this$0 = c85;
        }

        @Override // kotlin.jvm.functions.Function0
        public final b85 invoke() {
            c85 c85 = this.this$0;
            Context context = c85.f2678a;
            PaintView paintView = c85.b;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(paintView, "paintView");
            b85.a aVar = new b85.a(context, paintView);
            a aVar2 = new a(this.this$0);
            Intrinsics.checkNotNullParameter(aVar2, Constants.METHOD_CALLBACK);
            aVar.c = aVar2;
            C0127b bVar = new C0127b(this.this$0);
            Intrinsics.checkNotNullParameter(bVar, Constants.METHOD_CALLBACK);
            aVar.d = bVar;
            c cVar = new c(this.this$0);
            Intrinsics.checkNotNullParameter(cVar, Constants.METHOD_CALLBACK);
            aVar.e = cVar;
            d dVar = new d(this.this$0);
            Intrinsics.checkNotNullParameter(dVar, Constants.METHOD_CALLBACK);
            aVar.f = dVar;
            return aVar.b;
        }
    }

    /* compiled from: DeToolkitLassoMenuHelper.kt */
    /* loaded from: classes4.dex */
    public static final class c extends Lambda implements Function0<e85> {
        final /* synthetic */ c85 this$0;

        /* compiled from: DeToolkitLassoMenuHelper.kt */
        /* loaded from: classes4.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ c85 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(c85 c85) {
                super(0);
                this.this$0 = c85;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.b.setLassoOperation(PaintView.LassoOperation.Paste);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(c85 c85) {
            super(0);
            this.this$0 = c85;
        }

        @Override // kotlin.jvm.functions.Function0
        public final e85 invoke() {
            c85 c85 = this.this$0;
            Context context = c85.f2678a;
            PaintView paintView = c85.b;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(paintView, "paintView");
            e85.a aVar = new e85.a(context, paintView);
            a aVar2 = new a(this.this$0);
            Intrinsics.checkNotNullParameter(aVar2, Constants.METHOD_CALLBACK);
            aVar.c = aVar2;
            return aVar.b;
        }
    }

    /* compiled from: DeToolkitLassoMenuHelper.kt */
    /* loaded from: classes4.dex */
    public static final class d extends Lambda implements Function0<f85> {
        final /* synthetic */ c85 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(c85 c85) {
            super(0);
            this.this$0 = c85;
        }

        @Override // kotlin.jvm.functions.Function0
        public final f85 invoke() {
            c85 c85 = this.this$0;
            Context context = c85.f2678a;
            PaintView paintView = c85.b;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(paintView, "paintView");
            return new f85.a(context, paintView).b;
        }
    }

    /* compiled from: DeToolkitLassoMenuHelper.kt */
    /* loaded from: classes4.dex */
    public static final class e extends Lambda implements Function0<g85> {
        final /* synthetic */ c85 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(c85 c85) {
            super(0);
            this.this$0 = c85;
        }

        @Override // kotlin.jvm.functions.Function0
        public final g85 invoke() {
            c85 c85 = this.this$0;
            Context context = c85.f2678a;
            PaintView paintView = c85.b;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(paintView, "paintView");
            return new g85.a(context, paintView).b;
        }
    }

    public c85(Context context, PaintView paintView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paintView, "paintView");
        this.f2678a = context;
        this.b = paintView;
    }
}
