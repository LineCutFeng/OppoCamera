package com.oplus.gallery.videoeditorpage.video.business.wallpaper;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GalleryVideoThumbnailView.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\b\u0016\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017B\u001d\b\u0016\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0016\u0010\u001aJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016R\u0014\u0010\u000f\u001a\u00020\f8VX\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/wallpaper/GalleryVideoThumbnailView;", "Landroid/widget/LinearLayout;", "Lcom/oplus/gallery/videoeditorpage/video/business/wallpaper/b;", "controller", "", "setThumbController", "Lcom/oplus/gallery/videoeditorpage/video/business/wallpaper/b$a;", "scrollerListener", "setScrollListener", "Landroid/view/View$OnTouchListener;", "touchListener", "setTouchListener", "", "getPixelPerMicrosecond", "()D", "pixelPerMicrosecond", "", "getScrollState", "()I", "scrollState", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attributeSet", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class GalleryVideoThumbnailView extends LinearLayout implements b {

    /* renamed from: a  reason: collision with root package name */
    public b f15849a;

    public GalleryVideoThumbnailView(Context context) {
        super(context);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b
    public final long a(int i) {
        b bVar = this.f15849a;
        if (bVar != null) {
            return bVar.a(i);
        }
        return -1;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b
    public final void b() {
        b bVar = this.f15849a;
        if (bVar != null) {
            bVar.b();
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b
    public double getPixelPerMicrosecond() {
        b bVar = this.f15849a;
        if (bVar != null) {
            return bVar.getPixelPerMicrosecond();
        }
        return -1.0d;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b
    public int getScrollState() {
        b bVar = this.f15849a;
        if (bVar != null) {
            return bVar.getScrollState();
        }
        return 0;
    }

    @Override // android.view.View, com.oplus.gallery.videoeditorpage.video.business.wallpaper.b
    public final void scrollTo(int i, int i2) {
        b bVar = this.f15849a;
        if (bVar != null) {
            bVar.scrollTo(i, i2);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b
    public void setScrollListener(b.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "scrollerListener");
        b bVar = this.f15849a;
        if (bVar != null) {
            bVar.setScrollListener(aVar);
        }
    }

    public final void setThumbController(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "controller");
        this.f15849a = bVar;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b
    public void setTouchListener(View.OnTouchListener onTouchListener) {
        Intrinsics.checkNotNullParameter(onTouchListener, "touchListener");
        b bVar = this.f15849a;
        if (bVar != null) {
            bVar.setTouchListener(onTouchListener);
        }
    }

    public GalleryVideoThumbnailView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
