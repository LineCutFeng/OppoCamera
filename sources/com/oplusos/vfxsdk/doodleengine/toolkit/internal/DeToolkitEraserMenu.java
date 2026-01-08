package com.oplusos.vfxsdk.doodleengine.toolkit.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.aiunit.vision.bs4;
import com.oplus.aiunit.vision.fal;
import com.oplus.aiunit.vision.g36;
import com.oplusos.vfxsdk.doodleengine.Paint;
import com.oplusos.vfxsdk.doodleengine.R$id;
import com.oplusos.vfxsdk.doodleengine.R$layout;
import com.oplusos.vfxsdk.doodleengine.R$string;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitEraserMenu;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DeToolkitEraserMenu.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\t\u001a\u00020\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002J)\u0010\f\u001a\u00020\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00070\u0002¨\u0006\u0015"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitEraserMenu;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lkotlin/Function1;", "Lcom/oplusos/vfxsdk/doodleengine/Paint$Stroke;", "Lkotlin/ParameterName;", "name", "stroke", "", "block", "setOnStrokeChangeListener", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/EraserType;", "type", "setOnEraserChangeListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "paint_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDeToolkitEraserMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeToolkitEraserMenu.kt\ncom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitEraserMenu\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,178:1\n215#2,2:179\n215#2,2:181\n215#2,2:183\n*S KotlinDebug\n*F\n+ 1 DeToolkitEraserMenu.kt\ncom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitEraserMenu\n*L\n47#1:179,2\n110#1:181,2\n133#1:183,2\n*E\n"})
/* loaded from: classes4.dex */
public final class DeToolkitEraserMenu extends ConstraintLayout {
    public static final /* synthetic */ int l = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Map<Paint.Stroke, DeToolkitCheckedImageView> f16279a;
    public DeToolkitCheckedImageView b;
    public final ConstraintLayout c;
    public final DeToolkitCheckedTextView d;
    public final DeToolkitCheckedTextView e;
    public final DeToolkitCheckedTextView f;
    public DeToolkitCheckedTextView g;
    public boolean h;
    public final View i;
    public Function1<? super Paint.Stroke, Unit> j;
    public Function1<? super EraserType, Unit> k;

    /* compiled from: DeToolkitEraserMenu.kt */
    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f16280a;

        static {
            int[] iArr = new int[Paint.EraserType.values().length];
            try {
                iArr[Paint.EraserType.LINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Paint.EraserType.POINT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f16280a = iArr;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitEraserMenu(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0019 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x001a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(android.view.View r5) {
        /*
            r4 = this;
            com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitCheckedTextView r0 = r4.g
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0016
            int r0 = r0.hashCode()
            if (r5 == 0) goto L_0x0011
            int r3 = r5.hashCode()
            goto L_0x0012
        L_0x0011:
            r3 = r2
        L_0x0012:
            if (r0 != r3) goto L_0x0016
            r0 = r1
            goto L_0x0017
        L_0x0016:
            r0 = r2
        L_0x0017:
            if (r0 == 0) goto L_0x001a
            return
        L_0x001a:
            com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitCheckedTextView r0 = r4.g
            if (r0 != 0) goto L_0x001f
            goto L_0x0022
        L_0x001f:
            r0.setChecked(r2)
        L_0x0022:
            r0 = 0
            if (r5 == 0) goto L_0x002e
            int r2 = r5.hashCode()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L_0x002f
        L_0x002e:
            r2 = r0
        L_0x002f:
            com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitCheckedTextView r3 = r4.f
            if (r3 == 0) goto L_0x003b
            int r0 = r3.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L_0x003b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L_0x004b
            com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitCheckedTextView r5 = (com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitCheckedTextView) r5
            r4.g = r5
            if (r5 != 0) goto L_0x0048
            goto L_0x004b
        L_0x0048:
            r5.setChecked(r1)
        L_0x004b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitEraserMenu.a(android.view.View):void");
    }

    public final void b(View view) {
        int i;
        int i2;
        DeToolkitCheckedImageView deToolkitCheckedImageView = this.b;
        if (deToolkitCheckedImageView != null) {
            i = deToolkitCheckedImageView.hashCode();
        } else {
            i = 0;
        }
        if (view != null) {
            i2 = view.hashCode();
        } else {
            i2 = 0;
        }
        if (i != i2) {
            DeToolkitCheckedImageView deToolkitCheckedImageView2 = this.b;
            if (deToolkitCheckedImageView2 != null) {
                deToolkitCheckedImageView2.setChecked(false);
            }
            DeToolkitCheckedImageView deToolkitCheckedImageView3 = (DeToolkitCheckedImageView) view;
            this.b = deToolkitCheckedImageView3;
            if (deToolkitCheckedImageView3 != null) {
                deToolkitCheckedImageView3.setChecked(true);
            }
        }
    }

    public final void c(EraserType eraserType) {
        Boolean bool;
        Boolean bool2;
        StringBuilder sb = new StringBuilder("click type: ");
        sb.append(eraserType);
        sb.append(", ");
        Boolean bool3 = null;
        DeToolkitCheckedTextView deToolkitCheckedTextView = this.d;
        if (deToolkitCheckedTextView != null) {
            bool = Boolean.valueOf(deToolkitCheckedTextView.isSelected());
        } else {
            bool = null;
        }
        sb.append(bool);
        sb.append(",  ");
        DeToolkitCheckedTextView deToolkitCheckedTextView2 = this.e;
        if (deToolkitCheckedTextView2 != null) {
            bool2 = Boolean.valueOf(deToolkitCheckedTextView2.isSelected());
        } else {
            bool2 = null;
        }
        sb.append(bool2);
        sb.append(",  ");
        DeToolkitCheckedTextView deToolkitCheckedTextView3 = this.f;
        if (deToolkitCheckedTextView3 != null) {
            bool3 = Boolean.valueOf(deToolkitCheckedTextView3.isSelected());
        }
        sb.append(bool3);
        Log.d("PAINT:DeToolkitStrokeSeeker", sb.toString());
        boolean areEqual = Intrinsics.areEqual(this.g, deToolkitCheckedTextView2);
        ConstraintLayout constraintLayout = this.c;
        View view = this.i;
        if (areEqual) {
            view.setVisibility(8);
            constraintLayout.setVisibility(8);
        } else {
            view.setVisibility(0);
            constraintLayout.setVisibility(0);
        }
        Function1<? super EraserType, Unit> function1 = this.k;
        if (function1 != null) {
            function1.invoke(eraserType);
        }
    }

    public final void setOnEraserChangeListener(Function1<? super EraserType, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        this.k = function1;
    }

    public final void setOnStrokeChangeListener(Function1<? super Paint.Stroke, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        this.j = function1;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitEraserMenu(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ DeToolkitEraserMenu(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitEraserMenu(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.de_toolkit_eraser_seeker, (ViewGroup) this, true);
        Log.d("PAINT:DeToolkitStrokeSeeker", "seeker init");
        View findViewById = findViewById(R$id.de_toolkit_eraser_strokes);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.de_toolkit_eraser_strokes)");
        this.c = (ConstraintLayout) findViewById;
        Map<Paint.Stroke, DeToolkitCheckedImageView> mapOf = MapsKt.mapOf(TuplesKt.to(Paint.Stroke.TYPE1, findViewById(R$id.de_toolkit_stroke_1)), TuplesKt.to(Paint.Stroke.TYPE2, findViewById(R$id.de_toolkit_stroke_2)), TuplesKt.to(Paint.Stroke.TYPE3, findViewById(R$id.de_toolkit_stroke_3)), TuplesKt.to(Paint.Stroke.TYPE4, findViewById(R$id.de_toolkit_stroke_4)), TuplesKt.to(Paint.Stroke.TYPE5, findViewById(R$id.de_toolkit_stroke_5)));
        this.f16279a = mapOf;
        for (Map.Entry<Paint.Stroke, DeToolkitCheckedImageView> entry : mapOf.entrySet()) {
            DeToolkitCheckedImageView value = entry.getValue();
            value.setChecked(false);
            value.setContentDescription(context.getString(R$string.de_toolkit_switch_erase_size));
            value.setOnClickListener(new View.OnClickListener(entry.getKey()) { // from class: com.oplus.aiunit.vision.v75
                public final /* synthetic */ Paint.Stroke b;

                {
                    this.b = r2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = DeToolkitEraserMenu.l;
                    DeToolkitEraserMenu deToolkitEraserMenu = DeToolkitEraserMenu.this;
                    Intrinsics.checkNotNullParameter(deToolkitEraserMenu, "this$0");
                    Paint.Stroke stroke = this.b;
                    Intrinsics.checkNotNullParameter(stroke, "$stroke");
                    deToolkitEraserMenu.b(view);
                    Function1<? super Paint.Stroke, Unit> function1 = deToolkitEraserMenu.j;
                    if (function1 != null) {
                        function1.invoke(stroke);
                    }
                }
            });
        }
        View findViewById2 = findViewById(R$id.de_toolkit_divider);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(R.id.de_toolkit_divider)");
        this.i = findViewById2;
        View findViewById3 = findViewById(R$id.de_toolkit_eraser_item);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(R.id.de_toolkit_eraser_item)");
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById3;
        DeToolkitCheckedTextView deToolkitCheckedTextView = (DeToolkitCheckedTextView) findViewById(R$id.de_toolkit_eraser_point);
        this.d = deToolkitCheckedTextView;
        DeToolkitCheckedTextView deToolkitCheckedTextView2 = (DeToolkitCheckedTextView) findViewById(R$id.de_toolkit_eraser_line);
        this.e = deToolkitCheckedTextView2;
        DeToolkitCheckedTextView deToolkitCheckedTextView3 = (DeToolkitCheckedTextView) findViewById(R$id.de_toolkit_eraser_all);
        this.f = deToolkitCheckedTextView3;
        StringBuilder sb = new StringBuilder("isSelected: ");
        Boolean bool = null;
        sb.append(deToolkitCheckedTextView != null ? Boolean.valueOf(deToolkitCheckedTextView.isSelected()) : null);
        sb.append(",  ");
        sb.append(deToolkitCheckedTextView2 != null ? Boolean.valueOf(deToolkitCheckedTextView2.isSelected()) : null);
        sb.append(",  ");
        sb.append(deToolkitCheckedTextView3 != null ? Boolean.valueOf(deToolkitCheckedTextView3.isSelected()) : bool);
        Log.d("PAINT:DeToolkitStrokeSeeker", sb.toString());
        if (deToolkitCheckedTextView != null) {
            deToolkitCheckedTextView.setOnClickListener(new g36(this, 4));
        }
        if (deToolkitCheckedTextView2 != null) {
            deToolkitCheckedTextView2.setOnClickListener(new fal(this, 2));
        }
        if (deToolkitCheckedTextView3 != null) {
            deToolkitCheckedTextView3.setOnClickListener(new bs4(this, 3));
        }
    }
}
