package com.color.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* loaded from: classes5.dex */
public class ColorItem {
    public static final int ITEM_FIFTH = 4;
    public static final int ITEM_FIRST = 0;
    public static final int ITEM_FOURTH = 3;
    public static final int ITEM_SECOND = 1;
    public static final int ITEM_THIRD = 2;
    private Drawable mBackgroud;
    private Context mContext;
    private Drawable mIcon;
    private b mOnItemClickListener;
    private String mText;

    /* loaded from: classes5.dex */
    public static class a {
        public a() {
            throw null;
        }
    }

    /* loaded from: classes5.dex */
    public interface b {
    }

    public Drawable getBackgroud() {
        return this.mBackgroud;
    }

    public Context getContext() {
        return this.mContext;
    }

    public Drawable getIcon() {
        return this.mIcon;
    }

    public b getOnItemClickListener() {
        return this.mOnItemClickListener;
    }

    public String getText() {
        return this.mText;
    }

    public void setBackgroud(Drawable drawable) {
        this.mBackgroud = drawable;
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public void setIcon(Drawable drawable) {
        this.mIcon = drawable;
    }

    public void setOnItemClickListener(b bVar) {
        this.mOnItemClickListener = bVar;
    }

    public void setText(String str) {
        this.mText = str;
    }
}
