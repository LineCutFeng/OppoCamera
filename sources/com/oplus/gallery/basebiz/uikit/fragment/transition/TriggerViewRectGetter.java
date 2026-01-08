package com.oplus.gallery.basebiz.uikit.fragment.transition;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewParent;
import com.android.providers.downloads.Downloads;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TriggerViewRectGetter.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 &2\u00020\u0001:\u0001'B-\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b#\u0010$B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b#\u0010%J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u0004\u0018\u00010\u001a8BX\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006("}, d2 = {"Lcom/oplus/gallery/basebiz/uikit/fragment/transition/TriggerViewRectGetter;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", Downloads.Impl.COLUMN_FLAGS, "", "writeToParcel", "describeContents", "Landroid/graphics/Rect;", "outRect", "getTriggerViewRect", "", "offset", "[I", "getOffset", "()[I", "", "toolBarBottomY", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getToolBarBottomY", "()F", "", "isAdjustRect", "Z", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "weakViewRef", "Ljava/lang/ref/WeakReference;", "viewId", "I", "getView", "()Landroid/view/View;", "view", "triggerView", "<init>", "(Landroid/view/View;[IFZ)V", "(Landroid/os/Parcel;)V", "CREATOR", com.baidu.mapauto.auth.net.a.b, "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class TriggerViewRectGetter implements Parcelable {
    public static final a CREATOR = new a();
    private final boolean isAdjustRect;
    private final int[] offset;
    private final float toolBarBottomY;
    private int viewId;
    private WeakReference<View> weakViewRef;

    /* compiled from: TriggerViewRectGetter.kt */
    /* loaded from: classes8.dex */
    public static final class a implements Parcelable.Creator<TriggerViewRectGetter> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final TriggerViewRectGetter createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TriggerViewRectGetter(parcel);
        }

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final TriggerViewRectGetter[] newArray(int i) {
            return new TriggerViewRectGetter[i];
        }
    }

    public TriggerViewRectGetter(View view, int[] iArr, float f, boolean z) {
        Intrinsics.checkNotNullParameter(iArr, "offset");
        this.offset = iArr;
        this.toolBarBottomY = f;
        this.isAdjustRect = z;
        this.weakViewRef = new WeakReference<>(view);
        View view2 = getView();
        this.viewId = view2 != null ? view2.getId() : -1;
    }

    private final View getView() {
        return this.weakViewRef.get();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int[] getOffset() {
        return this.offset;
    }

    public final float getToolBarBottomY() {
        return this.toolBarBottomY;
    }

    public final void getTriggerViewRect(Rect rect) {
        View view;
        Intrinsics.checkNotNullParameter(rect, "outRect");
        View view2 = this.weakViewRef.get();
        if (view2 != null) {
            Intrinsics.checkNotNullParameter(view2, "<this>");
            int[] iArr = new int[2];
            ViewParent parent = view2.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
            if (view != null) {
                view.getLocationOnScreen(iArr);
            }
            Rect rect2 = new Rect();
            rect2.left = view2.getLeft() + iArr[0];
            rect2.top = view2.getTop() + iArr[1];
            rect2.right = view2.getWidth() + rect2.left;
            rect2.bottom = view2.getHeight() + rect2.top;
            int[] iArr2 = this.offset;
            rect2.offset(-iArr2[0], -iArr2[1]);
            if (rect2.width() < rect2.height() && this.isAdjustRect) {
                rect2.bottom = rect2.width() + rect2.top;
            }
            rect.set(rect2);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.viewId);
        parcel.writeIntArray(this.offset);
        parcel.writeFloat(this.toolBarBottomY);
        parcel.writeBoolean(this.isAdjustRect);
    }

    public /* synthetic */ TriggerViewRectGetter(View view, int[] iArr, float f, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, iArr, (i & 4) != 0 ? 0.0f : f, (i & 8) != 0 ? true : z);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TriggerViewRectGetter(android.os.Parcel r5) {
        /*
            r4 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int[] r0 = r5.createIntArray()
            if (r0 != 0) goto L_0x000f
            r0 = 2
            int[] r0 = new int[r0]
        L_0x000f:
            float r1 = r5.readFloat()
            boolean r2 = r5.readBoolean()
            r3 = 0
            r4.<init>(r3, r0, r1, r2)
            int r5 = r5.readInt()
            r4.viewId = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.uikit.fragment.transition.TriggerViewRectGetter.<init>(android.os.Parcel):void");
    }
}
