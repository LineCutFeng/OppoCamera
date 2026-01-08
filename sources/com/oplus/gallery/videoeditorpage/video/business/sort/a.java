package com.oplus.gallery.videoeditorpage.video.business.sort;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.xmm;
import com.oplus.gallery.videoeditorpage.video.business.sort.EditorSortIconView;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorSortIconView.kt */
/* loaded from: classes11.dex */
public final class a extends Lambda implements Function3<Bitmap, Long, Long, Unit> {
    final /* synthetic */ int $clipIndex;
    final /* synthetic */ String $mediaPath;
    final /* synthetic */ long $trimIn;
    final /* synthetic */ EditorSortIconView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(EditorSortIconView editorSortIconView, int i, String str, long j) {
        super(3);
        this.this$0 = editorSortIconView;
        this.$clipIndex = i;
        this.$mediaPath = str;
        this.$trimIn = j;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Long l, Long l2) {
        invoke(bitmap, l.longValue(), l2.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap, long j, long j2) {
        if (bitmap != null) {
            int i = this.$clipIndex;
            EditorSortIconView editorSortIconView = this.this$0;
            String str = this.$mediaPath;
            long j3 = this.$trimIn;
            StringBuilder a2 = be8.a("[setThumbnail] requestThumbnail: clipIndex = ", i, ", task = ");
            a2.append(editorSortIconView.f15791a);
            a2.append(", path = ");
            a2.append(str);
            kg8.b("EditorSortIconView", 3, a2.toString());
            editorSortIconView.setImageBitmap(bitmap);
            xmm.i(str, bitmap, j3, i);
        }
        this.this$0.f15791a = new EditorSortIconView.a(j, Long.valueOf(j2));
    }
}
