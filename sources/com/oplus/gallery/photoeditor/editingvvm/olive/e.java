package com.oplus.gallery.photoeditor.editingvvm.olive;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.cga;
import com.oplus.aiunit.vision.drd;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mb5;
import com.oplus.aiunit.vision.npd;
import com.oplus.aiunit.vision.wr3;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.olivesdk.view.OliveView;
import com.oplus.gallery.olivesdk.view.SurfaceOliveVideoView;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveImageView;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.LongRange;
import kotlinx.coroutines.Job;

/* compiled from: OLiveViewController.kt */
@SourceDebugExtension({"SMAP\nOLiveViewController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveViewController.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OLiveViewController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,463:1\n1855#2,2:464\n1855#2,2:466\n260#3:468\n260#3:469\n29#4:470\n81#5:471\n1#6:472\n*S KotlinDebug\n*F\n+ 1 OLiveViewController.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OLiveViewController\n*L\n243#1:464,2\n300#1:466,2\n335#1:468\n341#1:469\n374#1:470\n374#1:471\n*E\n"})
/* loaded from: classes10.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14862a;
    public final OliveView b;
    public Uri c;
    public String d = "";
    public Bitmap e;
    public final d f;
    public npd g;
    public boolean h;
    public Job i;
    public ArrayList j;
    public int k;

    /* compiled from: OLiveViewController.kt */
    /* loaded from: classes10.dex */
    public static final class a {
        @SerializedName("desc")

        /* renamed from: a  reason: collision with root package name */
        private final String f14863a = null;
        @SerializedName("frameInterpolationInfo")
        private final List<Long> b = null;
        @SerializedName("version")
        private final Integer c = null;

        public final List<Long> a() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f14863a, aVar.f14863a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            String str = this.f14863a;
            int i3 = 0;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int i4 = i * 31;
            List<Long> list = this.b;
            if (list == null) {
                i2 = 0;
            } else {
                i2 = list.hashCode();
            }
            int i5 = (i4 + i2) * 31;
            Integer num = this.c;
            if (num != null) {
                i3 = num.hashCode();
            }
            return i5 + i3;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InterpolationInfo(desc=");
            sb.append(this.f14863a);
            sb.append(", frameInterpolationInfo=");
            sb.append(this.b);
            sb.append(", version=");
            return wr3.b(sb, this.c, ')');
        }
    }

    public e(BaseActivity baseActivity, OliveView oliveView) {
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        Intrinsics.checkNotNullParameter(oliveView, "oliveView");
        this.f14862a = baseActivity;
        this.b = oliveView;
        Uri uri = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(uri, "EMPTY");
        this.c = uri;
        d dVar = new d(baseActivity);
        this.f = dVar;
        SurfaceOliveVideoView surfaceOliveVideoView = new SurfaceOliveVideoView(baseActivity);
        surfaceOliveVideoView.getHolder().addCallback(new drd(this));
        mb5 mb5 = new mb5(baseActivity, new OLiveImageView(baseActivity, null), surfaceOliveVideoView);
        mb5.c.setPlayer(dVar);
        oliveView.e(mb5);
        a(true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001d, code lost:
        if (r4 == true) goto L_0x0021;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0043, code lost:
        if (r4 == true) goto L_0x0047;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(boolean r4) {
        /*
            r3 = this;
            java.lang.String r0 = "OLiveViewController"
            com.oplus.gallery.olivesdk.view.OliveView r3 = r3.b
            r1 = 1
            r2 = 0
            if (r4 == 0) goto L_0x002e
            com.oplus.aiunit.vision.ega r4 = r3.getVideo()
            if (r4 == 0) goto L_0x0020
            android.view.View r4 = r4.getView()
            if (r4 == 0) goto L_0x0020
            int r4 = r4.getVisibility()
            if (r4 != 0) goto L_0x001c
            r4 = r1
            goto L_0x001d
        L_0x001c:
            r4 = r2
        L_0x001d:
            if (r4 != r1) goto L_0x0020
            goto L_0x0021
        L_0x0020:
            r1 = r2
        L_0x0021:
            if (r1 == 0) goto L_0x0053
            java.lang.String r4 = "change show view with Image"
            com.oplus.aiunit.vision.kg8.A(r0, r4)
            com.oplus.gallery.olivesdk.view.Event r4 = com.oplus.gallery.olivesdk.view.Event.VIDEO_DISAPPEAR_DIRECT
            r3.f(r4)
            goto L_0x0053
        L_0x002e:
            com.oplus.aiunit.vision.cga r4 = r3.getImage()
            if (r4 == 0) goto L_0x0046
            android.view.View r4 = r4.getView()
            if (r4 == 0) goto L_0x0046
            int r4 = r4.getVisibility()
            if (r4 != 0) goto L_0x0042
            r4 = r1
            goto L_0x0043
        L_0x0042:
            r4 = r2
        L_0x0043:
            if (r4 != r1) goto L_0x0046
            goto L_0x0047
        L_0x0046:
            r1 = r2
        L_0x0047:
            if (r1 == 0) goto L_0x0053
            java.lang.String r4 = "change show view with Video"
            com.oplus.aiunit.vision.kg8.A(r0, r4)
            com.oplus.gallery.olivesdk.view.Event r4 = com.oplus.gallery.olivesdk.view.Event.COVER_DISAPPEAR_DIRECT
            r3.f(r4)
        L_0x0053:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.e.a(boolean):void");
    }

    public final void b(long j) {
        AVController.SeekType seekType;
        ArrayList arrayList = this.j;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            long j2 = j;
            while (it.hasNext()) {
                LongRange longRange = (LongRange) it.next();
                if (longRange.contains(j2)) {
                    j2 = longRange.getFirst() - ((long) this.k);
                    if (j2 <= 0) {
                        j2 = 0;
                    }
                    StringBuilder a2 = gq.a("fixSeekTimeIfNeed: before=", j, "  after=");
                    a2.append(j2);
                    kg8.A("OLiveViewController", a2.toString());
                }
            }
            j = j2;
        }
        d dVar = this.f;
        if (dVar.d) {
            seekType = AVController.SeekType.ENABLE_PREVIEW;
        } else {
            seekType = AVController.SeekType.NORMAL;
        }
        dVar.b.a(j, seekType);
    }

    public final void c(Bitmap bitmap) {
        OLiveImageView oLiveImageView;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        kg8.A("OLiveViewController", "[setCoverImage] bitmap isRecycled: " + bitmap.isRecycled());
        cga image = this.b.getImage();
        if (image instanceof OLiveImageView) {
            oLiveImageView = (OLiveImageView) image;
        } else {
            oLiveImageView = null;
        }
        if (oLiveImageView != null) {
            oLiveImageView.setImageBitmap(bitmap);
        }
    }
}
