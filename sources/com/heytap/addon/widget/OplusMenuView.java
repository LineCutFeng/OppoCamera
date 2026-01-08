package com.heytap.addon.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.color.widget.ColorMenuView;
import com.heytap.addon.utils.VersionUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class OplusMenuView extends RelativeLayout {
    private ColorMenuView mColorMenuViewQ;
    private com.oplus.widget.OplusMenuView mOplusMenuViewR;

    public OplusMenuView(Context context) {
        super(context);
    }

    public void setItem(List<OplusItem> list) {
        int i = 0;
        ArrayList arrayList = null;
        if (VersionUtils.greaterOrEqualsToR()) {
            if (list != null) {
                arrayList = new ArrayList();
                while (i < list.size()) {
                    OplusItem oplusItem = list.get(i);
                    if (oplusItem != null) {
                        arrayList.add(oplusItem.getOplusItem());
                    }
                    i++;
                }
            }
            this.mOplusMenuViewR.setItem(arrayList);
            return;
        }
        if (list != null) {
            arrayList = new ArrayList();
            while (i < list.size()) {
                OplusItem oplusItem2 = list.get(i);
                if (oplusItem2 != null) {
                    arrayList.add(oplusItem2.getColorItem());
                }
                i++;
            }
        }
        this.mColorMenuViewQ.setColorItem(arrayList);
    }

    public OplusMenuView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (VersionUtils.greaterOrEqualsToR()) {
            com.oplus.widget.OplusMenuView oplusMenuView = new com.oplus.widget.OplusMenuView(context, (AttributeSet) null);
            this.mOplusMenuViewR = oplusMenuView;
            addView((View) oplusMenuView, (ViewGroup.LayoutParams) layoutParams);
            return;
        }
        ColorMenuView colorMenuView = new ColorMenuView(context, (AttributeSet) null);
        this.mColorMenuViewQ = colorMenuView;
        addView((View) colorMenuView, (ViewGroup.LayoutParams) layoutParams);
    }

    public OplusMenuView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public OplusMenuView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
