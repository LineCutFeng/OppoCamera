package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import com.oplus.gallery.albumsetpage.R$dimen;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SortPreviewViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nSortPreviewViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SortPreviewViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SortPreviewViewDataBinding\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,137:1\n29#2:138\n81#3:139\n*S KotlinDebug\n*F\n+ 1 SortPreviewViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SortPreviewViewDataBinding\n*L\n98#1:138\n98#1:139\n*E\n"})
/* loaded from: classes8.dex */
public final class k1l {

    /* renamed from: a  reason: collision with root package name */
    public final Context f6127a;
    public final Lazy b = LazyKt.lazy(new a(this));
    public ovi c;
    public final StyleData d;

    /* compiled from: SortPreviewViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<LayoutInflater> {
        final /* synthetic */ k1l this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(k1l k1l) {
            super(0);
            this.this$0 = k1l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final LayoutInflater invoke() {
            return LayoutInflater.from(this.this$0.f6127a);
        }
    }

    public k1l(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f6127a = context;
        StyleData styleData = new StyleData();
        styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
        styleData.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(context.getResources().getDimension(R$dimen.selection_sort_preview_rv_item_radius)));
        this.d = styleData;
    }
}
