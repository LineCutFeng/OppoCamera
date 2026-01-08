package com.oplus.gallery.foundation.ui.widget;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.ColorItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BlockingSnackBar.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\tJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/foundation/ui/widget/BlockingSnackBar;", "Landroid/widget/FrameLayout;", "", GalleryOpenProvider.IS_SUPPORT, "", "setSupportBlocking", "Lcom/oplus/gallery/foundation/ui/widget/BlockingSnackBar$a;", "onStatusChangeListener", "setOnStatusChangeListener", com.baidu.mapauto.auth.net.a.b, "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"ViewConstructor"})
/* loaded from: classes9.dex */
public final class BlockingSnackBar extends FrameLayout {
    public static final /* synthetic */ int e = 0;

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f14026a;
    public COUISnackBar b;
    public a c;
    public boolean d;

    /* compiled from: BlockingSnackBar.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void a(BlockingSnackBar blockingSnackBar);

        void b(BlockingSnackBar blockingSnackBar);
    }

    public BlockingSnackBar(ViewGroup viewGroup) {
        super(viewGroup.getContext());
        this.f14026a = viewGroup;
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setBackgroundColor(Color.parseColor(ColorItem.CLEAR_COLOR_HEX_STRING));
        setVisibility(8);
        viewGroup.addView(this);
    }

    public final void a() {
        setVisibility(8);
        COUISnackBar cOUISnackBar = this.b;
        if (cOUISnackBar != null) {
            cOUISnackBar.dismiss();
        }
        this.b = null;
        this.f14026a.removeView(this);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (this.d) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            a();
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setOnStatusChangeListener(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "onStatusChangeListener");
        this.c = aVar;
    }

    public final void setSupportBlocking(boolean z) {
        this.d = z;
        setClickable(z);
        setFocusable(z);
    }
}
