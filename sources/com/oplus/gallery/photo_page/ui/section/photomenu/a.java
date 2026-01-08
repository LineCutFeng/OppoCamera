package com.oplus.gallery.photo_page.ui.section.photomenu;

import com.oplus.dmp.sdk.index.IndexProtocol;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final class a extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoMenuSection this$0;

    /* compiled from: PhotoMenuSection.kt */
    /* renamed from: com.oplus.gallery.photo_page.ui.section.photomenu.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0847a extends Lambda implements Function0<Unit> {
        final /* synthetic */ PhotoMenuSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0847a(PhotoMenuSection photoMenuSection) {
            super(0);
            this.this$0 = photoMenuSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.q0(IndexProtocol.METHOD_DELETE, true, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(PhotoMenuSection photoMenuSection) {
        super(0);
        this.this$0 = photoMenuSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoMenuSection photoMenuSection = this.this$0;
        photoMenuSection.p = new C0847a(photoMenuSection);
    }
}
