package com.oplus.gallery.photo_page.viewmodel.dataloading;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.f2h;
import com.oplus.aiunit.vision.h2h;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m55;
import com.oplus.aiunit.vision.qlf;
import com.oplus.aiunit.vision.rlf;
import com.oplus.aiunit.vision.slf;
import com.oplus.aiunit.vision.v2h;
import com.oplus.aiunit.vision.y55;
import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.track.phototrack.PhotoTrackEnterEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class x1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ m55<j.c, PhotoItemViewData> $result;
    final /* synthetic */ j this$0;

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ m55<j.c, PhotoItemViewData> $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(m55<j.c, PhotoItemViewData> m55) {
            super(0);
            this.$result = m55;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onDataLoaded] result arrived : " + this.$result;
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ m55<j.c, PhotoItemViewData> $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(m55<j.c, PhotoItemViewData> m55) {
            super(0);
            this.$result = m55;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onDataLoaded] skip dispatch result , cause data invalid , dataSet : " + this.$result.c;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x1(m55<j.c, PhotoItemViewData> m55, j jVar) {
        super(0);
        this.$result = m55;
        this.this$0 = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoItemViewData b2;
        kg8.x("PhotoDataLoadingViewModel", 7, new a(this.$result));
        m55<j.c, PhotoItemViewData> m55 = this.$result;
        y55<PhotoItemViewData> y55 = m55.c;
        if (y55.f12411a == -1 || y55.b == -1) {
            kg8.x("PhotoDataLoadingViewModel", 3, new b(m55));
            return;
        }
        this.this$0.r.a(new a.e.c(y55.c, y55.b, m55.e));
        h2h a0 = this.this$0.c.a0();
        PhotoTrackEnterEvent photoTrackEnterEvent = PhotoTrackEnterEvent.RELOAD_FINISH;
        f2h f2h = f2h.f3941a;
        a0.getClass();
        Intrinsics.checkNotNullParameter(f2h, "key");
        Intrinsics.checkNotNullParameter(photoTrackEnterEvent, NotificationCompat.CATEGORY_EVENT);
        j jVar = this.this$0;
        m55<j.c, PhotoItemViewData> m552 = this.$result;
        jVar.getClass();
        j.y("dispatchSet." + m552.a(), new t1(m552, jVar));
        j jVar2 = this.this$0;
        jVar2.getClass();
        j.y("dispatchViewDataSetUpdated", new slf(jVar2));
        j jVar3 = this.this$0;
        jVar3.getClass();
        PhotoItemViewData f = e7j.f(jVar3);
        if (f == null) {
            kg8.x("PhotoDataLoadingViewModel", 3, new qlf(jVar3));
        } else {
            v2h i = e7j.i(jVar3);
            if (i == null || (b2 = i.b(f.c)) == null) {
                kg8.x("PhotoDataLoadingViewModel", 3, new rlf(f, jVar3));
            } else {
                jVar3.q(b2);
            }
        }
        j jVar4 = this.this$0;
        m55<j.c, PhotoItemViewData> m553 = this.$result;
        jVar4.getClass();
        j.y("jumpToNewFocusIfNeed", new v1(jVar4, m553));
        j.h(this.this$0);
    }
}
