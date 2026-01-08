package com.oplusos.vfxsdk.doodleengine.toolkit.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplusos.vfxsdk.doodleengine.R$id;
import com.oplusos.vfxsdk.doodleengine.R$layout;
import com.oplusos.vfxsdk.doodleengine.R$string;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitGeometryMenu;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DeToolkitsetGeometryMenu.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\t\u001a\u00020\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002J)\u0010\u000b\u001a\u00020\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00070\u0002¨\u0006\u0013"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitGeometryMenu;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "type", "", "block", "setOnGeometryChangeListener", "size", "setOnSizeChangeListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "paint_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDeToolkitsetGeometryMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeToolkitsetGeometryMenu.kt\ncom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitGeometryMenu\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,119:1\n215#2,2:120\n215#2,2:122\n215#2,2:124\n*S KotlinDebug\n*F\n+ 1 DeToolkitsetGeometryMenu.kt\ncom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitGeometryMenu\n*L\n33#1:120,2\n106#1:122,2\n114#1:124,2\n*E\n"})
/* loaded from: classes4.dex */
public final class DeToolkitGeometryMenu extends ConstraintLayout {
    public static final /* synthetic */ int g = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Map<Integer, DeToolkitCheckedImageView> f16283a;
    public DeToolkitCheckedImageView b;
    public final COUISeekBar c;
    public boolean d;
    public Function1<? super Integer, Unit> e;
    public Function1<? super Integer, Unit> f;

    /* compiled from: DeToolkitsetGeometryMenu.kt */
    /* loaded from: classes4.dex */
    public static final class a implements COUISeekBar.OnSeekBarChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ DeToolkitGeometryMenu f16284a;

        public a(DeToolkitGeometryMenu deToolkitGeometryMenu) {
            this.f16284a = deToolkitGeometryMenu;
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
            Function1<? super Integer, Unit> function1;
            if (i == 0) {
                i = 1;
            }
            DeToolkitGeometryMenu deToolkitGeometryMenu = this.f16284a;
            if (deToolkitGeometryMenu.d && (function1 = deToolkitGeometryMenu.f) != null) {
                function1.invoke(Integer.valueOf(i + 100));
            }
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
            this.f16284a.d = true;
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
            DeToolkitGeometryMenu deToolkitGeometryMenu = this.f16284a;
            Function1<? super Integer, Unit> function1 = deToolkitGeometryMenu.f;
            if (function1 != null) {
                function1.invoke(0);
            }
            deToolkitGeometryMenu.d = false;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitGeometryMenu(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(View view) {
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

    public final void setOnGeometryChangeListener(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        this.e = function1;
    }

    public final void setOnSizeChangeListener(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        this.f = function1;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitGeometryMenu(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ DeToolkitGeometryMenu(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DeToolkitGeometryMenu(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.de_toolkit_geometry_stroke_seeker, (ViewGroup) this, true);
        Map<Integer, DeToolkitCheckedImageView> mapOf = MapsKt.mapOf(TuplesKt.to(0, findViewById(R$id.de_toolkit_geometry_stroke_0)), TuplesKt.to(1, findViewById(R$id.de_toolkit_geometry_stroke_1)), TuplesKt.to(2, findViewById(R$id.de_toolkit_geometry_stroke_2)), TuplesKt.to(3, findViewById(R$id.de_toolkit_geometry_stroke_3)));
        this.f16283a = mapOf;
        for (Map.Entry<Integer, DeToolkitCheckedImageView> entry : mapOf.entrySet()) {
            int intValue = entry.getKey().intValue();
            DeToolkitCheckedImageView value = entry.getValue();
            value.setChecked(false);
            value.setOnClickListener(new View.OnClickListener(intValue) { // from class: com.oplus.aiunit.vision.x75
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = DeToolkitGeometryMenu.g;
                    DeToolkitGeometryMenu deToolkitGeometryMenu = DeToolkitGeometryMenu.this;
                    Intrinsics.checkNotNullParameter(deToolkitGeometryMenu, "this$0");
                    deToolkitGeometryMenu.a(view);
                    Function1<? super Integer, Unit> function1 = deToolkitGeometryMenu.e;
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(this.b));
                    }
                }
            });
        }
        DeToolkitCheckedImageView deToolkitCheckedImageView = this.f16283a.get(0);
        if (deToolkitCheckedImageView != null) {
            deToolkitCheckedImageView.setContentDescription(getContext().getString(R$string.de_toolkit_geometry_line));
        }
        DeToolkitCheckedImageView deToolkitCheckedImageView2 = this.f16283a.get(1);
        if (deToolkitCheckedImageView2 != null) {
            deToolkitCheckedImageView2.setContentDescription(getContext().getString(R$string.de_toolkit_geometry_rectangle));
        }
        DeToolkitCheckedImageView deToolkitCheckedImageView3 = this.f16283a.get(2);
        if (deToolkitCheckedImageView3 != null) {
            deToolkitCheckedImageView3.setContentDescription(getContext().getString(R$string.de_toolkit_geometry_circle));
        }
        DeToolkitCheckedImageView deToolkitCheckedImageView4 = this.f16283a.get(3);
        if (deToolkitCheckedImageView4 != null) {
            deToolkitCheckedImageView4.setContentDescription(getContext().getString(R$string.de_toolkit_geometry_arrow));
        }
        View findViewById = findViewById(R$id.de_toolkit_seekbar);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.de_toolkit_seekbar)");
        COUISeekBar cOUISeekBar = (COUISeekBar) findViewById;
        this.c = cOUISeekBar;
        cOUISeekBar.setMax(100);
        cOUISeekBar.setOnSeekBarChangeListener(new a(this));
    }
}
