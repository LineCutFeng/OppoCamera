package com.oplus.aiunit.vision;

import android.app.Activity;
import android.view.View;
import androidx.annotation.WorkerThread;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PreInflateViewHelper.kt */
@SourceDebugExtension({"SMAP\nPreInflateViewHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreInflateViewHelper.kt\ncom/oplus/gallery/foundation/uikit/app/PreInflateViewHelper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,142:1\n13330#2,2:143\n13330#2,2:145\n*S KotlinDebug\n*F\n+ 1 PreInflateViewHelper.kt\ncom/oplus/gallery/foundation/uikit/app/PreInflateViewHelper\n*L\n59#1:143,2\n62#1:145,2\n*E\n"})
/* loaded from: classes9.dex */
public final class elh {

    /* renamed from: a  reason: collision with root package name */
    public static final ConcurrentHashMap<Integer, ArrayBlockingQueue<View>> f3746a = new ConcurrentHashMap<>();
    public static int b;
    public static int c;

    @WorkerThread
    public static void a(Activity activity, int... iArr) {
        ConcurrentHashMap<Integer, ArrayBlockingQueue<View>> concurrentHashMap;
        Intrinsics.checkNotNullParameter(activity, "context");
        Intrinsics.checkNotNullParameter(iArr, "resIds");
        kj8 kj8 = new kj8(activity);
        int length = iArr.length;
        int i = 0;
        while (true) {
            concurrentHashMap = f3746a;
            if (i >= length) {
                break;
            }
            concurrentHashMap.computeIfAbsent(Integer.valueOf(iArr[i]), new Function(blh.INSTANCE) { // from class: com.oplus.aiunit.vision.zkh

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Function1 f13039a;

                {
                    this.f13039a = r1;
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    Function1 function1 = this.f13039a;
                    Intrinsics.checkNotNullParameter(function1, "$tmp0");
                    return (ArrayBlockingQueue) function1.invoke(obj);
                }
            });
            i++;
        }
        for (int i2 : iArr) {
            if (!concurrentHashMap.containsKey(Integer.valueOf(i2))) {
                kg8.e("PreInflateViewHelper", "preInflate, it's too late to inflate, skip!", null);
            } else {
                kj8.a(i2, null, true, new dlh(i2));
            }
        }
    }
}
