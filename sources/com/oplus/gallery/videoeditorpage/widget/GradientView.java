package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.rgj;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$styleable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class GradientView extends View {

    /* renamed from: a  reason: collision with root package name */
    public final int f15883a;
    public final int b;
    public int c;
    public LinearGradient d;
    public final Paint e;

    public GradientView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawRect(0.0f, 0.0f, (float) getWidth(), (float) getHeight(), this.e);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        Context context = getContext();
        Lazy lazy = rgj.f9475a;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getResources().getConfiguration().getLayoutDirection() == 1) {
            z = true;
        } else {
            z = false;
        }
        int i3 = this.b;
        int i4 = this.f15883a;
        if (z && this.c == 1) {
            this.d = new LinearGradient((float) getMeasuredWidth(), 0.0f, 0.0f, 0.0f, new int[]{i4, i3}, (float[]) null, Shader.TileMode.CLAMP);
        } else if (!z || this.c != 2) {
            int i5 = this.c;
            if (i5 == 1) {
                this.d = new LinearGradient(0.0f, 0.0f, (float) getMeasuredWidth(), 0.0f, new int[]{i4, i3}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i5 == 2) {
                this.d = new LinearGradient((float) getMeasuredWidth(), 0.0f, 0.0f, 0.0f, new int[]{i4, i3}, (float[]) null, Shader.TileMode.CLAMP);
            }
        } else {
            this.d = new LinearGradient(0.0f, 0.0f, (float) getMeasuredWidth(), 0.0f, new int[]{i4, i3}, (float[]) null, Shader.TileMode.CLAMP);
        }
        LinearGradient linearGradient = this.d;
        if (linearGradient != null) {
            this.e.setShader(linearGradient);
        }
    }

    public void setLocation(int i) {
        this.c = i;
    }

    public GradientView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GradientView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = 1;
        this.e = new Paint();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.GradientView, i, 0);
        try {
            this.f15883a = obtainStyledAttributes.getInt(R$styleable.GradientView_startColor, getResources().getColor(R$color.editor_background_start));
            this.b = obtainStyledAttributes.getInt(R$styleable.GradientView_endColor, getResources().getColor(R$color.editor_background_end));
            this.c = obtainStyledAttributes.getInt(R$styleable.GradientView_location, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
