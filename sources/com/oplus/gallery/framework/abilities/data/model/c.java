package com.oplus.gallery.framework.abilities.data.model;

import android.net.Uri;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.o9e;
import com.oplus.aiunit.vision.qs4;
import com.oplus.aiunit.vision.uhc;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Typography;

/* compiled from: AlbumSetModel.kt */
/* loaded from: classes9.dex */
public class c<T extends wmc> extends a<wmc> implements qs4 {
    public static final b Companion = new b();
    private static final String TAG = "AlbumSetModel";
    private boolean isSubMediaSetPositiveOrder;
    private T mediaSet;
    private fue mediaSetPath;

    /* compiled from: AlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ fue $path;
        final /* synthetic */ c<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(c<T> cVar, fue fue) {
            super(0);
            this.this$0 = cVar;
            this.$path = fue;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("constructor:");
            sb.append(this.this$0.getClass().getSimpleName());
            sb.append(' ');
            sb.append(this.this$0.getMediaSet());
            sb.append(Typography.greater);
            wmc mediaSet = this.this$0.getMediaSet();
            sb.append(mediaSet != null ? mediaSet.Q() : null);
            sb.append(' ');
            sb.append(this.$path);
            return sb.toString();
        }
    }

    /* compiled from: AlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class b {
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, boolean z) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "modelType");
        this.isSubMediaSetPositiveOrder = true;
        setOrderInternal(z);
    }

    private final void setOrderInternal(boolean z) {
        uhc uhc;
        this.isSubMediaSetPositiveOrder = z;
        T mediaSet = getMediaSet();
        if (mediaSet instanceof uhc) {
            uhc = (uhc) mediaSet;
        } else {
            uhc = null;
        }
        if (uhc != null) {
            uhc.q = z;
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public void clearDirty() {
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            mediaSet.l();
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public void forceDirty() {
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            mediaSet.n();
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public List<fue> getAllPath() {
        List<fue> list;
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            list = mediaSet.o();
        } else {
            list = null;
        }
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public int getCount() {
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            return mediaSet.q();
        }
        return -1;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public String getDirName() {
        String str;
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            str = mediaSet.v();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public List<wmc> getItems(int i, int i2) {
        List<wmc> list;
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            list = mediaSet.O(i, i2);
        } else {
            list = null;
        }
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    public final T getMediaSet() {
        fue fue;
        T t;
        if (this.mediaSet == null && (fue = this.mediaSetPath) != null) {
            MediaObject g = j45.g(fue);
            if (g instanceof wmc) {
                t = (T) ((wmc) g);
            } else {
                t = null;
            }
            this.mediaSet = t;
        }
        return this.mediaSet;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public String getName() {
        String str;
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            str = mediaSet.E();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final wmc getPackedMediaSet() {
        return getMediaSet();
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public boolean isLoading() {
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            return mediaSet.p;
        }
        return false;
    }

    public final boolean isSubMediaSetPositiveOrder() {
        return this.isSubMediaSetPositiveOrder;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a, com.oplus.aiunit.vision.qs4
    public void onContentDirty(Uri uri) {
        String str;
        StringBuilder sb = new StringBuilder("onContentDirty ");
        sb.append(getMediaSet());
        sb.append(Typography.greater);
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            str = mediaSet.Q();
        } else {
            str = null;
        }
        sb.append(str);
        kg8.A(TAG, sb.toString());
        notifyContentChanged(uri);
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public void registerContentChangedListener(o9e o9e) {
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.registerContentChangedListener(o9e);
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            mediaSet.Y(this);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public long reload() {
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            return mediaSet.a0();
        }
        return -1;
    }

    public final void setMediaSet(T t) {
        this.mediaSet = t;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public void setPositiveOrder(boolean z) {
        setOrderInternal(z);
    }

    public final void setSubMediaSetPositiveOrder(boolean z) {
        this.isSubMediaSetPositiveOrder = z;
    }

    public String toString() {
        return super.toString() + "(mediaSet=" + getMediaSet() + ')';
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public void unregisterContentChangedListener(o9e o9e) {
        T mediaSet;
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.unregisterContentChangedListener(o9e);
        if (isEmptyListeners() && (mediaSet = getMediaSet()) != null) {
            mediaSet.g0(this);
        }
    }

    public /* synthetic */ c(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? true : z);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(fue fue, String str, boolean z) {
        super(str);
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(str, "modelType");
        this.isSubMediaSetPositiveOrder = true;
        this.mediaSetPath = fue;
        setOrderInternal(z);
        kg8.c(TAG, 3, new a(this, fue));
    }

    public /* synthetic */ c(fue fue, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fue, str, (i & 4) != 0 ? true : z);
    }
}
