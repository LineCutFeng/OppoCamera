package com.heytap.addon.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.color.widget.ColorResolverDialogViewPager;
import com.color.widget.ColorResolverPagerAdapter;
import com.heytap.addon.utils.VersionUtils;
import com.heytap.addon.widget.OplusViewPager;
import com.oplus.widget.OplusResolverPagerAdapter;

/* loaded from: classes6.dex */
public class OplusResolverDialogViewPager extends RelativeLayout {
    private static final String TAG = "OplusResolverDialogView";
    private ColorResolverDialogViewPager mColorResolverDialogViewPagerQ;
    private com.oplus.widget.OplusResolverDialogViewPager mOplusResolverDialogViewPagerR;

    public OplusResolverDialogViewPager(Context context) {
        super(context);
    }

    public View getInnerChildAt(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusResolverDialogViewPagerR.getChildAt(i);
        }
        return this.mColorResolverDialogViewPagerQ.getChildAt(i);
    }

    public int getInnerChildCount() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusResolverDialogViewPagerR.getChildCount();
        }
        return this.mColorResolverDialogViewPagerQ.getChildCount();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public boolean performInnerHapticFeedback(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusResolverDialogViewPagerR.performHapticFeedback(i);
        }
        return this.mColorResolverDialogViewPagerQ.performHapticFeedback(i);
    }

    public void setAdapter(OplusResolverPagerAdapter oplusResolverPagerAdapter) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusResolverDialogViewPagerR.setAdapter((OplusResolverPagerAdapter) oplusResolverPagerAdapter.getResolverPagerAdapter());
        } else {
            this.mColorResolverDialogViewPagerQ.setAdapter((ColorResolverPagerAdapter) oplusResolverPagerAdapter.getResolverPagerAdapter());
        }
    }

    public void setCurrentItem(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusResolverDialogViewPagerR.setCurrentItem(i);
        } else {
            this.mColorResolverDialogViewPagerQ.setCurrentItem(i);
        }
    }

    public void setDisableTouchEvent(boolean z) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusResolverDialogViewPagerR.setDisableTouchEvent(z);
        } else {
            this.mColorResolverDialogViewPagerQ.setDisableTouchEvent(z);
        }
    }

    public void setOnPageChangeListener(OplusViewPager.OnPageChangeListener onPageChangeListener) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusResolverDialogViewPagerR.setOnPageChangeListener(new OplusViewPager.OnPageChangeListener.OnPageChangeListenerR(onPageChangeListener));
        } else {
            this.mColorResolverDialogViewPagerQ.setOnPageChangeListener(new OplusViewPager.OnPageChangeListener.OnPageChangeListenerQ(onPageChangeListener));
        }
    }

    public OplusResolverDialogViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Log.d(TAG, "OplusResolverDialogViewPagerLocal: ");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (VersionUtils.greaterOrEqualsToR()) {
            com.oplus.widget.OplusResolverDialogViewPager oplusResolverDialogViewPager = new com.oplus.widget.OplusResolverDialogViewPager(context, (AttributeSet) null);
            this.mOplusResolverDialogViewPagerR = oplusResolverDialogViewPager;
            addView((View) oplusResolverDialogViewPager, (ViewGroup.LayoutParams) layoutParams);
            return;
        }
        ColorResolverDialogViewPager colorResolverDialogViewPager = new ColorResolverDialogViewPager(context, (AttributeSet) null);
        this.mColorResolverDialogViewPagerQ = colorResolverDialogViewPager;
        addView((View) colorResolverDialogViewPager, (ViewGroup.LayoutParams) layoutParams);
    }
}
