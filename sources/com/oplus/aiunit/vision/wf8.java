package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.pictureeditorpage.gl.widget.SuitableSizeCheckedTextView;

/* compiled from: GLTextViewV2.java */
/* loaded from: classes10.dex */
public class wf8 extends hg8 {
    public final Context m;
    public final SuitableSizeCheckedTextView n;
    public ColorStateList s;
    public a t;
    public a u;
    public a v;
    public boolean o = false;
    public final boolean p = true;
    public boolean q = false;
    public final int r = -1;
    public a w = null;
    public a x = null;

    /* compiled from: GLTextViewV2.java */
    /* loaded from: classes10.dex */
    public class a extends iz2 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.w6n
        public final Bitmap w() {
            int i;
            int i2;
            wf8 wf8 = wf8.this;
            synchronized (wf8) {
                p(wf8.n.getMeasuredWidth(), wf8.n.getMeasuredHeight());
            }
            int i3 = this.f13182a;
            if (i3 <= 0 || (i = this.b) <= 0 || i3 > (i2 = zy1.l) || i > i2) {
                return null;
            }
            Bitmap createBitmap = Bitmap.createBitmap(i3, i, this.u);
            Canvas canvas = new Canvas(createBitmap);
            wf8 wf82 = wf8.this;
            synchronized (wf82) {
                SuitableSizeCheckedTextView suitableSizeCheckedTextView = wf82.n;
                if (suitableSizeCheckedTextView != null) {
                    if (this == wf82.t) {
                        boolean isEnabled = suitableSizeCheckedTextView.isEnabled();
                        if (!isEnabled) {
                            wf82.n.setEnabled(true);
                        }
                        if (wf82.n.getCurrentTextColor() == 0) {
                            int colorForState = wf82.n.getTextColors().getColorForState(wf82.n.getDrawableState(), -65536);
                            kg8.I("GLTextViewV2", "mNormalTexture color is transparent!, normalColor = " + colorForState);
                            ColorStateList colorStateList = wf82.s;
                            if (colorStateList != null) {
                                wf82.n.setTextColor(colorStateList);
                            } else {
                                kg8.I("GLTextViewV2", "mNormalTexture reset textColor fail!!");
                            }
                            wf82.n.setEnabled(true);
                        }
                        wf82.n.draw(canvas);
                        wf82.n.setEnabled(isEnabled);
                    } else if (this == wf82.u) {
                        boolean isEnabled2 = suitableSizeCheckedTextView.isEnabled();
                        if (!isEnabled2) {
                            wf82.n.setEnabled(true);
                        }
                        wf82.n.setPressed(true);
                        if (wf82.n.getCurrentTextColor() == 0) {
                            int colorForState2 = wf82.n.getTextColors().getColorForState(wf82.n.getDrawableState(), -65536);
                            kg8.I("GLTextViewV2", "mPressedTexture color is transparent!, pressedColor = " + colorForState2);
                            ColorStateList colorStateList2 = wf82.s;
                            if (colorStateList2 != null) {
                                wf82.n.setTextColor(colorStateList2);
                            } else {
                                kg8.I("GLTextViewV2", "mPressedTexture reset textColor fail!!");
                            }
                            wf82.n.setPressed(true);
                            wf82.n.refreshDrawableState();
                        }
                        wf82.n.draw(canvas);
                        wf82.n.setPressed(false);
                        wf82.n.setEnabled(isEnabled2);
                    } else if (this == wf82.v) {
                        boolean isEnabled3 = suitableSizeCheckedTextView.isEnabled();
                        if (isEnabled3) {
                            wf82.n.setEnabled(false);
                        }
                        if (wf82.n.getCurrentTextColor() == 0) {
                            int colorForState3 = wf82.n.getTextColors().getColorForState(wf82.n.getDrawableState(), -65536);
                            kg8.I("GLTextViewV2", "mDisableTexture color is transparent!, disableColor = " + colorForState3);
                            ColorStateList colorStateList3 = wf82.s;
                            if (colorStateList3 != null) {
                                wf82.n.setTextColor(colorStateList3);
                            } else {
                                kg8.I("GLTextViewV2", "mDisableTexture reset textColor fail!!");
                            }
                            wf82.n.setEnabled(false);
                            wf82.n.refreshDrawableState();
                        }
                        wf82.n.draw(canvas);
                        wf82.n.setEnabled(isEnabled3);
                    } else if (this == wf82.w) {
                        boolean isEnabled4 = suitableSizeCheckedTextView.isEnabled();
                        if (!isEnabled4) {
                            wf82.n.setEnabled(true);
                        }
                        wf82.n.setChecked(true);
                        if (wf82.n.getCurrentTextColor() == 0) {
                            int colorForState4 = wf82.n.getTextColors().getColorForState(wf82.n.getDrawableState(), -65536);
                            kg8.I("GLTextViewV2", "mCheckedTexture color is transparent!, checkColor = " + colorForState4);
                            ColorStateList colorStateList4 = wf82.s;
                            if (colorStateList4 != null) {
                                wf82.n.setTextColor(colorStateList4);
                            } else {
                                kg8.I("GLTextViewV2", "mCheckedTexture, reset textColor fail!!");
                            }
                            wf82.n.setChecked(true);
                            wf82.n.refreshDrawableState();
                        }
                        wf82.n.draw(canvas);
                        wf82.n.setChecked(false);
                        wf82.n.setEnabled(isEnabled4);
                    } else if (this == wf82.x) {
                        boolean isEnabled5 = suitableSizeCheckedTextView.isEnabled();
                        if (!isEnabled5) {
                            wf82.n.setEnabled(true);
                        }
                        wf82.n.setPressed(true);
                        wf82.n.setChecked(true);
                        if (wf82.n.getCurrentTextColor() == 0) {
                            int colorForState5 = wf82.n.getTextColors().getColorForState(wf82.n.getDrawableState(), -65536);
                            kg8.I("GLTextViewV2", "mCheckedAndPressedTexture color is transparent!, pressedColor = " + colorForState5);
                            ColorStateList colorStateList5 = wf82.s;
                            if (colorStateList5 != null) {
                                wf82.n.setTextColor(colorStateList5);
                            } else {
                                kg8.I("GLTextViewV2", "mCheckedAndPressedTexture reset textColor fail!!");
                            }
                            wf82.n.setPressed(true);
                            wf82.n.setChecked(true);
                            wf82.n.refreshDrawableState();
                        }
                        wf82.n.draw(canvas);
                        wf82.n.setPressed(false);
                        wf82.n.setChecked(false);
                        wf82.n.setEnabled(isEnabled5);
                    }
                }
            }
            wf8.this.t();
            return createBitmap;
        }
    }

    public wf8(BaseActivity baseActivity) {
        this.t = null;
        this.u = null;
        this.v = null;
        this.m = baseActivity;
        SuitableSizeCheckedTextView suitableSizeCheckedTextView = new SuitableSizeCheckedTextView(baseActivity);
        this.n = suitableSizeCheckedTextView;
        suitableSizeCheckedTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        this.t = new a();
        this.u = new a();
        this.v = new a();
        synchronized (this) {
        }
    }

    @Override // com.oplus.aiunit.vision.hg8
    public void A(int i, int i2) {
        synchronized (this) {
            this.n.measure(i, i2);
            int measuredWidth = this.n.getMeasuredWidth();
            int measuredHeight = this.n.getMeasuredHeight();
            this.j |= 2;
            this.c = measuredWidth;
            this.d = measuredHeight;
        }
    }

    @Override // com.oplus.aiunit.vision.hg8
    public void G(uf8 uf8) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        a aVar;
        if (r() == 0) {
            Rect rect = this.f5052a;
            if (!rect.isEmpty()) {
                synchronized (this) {
                    z = this.p;
                }
                if (!z) {
                    this.v.k(rect.left, rect.top, uf8);
                    return;
                }
                synchronized (this) {
                    z2 = this.o;
                }
                if (z2) {
                    synchronized (this) {
                        z5 = this.q;
                    }
                    if (z5 && (aVar = this.x) != null) {
                        aVar.k(rect.left, rect.top, uf8);
                        return;
                    }
                }
                if (this.w != null) {
                    synchronized (this) {
                        z4 = this.q;
                    }
                    if (z4) {
                        this.w.k(rect.left, rect.top, uf8);
                        return;
                    }
                }
                synchronized (this) {
                    z3 = this.o;
                }
                if (z3) {
                    this.u.k(rect.left, rect.top, uf8);
                } else {
                    this.t.k(rect.left, rect.top, uf8);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.hg8
    public final synchronized void J(boolean z) {
        this.o = z;
        this.n.setPressed(z);
    }

    public final synchronized CharSequence M() {
        return this.n.getText();
    }

    public final synchronized int N() {
        return this.n.getMeasuredWidth();
    }

    public final void O() {
        a aVar = this.t;
        if (aVar != null) {
            aVar.o();
        }
        a aVar2 = this.u;
        if (aVar2 != null) {
            aVar2.o();
        }
        a aVar3 = this.v;
        if (aVar3 != null) {
            aVar3.o();
        }
        a aVar4 = this.w;
        if (aVar4 != null) {
            aVar4.o();
        }
        a aVar5 = this.x;
        if (aVar5 != null) {
            aVar5.o();
        }
    }

    public final void P(Drawable drawable) {
        synchronized (this) {
            if (ResourceUtils.e(this.m)) {
                this.n.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
            } else {
                this.n.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            }
        }
    }

    public final synchronized void Q(int i) {
        this.n.setGravity(i);
    }

    public final synchronized void R(int i, int i2, int i3, int i4) {
        this.n.setPadding(i, i2, i3, i4);
    }

    public final synchronized void S() {
        this.n.setSingleLine();
    }

    public void T(CharSequence charSequence) {
        synchronized (this) {
            if (TextUtils.isEmpty("") || !"".equals(this.n.getText())) {
                this.n.setText("");
                h();
            }
        }
    }

    public final void U(ColorStateList colorStateList) {
        synchronized (this) {
            this.n.setTextColor(colorStateList);
            this.s = colorStateList;
        }
    }

    public final synchronized void V(int i) {
        this.n.setTextSize((float) i);
        this.j |= 8;
    }

    public final void W() {
        if (this.c != 0 && this.d != 0) {
            synchronized (this) {
                try {
                    if (this.n == null) {
                        kg8.K("GLTextViewV2", "the view is null, can not update texture!", null);
                        return;
                    }
                    O();
                    synchronized (this) {
                        synchronized (this) {
                        }
                    }
                    this.u.t();
                    this.u.p = true;
                    this.t.t();
                    this.t.p = true;
                    this.v.t();
                    this.v.p = true;
                    t();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.hg8
    public final synchronized int q() {
        return this.n.getId();
    }

    @Override // com.oplus.aiunit.vision.hg8
    public void z(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            synchronized (this) {
                this.n.measure(View.MeasureSpec.makeMeasureSpec(i3 - i, 1073741824), View.MeasureSpec.makeMeasureSpec(i4 - i2, 1073741824));
                this.n.layout(i, i2, i3, i4);
            }
            W();
        }
    }
}
