package com.heytap.addon.widget;

import android.content.Context;
import android.view.View;
import com.color.widget.ColorGridView;
import com.color.widget.ColorItem;
import com.heytap.addon.utils.VersionUtils;
import com.oplus.widget.OplusItem;

/* loaded from: classes6.dex */
public class OplusGridView extends View {
    public static int COLUMN_SIZE;
    private ColorGridView colorGridView;
    private com.oplus.widget.OplusGridView oplusGridView;

    static {
        if (VersionUtils.greaterOrEqualsToR()) {
            COLUMN_SIZE = 4;
        } else {
            COLUMN_SIZE = 4;
        }
    }

    public OplusGridView(Context context) {
        super(context);
        if (VersionUtils.greaterOrEqualsToR()) {
            this.oplusGridView = new com.oplus.widget.OplusGridView(context);
        } else {
            this.colorGridView = new ColorGridView(context);
        }
    }

    public ColorGridView getColorGridView() {
        return this.colorGridView;
    }

    public com.oplus.widget.OplusGridView getOplusGridView() {
        return this.oplusGridView;
    }

    public void setAppInfo(OplusItem[][] oplusItemArr) {
        int length = oplusItemArr.length;
        if (VersionUtils.greaterOrEqualsToR()) {
            OplusItem[][] oplusItemArr2 = new OplusItem[length];
            for (int i = 0; i < length; i++) {
                int i2 = 0;
                while (true) {
                    OplusItem[] oplusItemArr3 = oplusItemArr[i];
                    if (i2 < oplusItemArr3.length) {
                        oplusItemArr2[i][i2] = oplusItemArr3[i2].getOplusItem();
                        i2++;
                    }
                }
            }
            this.oplusGridView.setAppInfo(oplusItemArr2);
            return;
        }
        ColorItem[][] colorItemArr = new ColorItem[length];
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = 0;
            while (true) {
                OplusItem[] oplusItemArr4 = oplusItemArr[i3];
                if (i4 < oplusItemArr4.length) {
                    colorItemArr[i3][i4] = oplusItemArr4[i4].getColorItem();
                    i4++;
                }
            }
        }
        this.colorGridView.setAppInfo(colorItemArr);
    }
}
