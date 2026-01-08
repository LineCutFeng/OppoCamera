package com.oplus.gallery.basebiz.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumRecycleView.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0016B\u001b\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00028\u0014XD¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/AlbumRecycleView;", "Lcom/oplus/gallery/basebiz/widget/ExceptionRecycleView;", "", "b", "Ljava/lang/String;", "getLogTag", "()Ljava/lang/String;", "logTag", "Lcom/oplus/gallery/basebiz/widget/AlbumRecycleView$a;", "c", "Lcom/oplus/gallery/basebiz/widget/AlbumRecycleView$a;", "getOnOverScrollListener", "()Lcom/oplus/gallery/basebiz/widget/AlbumRecycleView$a;", "setOnOverScrollListener", "(Lcom/oplus/gallery/basebiz/widget/AlbumRecycleView$a;)V", "onOverScrollListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", com.baidu.mapauto.auth.net.a.b, "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class AlbumRecycleView extends ExceptionRecycleView {
    public final String b = "AlbumRecycleView";
    public a c;
    public float d;

    /* compiled from: AlbumRecycleView.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a(int i);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumRecycleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        if (this.d < ((float) getPaddingTop())) {
            return false;
        }
        return super.canScrollVertically(i);
    }

    @Override // com.oplus.gallery.basebiz.widget.ExceptionRecycleView
    public String getLogTag() {
        return this.b;
    }

    public final a getOnOverScrollListener() {
        return this.c;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "e");
        if (motionEvent.getActionMasked() == 0) {
            this.d = motionEvent.getY();
        }
        if (this.d < ((float) getPaddingTop())) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.onOverScrolled(i, i2, z, z2);
        a aVar = this.c;
        if (aVar != null) {
            aVar.a(i2);
        }
    }

    public final void setOnOverScrollListener(a aVar) {
        this.c = aVar;
    }
}
