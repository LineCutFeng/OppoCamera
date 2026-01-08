package com.coui.appcompat.springchain;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import com.coui.appcompat.scrollview.COUIScrollView;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.ci5;
import com.oplus.aiunit.vision.kw5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: COUIGridSpringChainScrollView.kt */
@RequiresApi(29)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002J\b\u0010\u0014\u001a\u00020\u0010H\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0002J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0014J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0018H\u0017R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/coui/appcompat/springchain/COUIGridSpringChainScrollView;", "Lcom/coui/appcompat/scrollview/COUIScrollView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "curDistance", "", "downY", "edgeSpringChainViewGroup", "Lcom/coui/appcompat/springchain/ICOUIGridSpringChainViewGroup;", "hasReleaseSpring", "", "inheritDistance", "shouldUpdateDownY", "", "getFormalDistance", "distance", "lastDistance", "isReachBottomEdge", "isReachTopEdge", "onEdgeSpringEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "onFinishInflate", "", "onTouchEvent", "ev", "Companion", "coui-support-springchain_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"LongLogTag"})
/* loaded from: classes5.dex */
public final class COUIGridSpringChainScrollView extends COUIScrollView {
    public static final Companion Companion = new Companion(null);
    private static final boolean DEBUG = true;
    private static final float MAX_DISTANCE_FACTOR = 0.25f;
    private static final float MAX_DISTANCE_RATIO = 0.5f;
    private static final float OVER_SCROLL_FACTOR = 0.3f;
    private static final String TAG = "EdgeSpringChainScrollView";
    private float curDistance;
    private float downY;
    private ICOUIGridSpringChainViewGroup edgeSpringChainViewGroup;
    private int hasReleaseSpring;
    private float inheritDistance;
    private boolean shouldUpdateDownY;

    /* compiled from: COUIGridSpringChainScrollView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nXT¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/coui/appcompat/springchain/COUIGridSpringChainScrollView$Companion;", "", "()V", "DEBUG", "", "MAX_DISTANCE_FACTOR", "", "MAX_DISTANCE_RATIO", "OVER_SCROLL_FACTOR", "TAG", "", "coui-support-springchain_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ COUIGridSpringChainScrollView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final float getFormalDistance(float f, float f2) {
        float f3;
        if (f2 * f <= 0.0f) {
            return f;
        }
        ICOUIGridSpringChainViewGroup iCOUIGridSpringChainViewGroup = this.edgeSpringChainViewGroup;
        if (iCOUIGridSpringChainViewGroup != null) {
            f3 = iCOUIGridSpringChainViewGroup.getLastTranslationY();
        } else {
            f3 = 0.0f;
        }
        return kw5.a(f, f2, RangesKt.coerceAtMost(RangesKt.coerceAtLeast(((float) 1) - Math.abs(f2 / RangesKt.coerceAtMost(RangesKt.coerceAtLeast(((((float) getHeight()) * 0.5f) - Math.abs(f3)) / 0.25f, 0.0f), (((float) getHeight()) * 0.5f) / 0.25f)), 0.0f), 1.0f), f2);
    }

    private final boolean isReachBottomEdge() {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return false;
        }
        if (getHeight() + getScrollY() >= childAt.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    private final boolean isReachTopEdge() {
        if (getScrollY() <= 0) {
            return true;
        }
        return false;
    }

    private final boolean onEdgeSpringEvent(MotionEvent motionEvent) {
        Integer num;
        int i;
        ICOUIGridSpringChainViewGroup iCOUIGridSpringChainViewGroup;
        float rawY = motionEvent.getRawY(UIUtil.getAdjustmentPointerIndex(motionEvent, motionEvent.getActionIndex()));
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (this.shouldUpdateDownY) {
                        this.downY = rawY;
                        this.shouldUpdateDownY = false;
                    }
                    float formalDistance = getFormalDistance((rawY - this.downY) + this.inheritDistance, this.curDistance);
                    this.curDistance = formalDistance;
                    if (formalDistance > 0.0f && isReachTopEdge()) {
                        ICOUIGridSpringChainViewGroup iCOUIGridSpringChainViewGroup2 = this.edgeSpringChainViewGroup;
                        if (iCOUIGridSpringChainViewGroup2 != null) {
                            iCOUIGridSpringChainViewGroup2.updateMoveTranslation(this.curDistance, 1);
                        }
                        return true;
                    } else if (this.curDistance < 0.0f && isReachBottomEdge()) {
                        ICOUIGridSpringChainViewGroup iCOUIGridSpringChainViewGroup3 = this.edgeSpringChainViewGroup;
                        if (iCOUIGridSpringChainViewGroup3 != null) {
                            iCOUIGridSpringChainViewGroup3.updateMoveTranslation(this.curDistance, 2);
                        }
                        return true;
                    } else if (this.hasReleaseSpring != 0) {
                        this.downY = rawY;
                        ICOUIGridSpringChainViewGroup iCOUIGridSpringChainViewGroup4 = this.edgeSpringChainViewGroup;
                        if (iCOUIGridSpringChainViewGroup4 != null) {
                            iCOUIGridSpringChainViewGroup4.updateMoveTranslation(0.0f, 0);
                        }
                    } else {
                        this.downY = rawY;
                    }
                } else if (action != 3) {
                    if (action == 5 || action == 6) {
                        this.inheritDistance = this.curDistance;
                        this.shouldUpdateDownY = true;
                        Log.d(TAG, "onEdgeSpringEvent : ACTION_POINTER_DOWN/UP : inheritDistance=:" + this.inheritDistance);
                    }
                }
            }
            this.curDistance = getFormalDistance((rawY - this.downY) + this.inheritDistance, this.curDistance);
            StringBuilder sb = new StringBuilder("onEdgeSpringEvent : ACTION_UP/CANCEL : curDistance=:");
            sb.append(this.curDistance);
            sb.append(" ,isReachTopEdge()=:");
            sb.append(isReachTopEdge());
            sb.append(" ,isReachBottomEdge()=:");
            sb.append(isReachBottomEdge());
            sb.append(" ,hasReleaseSpring=:");
            ci5.a(sb, this.hasReleaseSpring, TAG);
            if (this.curDistance > 0.0f && isReachTopEdge()) {
                ICOUIGridSpringChainViewGroup iCOUIGridSpringChainViewGroup5 = this.edgeSpringChainViewGroup;
                if (iCOUIGridSpringChainViewGroup5 != null) {
                    iCOUIGridSpringChainViewGroup5.startRebound(1);
                }
                return true;
            } else if (this.curDistance < 0.0f && isReachBottomEdge()) {
                ICOUIGridSpringChainViewGroup iCOUIGridSpringChainViewGroup6 = this.edgeSpringChainViewGroup;
                if (iCOUIGridSpringChainViewGroup6 != null) {
                    iCOUIGridSpringChainViewGroup6.startRebound(2);
                }
                return true;
            } else if (this.hasReleaseSpring != 0) {
                this.downY = rawY;
                ICOUIGridSpringChainViewGroup iCOUIGridSpringChainViewGroup7 = this.edgeSpringChainViewGroup;
                if (iCOUIGridSpringChainViewGroup7 != null) {
                    iCOUIGridSpringChainViewGroup7.startRebound(0);
                }
            } else {
                this.downY = rawY;
            }
        } else {
            this.downY = rawY;
            this.curDistance = 0.0f;
            this.inheritDistance = 0.0f;
            ICOUIGridSpringChainViewGroup iCOUIGridSpringChainViewGroup8 = this.edgeSpringChainViewGroup;
            Integer num2 = null;
            if (iCOUIGridSpringChainViewGroup8 != null) {
                num = Integer.valueOf(iCOUIGridSpringChainViewGroup8.isSpringSystemRunning());
            } else {
                num = null;
            }
            if (num != null) {
                ICOUIGridSpringChainViewGroup iCOUIGridSpringChainViewGroup9 = this.edgeSpringChainViewGroup;
                if (iCOUIGridSpringChainViewGroup9 != null) {
                    num2 = Integer.valueOf(iCOUIGridSpringChainViewGroup9.isSpringSystemRunning());
                }
                Intrinsics.checkNotNull(num2);
                i = num2.intValue();
            } else {
                i = 0;
            }
            this.hasReleaseSpring = i;
            if (!(i == 0 || (iCOUIGridSpringChainViewGroup = this.edgeSpringChainViewGroup) == null)) {
                iCOUIGridSpringChainViewGroup.releaseSpring();
            }
            ci5.a(new StringBuilder("onEdgeSpringEvent : ACTION_DOWN : hasReleaseSpring=:"), this.hasReleaseSpring, TAG);
        }
        return false;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 0 && (getChildAt(0) instanceof ICOUIGridSpringChainViewGroup)) {
            View childAt = getChildAt(0);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.coui.appcompat.springchain.ICOUIGridSpringChainViewGroup");
            this.edgeSpringChainViewGroup = (ICOUIGridSpringChainViewGroup) childAt;
        }
    }

    @Override // com.coui.appcompat.scrollview.COUIScrollView, android.widget.ScrollView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "ev");
        onEdgeSpringEvent(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COUIGridSpringChainScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setEnableVibrator(false);
        setCustomOverScrollDistFactor(0.3f);
        setOverScrollMode(0);
    }
}
