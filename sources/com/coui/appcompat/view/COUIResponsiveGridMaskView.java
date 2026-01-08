package com.coui.appcompat.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ViewUtils;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.ci5;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.u61;
import com.support.responsiveui.R$color;

/* loaded from: classes5.dex */
public class COUIResponsiveGridMaskView extends View {
    private static final boolean DEBUG = true;
    private static final String TAG = "COUIResponsiveGridMaskView";
    private int[] mColumnWidth;
    private Context mContext;
    private ResponsiveUIModel mResponsiveUIModel;
    private int mColumnCount = 0;
    private int mGutter = 0;
    private int mMargin = 0;
    private MarginType mMarginType = MarginType.MARGIN_SMALL;
    private final Rect mMarginRect = new Rect();
    private final Rect mColumnRect = new Rect();
    private final Paint mMarginPaint = new Paint();
    private final Paint mColumnPaint = new Paint();

    public COUIResponsiveGridMaskView(Context context) {
        super(context);
        init(context);
    }

    private void init(Context context) {
        this.mContext = context;
        this.mResponsiveUIModel = new ResponsiveUIModel(context, 0, 0);
        requestLatestGridParams();
        this.mMarginPaint.setColor(COUIContextUtil.getColor(context, R$color.responsive_ui_column_hint_margin));
        this.mColumnPaint.setColor(COUIContextUtil.getColor(context, R$color.responsive_ui_column_hint_column));
    }

    private void requestLatestGridParams() {
        this.mResponsiveUIModel.chooseMargin(this.mMarginType);
        this.mColumnCount = this.mResponsiveUIModel.columnCount();
        this.mColumnWidth = this.mResponsiveUIModel.columnWidth();
        this.mGutter = this.mResponsiveUIModel.gutter();
        this.mMargin = this.mResponsiveUIModel.margin();
        int[] iArr = this.mColumnWidth;
        int i = 0;
        for (int i2 : iArr) {
            Log.d(TAG, "requestLatestGridParams: " + i2);
            i += i2;
        }
        StringBuilder sb = new StringBuilder("requestLatestGridParams: \ngetMeasureWidth() = ");
        sb.append(getMeasuredWidth());
        sb.append("\nmMargin = ");
        sb.append(this.mMargin);
        sb.append("\nmGutter = ");
        sb.append(this.mGutter);
        sb.append("\nmColumnWidth = ");
        dl2.b(this.mColumnWidth, sb, "\nmColumnCount = ");
        u61.b(sb, this.mColumnCount, "\nsum(columnWidth) = ", i, "\ntotal = (mMargin * 2) + (mColumnWidth * mColumnCount) + (mGutter * (mColumnCount - 1)) = ");
        sb.append(((this.mColumnCount - 1) * this.mGutter) + (this.mMargin * 2) + i);
        Log.d(TAG, sb.toString());
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.mContext = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        int i2;
        super.onDraw(canvas);
        if (ViewUtils.isLayoutRtl(this)) {
            int measuredWidth = getMeasuredWidth();
            Log.d(TAG, "onDraw: total" + getMeasuredWidth());
            this.mMarginRect.set(measuredWidth, 0, measuredWidth - ((int) (((float) this.mMargin) + 0.0f)), getHeight());
            canvas.drawRect(this.mMarginRect, this.mMarginPaint);
            Log.d(TAG, "onDraw: right margin:0.0 - " + (((float) this.mMargin) + 0.0f));
            float f = ((float) this.mMargin) + 0.0f;
            for (int i3 = 0; i3 < this.mColumnCount; i3++) {
                this.mColumnRect.set(measuredWidth - ((int) f), 0, measuredWidth - ((int) (((float) this.mColumnWidth[i3]) + f)), getHeight());
                canvas.drawRect(this.mColumnRect, this.mColumnPaint);
                Log.d(TAG, "onDraw: column:" + f + " - " + (((float) this.mColumnWidth[i3]) + f));
                if (i3 != this.mColumnCount - 1) {
                    Log.d(TAG, "onDraw: gap:" + (((float) this.mColumnWidth[i3]) + f) + " - " + (((float) this.mColumnWidth[i3]) + f + ((float) this.mGutter)));
                }
                int i4 = this.mColumnWidth[i3];
                if (i3 == this.mColumnCount - 1) {
                    i2 = 0;
                } else {
                    i2 = this.mGutter;
                }
                f += (float) (i4 + i2);
            }
            this.mMarginRect.set(measuredWidth - ((int) f), 0, measuredWidth - ((int) (((float) this.mMargin) + f)), getHeight());
            canvas.drawRect(this.mMarginRect, this.mMarginPaint);
            Log.d(TAG, "onDraw: left margin:" + f + " - " + (((float) this.mMargin) + f));
            return;
        }
        Log.d(TAG, "onDraw: total width: " + getMeasuredWidth());
        this.mMarginRect.set(0, 0, (int) (((float) this.mMargin) + 0.0f), getHeight());
        canvas.drawRect(this.mMarginRect, this.mMarginPaint);
        StringBuilder sb = new StringBuilder("onDraw: left margin: 0.0 - ");
        sb.append(((float) this.mMargin) + 0.0f);
        sb.append(" width: ");
        ci5.a(sb, this.mMargin, TAG);
        float f2 = ((float) this.mMargin) + 0.0f;
        for (int i5 = 0; i5 < this.mColumnCount; i5++) {
            this.mColumnRect.set((int) f2, 0, (int) (((float) this.mColumnWidth[i5]) + f2), getHeight());
            canvas.drawRect(this.mColumnRect, this.mColumnPaint);
            StringBuilder sb2 = new StringBuilder("onDraw: column ");
            sb2.append(i5);
            sb2.append(" :");
            sb2.append(f2);
            sb2.append(" - ");
            sb2.append(((float) this.mColumnWidth[i5]) + f2);
            sb2.append(" width: ");
            ci5.a(sb2, this.mColumnWidth[i5], TAG);
            if (i5 != this.mColumnCount - 1) {
                StringBuilder a2 = be8.a("onDraw: gap ", i5, " :");
                a2.append(((float) this.mColumnWidth[i5]) + f2);
                a2.append(" - ");
                a2.append(((float) this.mColumnWidth[i5]) + f2 + ((float) this.mGutter));
                a2.append(" width: ");
                ci5.a(a2, this.mGutter, TAG);
            }
            int i6 = this.mColumnWidth[i5];
            if (i5 == this.mColumnCount - 1) {
                i = 0;
            } else {
                i = this.mGutter;
            }
            f2 += (float) (i6 + i);
        }
        this.mMarginRect.set((int) f2, 0, (int) (((float) this.mMargin) + f2), getHeight());
        canvas.drawRect(this.mMarginRect, this.mMarginPaint);
        StringBuilder sb3 = new StringBuilder("onDraw: right margin:");
        sb3.append(f2);
        sb3.append(" - ");
        sb3.append(((float) this.mMargin) + f2);
        sb3.append(" width:");
        ci5.a(sb3, this.mMargin, TAG);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.mResponsiveUIModel.rebuild(getMeasuredWidth(), getMeasuredHeight());
        requestLatestGridParams();
    }

    public void setMarginType(MarginType marginType) {
        this.mMarginType = marginType;
    }

    public COUIResponsiveGridMaskView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public COUIResponsiveGridMaskView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    public COUIResponsiveGridMaskView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init(context);
    }
}
