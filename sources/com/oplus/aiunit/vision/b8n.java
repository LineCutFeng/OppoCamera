package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.basebiz.viewgallery.ViewGalleryActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: UrisViewAction.kt */
@SourceDebugExtension({"SMAP\nUrisViewAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UrisViewAction.kt\ncom/oplus/gallery/basebiz/viewgallery/viewaction/UrisViewAction\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,227:1\n1#2:228\n1#2:239\n1603#3,9:229\n1855#3:238\n1856#3:240\n1612#3:241\n*S KotlinDebug\n*F\n+ 1 UrisViewAction.kt\ncom/oplus/gallery/basebiz/viewgallery/viewaction/UrisViewAction\n*L\n191#1:239\n191#1:229,9\n191#1:238\n191#1:240\n191#1:241\n*E\n"})
/* loaded from: classes8.dex */
public final class b8n extends fln {
    public final String b = "UrisViewAction";

    /* compiled from: UrisViewAction.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onHandleIntent, enter handle intent";
        }
    }

    /* compiled from: UrisViewAction.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $enterTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j) {
            super(0);
            this.$enterTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$enterTime, new StringBuilder("onHandleIntent, exit handle intent, cost time "));
        }
    }

    /* compiled from: UrisViewAction.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onHandleIntent, handle by UrisViewAction.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b8n(ViewGalleryActivity viewGalleryActivity, l6b l6b) {
        super(viewGalleryActivity, l6b);
        Intrinsics.checkNotNullParameter(viewGalleryActivity, "activity");
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
    }

    public static List i(fue fue, ArrayList arrayList) {
        IntRange intRange;
        List subList;
        int coerceAtLeast = RangesKt.coerceAtLeast(arrayList.indexOf(fue.b), 0);
        int size = arrayList.size();
        if (coerceAtLeast < 0 || coerceAtLeast >= size || size <= 0) {
            intRange = null;
        } else if (size <= 2000) {
            intRange = new IntRange(0, size - 1);
        } else {
            int coerceAtLeast2 = RangesKt.coerceAtLeast(coerceAtLeast - 1000, 0);
            int i = size - 1;
            int coerceAtMost = RangesKt.coerceAtMost(coerceAtLeast + 999, i);
            if (coerceAtLeast2 == 0) {
                intRange = new IntRange(0, 1999);
            } else if (coerceAtMost == i) {
                intRange = new IntRange(size - 2000, i);
            } else {
                intRange = new IntRange(coerceAtLeast2, coerceAtMost);
            }
        }
        if (intRange == null || (subList = arrayList.subList(intRange.getFirst(), intRange.getLast() + 1)) == null) {
            return arrayList;
        }
        return subList;
    }

    @Override // com.oplus.aiunit.vision.fln
    public final String b() {
        return this.b;
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x02b5 A[ORIG_RETURN, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0159  */
    @Override // com.oplus.aiunit.vision.fln
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d(com.oplus.aiunit.vision.ka7 r23, android.content.Intent r24) {
        /*
        // Method dump skipped, instructions count: 696
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b8n.d(com.oplus.aiunit.vision.ka7, android.content.Intent):boolean");
    }

    @Override // com.oplus.aiunit.vision.fln
    public final void e(l6b l6b) {
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
        l6b.a("android.intent.action.VIEW");
        l6b.a("com.android.camera.action.REVIEW");
        l6b.b("android.intent.category.DEFAULT");
        l6b.d(BusinessConstants.AI_RECALL_RESOURCE_FILE);
        l6b.d("content");
        l6b.c("*/*");
    }
}
