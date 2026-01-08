package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.ql8;
import com.oplus.aiunit.vision.sl8;
import com.oplus.aiunit.vision.usb;
import com.oplus.aiunit.vision.v2h;
import com.oplus.gallery.photo_page.viewmodel.dataloading.a;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class y1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ a.d $reloadType;
    final /* synthetic */ j this$0;

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ a.d $reloadType;
        final /* synthetic */ j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(a.d dVar, j jVar) {
            super(0);
            this.$reloadType = dVar;
            this.this$0 = jVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[performReload] skip reload data , cause focus Id is null , reloadType : " + this.$reloadType + " , focusItemViewData : " + e7j.f(this.this$0);
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ a.d $reloadType;
        final /* synthetic */ j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(a.d dVar, j jVar) {
            super(0);
            this.$reloadType = dVar;
            this.this$0 = jVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[performReload] skip reload data , cause focus position is null , reloadType : " + this.$reloadType + " , dataSource : " + this.this$0.c.J().f.getValue() + " , focusSlot : " + e7j.g(this.this$0);
        }
    }

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ usb<j.c> $loadOptions;
        final /* synthetic */ a.d $reloadType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(a.d dVar, usb<j.c> usb) {
            super(0);
            this.$reloadType = dVar;
            this.$loadOptions = usb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[performReload] reload data , reloadType : " + this.$reloadType + " , loadOptions : " + this.$loadOptions + ' ';
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y1(j jVar, a.d dVar) {
        super(0);
        this.this$0 = jVar;
        this.$reloadType = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoInputArgumentsViewModel.DataSource value = this.this$0.c.J().f.getValue();
        Integer num = null;
        String str = value != null ? value.c : null;
        boolean a2 = this.$reloadType.a();
        if (!a2) {
            str = e7j.e(this.this$0);
        }
        if (str == null || str.length() == 0) {
            kg8.H("PhotoDataLoadingViewModel", 3, new a(this.$reloadType, this.this$0));
            return;
        }
        PhotoInputArgumentsViewModel.DataSource value2 = this.this$0.c.J().f.getValue();
        if (value2 != null) {
            num = Integer.valueOf(value2.d);
        }
        if (!a2) {
            num = Integer.valueOf(e7j.g(this.this$0));
        }
        if (num == null) {
            kg8.H("PhotoDataLoadingViewModel", 3, new b(this.$reloadType, this.this$0));
            return;
        }
        j.c cVar = new j.c(str, num.intValue(), this.$reloadType);
        j jVar = this.this$0;
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        v2h i = e7j.i(jVar);
        usb usb = new usb(i != null ? i.f11076a.f12846a : -1, cVar, a2);
        kg8.x("PhotoDataLoadingViewModel", 7, new c(this.$reloadType, usb));
        ql8<j.c, PhotoItemViewData> ql8 = this.this$0.q;
        ql8.getClass();
        Intrinsics.checkNotNullParameter(usb, "loadOption");
        sl8 sl8 = new sl8(ql8, usb);
        qi8.b("Paging.GalleryPaging." + ("reload." + usb), sl8);
    }
}
