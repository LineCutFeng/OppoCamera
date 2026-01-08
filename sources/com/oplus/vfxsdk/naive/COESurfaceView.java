package com.oplus.vfxsdk.naive;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceView;
import com.oplus.aiunit.vision.cj2;
import com.oplus.aiunit.vision.si2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COESurfaceView.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0006\u0010\nB#\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0006\u0010\rJ\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u000e"}, d2 = {"Lcom/oplus/vfxsdk/naive/COESurfaceView;", "Landroid/view/SurfaceView;", "Lcom/oplus/aiunit/vision/si2;", "getEngine", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "naiveEngine.1.2.2_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public class COESurfaceView extends SurfaceView {

    /* renamed from: a  reason: collision with root package name */
    public si2 f16221a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COESurfaceView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        getHolder().addCallback(new cj2(this));
    }

    public final si2 getEngine() {
        if (this.f16221a == null) {
            Context applicationContext = getContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            this.f16221a = new si2(applicationContext);
        }
        si2 si2 = this.f16221a;
        Intrinsics.checkNotNull(si2);
        return si2;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        si2 si2 = this.f16221a;
        if (si2 != null) {
            si2.f();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COESurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        getHolder().addCallback(new cj2(this));
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COESurfaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        getHolder().addCallback(new cj2(this));
    }
}
