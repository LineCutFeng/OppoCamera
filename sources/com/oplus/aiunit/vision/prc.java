package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsUtils;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoTrack;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.MeicamThumbnailView;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.b;
import com.oplus.gallery.videoeditorpage.widget.GalleryHorizontalScrollView;
import java.util.ArrayList;

/* compiled from: MeicamVideoThumbnail.java */
/* loaded from: classes11.dex */
public final class prc {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8629a;
    public final NvsTimeline b;
    public final NvsVideoTrack c;
    public final int d;
    public MeicamThumbnailView e;
    public a f;
    public MeicamThumbnailView g;
    public a h;

    /* compiled from: MeicamVideoThumbnail.java */
    /* loaded from: classes11.dex */
    public static class a implements com.oplus.gallery.videoeditorpage.video.business.wallpaper.b {

        /* renamed from: a  reason: collision with root package name */
        public final MeicamThumbnailView f8630a;
        public b.a b;
        public final C0394a c = new C0394a();
        public final b d = new b();

        /* compiled from: MeicamVideoThumbnail.java */
        /* renamed from: com.oplus.aiunit.vision.prc$a$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public class C0394a implements MeicamThumbnailView.d {
            public C0394a() {
            }
        }

        /* compiled from: MeicamVideoThumbnail.java */
        /* loaded from: classes11.dex */
        public class b extends GalleryHorizontalScrollView.a {
            public b() {
            }
        }

        public a(MeicamThumbnailView meicamThumbnailView) {
            this.f8630a = meicamThumbnailView;
        }

        @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b
        public final long a(int i) {
            MeicamThumbnailView meicamThumbnailView = this.f8630a;
            meicamThumbnailView.getClass();
            NvsUtils.checkFunctionInMainThread();
            return ((long) Math.floor((((double) ((meicamThumbnailView.getScrollX() + i) - meicamThumbnailView.S)) / meicamThumbnailView.R) + 0.5d)) / 1000;
        }

        @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b
        public final void b() {
            this.f8630a.h();
        }

        @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b
        public final double getPixelPerMicrosecond() {
            return this.f8630a.getPixelPerMicrosecond();
        }

        @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b
        public final int getScrollState() {
            return this.f8630a.getScrollState();
        }

        @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b
        public final void scrollTo(int i, int i2) {
            this.f8630a.scrollTo(i, i2);
        }

        @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b
        public final void setScrollListener(b.a aVar) {
            this.b = aVar;
            MeicamThumbnailView meicamThumbnailView = this.f8630a;
            meicamThumbnailView.setOnScrollChangeListenser(this.c);
            meicamThumbnailView.setOnScrollStateChangeListener(this.d);
        }

        @Override // com.oplus.gallery.videoeditorpage.video.business.wallpaper.b
        public final void setTouchListener(View.OnTouchListener onTouchListener) {
            this.f8630a.setOnTouchListener(onTouchListener);
        }
    }

    public prc(Context context, NvsTimeline nvsTimeline) {
        this.f8629a = context;
        this.b = nvsTimeline;
        this.c = nvsTimeline.getVideoTrackByIndex(0);
        this.d = context.getResources().getDimensionPixelSize(R$dimen.video_editor_export_olive_thumbnail_view_height);
    }

    public final void a(MeicamThumbnailView meicamThumbnailView, int i, double d, String str) {
        ArrayList<MeicamThumbnailView.i> arrayList = new ArrayList<>();
        NvsVideoTrack nvsVideoTrack = this.c;
        int clipCount = nvsVideoTrack.getClipCount();
        for (int i2 = 0; i2 < clipCount; i2++) {
            NvsVideoClip clipByIndex = nvsVideoTrack.getClipByIndex(i2);
            MeicamThumbnailView.i iVar = new MeicamThumbnailView.i();
            iVar.f15856a = clipByIndex.getFilePath();
            iVar.d = clipByIndex.getTrimIn();
            iVar.e = clipByIndex.getTrimOut();
            iVar.b = clipByIndex.getInPoint();
            iVar.c = clipByIndex.getOutPoint();
            iVar.f = tgn.e.a().j();
            arrayList.add(iVar);
            kg8.e("MeicamVideoThumbnail", str + ", index:" + i2 + ", trimIn:" + iVar.d + ", trimOut :" + iVar.e + ", inPoint:" + iVar.b + ", outPoint :" + iVar.c + ", width:" + i + ", getDuration:" + this.b.getDuration() + ", mediaFilePath :" + iVar.f15856a, null);
        }
        meicamThumbnailView.setThumbnailSequenceDescArray(arrayList);
        meicamThumbnailView.setThumbnailImageFillMode(1);
        kg8.e("MeicamVideoThumbnail", str + ", count:" + clipCount + ", DEFAULT_THUMB_RATIO:1.0, pixelPerMicrosecond:" + d, null);
        meicamThumbnailView.setPixelPerMicrosecond(d);
        meicamThumbnailView.setThumbnailAspectRatio(1.0f);
        meicamThumbnailView.setScrollEnabled(true);
    }
}
