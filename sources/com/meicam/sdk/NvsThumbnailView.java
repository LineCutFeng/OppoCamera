package com.meicam.sdk;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes6.dex */
public class NvsThumbnailView extends View {
    private String m_mediaFilePath;
    private long m_timestamp = -2;
    private Bitmap m_thumbnail = null;
    private long m_internalObj = 0;
    private boolean m_painting = false;
    private boolean m_needUpdate = false;

    public NvsThumbnailView(Context context) {
        super(context);
    }

    private void cancelIconTask() {
        if (!isInEditMode()) {
            nativeCancelIconTask(this.m_internalObj);
        }
    }

    private native void nativeCancelIconTask(long j);

    private native void nativeClose(long j);

    private native void nativeGetThumbnail(long j, String str, long j2);

    private native long nativeInit();

    public String getMediaFilePath() {
        NvsUtils.checkFunctionInMainThread();
        return this.m_mediaFilePath;
    }

    public void notifyThumbnailArrived(final Bitmap bitmap) {
        if (!this.m_painting) {
            this.m_thumbnail = bitmap;
            invalidate();
            return;
        }
        new Handler().post(new Runnable() { // from class: com.meicam.sdk.NvsThumbnailView.1
            @Override // java.lang.Runnable
            public void run() {
                NvsThumbnailView.this.m_thumbnail = bitmap;
                NvsThumbnailView.this.invalidate();
            }
        });
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        if (!isInEditMode()) {
            this.m_internalObj = nativeInit();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        cancelIconTask();
        long j = this.m_internalObj;
        if (j != 0) {
            nativeClose(j);
            this.m_internalObj = 0;
        }
        this.m_thumbnail = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        String str = this.m_mediaFilePath;
        if (str != null && !str.isEmpty()) {
            if (this.m_thumbnail != null && !this.m_needUpdate) {
                Rect rect = new Rect();
                getDrawingRect(rect);
                int width = this.m_thumbnail.getWidth();
                int height = this.m_thumbnail.getHeight();
                double d = (double) width;
                double width2 = d / ((double) rect.width());
                double d2 = (double) height;
                double height2 = d2 / ((double) rect.height());
                if (width2 > height2) {
                    double d3 = d / height2;
                    int width3 = rect.left + ((int) ((((double) rect.width()) - d3) / 2.0d));
                    rect.left = width3;
                    rect.right = (int) (((double) width3) + d3);
                } else {
                    double d4 = d2 / width2;
                    int height3 = rect.top + ((int) ((((double) rect.height()) - d4) / 2.0d));
                    rect.top = height3;
                    rect.bottom = (int) (((double) height3) + d4);
                }
                canvas.drawBitmap(this.m_thumbnail, (Rect) null, rect, new Paint(2));
            } else if (this.m_internalObj != 0) {
                this.m_needUpdate = false;
                this.m_painting = true;
                if (!isInEditMode()) {
                    nativeGetThumbnail(this.m_internalObj, this.m_mediaFilePath, this.m_timestamp);
                }
                this.m_painting = false;
            }
        }
    }

    public void setMediaFilePath(String str) {
        setMediaFilePath(str, -1);
    }

    public NvsThumbnailView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setMediaFilePath(String str, long j) {
        NvsUtils.checkFunctionInMainThread();
        String str2 = this.m_mediaFilePath;
        if (str2 == null || str == null || !str2.equals(str) || j != this.m_timestamp) {
            this.m_mediaFilePath = str;
            this.m_timestamp = j;
            this.m_needUpdate = true;
            cancelIconTask();
            invalidate();
        }
    }

    public NvsThumbnailView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public NvsThumbnailView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
