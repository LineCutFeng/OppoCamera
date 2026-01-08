package com.oplus.gallery.photoeditor.common.drawable;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.hqk;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.r43;
import com.oplus.aiunit.vision.wk4;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$BoldStateEntry;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$ColorEntry;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.photoeditor.common.drawable.OperationStep;
import java.util.Locale;

/* compiled from: TextDrawable.java */
/* loaded from: classes10.dex */
public class d extends c implements hqk.a {
    public static final boolean e0 = bi8.f2380a;
    public final int A;
    public float D;
    public a E;
    public String F;
    public int G;
    public int H;
    public int O;
    public int P;
    public Paint Q;
    public final int R;
    public String S;
    public int T;
    public int U;
    public hqk V;
    public e W;
    public StaticLayout X;
    public float Y;
    public StaticLayout Z;
    public TextPaint a0;
    public ColorSizeEntry$ColorEntry c0;
    public final int z;
    public final PointF C = new PointF(-1.0f, -1.0f);
    public ColorSizeEntry$BoldStateEntry b0 = ColorSizeEntry$BoldStateEntry.NORMAL;
    public Boolean d0 = Boolean.TRUE;
    public final int B = ogj.c / 2;

    /* compiled from: TextDrawable.java */
    /* loaded from: classes10.dex */
    public interface a {
        void b(e eVar);

        void h();

        void l(e eVar);

        void q(e eVar);
    }

    public d(Context context, ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry, ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry2, EditableDrawable.DrawableType drawableType, Matrix matrix, String str) {
        super(context, colorSizeEntry$ColorEntry, new wk4(), matrix, drawableType);
        this.S = "";
        this.S = str;
        this.z = context.getResources().getDimensionPixelSize(R$dimen.picture3d_text_drawable_min_width);
        this.A = context.getResources().getDimensionPixelSize(R$dimen.picture3d_text_drawable_min_height);
        this.R = context.getColor(R$color.picture3d_text_shadow_color);
        this.c0 = colorSizeEntry$ColorEntry2;
    }

    public static int E(e eVar) {
        if (e0) {
            kg8.e("TextDrawable", "getDrawableHeight, opStep = " + eVar, null);
        }
        if (eVar != null) {
            return (int) (eVar.f().y - eVar.k().y);
        }
        kg8.K("TextDrawable", "getDrawableHeight, opStep is null", null);
        return 0;
    }

    public static int F(e eVar) {
        if (e0) {
            kg8.e("TextDrawable", "getDrawableWidth, opStep = " + eVar, null);
        }
        if (eVar != null) {
            return (int) (eVar.f().x - eVar.k().x);
        }
        kg8.K("TextDrawable", "getDrawableWidth, opStep is null", null);
        return 0;
    }

    public static StaticLayout N(CharSequence charSequence, TextPaint textPaint, int i) {
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i).setAlignment(Layout.Alignment.ALIGN_CENTER).setLineSpacing(0.0f, 1.0f).setIncludePad(false).build();
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.c, com.oplus.gallery.photoeditor.common.drawable.EditableDrawable
    public final void B(OperationStep.OperateType operateType, Path path, PointF pointF, PointF pointF2) {
        super.B(operateType, path, pointF, pointF2);
        if (operateType == OperationStep.OperateType.STRETCH) {
            P(pointF, pointF2);
        }
    }

    public int C(int i, Rect rect) {
        return (i * 2) + rect.height();
    }

    public int D(int i) {
        return (i * 2) + ((int) Math.ceil((double) Layout.getDesiredWidth(G(), (TextPaint) this.f)));
    }

    public final String G() {
        if (TextUtils.isEmpty(this.S)) {
            return this.F;
        }
        return this.S;
    }

    public String H(Context context) {
        return context.getString(R$string.picture3d_editor_text_doodle_text_drawable_hint_text);
    }

    public InputFilter I() {
        return null;
    }

    public boolean J() {
        return !(this instanceof r43);
    }

    public int K(Context context) {
        return context.getResources().getDimensionPixelOffset(R$dimen.picture3d_doodle_text_drawable_padding);
    }

    public int L(Context context) {
        return context.getResources().getDimensionPixelSize(R$dimen.picture3d_text_drawable_default_text_size);
    }

    public void M() {
        Context context = this.f14681a;
        this.F = H(context);
        this.D = (float) L(context);
        this.d0 = Boolean.valueOf(J());
        Paint paint = this.f;
        paint.setTextSize(this.D);
        Rect rect = new Rect();
        paint.getTextBounds(G(), 0, G().length(), rect);
        paint.setShadowLayer(2.0f, 0.0f, 0.0f, this.R);
        int K = K(context);
        this.G = D(K);
        this.H = C(K, rect);
        StaticLayout N = N(G(), (TextPaint) paint, this.G);
        this.X = N;
        this.O = this.G - N.getWidth();
        this.P = this.H - this.X.getHeight();
        TextPaint textPaint = new TextPaint();
        this.a0 = textPaint;
        textPaint.setTextSize(this.D);
        this.a0.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.Q = paint2;
        paint2.setColor(this.c0.getColor());
        this.Q.setAntiAlias(true);
        O(G());
        e eVar = (e) r();
        eVar.u = this.S;
        eVar.L(this.D);
        this.W = eVar;
    }

    public final void O(String str) {
        int i;
        int i2;
        if (!TextUtils.isEmpty(str)) {
            if (this.a0 == null) {
                TextPaint textPaint = new TextPaint();
                this.a0 = textPaint;
                textPaint.setAntiAlias(true);
            }
            this.a0.setTextSize(254.0f);
            int ceil = (int) Math.ceil((double) Layout.getDesiredWidth(str, this.a0));
            StaticLayout N = N(G(), this.a0, 1);
            int height = N.getHeight();
            e eVar = this.W;
            if (eVar != null) {
                i2 = F(eVar);
                i = E(this.W);
            } else {
                i2 = 0;
                i = 0;
            }
            this.T = Math.max(i2, ceil);
            this.U = Math.max(i, height);
            if (e0) {
                kg8.e("TextDrawable", String.format(Locale.ENGLISH, "updateDrawableMaxLimit, text = %s, mMaxDrawableWidth = %d, mMaxDrawableHeight = %d, lineCount = %d", str, Integer.valueOf(this.T), Integer.valueOf(this.U), Integer.valueOf(N.getLineCount())), null);
            }
            this.a0.setTextSize(this.D);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:58:0x01bc, code lost:
        if (((float) r12) >= r1) goto L_0x0258;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x01c1, code lost:
        if (((float) r13) > r5) goto L_0x0258;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x01c3, code lost:
        r4 = r25.D + 1.0f;
        r25.D = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x01cc, code lost:
        if (r4 <= r7) goto L_0x01d2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x01ce, code lost:
        r25.D = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x01d2, code lost:
        r25.a0.setTextSize(r4);
        r4 = N(G(), r25.a0, r14);
        r25.Z = r4;
        r12 = r4.getHeight();
        r13 = (int) java.lang.Math.max((float) r25.Z.getWidth(), r25.Z.getLineWidth(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x01fa, code lost:
        if (r10 == false) goto L_0x0225;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x01fc, code lost:
        com.oplus.aiunit.vision.kg8.e("TextDrawable", java.lang.String.format(java.util.Locale.ENGLISH, "updateStaticLayoutWithStretch, after ++ size, mCalculatedTextSize =  %f, lineCount = %d, textWidth = %d, textHeight = %d", java.lang.Float.valueOf(r25.D), java.lang.Integer.valueOf(r25.X.getLineCount()), java.lang.Integer.valueOf(r13), java.lang.Integer.valueOf(r12)), null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0225, code lost:
        r7 = 254.0f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x022a  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0240  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void P(android.graphics.PointF r26, android.graphics.PointF r27) {
        /*
        // Method dump skipped, instructions count: 747
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.common.drawable.d.P(android.graphics.PointF, android.graphics.PointF):void");
    }

    @Override // com.oplus.aiunit.vision.hqk.a
    public void a(String str) {
        String str2;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        OperationStep r = r();
        if (r != null) {
            this.S = str2;
            if (this.W == null) {
                this.W = new e(r.b, OperationStep.OperateType.TEXT_CHANGE);
            }
            O(G());
            e eVar = this.W;
            a aVar = this.E;
            if (aVar != null) {
                aVar.b(eVar);
            }
            String G = G();
            e eVar2 = this.W;
            if (eVar2 != null) {
                int F = F(eVar2);
                int E = E(this.W);
                StaticLayout staticLayout = this.X;
                Paint paint = this.f;
                if (staticLayout == null) {
                    paint.setTextSize(this.D);
                    this.X = N(G, (TextPaint) paint, F);
                }
                int lineCount = this.X.getLineCount();
                TextPaint textPaint = (TextPaint) paint;
                int i = this.B;
                StaticLayout N = N(G, textPaint, i);
                this.Z = N;
                N.getLineCount();
                int i2 = (int) ((i() * 2.0f) + Layout.getDesiredWidth(G, textPaint));
                boolean z = e0;
                if (z) {
                    kg8.e("TextDrawable", String.format(Locale.ENGLISH, "autoBreakLinesByTextChange, autoChangeMaxWidth = %d, drawableWidth = %d, drawingTextLine = %d, desiredWidth = %d, fontSize = %f", Integer.valueOf(i), Integer.valueOf(F), Integer.valueOf(lineCount), Integer.valueOf(i2), Float.valueOf(paint.getTextSize())), null);
                }
                if (lineCount > 1) {
                    StaticLayout N2 = N(G, textPaint, F);
                    this.Z = N2;
                    float height = (float) (N2.getHeight() - E);
                    if (z) {
                        kg8.e("TextDrawable", "autoBreakLinesByTextChange, yOffset = " + height, null);
                    }
                    if (height != 0.0f) {
                        PointF pointF = new PointF();
                        pointF.set(this.W.f().x, this.W.f().y + height);
                        e eVar3 = this.W;
                        eVar3.H(OperationStep.OperateType.TEXT_CHANGE, pointF, eVar3.f(), false);
                    }
                    this.X = N(G, textPaint, F);
                } else if (i2 <= F) {
                    this.X = N(G, textPaint, F);
                } else if (i2 <= i) {
                    PointF pointF2 = new PointF();
                    pointF2.set((this.W.f().x + ((float) i2)) - ((float) F), this.W.f().y);
                    e eVar4 = this.W;
                    eVar4.H(OperationStep.OperateType.TEXT_CHANGE, pointF2, eVar4.f(), false);
                    this.X = N(G, textPaint, i2);
                } else {
                    PointF pointF3 = new PointF();
                    if (F > i) {
                        i = F;
                    }
                    float f = (float) (i - F);
                    StaticLayout N3 = N(G, textPaint, i);
                    this.Z = N3;
                    float height2 = (float) (N3.getHeight() - E);
                    if (!(f == 0.0f && height2 == 0.0f)) {
                        pointF3.set(this.W.f().x + f, this.W.f().y + height2);
                        e eVar5 = this.W;
                        eVar5.H(OperationStep.OperateType.TEXT_CHANGE, pointF3, eVar5.f(), false);
                    }
                    this.X = N(G, textPaint, i);
                }
            }
            a aVar2 = this.E;
            if (aVar2 != null) {
                aVar2.h();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.hqk.a
    public void e(String str) {
        boolean z;
        if (str == null) {
            str = "";
        }
        this.S = str;
        e eVar = this.W;
        if (eVar != null) {
            eVar.L(this.D);
            String str2 = this.S;
            boolean z2 = false;
            if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str2.trim())) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                String str3 = this.W.u;
                if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str3.trim())) {
                    z2 = true;
                }
                if (z2) {
                    e eVar2 = this.W;
                    eVar2.f14682a = OperationStep.OperateType.DELETE;
                    a aVar = this.E;
                    if (aVar != null) {
                        aVar.l(eVar2);
                        return;
                    }
                    return;
                }
                this.W.f14682a = OperationStep.OperateType.FORCE_DELETE;
            } else {
                this.W.u = str;
            }
            e eVar3 = this.W;
            a aVar2 = this.E;
            if (aVar2 != null) {
                aVar2.q(eVar3);
            }
        }
        this.n = true;
        this.W = null;
        this.X = null;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable
    public final void g(Canvas canvas, OperationStep operationStep) {
        if (operationStep instanceof e) {
            e eVar = (e) operationStep;
            canvas.save();
            canvas.concat(eVar.d());
            float f = operationStep.k().x;
            StaticLayout staticLayout = this.X;
            Paint paint = this.f;
            if (staticLayout == null || f != this.Y) {
                paint.setTextSize(this.D);
                this.X = N(G(), (TextPaint) paint, Math.round(operationStep.f().x - operationStep.k().x));
                P(operationStep.k(), operationStep.f());
                this.Y = f;
            }
            RectF rectF = new RectF();
            if (operationStep.h().isRect(rectF) && this.Q.getColor() != 0) {
                float l = l();
                canvas.drawRoundRect(rectF, l, l, this.Q);
            }
            canvas.translate(eVar.k().x + ((float) ((F(eVar) - this.X.getWidth()) / 2)), eVar.k().y + ((float) ((E(eVar) - this.X.getHeight()) / 2)));
            if (e0) {
                kg8.e("TextDrawable", String.format(Locale.ENGLISH, "drawPath, staticLayoutText = %s, mText = %s, staticTextSize = %f, textSize = %f, lineCount = %d, textWidth = %d, textHeight = %d, drawableWidth = %f, drawableHeight = %f", this.X.getText(), this.S, Float.valueOf(this.X.getPaint().getTextSize()), Float.valueOf(paint.getTextSize()), Integer.valueOf(this.X.getLineCount()), Integer.valueOf(this.X.getWidth()), Integer.valueOf(this.X.getHeight()), Float.valueOf(operationStep.f().x - operationStep.k().x), Float.valueOf(operationStep.f().y - operationStep.k().y)), null);
            }
            this.X.draw(canvas);
            canvas.restore();
        }
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable
    public final ColorSizeEntry$ColorEntry h() {
        return this.c0;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable
    public final void q() {
        e eVar;
        if (this.X != null && (eVar = (e) r()) != null) {
            float width = eVar.e().width() * eVar.v;
            this.D = width;
            Paint paint = this.f;
            paint.setTextSize(width);
            this.S = eVar.u;
            this.X = N(G(), (TextPaint) paint, F(eVar));
        }
    }

    public final String toString() {
        return "TextDrawable, mText : " + this.S + ", mIsSelected: " + this.b;
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable
    public final void w(ColorSizeEntry$BoldStateEntry colorSizeEntry$BoldStateEntry) {
        this.b0 = colorSizeEntry$BoldStateEntry;
        Typeface typeface = Typeface.DEFAULT;
        if (colorSizeEntry$BoldStateEntry.getBoldText()) {
            typeface = Typeface.DEFAULT_BOLD;
        }
        Paint paint = this.f;
        if (paint != null) {
            paint.setTypeface(typeface);
        }
        TextPaint textPaint = this.a0;
        if (textPaint != null) {
            textPaint.setTypeface(typeface);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x005b  */
    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void x(boolean r9) {
        /*
        // Method dump skipped, instructions count: 225
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.common.drawable.d.x(boolean):void");
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable
    public final void z(ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry) {
        this.c0 = colorSizeEntry$ColorEntry;
        this.Q.setColor(colorSizeEntry$ColorEntry.getColor());
    }

    @Override // com.oplus.gallery.photoeditor.common.drawable.EditableDrawable
    public final void y(wk4 wk4, Matrix matrix) {
    }
}
