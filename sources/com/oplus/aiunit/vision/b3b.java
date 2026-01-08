package com.oplus.aiunit.vision;

import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IntBufferAccessor.kt */
/* loaded from: classes8.dex */
public final class b3b {
    public static final LinkedList<b3b> b = new LinkedList<>();

    /* renamed from: a  reason: collision with root package name */
    public final int[] f2203a = new int[1];

    /* compiled from: IntBufferAccessor.kt */
    @SourceDebugExtension({"SMAP\nIntBufferAccessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntBufferAccessor.kt\ncom/oplus/gallery/cobox/gfx/misc/IntBufferAccessor$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a {
        public static int a(int i, Function1 function1) {
            b3b poll;
            Intrinsics.checkNotNullParameter(function1, "block");
            LinkedList<b3b> linkedList = b3b.b;
            synchronized (linkedList) {
                poll = linkedList.poll();
                if (poll == null) {
                    poll = new b3b();
                } else {
                    Intrinsics.checkNotNull(poll);
                }
            }
            poll.f2203a[0] = i;
            function1.invoke(poll);
            int i2 = poll.f2203a[0];
            Intrinsics.checkNotNullParameter(poll, "<this>");
            synchronized (linkedList) {
                if (linkedList.size() < 4) {
                    linkedList.offer(poll);
                }
                Unit unit = Unit.INSTANCE;
            }
            return i2;
        }
    }
}
