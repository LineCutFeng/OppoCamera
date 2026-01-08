package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OLiveEditorUnSupportTips.kt */
@SourceDebugExtension({"SMAP\nOLiveEditorUnSupportTips.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveEditorUnSupportTips.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveEditorUnSupportTips\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,120:1\n29#2:121\n81#3:122\n*S KotlinDebug\n*F\n+ 1 OLiveEditorUnSupportTips.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveEditorUnSupportTips\n*L\n98#1:121\n98#1:122\n*E\n"})
/* loaded from: classes10.dex */
public final class kpd {

    /* renamed from: a  reason: collision with root package name */
    public final BaseActivity f6419a;
    public final Lazy b = LazyKt.lazy(new d(this));
    public final Lazy c = LazyKt.lazy(new c(this));
    public final Lazy d = LazyKt.lazy(a.INSTANCE);
    public final Lazy e = LazyKt.lazy(b.INSTANCE);
    public er4 f;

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
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_olive_sdr_to_hdr", false, 6));
        }
    }

    /* compiled from: OLiveEditorUnSupportTips.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ kpd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(kpd kpd) {
            super(0);
            this.this$0 = kpd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.f6419a.getString(R$string.picture_editor_olive_popups_content);
        }
    }

    /* compiled from: OLiveEditorUnSupportTips.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ kpd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(kpd kpd) {
            super(0);
            this.this$0 = kpd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.f6419a.getString(R$string.picture_editor_olive_popups_title);
        }
    }

    public kpd(BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        this.f6419a = baseActivity;
    }
}
