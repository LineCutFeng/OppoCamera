package com.oplus.gallery.photo_page.widget.infotag;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewGroupKt;
import com.oplus.aiunit.vision.czg;
import com.oplus.gallery.photo_page.widget.PhotoAnimatedReplacementView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoTagContainer.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/oplus/gallery/photo_page/widget/infotag/PhotoTagContainer;", "Lcom/oplus/gallery/photo_page/widget/PhotoAnimatedReplacementView;", "Lcom/oplus/aiunit/vision/czg;", "value", "j", "Lcom/oplus/aiunit/vision/czg;", "getTheme", "()Lcom/oplus/aiunit/vision/czg;", "setTheme", "(Lcom/oplus/aiunit/vision/czg;)V", "theme", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoTagContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTagContainer.kt\ncom/oplus/gallery/photo_page/widget/infotag/PhotoTagContainer\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,114:1\n1313#2,2:115\n1549#3:117\n1620#3,3:118\n*S KotlinDebug\n*F\n+ 1 PhotoTagContainer.kt\ncom/oplus/gallery/photo_page/widget/infotag/PhotoTagContainer\n*L\n48#1:115,2\n54#1:117\n54#1:118,3\n*E\n"})
/* loaded from: classes8.dex */
public final class PhotoTagContainer extends PhotoAnimatedReplacementView {
    public static final /* synthetic */ int k = 0;
    public czg j;

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoTagContainer(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final czg getTheme() {
        return this.j;
    }

    public final void setTheme(czg czg) {
        PhotoTagGroup photoTagGroup;
        Intrinsics.checkNotNullParameter(czg, "value");
        if (!Intrinsics.areEqual(czg, this.j)) {
            this.j = czg;
            for (View view : ViewGroupKt.getChildren(this)) {
                if (view instanceof PhotoTagGroup) {
                    photoTagGroup = (PhotoTagGroup) view;
                } else {
                    photoTagGroup = null;
                }
                if (photoTagGroup != null) {
                    photoTagGroup.a(czg);
                }
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoTagContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PhotoTagContainer(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoTagContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, new PhotoAnimatedReplacementView.a(0.3f), new PhotoAnimatedReplacementView.a(0.25f));
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = czg.e;
    }
}
