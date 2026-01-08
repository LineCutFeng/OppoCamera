package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.kj8;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreInflateViewHelper.kt */
/* loaded from: classes9.dex */
public final class dlh implements kj8.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3323a;

    /* compiled from: PreInflateViewHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $resid;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$resid = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "preInflate: resid = " + this.$resid;
        }
    }

    public dlh(int i) {
        this.f3323a = i;
    }

    @Override // com.oplus.aiunit.vision.kj8.d
    public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(view, "view");
        elh.b++;
        kg8.c("PreInflateViewHelper", 3, new a(i));
        ConcurrentHashMap<Integer, ArrayBlockingQueue<View>> concurrentHashMap = elh.f3746a;
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayBlockingQueue<View> arrayBlockingQueue = elh.f3746a.get(Integer.valueOf(this.f3323a));
        if (arrayBlockingQueue != null) {
            arrayBlockingQueue.offer(view);
        }
    }
}
