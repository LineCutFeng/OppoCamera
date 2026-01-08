package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m55;
import com.oplus.aiunit.vision.mmf;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class v1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ m55<j.c, PhotoItemViewData> $result;
    final /* synthetic */ j this$0;

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Long $timeStampFocusHint;
        final /* synthetic */ long $timeStampSubmit;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, Long l) {
            super(0);
            this.$timeStampSubmit = j;
            this.$timeStampFocusHint = l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[jumpToNewFocusIfNeed] Skip cause reload job submit before focusHint dispatched, timeStampSubmit : " + this.$timeStampSubmit + " , timeStampFocusHint : " + this.$timeStampFocusHint;
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[jumpToNewFocusIfNeed] Skip cause curr result is focusHint";
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ m55<j.c, PhotoItemViewData> $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(m55<j.c, PhotoItemViewData> m55) {
            super(0);
            this.$result = m55;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[jumpToNewFocusIfNeed] jump to new focus : " + this.$result.f7048a.c.f14591a;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v1(j jVar, m55<j.c, PhotoItemViewData> m55) {
        super(0);
        this.this$0 = jVar;
        this.$result = m55;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Long l = this.this$0.x;
        long j = this.$result.f7048a.f10959a;
        boolean z = true;
        if (l == null || j < l.longValue()) {
            kg8.x("PhotoDataLoadingViewModel", 3, new a(j, l));
            return;
        }
        m55<j.c, PhotoItemViewData> m55 = this.$result;
        if (m55.f7048a.e) {
            kg8.x("PhotoDataLoadingViewModel", 3, b.INSTANCE);
            return;
        }
        IntRange intRange = m55.c.c;
        int first = intRange.getFirst();
        int last = intRange.getLast();
        int g = e7j.g(this.this$0);
        if (first > g || g > last) {
            z = false;
        }
        if (!z || this.$result.d == null) {
            kg8.x("PhotoDataLoadingViewModel", 7, new c(this.$result));
            j jVar = this.this$0;
            String str = this.$result.f7048a.c.f14591a;
            jVar.getClass();
            j.y("setUpFocusHint." + str, new mmf(jVar, str));
        }
    }
}
