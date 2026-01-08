package com.oplus.aiunit.vision;

import androidx.annotation.MainThread;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DirectionAnimationElement.kt */
@SourceDebugExtension({"SMAP\nDirectionAnimationElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DirectionAnimationElement.kt\ncom/oplus/gallery/foundation/ui/systembar/toolbar/DirectionAnimationElement\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,154:1\n1#2:155\n*E\n"})
/* loaded from: classes9.dex */
public class dk5 {

    /* renamed from: a  reason: collision with root package name */
    public final gja<Boolean> f3312a;
    public final boolean b = true;
    public final float c = 1.0f;
    public boolean d;
    public a e;

    /* compiled from: DirectionAnimationElement.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<a7i<Boolean>, Unit> {
        final /* synthetic */ dk5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(dk5 dk5) {
            super(1);
            this.this$0 = dk5;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a7i<Boolean> a7i) {
            invoke(a7i);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0056, code lost:
            if ((r6 == 1.0f) != false) goto L_0x0058;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:39:0x007f, code lost:
            if (r5 != false) goto L_0x0081;
         */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x00a0  */
        /* JADX WARNING: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.a7i<java.lang.Boolean> r8) {
            /*
                r7 = this;
                java.lang.String r0 = "progressValue"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                com.oplus.aiunit.vision.dk5 r7 = r7.this$0
                java.lang.String r0 = "DirectionAnimationElement"
                boolean r1 = r7.d
                if (r1 == 0) goto L_0x0010
                goto L_0x00a9
            L_0x0010:
                kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x008f
                boolean r1 = com.oplus.aiunit.vision.bi8.f2380a     // Catch: all -> 0x008f
                r2 = 0
                if (r1 == 0) goto L_0x0024
                kotlin.Lazy r1 = com.oplus.aiunit.vision.ci8.u2     // Catch: all -> 0x008f
                java.lang.Object r1 = r1.getValue()     // Catch: all -> 0x008f
                java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: all -> 0x008f
                boolean r1 = r1.booleanValue()     // Catch: all -> 0x008f
                goto L_0x0025
            L_0x0024:
                r1 = r2
            L_0x0025:
                if (r1 == 0) goto L_0x0030
                com.oplus.aiunit.vision.bk5 r1 = new com.oplus.aiunit.vision.bk5     // Catch: all -> 0x008f
                r1.<init>(r8, r7)     // Catch: all -> 0x008f
                r3 = 5
                com.oplus.aiunit.vision.kg8.c(r0, r3, r1)     // Catch: all -> 0x008f
            L_0x0030:
                T r1 = r8.f1817a     // Catch: all -> 0x008f
                java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: all -> 0x008f
                boolean r1 = r1.booleanValue()     // Catch: all -> 0x008f
                r3 = 1065353216(0x3f800000, float:1.0)
                r4 = 0
                r5 = 1
                float r6 = r8.b
                if (r1 == 0) goto L_0x0060
                boolean r1 = r7.c()     // Catch: all -> 0x008f
                if (r1 != 0) goto L_0x0058
                int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                if (r1 != 0) goto L_0x004c
                r1 = r5
                goto L_0x004d
            L_0x004c:
                r1 = r2
            L_0x004d:
                if (r1 != 0) goto L_0x0058
                int r1 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r1 != 0) goto L_0x0055
                r1 = r5
                goto L_0x0056
            L_0x0055:
                r1 = r2
            L_0x0056:
                if (r1 == 0) goto L_0x0060
            L_0x0058:
                float r8 = r7.a(r6, r5)     // Catch: all -> 0x008f
                r7.d(r8)     // Catch: all -> 0x008f
                goto L_0x0088
            L_0x0060:
                T r8 = r8.f1817a     // Catch: all -> 0x008f
                java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: all -> 0x008f
                boolean r8 = r8.booleanValue()     // Catch: all -> 0x008f
                if (r8 != 0) goto L_0x0088
                boolean r8 = r7.c()     // Catch: all -> 0x008f
                if (r8 != 0) goto L_0x0081
                int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                if (r8 != 0) goto L_0x0076
                r8 = r5
                goto L_0x0077
            L_0x0076:
                r8 = r2
            L_0x0077:
                if (r8 != 0) goto L_0x0081
                int r8 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r8 != 0) goto L_0x007e
                goto L_0x007f
            L_0x007e:
                r5 = r2
            L_0x007f:
                if (r5 == 0) goto L_0x0088
            L_0x0081:
                float r8 = r7.a(r6, r2)     // Catch: all -> 0x008f
                r7.e(r8)     // Catch: all -> 0x008f
            L_0x0088:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: all -> 0x008f
                java.lang.Object r8 = kotlin.Result.m99constructorimpl(r8)     // Catch: all -> 0x008f
                goto L_0x009a
            L_0x008f:
                r8 = move-exception
                kotlin.Result$Companion r1 = kotlin.Result.Companion
                java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
                java.lang.Object r8 = kotlin.Result.m99constructorimpl(r8)
            L_0x009a:
                java.lang.Throwable r8 = kotlin.Result.m102exceptionOrNullimpl(r8)
                if (r8 == 0) goto L_0x00a9
                com.oplus.aiunit.vision.ck5 r1 = new com.oplus.aiunit.vision.ck5
                r1.<init>(r7, r8)
                r7 = 3
                com.oplus.aiunit.vision.kg8.H(r0, r7, r1)
            L_0x00a9:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dk5.a.invoke(com.oplus.aiunit.vision.a7i):void");
        }
    }

    public dk5(gja<Boolean> gja) {
        Intrinsics.checkNotNullParameter(gja, "changer");
        this.f3312a = gja;
    }

    public final float a(float f, boolean z) {
        boolean z2;
        if (b() == 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return f;
        }
        if (z) {
            float b = b();
            if (f > b) {
                return 1.0f;
            }
            return f / b;
        }
        float b2 = b();
        if (f < b2) {
            return 0.0f;
        }
        return (f - b2) / (((float) 1) - b2);
    }

    public float b() {
        return this.c;
    }

    public boolean c() {
        return this.b;
    }

    @MainThread
    public final void f() {
        if (!this.d) {
            this.d = false;
            a aVar = new a(this);
            this.e = aVar;
            this.f3312a.b(aVar);
        }
    }

    @MainThread
    public final void g() {
        this.d = true;
        a aVar = this.e;
        if (aVar != null) {
            this.f3312a.a(aVar);
        }
        this.e = null;
    }

    public void d(float f) {
    }

    public void e(float f) {
    }
}
