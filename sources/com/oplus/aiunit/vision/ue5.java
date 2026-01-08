package com.oplus.aiunit.vision;

import android.view.Choreographer;
import com.oplus.aiunit.vision.re5;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailOverlayManger.kt */
/* loaded from: classes9.dex */
public final class ue5 extends Lambda implements Function1<lpf, Unit> {
    final /* synthetic */ boolean $forceWithOutAnim;
    final /* synthetic */ re5 this$0;

    /* compiled from: DetailOverlayManger.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10772a;

        static {
            int[] iArr = new int[re5.a.values().length];
            try {
                iArr[re5.a.HIGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[re5.a.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[re5.a.LOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f10772a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ue5(re5 re5, boolean z) {
        super(1);
        this.this$0 = re5;
        this.$forceWithOutAnim = z;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(lpf lpf, boolean z) {
        Intrinsics.checkNotNullParameter(lpf, "$it");
        lpf.g(z);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(lpf lpf) {
        invoke(lpf);
        return Unit.INSTANCE;
    }

    public final void invoke(lpf lpf) {
        re5.a aVar;
        Intrinsics.checkNotNullParameter(lpf, "it");
        re5 re5 = this.this$0;
        re5.g.getClass();
        int abs = Math.abs(lpf.o() - re5.b());
        if (abs <= 0) {
            aVar = re5.a.HIGH;
        } else if (abs <= 1) {
            aVar = re5.a.MEDIUM;
        } else {
            aVar = re5.a.LOW;
        }
        int i = a.f10772a[aVar.ordinal()];
        if (i == 1 || i == 2) {
            lpf.g(this.$forceWithOutAnim);
        } else if (i == 3) {
            re5 re52 = this.this$0;
            te5 te5 = new te5(lpf, this.$forceWithOutAnim);
            re52.getClass();
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback(te5) { // from class: com.oplus.aiunit.vision.qe5

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Runnable f8941a;

                {
                    this.f8941a = r1;
                }

                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j) {
                    Runnable runnable = this.f8941a;
                    Intrinsics.checkNotNullParameter(runnable, "$runnable");
                    runnable.run();
                }
            });
        }
    }
}
