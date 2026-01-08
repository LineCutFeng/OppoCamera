package com.oplus.support.dmp.aiask.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.gj2;
import com.oplus.aiunit.vision.kc2;
import com.oplus.dmp.sdk.aiask.util.TraceEventProcessor;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.support.dmp.aiask.R$color;
import com.oplus.support.dmp.aiask.R$drawable;
import com.oplus.support.dmp.aiask.R$string;
import com.oplus.support.dmp.aiask.R$styleable;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes8.dex */
public class COUIAnimateTextView extends COUITextView {
    public static final /* synthetic */ int x = 0;

    /* renamed from: a  reason: collision with root package name */
    public final ValueAnimator f16050a;
    public final HashMap<Integer, gj2> b;
    public c c;
    public CharSequence d;
    public SpannableString e;
    public int f;
    public final int g;
    public int h;
    public int i;
    public long j;
    public long k;
    public float l;
    public int m;
    public long n;
    public long o;
    public int p;
    public int q;
    public boolean r;
    public boolean s;
    public int t;
    public ImageView u;
    public int v;
    public boolean w;

    /* loaded from: classes8.dex */
    public interface c {
        void onAnimationEnd();

        void onAnimationStart();
    }

    /* loaded from: classes8.dex */
    public interface d {
    }

    public COUIAnimateTextView(Context context) {
        this(context, null);
    }

    public final void a() {
        CharSequence charSequence = this.d;
        if (!(charSequence == null || charSequence.length() == 0)) {
            for (int i = 0; i < this.d.length(); i++) {
                HashMap<Integer, gj2> hashMap = this.b;
                if (hashMap.containsKey(Integer.valueOf(i))) {
                    gj2 gj2 = hashMap.get(Integer.valueOf(i));
                    Objects.requireNonNull(gj2);
                    gj2.k = -1;
                    gj2.j = 1.0f;
                }
            }
            this.f16050a.cancel();
            postInvalidate();
        }
    }

    public final void b() {
        this.d = null;
        this.n = -1;
        this.o = -1;
        this.p = -1;
        this.q = 0;
        this.r = false;
        this.s = false;
        this.t = 0;
        setText("");
    }

    public CharSequence getAnimateCharSequence() {
        return this.d;
    }

    public Boolean getAnimatorStatus() {
        return Boolean.valueOf(this.f16050a.isRunning());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.u != null) {
            if (getVisibility() != 0) {
                this.u.setVisibility(4);
                return;
            }
            Layout layout = getLayout();
            if (layout == null) {
                return;
            }
            if (layout.getEllipsisCount(layout.getLineCount() - 1) > 0) {
                if (layout.getLineCount() > this.v) {
                    this.u.setImageResource(R$drawable.ai_ask_arrow_up);
                    this.w = true;
                    if (!isTextSelectable() && getAnimatorStatus().booleanValue()) {
                        setTextIsSelectable(true);
                    }
                } else {
                    this.u.setImageResource(R$drawable.ai_ask_arrow_down);
                    this.w = false;
                    if (isTextSelectable() && !getAnimatorStatus().booleanValue()) {
                        setTextIsSelectable(false);
                    }
                }
                this.u.setVisibility(0);
            } else if (layout.getLineCount() <= this.v) {
                this.u.setVisibility(4);
                this.w = true;
                if (!isTextSelectable() && !getAnimatorStatus().booleanValue()) {
                    setTextIsSelectable(true);
                }
            } else if (getMaxLines() == this.v && layout.getLineCount() == this.v) {
                this.u.setVisibility(4);
                this.w = true;
                if (!isTextSelectable() && !getAnimatorStatus().booleanValue()) {
                    setTextIsSelectable(true);
                }
            } else {
                this.u.setImageResource(R$drawable.ai_ask_arrow_up);
                this.u.setVisibility(0);
                this.w = true;
                if (!isTextSelectable() && !getAnimatorStatus().booleanValue()) {
                    setTextIsSelectable(true);
                }
            }
        }
    }

    @Override // android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean performLongClick() {
        if (getAnimatorStatus().booleanValue()) {
            return true;
        }
        return super.performLongClick();
    }

    /* JADX WARNING: Removed duplicated region for block: B:59:0x0184  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0194  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setAnimateText(java.lang.CharSequence r30) {
        /*
        // Method dump skipped, instructions count: 560
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.support.dmp.aiask.widget.COUIAnimateTextView.setAnimateText(java.lang.CharSequence):void");
    }

    public void setAnimationListener(c cVar) {
        this.c = cVar;
    }

    public void setAnswerEllipsizeLine(int i) {
        this.v = i;
    }

    public void setDelay(long j) {
        this.k = j;
    }

    public void setDuration(long j) {
        this.j = j;
    }

    public void setEndColor(int i) {
        this.h = i;
    }

    public void setStableColor(int i) {
        this.i = i;
    }

    public void setStartColor(int i) {
        this.f = i;
    }

    public void setTranslationOffset(float f) {
        this.l = f;
    }

    public void setType(int i) {
        this.m = i;
    }

    public COUIAnimateTextView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public COUIAnimateTextView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f16050a = ofFloat;
        this.b = new HashMap<>();
        this.n = -1;
        this.o = -1;
        this.p = -1;
        this.q = 0;
        this.r = false;
        this.s = false;
        this.t = 0;
        this.v = 3;
        this.w = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AIAskAnimateTextView, i, 0);
        this.m = obtainStyledAttributes.getInteger(R$styleable.AIAskAnimateTextView_aiAskAnimateTextType, 7);
        this.f = obtainStyledAttributes.getColor(R$styleable.AIAskAnimateTextView_aiAskAnimateTextStartColor, COUIContextUtil.getColor(context, R$color.ai_ask_animate_text_start_color_default));
        this.g = obtainStyledAttributes.getColor(R$styleable.AIAskAnimateTextView_aiAskAnimateTextMidColor, COUIContextUtil.getColor(context, R$color.ai_ask_animate_text_mid_color_default));
        this.h = obtainStyledAttributes.getColor(R$styleable.AIAskAnimateTextView_aiAskAnimateTextEndColor, COUIContextUtil.getColor(context, R$color.ai_ask_animate_text_end_color_default));
        this.i = obtainStyledAttributes.getColor(R$styleable.AIAskAnimateTextView_aiAskAnimateTextStableColor, getTextColors().getDefaultColor());
        this.j = (long) obtainStyledAttributes.getFloat(R$styleable.AIAskAnimateTextView_aiAskAnimateTextDuration, 48.0f);
        this.k = (long) obtainStyledAttributes.getFloat(R$styleable.AIAskAnimateTextView_aiAskAnimateTextDelay, 12.0f);
        obtainStyledAttributes.recycle();
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new kc2(this, 3));
        ofFloat.addListener(new a());
        setCustomSelectionActionModeCallback(new b());
    }

    /* loaded from: classes8.dex */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            c cVar = COUIAnimateTextView.this.c;
            if (cVar != null) {
                cVar.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            c cVar = COUIAnimateTextView.this.c;
            if (cVar != null) {
                cVar.onAnimationEnd();
            }
            Logger.d("COUIAnimateTextView", "onAnimationEnd", new Object[0]);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            c cVar = COUIAnimateTextView.this.c;
            if (cVar != null) {
                cVar.onAnimationStart();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }

    /* loaded from: classes8.dex */
    public class b implements ActionMode.Callback {
        public b() {
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            int itemId = menuItem.getItemId();
            COUIAnimateTextView cOUIAnimateTextView = COUIAnimateTextView.this;
            if (itemId == 16908321) {
                int i = COUIAnimateTextView.x;
                Logger.d("COUIAnimateTextView", "copyText start " + cOUIAnimateTextView.getSelectionStart() + " , end " + cOUIAnimateTextView.getSelectionEnd(), new Object[0]);
                TraceEventProcessor.Companion.getInstance().getResultResponseEvent().setSummaryOperate(true);
            } else if (itemId == 16908319) {
                int i2 = COUIAnimateTextView.x;
                cOUIAnimateTextView.getClass();
                Logger.d("COUIAnimateTextView", "selectAllText", new Object[0]);
                TraceEventProcessor.Companion.getInstance().getResultResponseEvent().setSummaryOperate(true);
            } else if (itemId == 16908341) {
                int i3 = COUIAnimateTextView.x;
                Logger.d("COUIAnimateTextView", "shareText start" + cOUIAnimateTextView.getSelectionStart() + " , end " + cOUIAnimateTextView.getSelectionEnd(), new Object[0]);
                TraceEventProcessor.Companion.getInstance().getResultResponseEvent().setSummaryOperate(true);
            } else {
                Logger.d("COUIAnimateTextView", bic.a("Unknown menu item clicked: ", itemId), new Object[0]);
            }
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            menu.clear();
            menu.add(0, 16908321, 1, R$string.ai_ask_copy).setShowAsAction(2);
            menu.add(0, 16908319, 2, R$string.ai_ask_all_select).setShowAsAction(2);
            menu.add(0, 16908341, 3, R$string.ai_ask_share).setShowAsAction(2);
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public final void onDestroyActionMode(ActionMode actionMode) {
        }
    }

    public void setSelectChangeLister(d dVar) {
    }
}
