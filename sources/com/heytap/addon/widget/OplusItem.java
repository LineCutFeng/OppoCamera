package com.heytap.addon.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.color.widget.ColorItem;
import com.heytap.addon.utils.VersionUtils;
import com.oplus.widget.OplusItem;

/* loaded from: classes6.dex */
public class OplusItem {
    private static final String TAG = "OplusItem";
    private ColorItem mColorItem;
    private com.oplus.widget.OplusItem mOplusItem;

    /* loaded from: classes6.dex */
    public interface OnItemClickListener {

        /* loaded from: classes6.dex */
        public static class OnItemClickListenerQ implements ColorItem.b, OnItemClickListener {
            private OnItemClickListener mOnItemClickListener;

            public OnItemClickListenerQ(OnItemClickListener onItemClickListener) {
                this.mOnItemClickListener = onItemClickListener;
            }

            public void OnColorMenuItemClick(int i) {
                OnItemClickListener onItemClickListener = this.mOnItemClickListener;
                if (onItemClickListener != null) {
                    onItemClickListener.OnMenuItemClick(i);
                }
            }

            @Override // com.heytap.addon.widget.OplusItem.OnItemClickListener
            public void OnMenuItemClick(int i) {
                OnColorMenuItemClick(i);
            }
        }

        /* loaded from: classes6.dex */
        public static class OnItemClickListenerR implements OplusItem.b, OnItemClickListener {
            private OnItemClickListener mOnItemClickListener;

            public OnItemClickListenerR(OnItemClickListener onItemClickListener) {
                this.mOnItemClickListener = onItemClickListener;
            }

            @Override // com.heytap.addon.widget.OplusItem.OnItemClickListener
            public void OnMenuItemClick(int i) {
                OnItemClickListener onItemClickListener = this.mOnItemClickListener;
                if (onItemClickListener != null) {
                    onItemClickListener.OnMenuItemClick(i);
                }
            }
        }

        void OnMenuItemClick(int i);
    }

    public OplusItem(com.oplus.widget.OplusItem oplusItem) {
        this.mOplusItem = oplusItem;
    }

    public ColorItem getColorItem() {
        return this.mColorItem;
    }

    public Drawable getIcon() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusItem.getIcon();
        }
        return this.mColorItem.getIcon();
    }

    public OnItemClickListener getOnItemClickListener() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return (OnItemClickListener.OnItemClickListenerR) this.mOplusItem.getOnItemClickListener();
        }
        return (OnItemClickListener.OnItemClickListenerQ) this.mColorItem.getOnItemClickListener();
    }

    public com.oplus.widget.OplusItem getOplusItem() {
        return this.mOplusItem;
    }

    public String getText() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusItem.getText();
        }
        return this.mColorItem.getText();
    }

    public void setIcon(Drawable drawable) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusItem.setIcon(drawable);
        } else {
            this.mColorItem.setIcon(drawable);
        }
    }

    public OplusItem(ColorItem colorItem) {
        this.mColorItem = colorItem;
    }

    /* loaded from: classes6.dex */
    public static class Builder {
        private Object mObject;

        public Builder(Context context) {
            if (VersionUtils.greaterOrEqualsToR()) {
                try {
                    this.mObject = Class.forName("com.oplus.widget.OplusItem.Builder").getConstructor(Context.class).newInstance(context);
                } catch (Exception e) {
                    Log.e(OplusItem.TAG, "Builder: " + e.toString());
                }
            } else {
                try {
                    this.mObject = Class.forName("com.color.widget.ColorItem.Builder").getConstructor(Context.class).newInstance(context);
                } catch (Exception e2) {
                    Log.e(OplusItem.TAG, "Builder: " + e2.toString());
                }
            }
        }

        public OplusItem create(Context context) {
            if (this.mObject != null) {
                if (VersionUtils.greaterOrEqualsToR()) {
                    ((OplusItem.a) this.mObject).getClass();
                    return new OplusItem((com.oplus.widget.OplusItem) null);
                }
                ((ColorItem.a) this.mObject).getClass();
                return new OplusItem((ColorItem) null);
            } else if (VersionUtils.greaterOrEqualsToR()) {
                return new OplusItem(new com.oplus.widget.OplusItem());
            } else {
                ColorItem colorItem = new ColorItem();
                colorItem.mContext = context;
                return new OplusItem(colorItem);
            }
        }

        public Builder setBackgroud(Drawable drawable) {
            if (this.mObject != null) {
                if (VersionUtils.greaterOrEqualsToR()) {
                    ((OplusItem.a) this.mObject).getClass();
                    null.mBackgroud = drawable;
                } else {
                    ((ColorItem.a) this.mObject).getClass();
                    null.mBackgroud = drawable;
                }
            }
            return this;
        }

        public Builder setIcon(Drawable drawable) {
            if (this.mObject != null) {
                if (VersionUtils.greaterOrEqualsToR()) {
                    ((OplusItem.a) this.mObject).getClass();
                    null.mIcon = drawable;
                } else {
                    ((ColorItem.a) this.mObject).getClass();
                    null.mIcon = drawable;
                }
            }
            return this;
        }

        public Builder setOnItemClickListener(OnItemClickListener onItemClickListener) {
            if (this.mObject != null) {
                if (VersionUtils.greaterOrEqualsToR()) {
                    OnItemClickListener.OnItemClickListenerR onItemClickListenerR = new OnItemClickListener.OnItemClickListenerR(onItemClickListener);
                    ((OplusItem.a) this.mObject).getClass();
                    null.mOnItemClickListener = onItemClickListenerR;
                } else {
                    OnItemClickListener.OnItemClickListenerQ onItemClickListenerQ = new OnItemClickListener.OnItemClickListenerQ(onItemClickListener);
                    ((ColorItem.a) this.mObject).getClass();
                    null.mOnItemClickListener = onItemClickListenerQ;
                }
            }
            return this;
        }

        public Builder setText(String str) {
            if (this.mObject != null) {
                if (VersionUtils.greaterOrEqualsToR()) {
                    ((OplusItem.a) this.mObject).getClass();
                    null.mText = str;
                } else {
                    ((ColorItem.a) this.mObject).getClass();
                    null.mText = str;
                }
            }
            return this;
        }

        public Builder setBackgroud(int i) {
            if (this.mObject == null) {
                return this;
            }
            if (!VersionUtils.greaterOrEqualsToR()) {
                ((ColorItem.a) this.mObject).getClass();
                throw null;
            }
            ((OplusItem.a) this.mObject).getClass();
            throw null;
        }

        public Builder setIcon(int i) {
            if (this.mObject == null) {
                return this;
            }
            if (!VersionUtils.greaterOrEqualsToR()) {
                ((ColorItem.a) this.mObject).getClass();
                throw null;
            }
            ((OplusItem.a) this.mObject).getClass();
            throw null;
        }

        public Builder setText(int i) {
            if (this.mObject == null) {
                return this;
            }
            if (!VersionUtils.greaterOrEqualsToR()) {
                ((ColorItem.a) this.mObject).getClass();
                throw null;
            }
            ((OplusItem.a) this.mObject).getClass();
            throw null;
        }
    }
}
