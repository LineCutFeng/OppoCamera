package com.oplus.gallery.videoeditorpage.widget.colorpicker;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.uk4;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$styleable;
import com.oplus.gallery.videoeditorpage.widget.SpacingItemDecoration;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ColorPickerView.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005RV\u0010\u0013\u001a6\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/colorpicker/ColorPickerView;", "Landroid/widget/FrameLayout;", "", "getSelectedColor", "()Ljava/lang/Integer;", "", "getSelectedTag", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "color", TriggerEvent.NOTIFICATION_TAG, "", "b", "Lkotlin/jvm/functions/Function2;", "getOnColorSelectedListener", "()Lkotlin/jvm/functions/Function2;", "setOnColorSelectedListener", "(Lkotlin/jvm/functions/Function2;)V", "onColorSelectedListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nColorPickerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorPickerView.kt\ncom/oplus/gallery/videoeditorpage/widget/colorpicker/ColorPickerView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,185:1\n1559#2:186\n1590#2,4:187\n1559#2:191\n1590#2,4:192\n*S KotlinDebug\n*F\n+ 1 ColorPickerView.kt\ncom/oplus/gallery/videoeditorpage/widget/colorpicker/ColorPickerView\n*L\n151#1:186\n151#1:187,4\n161#1:191\n161#1:192,4\n*E\n"})
/* loaded from: classes11.dex */
public final class ColorPickerView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public final ColorPickerAdapter f15913a;
    public Function2<? super Integer, Object, Unit> b;
    public int c;
    public int d;
    public int e;

    /* compiled from: ColorPickerView.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function2<Integer, uk4, Unit> {
        final /* synthetic */ ColorPickerView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ColorPickerView colorPickerView) {
            super(2);
            this.this$0 = colorPickerView;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, uk4 uk4) {
            invoke(num.intValue(), uk4);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, uk4 uk4) {
            Intrinsics.checkNotNullParameter(uk4, MapController.ITEM_LAYER_TAG);
            Function2<Integer, Object, Unit> onColorSelectedListener = this.this$0.getOnColorSelectedListener();
            if (onColorSelectedListener != null) {
                onColorSelectedListener.invoke(Integer.valueOf(uk4.f10842a), uk4.c);
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPickerView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "items");
        ColorPickerAdapter colorPickerAdapter = this.f15913a;
        colorPickerAdapter.getClass();
        Intrinsics.checkNotNullParameter(list, "newItems");
        List<uk4> list2 = colorPickerAdapter.b;
        list2.clear();
        list2.addAll(list);
        if (!colorPickerAdapter.z(i)) {
            i = -1;
        }
        colorPickerAdapter.c = i;
        colorPickerAdapter.notifyDataSetChanged();
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function2<? super java.lang.Integer, java.lang.Object, kotlin.Unit>, kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.Object, kotlin.Unit> */
    public final Function2<Integer, Object, Unit> getOnColorSelectedListener() {
        return this.b;
    }

    public final Integer getSelectedColor() {
        uk4 uk4;
        ColorPickerAdapter colorPickerAdapter = this.f15913a;
        if (colorPickerAdapter.z(colorPickerAdapter.c)) {
            uk4 = colorPickerAdapter.b.get(colorPickerAdapter.c);
        } else {
            uk4 = null;
        }
        if (uk4 != null) {
            return Integer.valueOf(uk4.f10842a);
        }
        return null;
    }

    public final Object getSelectedTag() {
        uk4 uk4;
        ColorPickerAdapter colorPickerAdapter = this.f15913a;
        if (colorPickerAdapter.z(colorPickerAdapter.c)) {
            uk4 = colorPickerAdapter.b.get(colorPickerAdapter.c);
        } else {
            uk4 = null;
        }
        if (uk4 != null) {
            return uk4.c;
        }
        return null;
    }

    public final void setOnColorSelectedListener(Function2<? super Integer, Object, Unit> function2) {
        this.b = function2;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ColorPickerView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.videoeditor_color_picker_view, (ViewGroup) this, true);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ColorPickerView);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.c = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ColorPickerView_itemSpacing, getResources().getDimensionPixelSize(R$dimen.color_picker_item_spacing));
        this.d = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ColorPickerView_contentPaddingHorizontal, 0);
        this.e = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ColorPickerView_contentPaddingVertical, 0);
        int color = obtainStyledAttributes.getColor(R$styleable.ColorPickerView_borderColor, ContextCompat.getColor(getContext(), R$color.color_picker_border));
        int color2 = obtainStyledAttributes.getColor(R$styleable.ColorPickerView_selectedBorderColor, ContextCompat.getColor(getContext(), R$color.color_picker_selected_border));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ColorPickerView_borderWidth, getResources().getDimensionPixelSize(R$dimen.color_picker_border_width));
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ColorPickerView_selectedBorderWidth, getResources().getDimensionPixelSize(R$dimen.color_picker_selected_border_width));
        int dimensionPixelSize3 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ColorPickerView_borderRadius, getResources().getDimensionPixelSize(R$dimen.color_picker_border_radius));
        obtainStyledAttributes.getInt(R$styleable.ColorPickerView_initialSelection, 0);
        ColorPickerItemView.h = color;
        ColorPickerItemView.i = color2;
        ColorPickerItemView.j = dimensionPixelSize;
        ColorPickerItemView.k = dimensionPixelSize2;
        ColorPickerItemView.l = dimensionPixelSize3;
        obtainStyledAttributes.recycle();
        View findViewById = findViewById(R$id.color_picker_recycler_view);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        EditorLinearListView editorLinearListView = (EditorLinearListView) findViewById;
        editorLinearListView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        int i2 = this.c;
        int i3 = this.d;
        int i4 = this.e;
        editorLinearListView.addItemDecoration(new SpacingItemDecoration(i2, i3, i4, i3, i4, true));
        ColorPickerAdapter colorPickerAdapter = new ColorPickerAdapter(context);
        this.f15913a = colorPickerAdapter;
        colorPickerAdapter.d = new a(this);
        editorLinearListView.setAdapter(colorPickerAdapter);
    }
}
