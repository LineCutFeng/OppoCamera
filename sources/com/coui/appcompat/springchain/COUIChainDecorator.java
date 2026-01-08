package com.coui.appcompat.springchain;

import android.annotation.SuppressLint;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import com.coui.appcompat.springchain.COUIGridSpringChain;
import com.coui.appcompat.springchain.api.ICheckViewEdge;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.ci5;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.tj2;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: COUIChainDecorator.kt */
@RequiresApi(29)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0002J\u0006\u0010\u001e\u001a\u00020\u0012J \u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u001aH\u0007J\b\u0010%\u001a\u00020\u001aH\u0002J\b\u0010&\u001a\u00020\u001aH\u0002J\u000e\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020)R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/coui/appcompat/springchain/COUIChainDecorator;", "", "scrollGridChain", "Lcom/coui/appcompat/springchain/COUIGridSpringChain;", "(Lcom/coui/appcompat/springchain/COUIGridSpringChain;)V", "backToTop", "Lcom/coui/appcompat/springchain/COUIGridSpringChain$TransCalculator;", "getBackToTop", "()Lcom/coui/appcompat/springchain/COUIGridSpringChain$TransCalculator;", "checkEdge", "Lcom/coui/appcompat/springchain/api/ICheckViewEdge;", "getCheckEdge", "()Lcom/coui/appcompat/springchain/api/ICheckViewEdge;", "setCheckEdge", "(Lcom/coui/appcompat/springchain/api/ICheckViewEdge;)V", "curDistance", "", "currentMarginVertical", "", "downY", "factor", "hasReleaseSpring", "inheritDistance", "getScrollGridChain", "()Lcom/coui/appcompat/springchain/COUIGridSpringChain;", "shouldUpdateDownY", "", "getFormalDistance", "distance", "lastDistance", "getHeight", "initEdgeCheck", "", "scrollView", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "isTouchListener", "isReachBottomEdge", "isReachTopEdge", "onEdgeSpringEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "Companion", "coui-support-springchain_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class COUIChainDecorator {
    public static final Companion Companion = new Companion(null);
    private static final boolean DEBUG = true;
    private static final int DEFAULT_MARGIN_VERTICAL = 24;
    private static final float FACTOR = 0.3f;
    private static final float FACTOR_RATIO = 0.2f;
    private static final float FACTOR_RATIO_1 = 0.6f;
    private static final float FACTOR_RATIO_2 = 0.75f;
    private static final float FACTOR_RATIO_3 = 0.8f;
    private static final int INDEX_0 = 0;
    private static final int INDEX_1 = 1;
    private static final int INDEX_2 = 2;
    private static final int INDEX_3 = 3;
    private static final int INDEX_4 = 4;
    private static final int INDEX_5 = 5;
    private static final float MAX_DISTANCE_FACTOR = 0.25f;
    private static final float MAX_DISTANCE_RATIO = 0.5f;
    private static final float OVER_SCROLL_FACTOR = 0.3f;
    private static final String TAG = "ChainDecorator";
    private ICheckViewEdge checkEdge;
    private float curDistance;
    private float downY;
    private int hasReleaseSpring;
    private float inheritDistance;
    private final COUIGridSpringChain scrollGridChain;
    private boolean shouldUpdateDownY;
    private float factor = 0.3f;
    private int currentMarginVertical = 24;
    private final COUIGridSpringChain.TransCalculator backToTop = new COUIGridSpringChain.TransCalculator(this) { // from class: com.coui.appcompat.springchain.COUIChainDecorator$backToTop$1
        final /* synthetic */ COUIChainDecorator this$0;

        {
            this.this$0 = r1;
        }

        @Override // com.coui.appcompat.springchain.COUIGridSpringChain.TransCalculator
        public float getTrans(int i, float f, int i2) {
            float f2;
            float f3;
            int i3;
            if (i != 0) {
                if (i == 1) {
                    f3 = COUIChainDecorator.access$getFactor$p(this.this$0) * f * 0.2f * 0.6f;
                    i3 = COUIChainDecorator.access$getCurrentMarginVertical$p(this.this$0);
                } else if (i == 2) {
                    f3 = COUIChainDecorator.access$getFactor$p(this.this$0) * f * 0.2f;
                    i3 = COUIChainDecorator.access$getCurrentMarginVertical$p(this.this$0);
                } else if (i == 3) {
                    f3 = COUIChainDecorator.access$getFactor$p(this.this$0) * f * 0.2f * 0.6f * 0.8f;
                    i3 = COUIChainDecorator.access$getCurrentMarginVertical$p(this.this$0);
                } else if (i == 4) {
                    f3 = COUIChainDecorator.access$getFactor$p(this.this$0) * f * 0.2f * 0.75f;
                    i3 = COUIChainDecorator.access$getCurrentMarginVertical$p(this.this$0);
                } else if (i != 5) {
                    f2 = (((COUIChainDecorator.access$getFactor$p(this.this$0) * f) * 0.2f) * ((float) Math.pow(0.75d, (double) (i - 3)))) - ((float) COUIChainDecorator.access$getCurrentMarginVertical$p(this.this$0));
                } else {
                    f3 = COUIChainDecorator.access$getFactor$p(this.this$0) * f * 0.2f * 0.75f * 0.75f;
                    i3 = COUIChainDecorator.access$getCurrentMarginVertical$p(this.this$0);
                }
                f2 = f3 - ((float) i3);
            } else {
                f2 = COUIChainDecorator.access$getFactor$p(this.this$0) * f;
            }
            if (i2 == 1) {
                return RangesKt.coerceAtLeast(f2, 0.0f);
            }
            if (i2 != 2) {
                return f2;
            }
            return RangesKt.coerceAtMost(f2, 0.0f);
        }
    };

    /* compiled from: COUIChainDecorator.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017XT¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/coui/appcompat/springchain/COUIChainDecorator$Companion;", "", "()V", "DEBUG", "", "DEFAULT_MARGIN_VERTICAL", "", "FACTOR", "", "FACTOR_RATIO", "FACTOR_RATIO_1", "FACTOR_RATIO_2", "FACTOR_RATIO_3", "INDEX_0", "INDEX_1", "INDEX_2", "INDEX_3", "INDEX_4", "INDEX_5", "MAX_DISTANCE_FACTOR", "MAX_DISTANCE_RATIO", "OVER_SCROLL_FACTOR", "TAG", "", "coui-support-springchain_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public COUIChainDecorator(COUIGridSpringChain cOUIGridSpringChain) {
        Intrinsics.checkNotNullParameter(cOUIGridSpringChain, "scrollGridChain");
        this.scrollGridChain = cOUIGridSpringChain;
        cOUIGridSpringChain.setTranCalculator(1);
        cOUIGridSpringChain.setTranCalculator(2);
    }

    private final float getFormalDistance(float f, float f2) {
        if (f2 * f <= 0.0f) {
            return f;
        }
        return kw5.a(f, f2, RangesKt.coerceAtMost(RangesKt.coerceAtLeast(((float) 1) - Math.abs(f2 / RangesKt.coerceAtMost(RangesKt.coerceAtLeast(((((float) getHeight()) * 0.5f) - Math.abs(this.scrollGridChain.getLastTranslationY())) / 0.25f, 0.0f), (((float) getHeight()) * 0.5f) / 0.25f)), 0.0f), 1.0f), f2);
    }

    /* access modifiers changed from: private */
    public static final boolean initEdgeCheck$lambda$0(COUIChainDecorator cOUIChainDecorator, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(cOUIChainDecorator, "this$0");
        Intrinsics.checkNotNullExpressionValue(motionEvent, NotificationCompat.CATEGORY_EVENT);
        cOUIChainDecorator.onEdgeSpringEvent(motionEvent);
        return false;
    }

    private final boolean isReachBottomEdge() {
        ICheckViewEdge iCheckViewEdge = this.checkEdge;
        if (iCheckViewEdge == null || !iCheckViewEdge.isReachBottomEdge()) {
            return false;
        }
        return true;
    }

    private final boolean isReachTopEdge() {
        ICheckViewEdge iCheckViewEdge = this.checkEdge;
        if (iCheckViewEdge == null || !iCheckViewEdge.isReachTopEdge()) {
            return false;
        }
        return true;
    }

    public final COUIGridSpringChain.TransCalculator getBackToTop() {
        return this.backToTop;
    }

    public final ICheckViewEdge getCheckEdge() {
        return this.checkEdge;
    }

    public final int getHeight() {
        ICheckViewEdge iCheckViewEdge = this.checkEdge;
        if (iCheckViewEdge != null) {
            return iCheckViewEdge.getHeight();
        }
        return 0;
    }

    public final COUIGridSpringChain getScrollGridChain() {
        return this.scrollGridChain;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void initEdgeCheck(ViewGroup viewGroup, ViewGroup viewGroup2, boolean z) {
        Intrinsics.checkNotNullParameter(viewGroup, "scrollView");
        Intrinsics.checkNotNullParameter(viewGroup2, TtmlNode.RUBY_CONTAINER);
        this.checkEdge = new ICheckViewEdge(viewGroup, viewGroup2) { // from class: com.coui.appcompat.springchain.COUIChainDecorator$initEdgeCheck$1
            final /* synthetic */ ViewGroup $container;
            final /* synthetic */ ViewGroup $scrollView;

            {
                this.$scrollView = r1;
                this.$container = r2;
            }

            @Override // com.coui.appcompat.springchain.api.ICheckViewEdge
            public int getHeight() {
                return this.$scrollView.getHeight();
            }

            @Override // com.coui.appcompat.springchain.api.ICheckViewEdge
            public boolean isReachBottomEdge() {
                if (this.$scrollView.getHeight() + this.$scrollView.getScrollY() >= this.$container.getMeasuredHeight()) {
                    return true;
                }
                return false;
            }

            @Override // com.coui.appcompat.springchain.api.ICheckViewEdge
            public boolean isReachTopEdge() {
                if (this.$scrollView.getScrollY() <= 0) {
                    return true;
                }
                return false;
            }
        };
        if (z) {
            viewGroup.setOnTouchListener(new tj2(this, 0));
        }
    }

    public final boolean onEdgeSpringEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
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
                        this.scrollGridChain.updateMoveTranslation(this.curDistance, 1);
                        return true;
                    } else if (this.curDistance < 0.0f && isReachBottomEdge()) {
                        this.scrollGridChain.updateMoveTranslation(this.curDistance, 2);
                        return true;
                    } else if (this.hasReleaseSpring != 0) {
                        this.downY = rawY;
                        this.scrollGridChain.updateMoveTranslation(0.0f, 0);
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
                this.scrollGridChain.startRebound(1);
                return true;
            } else if (this.curDistance < 0.0f && isReachBottomEdge()) {
                this.scrollGridChain.startRebound(2);
                return true;
            } else if (this.hasReleaseSpring != 0) {
                this.downY = rawY;
                this.scrollGridChain.startRebound(0);
            } else {
                this.downY = rawY;
            }
        } else {
            this.downY = rawY;
            this.curDistance = 0.0f;
            this.inheritDistance = 0.0f;
            int isSpringSystemRunning = this.scrollGridChain.isSpringSystemRunning();
            this.hasReleaseSpring = isSpringSystemRunning;
            if (isSpringSystemRunning != 0) {
                this.scrollGridChain.releaseSpring();
            }
            ci5.a(new StringBuilder("onEdgeSpringEvent : ACTION_DOWN : hasReleaseSpring=:"), this.hasReleaseSpring, TAG);
        }
        return false;
    }

    public final void setCheckEdge(ICheckViewEdge iCheckViewEdge) {
        this.checkEdge = iCheckViewEdge;
    }
}
