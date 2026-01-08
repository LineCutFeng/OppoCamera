package com.oplus.gallery.searchpage.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.coui.appcompat.darkmode.COUIDarkModeHelper;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.aiunit.vision.ak2;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.wo7;
import com.oplus.gallery.searchpage.R$color;
import com.oplus.gallery.searchpage.R$dimen;
import com.oplus.gallery.searchpage.R$drawable;
import com.oplus.gallery.searchpage.R$id;
import com.oplus.gallery.searchpage.R$layout;
import com.oplus.gallery.searchpage.ui.GallerySearchLayout;
import com.support.toolbar.R$styleable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public class GallerySearchLayout extends LinearLayout {
    public static final /* synthetic */ int i = 0;

    /* renamed from: a  reason: collision with root package name */
    public int f15381a;
    public ImageView b;
    public SearchView c;
    public TextView d;
    public final int e;
    public TextView f;
    public ArrayList g;
    public int h;

    /* loaded from: classes10.dex */
    public interface a {
        void onClickCancel();
    }

    public GallerySearchLayout(Context context) {
        this(context, null);
    }

    public final void a(int i2) {
        kg8.f("GallerySearchLayout", null, new Function0(i2) { // from class: com.oplus.aiunit.vision.ct8
            public final /* synthetic */ int b;

            {
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = GallerySearchLayout.i;
                GallerySearchLayout gallerySearchLayout = GallerySearchLayout.this;
                gallerySearchLayout.getClass();
                return "changeStateImmediately--targetState: " + this.b + "  mState:" + gallerySearchLayout.f15381a;
            }
        });
        if (this.f15381a != i2) {
            this.f15381a = i2;
            this.d.setAlpha(1.0f);
            if (i2 == 1) {
                this.c.setVisibility(0);
                if (bq4.b("is_tablet")) {
                    this.c.getSearchAutoComplete().onVisibilityAggregated(true);
                }
                b(true);
                return;
            }
            this.c.setVisibility(8);
            this.f.setVisibility(0);
            b(false);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        super.addView(view);
    }

    public final void b(boolean z) {
        AutoCompleteTextView searchAutoComplete;
        SearchView searchView = this.c;
        if (searchView != null && searchView.getSearchAutoComplete() != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (z) {
                SearchView searchView2 = this.c;
                if (!(searchView2 == null || (searchAutoComplete = searchView2.getSearchAutoComplete()) == null)) {
                    searchAutoComplete.setFocusable(true);
                    searchAutoComplete.setFocusableInTouchMode(true);
                    searchAutoComplete.requestFocus();
                }
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(this.c.getSearchAutoComplete(), 0);
                }
            } else if (inputMethodManager != null && inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(this.c.getSearchAutoComplete().getWindowToken(), 0);
            }
        }
    }

    public final void c(boolean z) {
        TextView textView = this.d;
        if (textView == null) {
            return;
        }
        if (!z) {
            textView.setAlpha(1.0f);
            return;
        }
        textView.setAlpha(0.0f);
        this.d.animate().alpha(1.0f).setDuration(225).setStartDelay(225).start();
    }

    public final void d() {
        TextView textView = this.d;
        if (textView != null) {
            textView.setAlpha(0.0f);
        }
    }

    @Override // android.widget.LinearLayout
    public int getGravity() {
        return this.h;
    }

    public int getMinHeight() {
        return this.e;
    }

    public SearchView getSearchView() {
        return this.c;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setEnabled(z);
        }
        SearchView searchView = this.c;
        if (searchView != null) {
            searchView.setEnabled(z);
        }
        TextView textView = this.d;
        if (textView != null) {
            textView.setEnabled(z);
        }
    }

    @Override // android.widget.LinearLayout
    public void setGravity(int i2) {
        if (this.h != i2) {
            if ((8388615 & i2) == 0) {
                i2 |= GravityCompat.START;
            }
            if ((i2 & 112) == 0) {
                i2 |= 16;
            }
            this.h = i2;
        }
    }

    public GallerySearchLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }

    public GallerySearchLayout(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0);
    }

    public GallerySearchLayout(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, 0);
        this.f15381a = 0;
        this.h = 16;
        View.inflate(context, R$layout.search_view_animate_layout, this);
        this.b = (ImageView) findViewById(R$id.animated_search_icon);
        this.c = (SearchView) findViewById(R$id.animated_search_view);
        this.f = (TextView) findViewById(R$id.tv_input_animate);
        TextView textView = (TextView) findViewById(R$id.animated_cancel_button);
        this.d = textView;
        textView.setOnClickListener(new ak2(this, 2));
        SearchView searchView = this.c;
        if (searchView != null) {
            searchView.setImeVisibility(false);
            this.c.clearFocus();
            this.c.setFocusable(false);
            this.c.onWindowFocusChanged(false);
            AutoCompleteTextView searchAutoComplete = this.c.getSearchAutoComplete();
            if (searchAutoComplete != null) {
                searchAutoComplete.setFocusable(false);
            }
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISearchViewAnimate, i2, 0);
        try {
            this.c.getSearchAutoComplete().setTextSize(0, (float) obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISearchViewAnimate_inputTextSize, getResources().getDimensionPixelSize(R$dimen.search_view_input_text_size)));
            AutoCompleteTextView searchAutoComplete2 = this.c.getSearchAutoComplete();
            searchAutoComplete2.setForceDarkAllowed(false);
            int color = obtainStyledAttributes.getColor(R$styleable.COUISearchViewAnimate_inputTextColor, getResources().getColor(R$color.search_view_input_text_color, null));
            searchAutoComplete2.setTextColor(COUIDarkModeUtil.isNightMode(context) ? COUIDarkModeHelper.getInstance().makeLight(color) : color);
            int color2 = obtainStyledAttributes.getColor(R$styleable.COUISearchViewAnimate_inputHintTextColor, getResources().getColor(com.support.appcompat.R$color.coui_color_hint_neutral, null));
            searchAutoComplete2.setHintTextColor(COUIDarkModeUtil.isNightMode(context) ? COUIDarkModeHelper.getInstance().makeLight(color2) : color2);
            searchAutoComplete2.setTextCursorDrawable(R$drawable.search_text_cursor);
            int i4 = obtainStyledAttributes.getInt(R$styleable.COUISearchViewAnimate_android_gravity, 16);
            kg8.z("GallerySearchLayout", null, new Function0(i4) { // from class: com.oplus.aiunit.vision.bt8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f2512a;

                {
                    this.f2512a = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = GallerySearchLayout.i;
                    return "loadAttr--gravity: " + this.f2512a;
                }
            });
            setGravity(i4);
        } catch (Resources.NotFoundException e) {
            kg8.q("GallerySearchLayout", null, new wo7(e, 1));
        }
        obtainStyledAttributes.recycle();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.search_min_height);
        this.e = dimensionPixelSize;
        this.e = Math.max(getMinimumHeight(), dimensionPixelSize);
    }
}
