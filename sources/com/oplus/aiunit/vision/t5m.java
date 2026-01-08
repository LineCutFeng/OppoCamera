package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.os.Process;
import com.oplus.aiunit.vision.j2l;
import com.oplus.aiunit.vision.r5m;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: ThumbnailLoader.kt */
/* loaded from: classes8.dex */
public final class t5m extends Lambda implements Function0<Drawable> {
    final /* synthetic */ r5m.b this$0;
    final /* synthetic */ r5m this$1;

    /* compiled from: ThumbnailLoader.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<Integer> $originalThreadPriority;
        final /* synthetic */ r5m this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(r5m r5m, Ref.ObjectRef<Integer> objectRef) {
            super(0);
            this.this$0 = r5m;
            this.$originalThreadPriority = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<onCreateLoadJob> specifiedPriority=" + this.this$0.k + " originalPriority=" + this.$originalThreadPriority.element + " myTid=" + Process.myTid();
        }
    }

    /* compiled from: ThumbnailLoader.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<onCreateLoadJob> error to operate thread priority.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t5m(r5m.b bVar, r5m r5m) {
        super(0);
        this.this$0 = bVar;
        this.this$1 = r5m;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Integer] */
    @Override // kotlin.jvm.functions.Function0
    public final Drawable invoke() {
        Object obj;
        r5m r5m = this.this$1;
        Drawable drawable = null;
        try {
            Result.Companion companion = Result.Companion;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Integer num = r5m.k;
            if (num != null) {
                int intValue = num.intValue();
                objectRef.element = Integer.valueOf(Process.getThreadPriority(Process.myTid()));
                Process.setThreadPriority(intValue);
            }
            if (bi8.M()) {
                kg8.i("ThumbnailLoader", new a(r5m, objectRef), 2);
            }
            Drawable f = r5m.f(null, j2l.a.b);
            Integer num2 = (Integer) objectRef.element;
            if (num2 != null) {
                Process.setThreadPriority(num2.intValue());
            }
            obj = Result.m99constructorimpl(f);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.q("ThumbnailLoader", r2, b.INSTANCE);
        }
        if (!Result.m105isFailureimpl(obj)) {
            drawable = obj;
        }
        return drawable;
    }
}
