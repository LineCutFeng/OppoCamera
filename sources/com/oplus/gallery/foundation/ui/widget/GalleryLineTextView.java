package com.oplus.gallery.foundation.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.oplus.gallery.foundation.ui.R$color;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.ui.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GalleryLineTextView.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/foundation/ui/widget/GalleryLineTextView;", "Landroid/widget/LinearLayout;", "Landroid/util/AttributeSet;", "attrs", "", "setupView", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGalleryLineTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryLineTextView.kt\ncom/oplus/gallery/foundation/ui/widget/GalleryLineTextView\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n*L\n1#1,96:1\n52#2,9:97\n*S KotlinDebug\n*F\n+ 1 GalleryLineTextView.kt\ncom/oplus/gallery/foundation/ui/widget/GalleryLineTextView\n*L\n58#1:97,9\n*E\n"})
/* loaded from: classes9.dex */
public final class GalleryLineTextView extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public int f14035a;
    public float b;
    public float c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryLineTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14035a = ContextCompat.getColor(context, R$color.gallery_line_text_view_default_line_color);
        this.b = context.getResources().getDimension(R$dimen.gallery_line_text_view_default_line_size);
        this.c = context.getResources().getDimension(R$dimen.gallery_line_text_view_default_line_padding);
        setOrientation(0);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int[] iArr = R$styleable.GalleryLineTextView;
        Intrinsics.checkNotNullExpressionValue(iArr, "GalleryLineTextView");
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        this.f14035a = obtainStyledAttributes.getColor(R$styleable.GalleryLineTextView_lineColor, this.f14035a);
        this.b = obtainStyledAttributes.getDimension(R$styleable.GalleryLineTextView_lineWidth, this.b);
        this.c = obtainStyledAttributes.getDimension(R$styleable.GalleryLineTextView_textMargin, this.c);
        obtainStyledAttributes.recycle();
        setupView(attributeSet);
    }

    private final void setupView(AttributeSet attributeSet) {
        addView(a());
        TextView textView = new TextView(getContext(), attributeSet);
        textView.setPadding(0, 0, 0, 0);
        textView.setGravity(17);
        textView.setLayoutParams(new LinearLayout.LayoutParams((int) ((this.c * ((float) 2)) + textView.getPaint().measureText(textView.getText().toString())), -2));
        addView(textView);
        addView(a());
    }

    public final View a() {
        View view = new View(getContext());
        view.setLayoutParams(new LinearLayout.LayoutParams(0, (int) this.b, 1.0f));
        view.setBackgroundColor(this.f14035a);
        return view;
    }
}
