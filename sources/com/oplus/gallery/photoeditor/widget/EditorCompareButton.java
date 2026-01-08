package com.oplus.gallery.photoeditor.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.oplus.aiunit.vision.xs7;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.widget.EditorCompareButton;

/* loaded from: classes10.dex */
public class EditorCompareButton extends FrameLayout implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f15152a;
    public final xs7 b;
    public a c;
    public final int d;

    /* loaded from: classes10.dex */
    public interface a {
        void a();

        void c();
    }

    public EditorCompareButton(Context context) {
        this(context, null);
    }

    /* access modifiers changed from: private */
    public void setBackgroundAlpha(int i) {
        Drawable background = this.f15152a.getBackground();
        if (background != null) {
            background.setAlpha(i);
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (view.getId() == R$id.editor_id_compare) {
            int action = motionEvent.getAction();
            xs7 xs7 = this.b;
            if (action == 0) {
                view.setPressed(true);
                if (xs7 != null) {
                    xs7.a(true);
                }
                a aVar = this.c;
                if (aVar != null) {
                    aVar.a();
                }
            } else if (action == 1 || action == 3) {
                view.setPressed(false);
                if (xs7 != null) {
                    xs7.a(false);
                }
                a aVar2 = this.c;
                if (aVar2 != null) {
                    aVar2.c();
                }
            }
        } else {
            int action2 = motionEvent.getAction();
            if (action2 == 0) {
                view.setPressed(true);
            } else if (action2 == 1) {
                view.setPressed(false);
            }
        }
        return true;
    }

    public void setCompareButtonTouchEventListener(a aVar) {
        this.c = aVar;
    }

    public void setVisible(boolean z) {
        ViewGroup viewGroup = this.f15152a;
        if (viewGroup == null) {
            return;
        }
        if (z) {
            if (viewGroup.getVisibility() != 0) {
                viewGroup.setVisibility(0);
            }
        } else if (viewGroup.getVisibility() != 8) {
            viewGroup.setVisibility(8);
        }
    }

    public EditorCompareButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EditorCompareButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setId(R$id.compare_button);
        ViewGroup viewGroup = (ViewGroup) ((ViewGroup) LayoutInflater.from(context).inflate(R$layout.picture3d_editor_compare_button_layout, (ViewGroup) this, true)).findViewById(R$id.editor_id_compare);
        this.f15152a = viewGroup;
        viewGroup.setOnTouchListener(this);
        int alpha = Color.alpha(context.getColor(R$color.base_editor_menu_item_mask));
        this.d = alpha;
        xs7 xs7 = new xs7(this, 0);
        this.b = xs7;
        xs7.t = new xs7.a() { // from class: com.oplus.aiunit.vision.wf6
            @Override // com.oplus.aiunit.vision.xs7.a
            public final void b(float f) {
                r0.setBackgroundAlpha(kw6.c(f, EditorCompareButton.this.d));
            }
        };
        xs7.s = false;
        setBackgroundAlpha(alpha);
    }
}
