package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryPaging.kt */
/* loaded from: classes9.dex */
public final class sl8 extends Lambda implements Function0<Unit> {
    final /* synthetic */ usb<Object> $loadOption;
    final /* synthetic */ ql8<Object, Object> this$0;

    /* compiled from: GalleryPaging.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[reload] failed to reload , cause paging is closed";
        }
    }

    /* compiled from: GalleryPaging.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[reload] failed to reload , cause resultListeners is empty , listener(s) must be set before reload";
        }
    }

    /* compiled from: GalleryPaging.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[reload] failed to reload , cause pagingDiffer is null , differ must be set before reload";
        }
    }

    /* compiled from: GalleryPaging.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[reload] failed to reload , cause pagingSource is null , source must be set before reload";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sl8(ql8<Object, Object> ql8, usb<Object> usb) {
        super(0);
        this.this$0 = ql8;
        this.$loadOption = usb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (this.this$0.i.get()) {
            roe.b.a("Paging.GalleryPaging", null, a.INSTANCE);
            return;
        }
        ql8<Object, Object> ql8 = this.this$0;
        yha<Object, Object> yha = ql8.d;
        if (yha == null) {
            roe.b.a("Paging.GalleryPaging", null, d.INSTANCE);
            return;
        }
        wha<Object> wha = ql8.g;
        if (wha == null) {
            roe.b.a("Paging.GalleryPaging", null, c.INSTANCE);
            return;
        }
        ArrayList arrayList = ql8.h;
        if (arrayList.isEmpty()) {
            roe.b.a("Paging.GalleryPaging", null, b.INSTANCE);
            return;
        }
        ql8<Object, Object> ql82 = this.this$0;
        zsb zsb = new zsb(this.$loadOption, new iqe(ql82.c, yha, ql82.e, ql82.f, wha, arrayList, ql82.b));
        ktb<Object, Object> ktb = this.this$0.f9045a;
        ktb.getClass();
        Intrinsics.checkNotNullParameter(zsb, "loadRequest");
        ktb.a("handleRequest." + zsb.b(), new htb(ktb, zsb));
    }
}
