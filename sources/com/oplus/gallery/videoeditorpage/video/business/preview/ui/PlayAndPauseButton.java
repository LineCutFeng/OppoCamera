package com.oplus.gallery.videoeditorpage.video.business.preview.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$string;

/* loaded from: classes11.dex */
public class PlayAndPauseButton extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    public int f15773a;

    public PlayAndPauseButton(Context context) {
        this(context, null);
    }

    public int getPlayAndPauseType() {
        return this.f15773a;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.f15773a == 1) {
            i = R$string.videoeditor_talkback_play;
        } else {
            i = R$string.videoeditor_talkback_stop;
        }
        setContentDescription(getResources().getString(i));
    }

    public PlayAndPauseButton(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlayAndPauseButton(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setImageResource(R$drawable.editor_play_button);
        this.f15773a = 1;
    }
}
