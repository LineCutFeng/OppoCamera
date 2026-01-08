package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OLiveEditorUnSupportTips.kt */
@SourceDebugExtension({"SMAP\nOLiveEditorUnSupportTips.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveEditorUnSupportTips.kt\ncom/oplus/gallery/pictureeditorpage/app/olive/OLiveEditorUnSupportTips\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,101:1\n29#2:102\n81#3:103\n*S KotlinDebug\n*F\n+ 1 OLiveEditorUnSupportTips.kt\ncom/oplus/gallery/pictureeditorpage/app/olive/OLiveEditorUnSupportTips\n*L\n88#1:102\n88#1:103\n*E\n"})
/* loaded from: classes10.dex */
public final class jpd {

    /* renamed from: a  reason: collision with root package name */
    public final q8h f5991a;
    public final n0e b;
    public final Lazy c = LazyKt.lazy(new c(this));
    public final Lazy d = LazyKt.lazy(new b(this));
    public final Lazy e = LazyKt.lazy(a.INSTANCE);

    /* compiled from: OLiveEditorUnSupportTips.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.d("local_hdr_switch_read", false, false));
        }
    }

    /* compiled from: OLiveEditorUnSupportTips.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ jpd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(jpd jpd) {
            super(0);
            this.this$0 = jpd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.f5991a.r0().getString(R$string.picture_editor_olive_popups_content);
        }
    }

    /* compiled from: OLiveEditorUnSupportTips.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ jpd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(jpd jpd) {
            super(0);
            this.this$0 = jpd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.f5991a.r0().getString(R$string.picture_editor_olive_popups_title);
        }
    }

    public jpd(q8h q8h, n0e n0e) {
        Intrinsics.checkNotNullParameter(q8h, "pictureContext");
        Intrinsics.checkNotNullParameter(n0e, "oliveImageScene");
        this.f5991a = q8h;
        this.b = n0e;
    }
}
