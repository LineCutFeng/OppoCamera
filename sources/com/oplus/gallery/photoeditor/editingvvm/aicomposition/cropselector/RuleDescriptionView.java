package com.oplus.gallery.photoeditor.editingvvm.aicomposition.cropselector;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RuleDescriptionView.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/cropselector/RuleDescriptionView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RuleDescriptionView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public boolean f14711a;
    public AnimatorSet b;
    public final LinearLayout c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final LinearLayout g;
    public final TextView h;
    public final TextView i;
    public final TextView j;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RuleDescriptionView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RuleDescriptionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RuleDescriptionView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RuleDescriptionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        float dimension = context.getResources().getDimension(R$dimen.photo_editor_ai_composition_rules_des_text_size);
        this.f14711a = true;
        LayoutInflater.from(context).inflate(R$layout.photo_editor_ai_composition_rule_description_view, (ViewGroup) this, true);
        View findViewById = findViewById(R$id.ai_composition_rule_description_container_1);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.c = (LinearLayout) findViewById;
        View findViewById2 = findViewById(R$id.ai_composition_rule_description_1);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        TextView textView = (TextView) findViewById2;
        this.d = textView;
        View findViewById3 = findViewById(R$id.ai_composition_rule_description_2);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        TextView textView2 = (TextView) findViewById3;
        this.e = textView2;
        View findViewById4 = findViewById(R$id.ai_composition_rule_description_3);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        TextView textView3 = (TextView) findViewById4;
        this.f = textView3;
        View findViewById5 = findViewById(R$id.ai_composition_rule_description_container_2);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        this.g = (LinearLayout) findViewById5;
        View findViewById6 = findViewById(R$id.ai_composition_text_rule_description_1);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
        TextView textView4 = (TextView) findViewById6;
        this.h = textView4;
        View findViewById7 = findViewById(R$id.ai_composition_text_rule_description_2);
        Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
        TextView textView5 = (TextView) findViewById7;
        this.i = textView5;
        View findViewById8 = findViewById(R$id.ai_composition_text_rule_description_3);
        Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(...)");
        TextView textView6 = (TextView) findViewById8;
        this.j = textView6;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RuleDescriptionView);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension2 = obtainStyledAttributes.getDimension(R$styleable.RuleDescriptionView_ruleDescription_textSize, dimension) / context.getResources().getDisplayMetrics().scaledDensity;
        textView.setTextSize(dimension2);
        textView2.setTextSize(dimension2);
        textView3.setTextSize(dimension2);
        textView4.setTextSize(dimension2);
        textView5.setTextSize(dimension2);
        textView6.setTextSize(dimension2);
        obtainStyledAttributes.recycle();
    }
}
